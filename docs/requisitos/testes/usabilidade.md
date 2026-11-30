# Teste de Usabilidade — Agenda Inteligente

## 1. Objetivo do teste

| Item | Descrição |
|---|---|
| **Objetivo** | Avaliar a facilidade de utilização do sistema Agenda Inteligente, verificando se os usuários conseguem realizar operações de gerenciamento de compromissos, acessar suas contas e utilizar o assistente virtual Hermes sem dificuldades significativas. |
| **Hipóteses (o que esperamos)** | Espera-se que os participantes consigam navegar pelas telas, cadastrar e gerenciar compromissos, realizar autenticação e interagir com o assistente virtual de maneira intuitiva, sem necessitar de auxílio constante. |
| **Escopo (telas/funcionalidades)** | Tela de login e cadastro, recuperação de senha, gerenciamento de compromissos e interação com o assistente virtual Hermes. |

---

## 2. Participantes (perfil)

| ID | Perfil | Nível de experiência | Contexto | Observações |
|---|---|---|---|---|
| P1 | Usuário sem conhecimento prévio do sistema | Médio | Presencial | Possui familiaridade com computadores e aplicações desktop. |
| P2 | Usuário sem conhecimento prévio do sistema | Leigo | Presencial | Possui pouca experiência com sistemas de gerenciamento de compromissos. |
| P3 | Usuário sem conhecimento prévio do sistema | Avançado | Remoto | Possui experiência com aplicações digitais e ferramentas de organização. |

**Observação:** Os participantes foram considerados sem conhecimento prévio da aplicação, permitindo avaliar a facilidade de utilização sem influência de experiências anteriores com o sistema.

---

## 3. Ambiente e preparação

| Item | Descrição |
|---|---|
| **Dispositivo** | Computador ou notebook com Windows 10/11. |
| **Ambiente** | Ambiente doméstico, com execução presencial ou remota supervisionada. |
| **Versão testada** | Versão de desenvolvimento do projeto Agenda Inteligente. |
| **Gravação** | Não realizada. |
| **Evidências** | Anotações do avaliador, registros dos resultados e capturas de tela da aplicação. |

**Tecnologias utilizadas:** Java 17, JavaFX, SQLite e integração com a API Google Gemini.

**Preparação:** Antes do início dos testes, a aplicação foi iniciada, o banco de dados foi preparado e foram disponibilizadas as condições necessárias para o cadastro de usuários, gerenciamento de compromissos e utilização do assistente Hermes.

---

## 4. Tarefas (roteiro do teste)

| Tarefa | Descrição | Critério de sucesso | Tempo alvo | Prioridade |
|---|---|---|---|---|
| **T1** | Realizar o cadastro de uma nova conta no sistema, preenchendo os dados solicitados. | Criar uma conta com sucesso e receber a confirmação do cadastro. | 2 minutos | Alta |
| **T2** | Realizar o login utilizando o e-mail e a senha cadastrados. | Acessar o sistema com as credenciais corretas. | 1 minuto | Alta |
| **T3** | Cadastrar um novo compromisso, informando título, data, horário, local e descrição. | Criar o compromisso e visualizar o registro na lista. | 2 minutos | Alta |
| **T4** | Selecionar um compromisso existente, alterar suas informações e, posteriormente, excluí-lo. | Atualizar os dados corretamente e remover o compromisso selecionado. | 3 minutos | Média |
| **T5** | Acessar o assistente Hermes e enviar uma pergunta, utilizando a opção de compartilhar os compromissos como contexto. | Enviar a mensagem e visualizar a resposta do assistente. | 3 minutos | Média |

---

## 5. Resultados por participante e tarefa

**Legenda:**
- ✅ Concluiu sem ajuda.
- ⚠️ Concluiu com ajuda.
- ❌ Não concluiu.

**Observação:** Os registros abaixo são simulados para exemplificar o preenchimento do documento.

| Participante | Tarefa | Status | Tempo | Erros | Dificuldades observadas | Comentários | Evidência |
|---|---|---|---|---|---|---|---|
| P1 | T1 | ✅ | 1min 35s | 0 | Não apresentou dificuldades. | O cadastro foi simples de realizar. | Registro simulado |
| P1 | T2 | ✅ | 35s | 0 | Nenhuma dificuldade identificada. | A tela de login é fácil de compreender. | Registro simulado |
| P1 | T3 | ✅ | 1min 50s | 1 | Pequena dúvida sobre o preenchimento da data. | Os campos são intuitivos. | Registro simulado |
| P1 | T4 | ⚠️ | 2min 45s | 1 | Precisou de orientação para identificar como selecionar o compromisso antes de editar. | Poderia existir uma indicação mais clara de seleção. | Registro simulado |
| P1 | T5 | ⚠️ | 2min 50s | 1 | Teve dúvida sobre a opção de compartilhar a agenda. | Gostou da possibilidade de conversar com o assistente. | Registro simulado |
| P2 | T1 | ⚠️ | 2min 10s | 1 | Teve dificuldade para identificar os campos obrigatórios. | Poderia haver indicações mais claras nos campos. | Registro simulado |
| P2 | T2 | ✅ | 55s | 0 | Nenhuma dificuldade significativa. | O acesso foi fácil após o cadastro. | Registro simulado |
| P2 | T3 | ⚠️ | 2min 35s | 2 | Apresentou dúvidas sobre o formato de data e horário. | Seria interessante ter exemplos de preenchimento. | Registro simulado |
| P2 | T4 | ⚠️ | 3min 20s | 2 | Teve dificuldade para identificar o compromisso selecionado e encontrar as opções de edição e exclusão. | A organização dos comandos poderia ser melhorada. | Registro simulado |
| P2 | T5 | ⚠️ | 3min 40s | 1 | Precisou de orientação para enviar a pergunta e compreender a opção de contexto. | A interação com o Hermes é interessante, mas poderia ser mais explicativa. | Registro simulado |
| P3 | T1 | ✅ | 1min 05s | 0 | Não apresentou dificuldades. | O processo é simples e direto. | Registro simulado |
| P3 | T2 | ✅ | 25s | 0 | Nenhuma dificuldade identificada. | O login é objetivo. | Registro simulado |
| P3 | T3 | ✅ | 1min 20s | 0 | Nenhuma dificuldade identificada. | O cadastro de compromissos é fácil. | Registro simulado |
| P3 | T4 | ✅ | 1min 55s | 0 | Não apresentou dificuldades. | As operações são fáceis após identificar os comandos. | Registro simulado |
| P3 | T5 | ✅ | 2min 15s | 0 | Não apresentou dificuldades. | Considerou o assistente uma funcionalidade interessante. | Registro simulado |

