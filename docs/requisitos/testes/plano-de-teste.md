# PLANO DE TESTE — AGENDA & HERMES IA

## 1. Identificação e contexto

| Campo | Descrição |
|---|---|
| Nome do projeto | Agenda & Hermes IA |
| Objetivo do sistema | Desenvolver uma aplicação de gerenciamento de compromissos com cadastro e autenticação de usuários e integração com um assistente virtual baseado em inteligência artificial. |
| Público-alvo | Pessoas que desejam organizar seus compromissos e utilizar inteligência artificial como apoio na organização de suas atividades. |
| Plataforma/Tipo | Aplicação desktop com interface gráfica. |
| Repositório | GitHub – LuisFilipePO/Trabalho_RAFA |
| Time/Grupo | A definir conforme integrantes do grupo. |

## 2. Objetivo dos testes

| Item | Descrição |
|---|---|
| Objetivo geral | Verificar se as funcionalidades do sistema estão funcionando corretamente, garantindo que os requisitos funcionais e não funcionais sejam atendidos. |
| Metas de cobertura | Testar as principais funcionalidades de cadastro, autenticação, recuperação de senha, gerenciamento de compromissos e interação com o assistente Hermes. Verificar também a persistência dos dados, validações e tratamento de erros. |

## 3. Escopo

| Categoria | Em escopo | Fora de escopo |
|---|---|---|
| Funcionalidades | Cadastro, login, recuperação de senha, gerenciamento de compromissos e interação com Hermes. | Gerenciamento administrativo de usuários e funcionalidades ainda não implementadas. |
| Regras de negócio | Validação de campos obrigatórios, e-mails duplicados, senhas e dados dos compromissos. | Regras de compartilhamento de agenda entre diferentes usuários. |
| Integrações | Integração com SQLite e API Google Gemini. | Integrações com outros serviços externos. |
| Dados | Cadastro, consulta, atualização, exclusão e persistência de usuários e compromissos. | Migração para outros bancos de dados. |
| Não funcionais | Usabilidade, segurança, desempenho, confiabilidade e responsividade. | Testes de carga em larga escala e auditorias externas de segurança. |

## 4. Ambiente e ferramentas

| Item | Especificação |
|---|---|
| Sistema operacional | Windows 10/11 |
| Linguagem/Runtime | Java 17 |
| IDE | Visual Studio Code / GitHub Codespaces |
| Build | Apache Maven |
| Framework de testes unitários | JUnit 5 |
| BDD | Não identificado no projeto. |
| CI | Não identificado no projeto. |
| Banco de dados | SQLite |
| Interface gráfica | JavaFX |
| Integração com IA | Google Gemini API |
| Controle de versão | Git e GitHub |

## 5. Estratégia de testes

| Tipo de teste | Objetivo | Escopo | Ferramenta | Responsável | Saída/Evidência |
|---|---|---|---|---|---|
| Unitário | Verificar o funcionamento isolado dos métodos e classes. | Agenda, Usuario, Compromisso, AuthService e DatabaseConnection. | JUnit 5 | Desenvolvedor/Testador | Relatório de execução dos testes. |
| Sistema/End-to-End | Verificar o funcionamento completo da aplicação. | Cadastro, login, compromissos e assistente Hermes. | JavaFX e execução manual | Desenvolvedor/Testador | Capturas de tela e registros de execução. |
| BDD | Validar comportamentos do sistema por meio de cenários. | Cadastro, autenticação e gerenciamento de compromissos. | Cenários escritos em Gherkin (sem automação prevista). | Desenvolvedor/Testador | Cenários e resultados documentados. |
| Usabilidade | Avaliar a facilidade de utilização da interface. | Telas de login, cadastro, agenda e assistente virtual. | Avaliação manual | Usuários/Testadores | Registro de observações e dificuldades encontradas. |

## 6. Rastreabilidade (Requisitos x Testes)

