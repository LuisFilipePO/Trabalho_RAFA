# 1. Requisitos Funcionais

Os requisitos funcionais descrevem as operações e funcionalidades que o sistema Agenda & Hermes IA deve disponibilizar aos seus usuários.

**RF01 – Cadastro de Usuário:** O sistema deve permitir que novos usuários realizem seu cadastro, informando nome, e-mail, senha e palavra de segurança.

**RF02 – Validação de Cadastro:** O sistema deve validar o preenchimento dos campos obrigatórios e impedir o cadastro de usuários com e-mails já existentes. A senha deve possuir no mínimo quatro caracteres.

**RF03 – Autenticação de Usuário:** O sistema deve permitir que usuários cadastrados acessem a aplicação por meio de e-mail e senha.

**RF04 – Recuperação de Senha:** O sistema deve permitir que o usuário redefina sua senha mediante a confirmação do e-mail cadastrado e da palavra de segurança.

**RF05 – Validação de Senha:** O sistema deve validar os dados informados durante a redefinição de senha, exigindo que a nova senha possua no mínimo quatro caracteres.

**RF06 – Cadastro de Compromissos:** O sistema deve permitir que o usuário cadastre compromissos, informando título, data, horário, local e descrição.

**RF07 – Validação de Compromissos:** O sistema deve validar o preenchimento dos campos obrigatórios (título, data e horário), além de verificar se o horário informado está no formato HH:mm.

**RF08 – Listagem de Compromissos:** O sistema deve permitir a visualização dos compromissos cadastrados, apresentando informações como data, horário, título, local e descrição, organizadas cronologicamente.

**RF09 – Seleção de Compromissos:** O sistema deve permitir que o usuário selecione um compromisso na tabela para visualizar seus dados no formulário de edição.

**RF10 – Atualização de Compromissos:** O sistema deve permitir a alteração das informações de compromissos previamente cadastrados.

**RF11 – Exclusão de Compromissos:** O sistema deve permitir que o usuário exclua um compromisso selecionado na tabela.

**RF12 – Limpeza do Formulário:** O sistema deve disponibilizar uma opção para limpar os campos do formulário de compromissos, permitindo iniciar um novo cadastro.

**RF13 – Atualização da Lista:** O sistema deve permitir a atualização da listagem de compromissos, consultando novamente os registros armazenados no banco de dados.

**RF14 – Contabilização de Compromissos:** O sistema deve apresentar a quantidade total de compromissos cadastrados.

**RF15 – Assistente Virtual:** O sistema deve disponibilizar um assistente virtual denominado Hermes, integrado à inteligência artificial Gemini, permitindo que o usuário envie perguntas e receba respostas em linguagem natural.

**RF16 – Contextualização do Assistente:** O sistema deve permitir que o usuário escolha se deseja compartilhar seus compromissos cadastrados como contexto para as respostas do assistente virtual.

**RF17 – Exibição de Mensagens:** O sistema deve apresentar as mensagens enviadas pelo usuário e as respostas geradas pelo assistente virtual em uma área de conversa.

**RF18 – Persistência de Dados:** O sistema deve armazenar os dados dos usuários e dos compromissos em um banco de dados SQLite, permitindo sua recuperação e manutenção entre diferentes execuções da aplicação.