---

## 6. Questionário rápido (pós-teste)

**Observação:** As notas abaixo também são simuladas e representam um exemplo de avaliação dos participantes.

| Participante | Facilidade (0–10) | Clareza (0–10) | Velocidade (0–10) | O que mais gostou? | O que melhoraria? |
|---|---:|---:|---:|---|---|
| P1 | 8 | 8 | 8 | A facilidade para cadastrar e visualizar compromissos. | Melhorar a identificação das opções de edição e exclusão. |
| P2 | 6 | 6 | 6 | A possibilidade de organizar compromissos em um único lugar. | Adicionar indicações nos campos e explicar melhor as funcionalidades. |
| P3 | 9 | 9 | 9 | A integração com o assistente virtual Hermes. | Melhorar pequenos detalhes de organização da interface. |

---

## 7. Achados e melhorias (priorização)

| Achado | Onde ocorreu (tarefa) | Impacto | Frequência (P1/P2/P3) | Prioridade | Ação recomendada | Issue |
|---|---|---|---|---|---|---|
| Falta de indicação visual dos campos obrigatórios durante o cadastro. | T1 | Médio | 1/2/0 | ⚠️ Média | Destacar os campos obrigatórios e adicionar orientações de preenchimento. | A criar |
| Dúvidas sobre o formato de data e horário. | T3 | Médio | 1/2/0 | ⚠️ Média | Apresentar exemplos ou controles de seleção de data e horário. | A criar |
| Dificuldade para identificar a seleção de um compromisso. | T4 | Alto | 1/2/0 | 🔥 Alta | Destacar visualmente o compromisso selecionado. | A criar |
| Dificuldade para localizar as opções de edição e exclusão. | T4 | Alto | 1/2/0 | 🔥 Alta | Melhorar a organização e identificação dos botões de gerenciamento. | A criar |
| Falta de clareza sobre a opção de compartilhar a agenda com o Hermes. | T5 | Médio | 1/2/0 | ⚠️ Média | Adicionar uma explicação próxima à opção de compartilhamento de contexto. | A criar |

---

## 8. Conclusão e decisão

| Item | Resultado |
|---|---|
| **Principais pontos positivos** | Os participantes conseguiram compreender as funcionalidades principais do sistema. O cadastro de usuários e o login apresentaram facilidade de utilização. O gerenciamento de compromissos e a integração com o assistente Hermes foram considerados recursos úteis para a organização pessoal. |
| **Principais dificuldades** | Foram identificadas dificuldades na identificação dos campos obrigatórios, no preenchimento de data e horário, na seleção de compromissos e na localização das opções de edição e exclusão. Também foi observada a necessidade de explicar melhor a opção de compartilhamento da agenda com o assistente Hermes. |
| **Top 3 melhorias** | 1. Melhorar a identificação visual dos botões e comandos de edição e exclusão de compromissos.<br>2. Adicionar orientações e indicações nos campos de cadastro.<br>3. Explicar melhor a funcionalidade de compartilhamento de compromissos com o Hermes. |
| **Go/No-Go para entrega** | **Go com ressalvas:** considerando os resultados simulados, as principais funcionalidades foram compreendidas pelos participantes. Entretanto, recomenda-se realizar melhorias na interface antes da entrega definitiva. |
| **Links de evidência** | A adicionar: capturas de tela, registros de execução, gravações e issues de melhorias. |

---

## 9. Considerações finais

O teste de usabilidade tem como finalidade avaliar a experiência dos usuários durante a utilização do Agenda Inteligente, identificando possíveis dificuldades de navegação, compreensão e execução das funcionalidades.

A avaliação simulada demonstra que as operações de cadastro e autenticação apresentam uma experiência relativamente simples, enquanto algumas funcionalidades de gerenciamento de compromissos e utilização do assistente virtual podem exigir melhorias na apresentação e na clareza dos comandos.

Dessa forma, as melhorias identificadas devem ser consideradas durante a evolução do projeto, buscando tornar a aplicação mais intuitiva, acessível e eficiente para seus usuários.