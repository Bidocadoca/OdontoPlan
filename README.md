Trabalho final de Programação de Aplicativos - Gerenciamento de Consultas Odontológicas.

- Aluna: Paula Beatriz
- Turma: G101662
-Tema: Gerenciamento de consultas odontológicas.

REQUISITOS:
- RF01: O aplicativo deve permitir cadastrar consultas odontológicas.
- cRF02: O aplicativo deve listar as consultas cadastradas.
- RF03: O aplicativo deve permitir buscar uma consulta pelo seu identificador.
- RF04: O aplicativo deve permitir editar os dados de uma consulta.
- RF05: O aplicativo deve permitir excluir consultas mediante autorização.
- RF06: O aplicativo deve permitir atualizar o status de uma consulta.

MATRIZ DE RASTREABILIDADE:
- RF01 - CadastroActivity, ConsultaDAO - Teste funcional de cadastro;
- RF02 - ListarActivity, ConsultaAdapter - Teste funcional de listagem;
- RF03 - ConsultaDAO - Verificação de buscarPorId();
- RF04 - EditarActivity, ConsultaDAO - Teste funcional de edição;
- RF05 - EditarActivity, ConsultaDAO - Teste funcional de exclusão e confirmação;
- RF06 - EditarActivity, ConsultaValidator - Teste funcional de atualização de status.

DEFEITO CORRIGIDO COM O DEPURADOR:
Durante os testes do app, ocorreu um problema na execução dos dados da consulta, os números apareciam juntos (ex.: 17122026). O problema estava em CadastroActivity.java, na parte de dados.
Usei o depurador para pausar a execução do app e analisar os valores das variáveis ​​dia, mês e ano.
A correção foi usada na função String.format("%02d/%02d/%04d", dia, mes + 1, ano) para padronizar melhor (dd/mm/aa). Após a correção, os dados passaram a ficar melhor na leitura e padrão

COMO EXECUTAR:
1. Instale o Android Studio.
2. Clone o repositório do projeto.
3. Abra a pasta do projeto no Android Studio.
4. Aguarde a sincronização do Gradle.
5. Execute o aplicativo em um emulador ou dispositivo Android compatível.
OBS.: Eu tive que conectar ao cabo USB para conseguir executar, pois o meu notebook não suporta a execução pelo emulador.

CAPTURAS DE TELA:
### Tela inicial
![Tela inicial](screenshots/tela-inicial.jpeg)

### Cadastro
![Cadastro](screenshots/cadastro.jpeg)

### Listagem
![Listagem](screenshots/listagem.jpeg)

### Edição
![Edição](screenshots/edicao.jpeg)
