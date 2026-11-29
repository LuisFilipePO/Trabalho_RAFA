package br.com.agenda;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.SplitPane;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class AgendaAppFX extends Application {

    private static final DateTimeFormatter HORA_FORMATTER = DateTimeFormatter.ofPattern("HH:mm");

    private final ObservableList<Compromisso> compromissosData = FXCollections.observableArrayList();
    private TableView<Compromisso> tabelaCompromissos;
    private Compromisso compromissoEmEdicao = null;

    private TextField txtTitulo;
    private DatePicker dpData;
    private TextField txtHora;
    private TextField txtLocal;
    private TextArea txtDescricao;
    private Label lblStatus;
    private Label lblTotalCompromissos;

    private TextArea areaChat;
    private TextField txtMensagemIA;
    private CheckBox chkIncluirAgenda;
    private Button btnEnviarIA;
    private AssistenteIA assistenteIA;

    @Override
    public void start(Stage stage) {
        new LoginViewFX().mostrar(stage, usuarioLogado -> abrirJanelaPrincipal(stage, usuarioLogado));
    }

    private void abrirJanelaPrincipal(Stage stage, Usuario usuarioLogado) {
        inicializarBancoComSeguranca();

        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #0f172a; -fx-font-family: 'Segoe UI', Arial, sans-serif;");

        root.setTop(criarCabecalho());

        TabPane tabPane = new TabPane();
        tabPane.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);
        tabPane.setStyle("-fx-background-color: #0f172a;");

        Tab abaCompromissos = new Tab("Compromissos", criarPainelCompromissos());
        Tab abaAssistente = new Tab("Assistente Hermes", criarPainelAssistente());

        estilizarAba(abaCompromissos);
        estilizarAba(abaAssistente);

        tabPane.getTabs().addAll(abaCompromissos, abaAssistente);
        root.setCenter(tabPane);

        root.setBottom(criarBarraStatus());

        carregarCompromissosDoBanco();
        atualizarStatus("Logado como: " + usuarioLogado.getNome() + " (" + usuarioLogado.getEmail() + ")");

        Scene scene = new Scene(root, 1080, 680);
        stage.setTitle("Agenda & Hermes IA — " + usuarioLogado.getNome());
        stage.setMinWidth(880);
        stage.setMinHeight(560);
        stage.setScene(scene);
        stage.centerOnScreen();
        stage.show();
    }

    private void inicializarBancoComSeguranca() {
        try {
            DatabaseConnection.inicializarBanco();
        } catch (SQLException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Erro no Banco de Dados",
                    "Não foi possível inicializar o SQLite (agenda.db): " + e.getMessage());
        }
    }

    private HBox criarCabecalho() {
        HBox header = new HBox(16);
        header.setPadding(new Insets(16, 24, 16, 24));
        header.setAlignment(Pos.CENTER_LEFT);
        header.setStyle("-fx-background-color: #1e293b; -fx-border-color: #334155; -fx-border-width: 0 0 1 0;");

        Label titulo = new Label("Agenda de Compromissos");
        titulo.setStyle("-fx-text-fill: #f8fafc; -fx-font-size: 20px; -fx-font-weight: bold;");

        Label subtitulo = new Label("SQLite + JavaFX + Gemini");
        subtitulo.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 13px;");

        VBox titulos = new VBox(2, titulo, subtitulo);

        Region espacador = new Region();
        HBox.setHgrow(espacador, Priority.ALWAYS);

        lblTotalCompromissos = new Label("0 compromissos");
        lblTotalCompromissos.setStyle(
                "-fx-text-fill: #38bdf8; -fx-font-size: 13px; -fx-font-weight: bold; " +
                "-fx-background-color: rgba(56, 189, 248, 0.12); -fx-padding: 6 12; -fx-background-radius: 999;"
        );

        header.getChildren().addAll(titulos, espacador, lblTotalCompromissos);
        return header;
    }

    private void estilizarAba(Tab tab) {
        tab.setStyle("-fx-background-color: #1e293b; -fx-text-base-color: #e2e8f0; -fx-font-size: 13px; -fx-padding: 8 16;");
    }

    private SplitPane criarPainelCompromissos() {
        SplitPane splitPane = new SplitPane();
        splitPane.setPadding(new Insets(16));
        splitPane.setStyle("-fx-background-color: #0f172a;");

        VBox formularioBox = criarFormularioCompromisso();
        VBox tabelaBox = criarAreaTabela();

        splitPane.getItems().addAll(formularioBox, tabelaBox);
        splitPane.setDividerPositions(0.36);
        return splitPane;
    }

    private VBox criarFormularioCompromisso() {
        VBox box = new VBox(12);
        box.setPadding(new Insets(18));
        box.setStyle("-fx-background-color: #1e293b; -fx-background-radius: 10; -fx-border-color: #334155; -fx-border-radius: 10;");

        Label lblFormTitulo = new Label("Novo / Editar Compromisso");
        lblFormTitulo.setStyle("-fx-text-fill: #f8fafc; -fx-font-size: 16px; -fx-font-weight: bold;");

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);

        txtTitulo = new TextField();
        txtTitulo.setPromptText("Ex.: Reunião de projeto");
        estilizarCampoTexto(txtTitulo);

        dpData = new DatePicker(LocalDate.now());
        dpData.setMaxWidth(Double.MAX_VALUE);
        dpData.setStyle("-fx-font-size: 13px;");

        txtHora = new TextField(LocalTime.now().plusHours(1).format(HORA_FORMATTER));
        txtHora.setPromptText("HH:mm (ex.: 14:30)");
        estilizarCampoTexto(txtHora);

        txtLocal = new TextField();
        txtLocal.setPromptText("Ex.: Sala 204 / Meet");
        estilizarCampoTexto(txtLocal);

        txtDescricao = new TextArea();
        txtDescricao.setPromptText("Detalhes do compromisso...");
        txtDescricao.setPrefRowCount(4);
        txtDescricao.setWrapText(true);
        txtDescricao.setStyle("-fx-control-inner-background: #0f172a; -fx-text-fill: #f8fafc; -fx-prompt-text-fill: #64748b; -fx-border-color: #475569; -fx-border-radius: 6; -fx-background-radius: 6;");

        grid.add(criarLabelCampo("Título *"), 0, 0);
        grid.add(txtTitulo, 0, 1, 2, 1);

        grid.add(criarLabelCampo("Data *"), 0, 2);
        grid.add(criarLabelCampo("Hora *"), 1, 2);
        grid.add(dpData, 0, 3);
        grid.add(txtHora, 1, 3);

        grid.add(criarLabelCampo("Local"), 0, 4);
        grid.add(txtLocal, 0, 5, 2, 1);

        grid.add(criarLabelCampo("Descrição"), 0, 6);
        grid.add(txtDescricao, 0, 7, 2, 1);

        Button btnSalvar = new Button("Salvar Compromisso");
        btnSalvar.setMaxWidth(Double.MAX_VALUE);
        btnSalvar.setStyle("-fx-background-color: #0284c7; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 10 14; -fx-background-radius: 6; -fx-cursor: hand;");
        btnSalvar.setOnAction(e -> salvarOuAtualizarCompromisso());

        Button btnLimpar = new Button("Limpar");
        btnLimpar.setStyle("-fx-background-color: #334155; -fx-text-fill: #e2e8f0; -fx-font-weight: bold; -fx-padding: 10 14; -fx-background-radius: 6; -fx-cursor: hand;");
        btnLimpar.setOnAction(e -> limparFormulario());

        Button btnExcluir = new Button("Excluir");
        btnExcluir.setStyle("-fx-background-color: #dc2626; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 10 14; -fx-background-radius: 6; -fx-cursor: hand;");
        btnExcluir.setOnAction(e -> excluirCompromissoSelecionado());

        HBox botoes = new HBox(10, btnSalvar, btnLimpar, btnExcluir);
        HBox.setHgrow(btnSalvar, Priority.ALWAYS);

        box.getChildren().addAll(lblFormTitulo, grid, botoes);
        return box;
    }

    private VBox criarAreaTabela() {
        VBox box = new VBox(10);
        box.setPadding(new Insets(18));
        box.setStyle("-fx-background-color: #1e293b; -fx-background-radius: 10; -fx-border-color: #334155; -fx-border-radius: 10;");

        HBox topoTabela = new HBox(10);
        topoTabela.setAlignment(Pos.CENTER_LEFT);

        Label lblLista = new Label("Compromissos Agendados");
        lblLista.setStyle("-fx-text-fill: #f8fafc; -fx-font-size: 16px; -fx-font-weight: bold;");

        Region espaco = new Region();
        HBox.setHgrow(espaco, Priority.ALWAYS);

        Button btnAtualizarLista = new Button("Atualizar");
        btnAtualizarLista.setStyle("-fx-background-color: #334155; -fx-text-fill: #f8fafc; -fx-padding: 6 12; -fx-background-radius: 6; -fx-cursor: hand;");
        btnAtualizarLista.setOnAction(e -> carregarCompromissosDoBanco());

        topoTabela.getChildren().addAll(lblLista, espaco, btnAtualizarLista);

        tabelaCompromissos = new TableView<>(compromissosData);
        tabelaCompromissos.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
        tabelaCompromissos.setStyle("-fx-background-color: #0f172a; -fx-control-inner-background: #0f172a; -fx-table-cell-border-color: #1e293b; -fx-text-background-color: #f8fafc;");
        VBox.setVgrow(tabelaCompromissos, Priority.ALWAYS);

        TableColumn<Compromisso, String> colDataHora = new TableColumn<>("Data / Hora");
        colDataHora.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getDataHoraFormatada()));
        colDataHora.setMaxWidth(150);
        colDataHora.setMinWidth(135);

        TableColumn<Compromisso, String> colTitulo = new TableColumn<>("Título");
        colTitulo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTitulo()));
        colTitulo.setMinWidth(150);

        TableColumn<Compromisso, String> colLocal = new TableColumn<>("Local");
        colLocal.setCellValueFactory(c -> new SimpleStringProperty(
                c.getValue().getLocal() == null || c.getValue().getLocal().isBlank() ? "-" : c.getValue().getLocal()
        ));
        colLocal.setMinWidth(120);

        TableColumn<Compromisso, String> colDescricao = new TableColumn<>("Descrição");
        colDescricao.setCellValueFactory(c -> new SimpleStringProperty(
                c.getValue().getDescricao() == null ? "" : c.getValue().getDescricao()
        ));
        colDescricao.setMinWidth(180);

        tabelaCompromissos.getColumns().addAll(colDataHora, colTitulo, colLocal, colDescricao);

        tabelaCompromissos.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, selecionado) -> {
            if (selecionado != null) {
                preencherFormularioParaEdicao(selecionado);
            }
        });

        box.getChildren().addAll(topoTabela, tabelaCompromissos);
        return box;
    }

    private VBox criarPainelAssistente() {
        VBox box = new VBox(12);
        box.setPadding(new Insets(16));
        box.setStyle("-fx-background-color: #1e293b; -fx-background-radius: 10; -fx-border-color: #334155; -fx-border-radius: 10;");

        Label titulo = new Label("Hermes — Assistente Pessoal de Agenda");
        titulo.setStyle("-fx-text-fill: #f8fafc; -fx-font-size: 16px; -fx-font-weight: bold;");

        chkIncluirAgenda = new CheckBox("Enviar meus compromissos atuais como contexto para o Hermes");
        chkIncluirAgenda.setSelected(true);
        chkIncluirAgenda.setStyle("-fx-text-fill: #cbd5e1; -fx-font-size: 13px;");

        areaChat = new TextArea();
        areaChat.setEditable(false);
        areaChat.setWrapText(true);
        areaChat.setStyle("-fx-control-inner-background: #0f172a; -fx-text-fill: #f8fafc; -fx-font-size: 13px; -fx-border-color: #334155; -fx-border-radius: 8; -fx-background-radius: 8;");
        areaChat.setText("Hermes: Olá! Como posso ajudar você a organizar seus compromissos hoje?\n\n");
        VBox.setVgrow(areaChat, Priority.ALWAYS);

        txtMensagemIA = new TextField();
        txtMensagemIA.setPromptText("Digite sua pergunta para o Hermes (ex.: Quais compromissos tenho hoje?)...");
        estilizarCampoTexto(txtMensagemIA);
        txtMensagemIA.setOnAction(e -> enviarMensagemParaIA());
        HBox.setHgrow(txtMensagemIA, Priority.ALWAYS);

        btnEnviarIA = new Button("Enviar");
        btnEnviarIA.setStyle("-fx-background-color: #16a34a; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 10 18; -fx-background-radius: 6; -fx-cursor: hand;");
        btnEnviarIA.setOnAction(e -> enviarMensagemParaIA());

        HBox barraEnvio = new HBox(10, txtMensagemIA, btnEnviarIA);
        barraEnvio.setAlignment(Pos.CENTER);

        box.getChildren().addAll(titulo, chkIncluirAgenda, areaChat, barraEnvio);
        return box;
    }

    private HBox criarBarraStatus() {
        HBox statusBar = new HBox();
        statusBar.setPadding(new Insets(8, 24, 8, 24));
        statusBar.setStyle("-fx-background-color: #0b1120; -fx-border-color: #1e293b; -fx-border-width: 1 0 0 0;");

        lblStatus = new Label("Pronto.");
        lblStatus.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 12px;");
        statusBar.getChildren().add(lblStatus);
        return statusBar;
    }

    private void salvarOuAtualizarCompromisso() {
        String titulo = txtTitulo.getText().trim();
        LocalDate data = dpData.getValue();
        String horaTexto = txtHora.getText().trim();
        String local = txtLocal.getText().trim();
        String descricao = txtDescricao.getText().trim();

        if (titulo.isEmpty()) {
            mostrarAlerta(Alert.AlertType.WARNING, "Campo obrigatório", "Informe o título do compromisso.");
            return;
        }
        if (data == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Campo obrigatório", "Selecione uma data válida.");
            return;
        }

        LocalTime hora;
        try {
            hora = LocalTime.parse(horaTexto, HORA_FORMATTER);
        } catch (DateTimeParseException e) {
            mostrarAlerta(Alert.AlertType.WARNING, "Hora inválida", "Use o formato HH:mm (ex.: 09:30 ou 18:00).");
            return;
        }

        LocalDateTime dataHora = LocalDateTime.of(data, hora);

        try {
            if (compromissoEmEdicao == null) {
                Compromisso novo = new Compromisso(titulo, dataHora, descricao, local);
                long idGerado = DatabaseConnection.inserirCompromisso(novo);
                novo.setId((int) idGerado);
                atualizarStatus("Compromisso #" + idGerado + " salvo no SQLite.");
            } else {
                compromissoEmEdicao.setTitulo(titulo);
                compromissoEmEdicao.setDataHora(dataHora);
                compromissoEmEdicao.setLocal(local);
                compromissoEmEdicao.setDescricao(descricao);
                DatabaseConnection.atualizarCompromisso(compromissoEmEdicao);
                atualizarStatus("Compromisso #" + compromissoEmEdicao.getId() + " atualizado.");
            }

            carregarCompromissosDoBanco();
            limparFormulario();
        } catch (SQLException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Erro ao salvar", "Falha no SQLite: " + e.getMessage());
        }
    }

    private void excluirCompromissoSelecionado() {
        Compromisso selecionado = tabelaCompromissos.getSelectionModel().getSelectedItem();
        if (selecionado == null) {
            mostrarAlerta(Alert.AlertType.INFORMATION, "Nenhuma seleção", "Selecione um compromisso na tabela para excluir.");
            return;
        }

        try {
            DatabaseConnection.removerCompromisso(selecionado.getId());
            atualizarStatus("Compromisso removido.");
            carregarCompromissosDoBanco();
            limparFormulario();
        } catch (SQLException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Erro ao excluir", "Falha no SQLite: " + e.getMessage());
        }
    }

    private void preencherFormularioParaEdicao(Compromisso c) {
        compromissoEmEdicao = c;
        txtTitulo.setText(c.getTitulo());
        if (c.getDataHora() != null) {
            dpData.setValue(c.getDataHora().toLocalDate());
            txtHora.setText(c.getDataHora().toLocalTime().format(HORA_FORMATTER));
        }
        txtLocal.setText(c.getLocal() != null ? c.getLocal() : "");
        txtDescricao.setText(c.getDescricao() != null ? c.getDescricao() : "");
    }

    private void limparFormulario() {
        compromissoEmEdicao = null;
        tabelaCompromissos.getSelectionModel().clearSelection();
        txtTitulo.clear();
        dpData.setValue(LocalDate.now());
        txtHora.setText(LocalTime.now().plusHours(1).format(HORA_FORMATTER));
        txtLocal.clear();
        txtDescricao.clear();
    }

    private void carregarCompromissosDoBanco() {
        try {
            List<Compromisso> lista = DatabaseConnection.listarCompromissos();
            compromissosData.setAll(lista);
            lblTotalCompromissos.setText(lista.size() + (lista.size() == 1 ? " compromisso" : " compromissos"));
        } catch (SQLException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Erro ao carregar", "Não foi possível ler os compromissos: " + e.getMessage());
        }
    }

    private void enviarMensagemParaIA() {
        String pergunta = txtMensagemIA.getText().trim();
        if (pergunta.isEmpty()) {
            return;
        }

        txtMensagemIA.clear();
        btnEnviarIA.setDisable(true);
        areaChat.appendText("Você: " + pergunta + "\n");
        atualizarStatus("Consultando o Hermes (Gemini)...");

        String promptFinal = montarPromptComContexto(pergunta);

        Thread worker = new Thread(() -> {
            try {
                if (assistenteIA == null) {
                    assistenteIA = new AssistenteIA();
                }
                String resposta = assistenteIA.conversar(promptFinal);

                Platform.runLater(() -> {
                    areaChat.appendText("Hermes: " + resposta.trim() + "\n\n");
                    btnEnviarIA.setDisable(false);
                    atualizarStatus("Resposta recebida do Hermes.");
                });
            } catch (Exception ex) {
                Platform.runLater(() -> {
                    areaChat.appendText("Hermes [Erro]: " + ex.getMessage() + "\n\n");
                    btnEnviarIA.setDisable(false);
                    atualizarStatus("Erro ao comunicar com o Gemini (verifique GOOGLE_API_KEY).");
                });
            }
        });
        worker.setDaemon(true);
        worker.start();
    }

    private String montarPromptComContexto(String pergunta) {
        StringBuilder sb = new StringBuilder();
        sb.append("Você é Hermes, um assistente pessoal de agenda. Responda de forma clara e útil em português.\n");

        if (chkIncluirAgenda.isSelected() && !compromissosData.isEmpty()) {
            sb.append("Compromissos atuais na agenda:\n");
            for (Compromisso c : compromissosData) {
                sb.append("- ").append(c.getDataHoraFormatada())
                  .append(" | ").append(c.getTitulo());
                if (c.getLocal() != null && !c.getLocal().isBlank()) {
                    sb.append(" | Local: ").append(c.getLocal());
                }
                if (c.getDescricao() != null && !c.getDescricao().isBlank()) {
                    sb.append(" | Obs: ").append(c.getDescricao());
                }
                sb.append("\n");
            }
            sb.append("\n");
        }

        sb.append("Pergunta do usuário: ").append(pergunta);
        return sb.toString();
    }

    private Label criarLabelCampo(String texto) {
        Label lbl = new Label(texto);
        lbl.setStyle("-fx-text-fill: #cbd5e1; -fx-font-size: 12px; -fx-font-weight: bold;");
        return lbl;
    }

    private void estilizarCampoTexto(TextField campo) {
        campo.setStyle("-fx-background-color: #0f172a; -fx-text-fill: #f8fafc; -fx-prompt-text-fill: #64748b; -fx-border-color: #475569; -fx-border-radius: 6; -fx-background-radius: 6; -fx-padding: 8 10;");
    }

    private void atualizarStatus(String mensagem) {
        lblStatus.setText(mensagem);
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensagem) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}