| ID Req | Requisito/Funcionalidade | Prioridade | Fonte | IDs de testes | Status |
|---|---|---|---|---|---|
| RF01 | Cadastro de usuário | Alta | Código AuthService/LoginViewFX | UT-01 / RT-01 | 🟢 Passou |
| RF02 | Validação de cadastro | Alta | Código AuthService/LoginViewFX | UT-02 / RT-02 | 🟢 Passou |
| RF03 | Autenticação de usuário | Alta | Código AuthService/LoginViewFX | UT-03 / RT-03 | 🟢 Passou |
| RF04 | Recuperação de senha | Alta | Código AuthService/LoginViewFX | UT-04 / RT-04 | 🟢 Passou |
| RF05 | Validação de senha | Média | Código LoginViewFX | UT-05 / RT-05 | 🟢 Passou |
| RF06 | Cadastro de compromissos | Alta | Código AgendaAppFX/DatabaseConnection | UT-06 / RT-06 | 🟢 Passou |
| RF07 | Validação de compromissos | Alta | Código AgendaAppFX | UT-07 / RT-07 | 🟢 Passou |
| RF08 | Listagem de compromissos | Alta | Código AgendaAppFX/DatabaseConnection | UT-08 / RT-08 | 🟢 Passou |
| RF09 | Seleção de compromissos | Média | Código AgendaAppFX | RT-09 | 🟢 Passou |
| RF10 | Atualização de compromissos | Alta | Código AgendaAppFX/DatabaseConnection | UT-09 / RT-10 | 🟢 Passou |
| RF11 | Exclusão de compromissos | Alta | Código AgendaAppFX/DatabaseConnection | UT-10 / RT-11 | 🟢 Passou |
| RF12 | Limpeza do formulário | Baixa | Código AgendaAppFX | RT-12 | 🟢 Passou |
| RF13 | Atualização da lista | Média | Código AgendaAppFX | RT-13 | 🟢 Passou |
| RF14 | Contabilização de compromissos | Baixa | Código AgendaAppFX | RT-14 | 🟢 Passou |
| RF15 | Assistente virtual Hermes | Alta | Código AssistenteIA/AgendaAppFX | RT-15 | 🟢 Passou |
| RF16 | Contextualização do assistente | Média | Código AgendaAppFX | RT-16 | 🟢 Passou |
| RF17 | Exibição de mensagens | Média | Código AgendaAppFX | RT-17 | 🟢 Passou |
| RF18 | Persistência de dados | Alta | Código DatabaseConnection | UT-11 / RT-18 | 🟢 Passou |
| RNF01 | Usabilidade | Média | Interface JavaFX | RT-19 | 🟢 Passou |
| RNF02 | Desempenho | Média | Aplicação | RT-20 | 🟢 Passou |
| RNF03 | Segurança de senhas | Alta | Código AuthService | UT-12 | 🟢 Passou |
| RNF04 | Segurança de acesso | Alta | Código AuthService/LoginViewFX | RT-03 | 🟢 Passou |
| RNF05 | Persistência | Alta | Código DatabaseConnection | UT-11 / RT-18 | 🟢 Passou |
| RNF06 | Confiabilidade | Média | Tratamento de erros | RT-21 | 🟢 Passou |
| RNF07 | Compatibilidade | Média | Java/JavaFX | RT-22 | 🟢 Passou |
| RNF08 | Integração | Alta | Google Gemini API | RT-15 | 🟢 Passou |
| RNF09 | Manutenibilidade | Baixa | Estrutura do projeto | Revisão de código | 🟢 Passou |
| RNF10 | Proteção de credenciais | Alta | Variável de ambiente | RT-23 | 🟢 Passou |
| RNF11 | Integridade dos dados | Alta | AuthService/DatabaseConnection | UT-02 / UT-07 | 🟢 Passou |
| RNF12 | Responsividade da interface | Média | AgendaAppFX | RT-24 | 🟢 Passou |

## 7. Casos de teste planejados

### 7.1 Testes unitários

| ID | Tipo | Título | Pré-condição | Entrada | Resultado esperado | Prioridade | Automatizado? |
|---|---|---|---|---|---|---|---|
| UT-01 | Unitário | Cadastro de usuário válido | Banco inicializado | Nome, e-mail, senha e palavra de segurança válidos | Usuário cadastrado com sucesso. | Alta | Sim |
| UT-02 | Unitário | Validação de cadastro duplicado | E-mail já cadastrado | Cadastro com o mesmo e-mail | Sistema deve impedir o cadastro duplicado. | Alta | Sim |
| UT-03 | Unitário | Autenticação válida | Usuário cadastrado | E-mail e senha corretos | Sistema deve retornar o usuário autenticado. | Alta | Sim |
| UT-04 | Unitário | Recuperação de senha | Usuário cadastrado | E-mail, palavra de segurança e nova senha corretos | Senha deve ser atualizada. | Alta | Sim |
| UT-05 | Unitário | Validação de senha mínima | Sistema disponível | Senha com menos de quatro caracteres | Sistema deve rejeitar a senha. | Média | Sim |
| UT-06 | Unitário | Cadastro de compromisso | Banco inicializado | Compromisso com dados válidos | Compromisso deve ser armazenado. | Alta | Sim |
| UT-07 | Unitário | Validação de dados do compromisso | Formulário disponível | Título ou data ausente e horário inválido | Sistema deve impedir o cadastro. | Alta | Sim |
| UT-08 | Unitário | Listagem de compromissos | Existência de compromissos cadastrados | Consulta à agenda | Sistema deve retornar os compromissos em ordem cronológica. | Alta | Sim |
| UT-09 | Unitário | Atualização de compromisso | Compromisso cadastrado | Alteração de título, data ou descrição | Dados devem ser atualizados. | Alta | Sim |
| UT-10 | Unitário | Exclusão de compromisso | Compromisso cadastrado | Identificador do compromisso | Registro deve ser removido. | Alta | Sim |
| UT-11 | Unitário | Persistência de dados | Banco inicializado | Inserção e nova consulta de registros | Dados devem permanecer disponíveis após reconexão. | Alta | Sim |
| UT-12 | Unitário | Geração de hash de senha | AuthService disponível | Senha em texto | Deve gerar um hash correspondente, diferente da senha original. | Alta | Sim |

