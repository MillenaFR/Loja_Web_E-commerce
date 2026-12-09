package br.edu.ifto.web.dao;

import br.edu.ifto.web.model.ItemCarrinho;
import br.edu.ifto.web.model.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

public class PedidoDAO {

       public int salvar(Usuario usuario, List<ItemCarrinho> itens) {
        String sqlPedido = "INSERT INTO pedido (usuario_id, total) VALUES (?, ?)";
        String sqlItem = "INSERT INTO pedido_item (pedido_id, produto_id, quantidade, preco_unitario) VALUES (?, ?, ?, ?)";

        double total = 0.0;
        for (ItemCarrinho item : itens) {
            total += item.getSubtotal();
        }

        try (Connection con = new ConnectionFactory().getConnection()) {
            con.setAutoCommit(false);

            try {
                int pedidoId;

                try (PreparedStatement stmt = con.prepareStatement(sqlPedido, Statement.RETURN_GENERATED_KEYS)) {
                    stmt.setInt(1, usuario.getId());
                    stmt.setDouble(2, total);
                    stmt.executeUpdate();

                    try (ResultSet rs = stmt.getGeneratedKeys()) {
                        rs.next();
                        pedidoId = rs.getInt("id");
                    }
                }

                try (PreparedStatement stmt = con.prepareStatement(sqlItem)) {
                    for (ItemCarrinho item : itens) {
                        stmt.setInt(1, pedidoId);
                        stmt.setInt(2, item.getProduto().getId());
                        stmt.setInt(3, item.getQuantidade());
                        stmt.setDouble(4, item.getProduto().getPreco());
                        stmt.executeUpdate();
                    }
                }

                con.commit();
                return pedidoId;

            } catch (SQLException e) {
                con.rollback();
                throw e;
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao gravar pedido", e);
        }
    }
}