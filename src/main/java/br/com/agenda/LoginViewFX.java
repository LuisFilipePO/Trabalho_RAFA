package br.com.agenda;

import java.sql.SQLException;
import java.util.function.Consumer;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LoginViewFX {

    public void mostrar(Stage stage, Consumer<Usuario> onLoginSucesso) {
        try {
            DatabaseConnection.inicializarBanco();
        } catch (SQLException e) {
            alerta(Alert.AlertType.ERROR, "Erro no Banco", "Falha ao inicializar o banco: " + e.getMessage());
        }

        VBox root = new VBox(14);
        root.setPadding(new Insets(24));
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #0f172a; -fx-font-family: 'Segoe UI', Arial, sans-serif;");

        Label titulo = new Label("Acesso — Agenda & Hermes IA");
        titulo.setStyle("-fx-text-fill: #f8fafc; -fx-font-size: 20px; -fx-font-weight: bold;");

        Label subtitulo = new Label("Entre com a sua conta, registe-se ou redefina a senha");
        subtitulo.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 13px;");

        TabPane abas = new TabPane();
        abas.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);
        abas.setMaxWidth(440);
        abas.setStyle("-fx-background-color: #1e293b; -fx-border-color: #334155; -fx-border-radius: 10;");

        Tab tabLogin = new Tab("Login", criarAbaLogin(onLoginSucesso));
        Tab tabCadastro = new Tab("Cadastrar", criarAbaCadastro(abas, tabLogin));
        Tab tabReset = new Tab("Reset Senha", criarAbaReset(abas, tabLogin));

        abas.getTabs().addAll(tabLogin, tabCadastro, tabReset);

        root.getChildren().addAll(titulo, subtitulo, abas);

        Scene scene = new Scene(root, 500, 540);
        stage.setTitle("Login — Agenda & Hermes IA");
        stage.setScene(scene);
        stage.centerOnScreen();
        stage.show();
    }

    private VBox criarAbaLogin(Consumer<Usuario> onLoginSucesso) {
        VBox box = new VBox(10);
        box.setPadding(new Insets(20));

        TextField txtEmail = criarCampoTexto("E-mail");
        PasswordField txtSenha = criarCampoSenha("Senha");

        Button btnEntrar = criarBotao("Entrar", "#0284c7");
        btnEntrar.setMaxWidth(Double.MAX_VALUE);

        btnEntrar.setOnAction(e -> {
            String email = txtEmail.getText().trim();
            String senha = txtSenha.getText();

            if (email.isEmpty() || senha.isEmpty()) {
                alerta(Alert.AlertType.WARNING, "Campos obrigatórios", "Preencha o e-mail e a senha.");
                return;
            }

            try {
                Usuario usuario = AuthService.autenticar(email, senha);
                if (usuario != null) {
                    onLoginSucesso.accept(usuario);
                } else {
                    alerta(Alert.AlertType.ERROR, "Falha no login", "E-mail ou senha inválidos.");
                }
            } catch (SQLException ex) {
                alerta(Alert.AlertType.ERROR, "Erro no banco", ex.getMessage());
            }
        });

        box.getChildren().addAll(
                criarLabel("E-mail"), txtEmail,
                criarLabel("Senha"), txtSenha,
                btnEntrar
        );
        return box;
    }

    private VBox criarAbaCadastro(TabPane abas, Tab tabLogin) {
        VBox box = new VBox(10);
        box.setPadding(new Insets(20));

        TextField txtNome = criarCampoTexto("O seu nome");
        TextField txtEmail = criarCampoTexto("E-mail");
        PasswordField txtSenha = criarCampoSenha("Crie uma senha (mín. 4 caracteres)");
        TextField txtPalavra = criarCampoTexto("Palavra de segurança (para reset)");

        Button btnCadastrar = criarBotao("Cadastrar Utilizador", "#16a34a");
        btnCadastrar.setMaxWidth(Double.MAX_VALUE);

        btnCadastrar.setOnAction(e -> {
            String nome = txtNome.getText().trim();
            String email = txtEmail.getText().trim();
            String senha = txtSenha.getText();
            String palavra = txtPalavra.getText().trim();

            if (nome.isEmpty() || email.isEmpty() || senha.isEmpty() || palavra.isEmpty()) {
                alerta(Alert.AlertType.WARNING, "Campos obrigatórios", "Preencha todos os campos do cadastro.");
                return;
            }
            if (senha.length() < 4) {
                alerta(Alert.AlertType.WARNING, "Senha curta", "Use pelo menos 4 caracteres na senha.");
                return;
            }

            try {
                boolean criado = AuthService.cadastrarUsuario(nome, email, senha, palavra);
                if (criado) {
                    alerta(Alert.AlertType.INFORMATION, "Sucesso", "Utilizador cadastrado! Faça login para continuar.");
                    txtNome.clear();
                    txtEmail.clear();
                    txtSenha.clear();
                    txtPalavra.clear();
                    abas.getSelectionModel().select(tabLogin);
                } else {
                    alerta(Alert.AlertType.WARNING, "E-mail já existe", "Já existe um utilizador cadastrado com esse e-mail.");
                }
            } catch (SQLException ex) {
                alerta(Alert.AlertType.ERROR, "Erro ao cadastrar", ex.getMessage());
            }
        });

        box.getChildren().addAll(
                criarLabel("Nome"), txtNome,
                criarLabel("E-mail"), txtEmail,
                criarLabel("Senha"), txtSenha,
                criarLabel("Palavra de segurança"), txtPalavra,
                btnCadastrar
        );
        return box;
    }

    private VBox criarAbaReset(TabPane abas, Tab tabLogin) {
        VBox box = new VBox(10);
        box.setPadding(new Insets(20));

        TextField txtEmail = criarCampoTexto("E-mail cadastrado");
        TextField txtPalavra = criarCampoTexto("Palavra de segurança cadastrada");
        PasswordField txtNovaSenha = criarCampoSenha("Nova senha (mín. 4 caracteres)");

        Button btnReset = criarBotao("Resetar Senha", "#d97706");
        btnReset.setMaxWidth(Double.MAX_VALUE);

        btnReset.setOnAction(e -> {
            String email = txtEmail.getText().trim();
            String palavra = txtPalavra.getText().trim();
            String novaSenha = txtNovaSenha.getText();

            if (email.isEmpty() || palavra.isEmpty() || novaSenha.isEmpty()) {
                alerta(Alert.AlertType.WARNING, "Campos obrigatórios", "Preencha e-mail, palavra de segurança e nova senha.");
                return;
            }
            if (novaSenha.length() < 4) {
                alerta(Alert.AlertType.WARNING, "Senha curta", "Use pelo menos 4 caracteres na nova senha.");
                return;
            }

            try {
                boolean atualizada = AuthService.resetarSenha(email, palavra, novaSenha);
                if (atualizada) {
                    alerta(Alert.AlertType.INFORMATION, "Senha redefinida", "A senha foi atualizada. Faça login com a nova senha.");
                    txtEmail.clear();
                    txtPalavra.clear();
                    txtNovaSenha.clear();
                    abas.getSelectionModel().select(tabLogin);
                } else {
                    alerta(Alert.AlertType.ERROR, "Dados inválidos", "E-mail ou palavra de segurança não conferem.");
                }
            } catch (SQLException ex) {
                alerta(Alert.AlertType.ERROR, "Erro ao resetar", ex.getMessage());
            }
        });

        box.getChildren().addAll(
                criarLabel("E-mail"), txtEmail,
                criarLabel("Palavra de segurança"), txtPalavra,
                criarLabel("Nova senha"), txtNovaSenha,
                btnReset
        );
        return box;
    }

    private Label criarLabel(String texto) {
        Label lbl = new Label(texto);
        lbl.setStyle("-fx-text-fill: #cbd5e1; -fx-font-size: 12px; -fx-font-weight: bold;");
        return lbl;
    }

    private TextField criarCampoTexto(String prompt) {
        TextField tf = new TextField();
        tf.setPromptText(prompt);
        tf.setStyle("-fx-background-color: #0f172a; -fx-text-fill: #f8fafc; -fx-prompt-text-fill: #64748b; -fx-border-color: #475569; -fx-border-radius: 6; -fx-background-radius: 6; -fx-padding: 8 10;");
        return tf;
    }

    private PasswordField criarCampoSenha(String prompt) {
        PasswordField pf = new PasswordField();
        pf.setPromptText(prompt);
        pf.setStyle("-fx-background-color: #0f172a; -fx-text-fill: #f8fafc; -fx-prompt-text-fill: #64748b; -fx-border-color: #475569; -fx-border-radius: 6; -fx-background-radius: 6; -fx-padding: 8 10;");
        return pf;
    }

    private Button criarBotao(String texto, String corHex) {
        Button btn = new Button(texto);
        btn.setStyle("-fx-background-color: " + corHex + "; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 10 14; -fx-background-radius: 6; -fx-cursor: hand;");
        return btn;
    }

    private void alerta(Alert.AlertType tipo, String titulo, String msg) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}