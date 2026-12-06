# Projeto 1 — CSV para Banco de Dados

Aplicação Java 25 com Spring Boot, Apache Commons CSV e PostgreSQL. A aplicação lê `cybersecurity_attacks.csv`, converte e valida os registros, grava ataques na tabela `ataques_ciberneticos`, registra falhas em relatório CSV e ignora registros já importados.

## Requisitos

- JDK 25
- PostgreSQL em execução
- Maven Wrapper incluído no projeto

## Estrutura e tecnologias

- `model/AtaqueCibernetico.java`: modelo das 25 colunas do CSV e entidade JPA.
- `csv/LeitorCsv.java`: leitura do arquivo com Apache Commons CSV e conversão dos registros.
- `validation/`: contrato, validador abstrato, regras de validação e exceção de validação.
- `repository/AtaqueRepository.java`: acesso aos registros via Spring Data JPA.
- `service/FingerprintAtaque.java`: impressão digital SHA-256 para reconhecer importações repetidas.
- PostgreSQL: persistência na tabela `ataques_ciberneticos`.

## Configuração

Edite `src/main/resources/application.yaml` para configurar URL, usuário e senha do PostgreSQL. A configuração demonstrada usa PostgreSQL local na porta `5433` e o banco `cyber_attacks`. O caminho padrão do CSV é `../cybersecurity_attacks.csv`, relativo à pasta do projeto. Os caminhos podem ser substituídos com `CSV_PATH` e `CSV_ERROR_REPORT`.

O Hibernate está configurado com `ddl-auto: update`, então cria ou atualiza a tabela a partir do mapeamento JPA ao iniciar a aplicação.

## Executar e testar

No PowerShell, dentro da pasta `projeto1csv`:

```powershell
.\mvnw.cmd test
.\mvnw.cmd spring-boot:run
```

O comando de teste executa os testes JUnit do leitor, incluindo contagem de registros, campos CSV com quebras de linha, conversão em objetos e continuidade após uma linha inválida. Durante a execução da aplicação, o log informa registros lidos, válidos, persistidos, duplicados e erros.

## Relatório de erros

O arquivo padrão `relatorio-erros-importacao.csv` é criado na pasta de execução. Ele contém as colunas `linha` e `motivo`. O caminho pode ser configurado por `CSV_ERROR_REPORT`.

## Conferir os dados por SQL

No Query Tool do pgAdmin, conectado ao banco configurado:

```sql
SELECT COUNT(*) FROM ataques_ciberneticos;
SELECT id, event_timestamp, attack_type, severity_level FROM ataques_ciberneticos LIMIT 10;
```

## Verificação manual registrada

O CSV foi importado com 40.000 registros válidos e nenhum erro. Na segunda execução, os 40.000 foram reconhecidos como duplicados e nenhum novo registro foi persistido. A consulta SQL no pgAdmin mostrou 40.000 linhas.

### Primeira importação

Log observado: `lidos=40000`, `válidos=40000`, `persistidos=40000`, `duplicados=0`, `erros=0`.

![Log da primeira importação](docs/evidencias/primeira-importacao.png)

### Reimportação idempotente

Log observado: `lidos=40000`, `válidos=40000`, `persistidos=0`, `duplicados=40000`, `erros=0`.

![Log da reimportação sem duplicar](docs/evidencias/reimportacao-idempotente.png)

### Conferência no PostgreSQL

O pgAdmin exibiu 40.000 linhas na tabela `ataques_ciberneticos`.

![Consulta da tabela no pgAdmin](docs/evidencias/consulta-postgresql.png)
