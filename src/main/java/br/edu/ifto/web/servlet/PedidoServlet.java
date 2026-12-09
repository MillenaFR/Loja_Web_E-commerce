package br.edu.ifto.web.servlet;

import br.edu.ifto.web.dao.PedidoDAO;
import br.edu.ifto.web.model.ItemCarrinho;
import br.edu.ifto.web.model.Usuario;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

@WebServlet("/pedidos")
public class PedidoServlet extends HttpServlet {

    private PedidoDAO pedidoDAO;

    @Override
    public void init() {
        pedidoDAO = new PedidoDAO();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        Usuario usuario = (Usuario) session.getAttribute("usuarioLogado");
        List<ItemCarrinho> carrinho = (List<ItemCarrinho>) session.getAttribute("carrinho");

        if (carrinho == null || carrinho.isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/carrinho");
            return;
        }

        double total = 0.0;
        for (ItemCarrinho item : carrinho) {
            total += item.getSubtotal();
        }

        try {
            int pedidoId = pedidoDAO.salvar(usuario, carrinho);

            session.removeAttribute("carrinho");

            request.setAttribute("pedidoId", pedidoId);
            request.setAttribute("total", total);
            request.getRequestDispatcher("/WEB-INF/views/pedido-confirmado.jsp").forward(request, response);

        } catch (RuntimeException e) {
            request.setAttribute("erro", "Não foi possível gravar o pedido. Tente novamente.");
            request.setAttribute("itens", carrinho);
            request.setAttribute("total", total);
            request.getRequestDispatcher("/WEB-INF/views/checkout.jsp").forward(request, response);
        }
    }
}