### 7.2 Testes manuais e de sistema

| ID | Tipo | Título | Pré-condição | Entrada | Resultado esperado | Prioridade | Automatizado? |
|---|---|---|---|---|---|---|---|
| RT-01 | Manual | Cadastro de usuário | Aplicação aberta na tela de cadastro | Dados válidos | Sistema deve cadastrar e informar o sucesso da operação. | Alta | Não |
| RT-02 | Manual | Cadastro com campos inválidos | Aplicação aberta | Campos vazios ou e-mail já utilizado | Sistema deve apresentar mensagem de validação. | Alta | Não |
| RT-03 | Manual | Login no sistema | Usuário previamente cadastrado | E-mail e senha | Acesso à tela principal quando os dados forem válidos. | Alta | Não |
| RT-04 | Manual | Recuperação de senha | Usuário cadastrado | Palavra de segurança incorreta ou correta | Sistema deve rejeitar dados incorretos e permitir redefinição com dados válidos. | Alta | Não |
| RT-05 | Manual | Senha abaixo do mínimo | Tela de cadastro ou recuperação aberta | Senha com menos de quatro caracteres | Sistema deve informar a restrição. | Média | Não |
| RT-06 | Manual | Cadastro de compromisso | Usuário autenticado | Título, data, horário, local e descrição | Compromisso deve aparecer na tabela. | Alta | Não |
| RT-07 | Manual | Cadastro de compromisso inválido | Formulário aberto | Título vazio ou horário fora do padrão HH:mm | Sistema deve impedir o salvamento. | Alta | Não |
| RT-08 | Manual | Visualização da agenda | Existência de compromissos | Abertura da aba Compromissos | Sistema deve exibir os registros em ordem cronológica. | Alta | Não |
| RT-09 | Manual | Seleção de compromisso | Existência de compromissos | Selecionar um registro da tabela | Dados devem ser preenchidos no formulário. | Média | Não |
| RT-10 | Manual | Edição de compromisso | Compromisso selecionado | Alterar informações e salvar | Alterações devem aparecer na tabela. | Alta | Não |
| RT-11 | Manual | Exclusão de compromisso | Compromisso selecionado | Acionar a opção excluir | Compromisso deve desaparecer da listagem. | Alta | Não |
| RT-12 | Manual | Limpeza do formulário | Formulário preenchido | Acionar a opção limpar | Campos devem voltar ao estado inicial. | Baixa | Não |
| RT-13 | Manual | Atualização da agenda | Compromissos cadastrados | Acionar atualização da lista | Tabela deve apresentar os registros atuais do banco. | Média | Não |
| RT-14 | Manual | Contagem de compromissos | Existência de registros | Cadastrar ou excluir compromisso | Quantidade apresentada deve corresponder aos registros. | Baixa | Não |
| RT-15 | Integração | Comunicação com Hermes | Chave da API configurada e internet disponível | Enviar uma pergunta | Assistente deve retornar uma resposta. | Alta | Não |
| RT-16 | Integração | Envio de contexto para Hermes | Existência de compromissos | Marcar opção de compartilhar agenda e enviar pergunta | Assistente deve receber os dados dos compromissos como contexto. | Média | Não |
| RT-17 | Manual | Exibição da conversa | Assistente disponível | Enviar pergunta e receber resposta | Pergunta e resposta devem aparecer na área de conversa. | Média | Não |
| RT-18 | Sistema | Persistência após reinicialização | Existência de registros | Fechar e abrir novamente a aplicação | Dados devem continuar disponíveis. | Alta | Não |
| RT-19 | Usabilidade | Avaliação da interface | Aplicação instalada | Navegar pelas telas e funcionalidades | Interface deve apresentar organização e facilidade de utilização. | Média | Não |
| RT-20 | Desempenho | Tempo de resposta | Aplicação em execução | Cadastrar e consultar compromissos | Operações devem ocorrer sem atrasos significativos. | Média | Não |
| RT-21 | Sistema | Tratamento de erros | Aplicação em execução | Tentar operação inválida ou provocar falha de conexão | Sistema deve apresentar mensagens adequadas. | Média | Não |
| RT-22 | Compatibilidade | Execução da aplicação | Java e dependências instalados | Inicializar a aplicação no Windows | Sistema deve abrir e executar suas funcionalidades. | Média | Não |
| RT-23 | Segurança | Proteção da chave da API | Variável de ambiente configurada | Inicializar integração com Gemini | Aplicação deve obter a chave sem mantê-la diretamente no código-fonte. | Alta | Não |
| RT-24 | Usabilidade | Responsividade durante comunicação com IA | Aplicação em execução | Enviar pergunta ao Hermes e interagir com a janela | Interface deve continuar utilizável durante a requisição. | Média | Não |

