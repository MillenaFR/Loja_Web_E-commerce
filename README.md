
# Loja Web E-commerce — projeto final (prova 4)

Projeto para prova 4 que apresenta o E-commerce (Loja Web) que foi desenvolvido ao passar das atividades da matéria de Programação para Web I. Nesta etapa, o projeto utiliza o banco PostgreSQL para persistência dos dados, classes Servlet, classes DAO, JSPs, JSTL, Filters e Listeners. 

Neste E-commerce, os usuários que estão no banco de dados (init.sql) podem fazer login, ver a lista de produtos (que também está no banco), adicionar os produtos ao carrinho (guardado na sessão), visualizar o carrinho, finalizar compra e fazer logout. Ao confirmar a compra, o pedido e seus itens são gravados no banc em uma única transação JDBC, e o carrinho é limpo.

Os recursos protegidos usam um Servlet Filter de autenticação, e Listeners registram o início da aplicação e a quantidade de sessões ativas.

## **Aluno: Millena Falcão Reis**

## Instruções para executar o projeto no Codespace

1. No repositório, clique em **Code → Codespaces → Create codespace on main**.
2. Espere o Codespace abrir e, no terminal, rode o comando:  **docker compose up --build**
3. Abra a aba **Ports**: 
   * clique com o botão direito na porta: **8080** 
   * depois em **Port Visibility** 
   * clique em **Public**.
4. Clique no endereço da porta 8080 para abrir a aplicação.

## Credenciais de teste

* **Usuario: Carlos Lima**
   * E-mail: carloslima@gmail.com
   * Senha: mel

* **Usuario: Ana Beatriz Santos**
   * E-mail: anaanana@gmail.com
   * Senha: ana1234

* **Usuario: Millena**
   * E-mail: millena@gmail.com
   * Senha: 123asdf

## Endpoints principais

- GET  `/`
- GET `/login`   
- POST `/login` 
- POST `/logout` 
- GET `/produtos` 
- GET `/carrinho` 
- POST `/carrinho/itens` 
- DELETE `/carrinho/itens?id={id}` 
- DELETE `/carrinho` 
- GET  `/checkout` 
- POST  `/pedidos` 


## Instruções para testar o fechamento do pedido

1. Faça login utilizando o e-mail e senha de um dos usuários: 
   * Carlos Lima: carloslima@gmail.com / mel
   * Ana Beatriz Santos: anaanana@gmail.com / ana1234
   * Millena: millena@gmail.com / 123asdf
2. Verifique se o login foi efetuado e a mensagem de boas vindas: 'Olá, nome do usuário logado!'
3. Em **Produtos**, adicione alguns itens ao carrinho.
4. Verifique os produtos adicionados em  **Carrinho**, clique em **Finalizar compra**.
5. Confira nome, e-mail, itens, quantidades, subtotais e total, e clique em **Confirmar pedido**.
6. A página de confirmação mostra o número do pedido, e o carrinho fica vazio.
