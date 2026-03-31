Automação de API: Restful-Booker com RestAssured 🧪
Este projeto demonstra a automação de testes de API utilizando a biblioteca RestAssured em Java. A estrutura foi desenvolvida focando na modularização das requisições, permitindo a validação de fluxos de reservas (Bookings) de forma eficiente e escalável.

🛠️ Tecnologias Utilizadas
Java: Linguagem base para a construção da automação.
RestAssured: Framework especializado em testes de APIs REST, facilitando a escrita de requisições e validações com sintaxe BDD.
Hamcrest Matchers: Utilizado para realizar asserções avançadas nos corpos das respostas (JSON), garantindo a integridade dos dados.
Maven: Gerenciador de dependências e automação de build.

🏗️ Padrão de Projeto: Endpoint Objects
Para garantir a manutenção do código, as requisições foram encapsuladas na classe BookingEndpoint.java. Isso separa a definição técnica dos endpoints da lógica de teste, facilitando futuras atualizações na URL ou nos parâmetros da API.

📋 Cenários de Teste Implementados
1. Listagem de Reservas (getAllBookings)
Método: GET
Endpoint: /booking/
Validação: Verifica se o status code é 200 (OK) e loga os resultados para auditoria.

2. Validação de Reserva por ID (getBookingWith)
Método: GET
Endpoint: /booking/{id}
Validações Detalhadas:
Status Code: 200 (OK).
Verificação de campos: Nome, Sobrenome, Preço Total e Status de Depósito.
Validação de datas de check-in e check-out.
Validação de necessidades adicionais.

💻 Exemplo de Validação com Hamcrest
Java
.then()
    .statusCode(200)
    .body("firstname", equalTo("Rosangela"))
    .body("lastname", equalTo("Nascimento"))
    .body("bookingdates.checkin", equalTo("2024-10-07"));
🚀 Como Executar
Clone o repositório.

Importe o projeto em sua IDE (IntelliJ ou Eclipse).

Execute os testes através do Maven:

Bash
mvn test