### 7.3 Cenários BDD planejados

**BDD-01 – Cadastro de usuário com sucesso**

```gherkin
Funcionalidade: Cadastro de usuário

Cenário: Cadastrar um novo usuário
  Dado que o usuário está na tela de cadastro
  Quando informar nome, e-mail, senha e palavra de segurança válidos
  E confirmar o cadastro
  Então o sistema deve registrar o usuário
  E apresentar uma mensagem de sucesso
```

**BDD-02 – Login com credenciais inválidas**

```gherkin
Funcionalidade: Autenticação

Cenário: Tentar acessar com senha incorreta
  Dado que o usuário possui uma conta cadastrada
  Quando informar uma senha incorreta
  Então o sistema deve impedir o acesso
  E apresentar uma mensagem de erro
```

**BDD-03 – Cadastro de compromisso**

```gherkin
Funcionalidade: Gerenciamento de compromissos

Cenário: Cadastrar um compromisso válido
  Dado que o usuário está na tela principal
  Quando informar título, data e horário válidos
  E salvar o compromisso
  Então o sistema deve armazenar o registro
  E exibi-lo na tabela de compromissos
```

**BDD-04 – Interação com Hermes**

```gherkin
Funcionalidade: Assistente virtual

Cenário: Enviar uma pergunta ao Hermes
  Dado que a integração com Gemini está disponível
  Quando o usuário enviar uma pergunta
  Então o sistema deve encaminhar a mensagem ao assistente
  E apresentar a resposta recebida na conversa
```

## 8. Dados de teste

| ID | Conjunto | Descrição | Como criar | Onde armazenar | Observações |
|---|---|---|---|---|---|
| DT-01 | Usuários válidos | Dados de usuários para testar cadastro e login. | Cadastrar um usuário com nome, e-mail, senha e palavra de segurança válidos. | Banco SQLite de testes. | Utilizar e-mails fictícios. |
| DT-02 | Usuários inválidos | Dados com campos vazios, e-mails duplicados e senhas curtas. | Inserir dados inválidos pelos formulários. | Entrada manual nos testes. | Verificar mensagens de validação. |
| DT-03 | Compromissos válidos | Registros com título, data e horário preenchidos. | Cadastrar compromissos pela interface. | Banco SQLite de testes. | Utilizar datas diferentes para verificar ordenação. |
| DT-04 | Compromissos inválidos | Registros com título vazio, data ausente ou horário inválido. | Preencher o formulário com dados incorretos. | Entrada manual nos testes. | Verificar se o sistema impede o salvamento. |
| DT-05 | Perguntas para Hermes | Mensagens utilizadas para avaliar a comunicação com a IA. | Enviar perguntas pela interface do assistente. | Histórico de execução ou evidências. | Requer conexão com a internet e chave válida da API. |

## 9. Critérios de aprovação

Um teste será considerado aprovado quando o resultado obtido corresponder ao resultado esperado descrito em seu respectivo caso de teste.

- **Passou:** funcionalidade executada conforme o comportamento esperado.
- **Falhou:** comportamento diferente do resultado esperado.
- **Bloqueado:** impossibilidade de executar o teste por dependências ou problemas externos.
- **Planejado:** teste ainda não executado.
- **Em execução:** teste atualmente sendo realizado.

## 10. Observações finais

Os testes devem ser realizados inicialmente em ambiente de desenvolvimento, utilizando dados fictícios e um banco SQLite separado para evitar alterações nos dados reais da aplicação.

A integração com o assistente Hermes depende da disponibilidade da API Google Gemini e de uma chave de acesso válida.

Os resultados devem ser registrados por meio de capturas de tela, logs de execução ou relatórios do JUnit 5, permitindo documentar a qualidade e o funcionamento do sistema.