# 2. Requisitos Não Funcionais

**RNF01 – Usabilidade:** O sistema deve apresentar uma interface gráfica intuitiva e organizada, permitindo que os usuários acessem suas funcionalidades de maneira simples e compreensível.

**RNF02 – Desempenho:** O sistema deve executar operações de cadastro, consulta, atualização e exclusão de compromissos sem atrasos significativos para o usuário.

**RNF03 – Segurança de Senhas:** O sistema deve armazenar as senhas dos usuários utilizando funções de hash, evitando que sejam mantidas em texto puro no banco de dados.

**RNF04 – Segurança de Acesso:** O sistema deve exigir autenticação por e-mail e senha para permitir o acesso à área principal da aplicação.

**RNF05 – Persistência:** O sistema deve garantir que os dados cadastrados sejam armazenados permanentemente no banco de dados SQLite, permanecendo disponíveis após o encerramento e a reabertura da aplicação.

**RNF06 – Confiabilidade:** O sistema deve apresentar mensagens de erro e avisos quando ocorrerem falhas nas operações, evitando que o usuário fique sem informações sobre o resultado de suas ações.

**RNF07 – Compatibilidade:** O sistema deve ser desenvolvido em Java, utilizando JavaFX para a interface gráfica, permitindo sua execução em ambientes compatíveis com a plataforma Java e suas dependências.

**RNF08 – Integração:** O sistema deve realizar a comunicação com a API do Google Gemini para disponibilizar as funcionalidades do assistente virtual Hermes.

**RNF09 – Manutenibilidade:** O sistema deve possuir uma estrutura modular, com responsabilidades separadas entre classes de interface, regras de negócio, entidades e acesso ao banco de dados, facilitando futuras alterações e correções.

**RNF10 – Proteção de Credenciais:** O sistema deve utilizar uma variável de ambiente para disponibilizar a chave de acesso à API do Google Gemini, evitando sua exposição direta no código-fonte.

**RNF11 – Integridade dos Dados:** O sistema deve utilizar mecanismos de validação e restrições no banco de dados para evitar o armazenamento de informações inválidas, como campos obrigatórios vazios e e-mails duplicados.

**RNF12 – Responsividade da Interface:** O sistema deve manter a interface gráfica disponível durante operações demoradas, como a comunicação com o assistente virtual, evitando o congelamento da aplicação.