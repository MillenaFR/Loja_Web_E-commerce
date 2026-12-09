<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setLocale value="pt_BR"/>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Pedido confirmado - Loja Web</title>
    <link rel="stylesheet" href="assets/css/style.css">
</head>
<body>

<header class="topo">
    <div class="container topo-conteudo">
        <h1>Loja Web</h1>
        <nav class="menu">
            <a href="/">Início</a>
            <a href="produtos">Produtos</a>
            <a href="carrinho">Carrinho</a>
        </nav>
    </div>
</header>

<main class="container secao">

    <h2>Pedido confirmado!</h2>

    <section class="card">
        <p><strong>Número do pedido:</strong> ${pedidoId}</p>
        <p>
            <strong>Total:</strong>
            <fmt:formatNumber value="${total}" type="currency" currencyCode="BRL"/>
        </p>
        <p>Obrigado pela compra!</p>
    </section>

    <p>
        <a href="produtos">Continuar comprando</a>
    </p>

</main>

<footer>
    <div class="container">
        Programação para Web I
    </div>
</footer>

</body>
</html>