package br.edu.ifto.web.listener;

import br.edu.ifto.web.dao.ConnectionFactory;

import javax.servlet.ServletContext;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;
import java.sql.Connection;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@WebListener
public class ContextListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        ServletContext contexto = sce.getServletContext();

        String inicio = LocalDateTime.now()
           .format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));

        contexto.setAttribute("inicioAplicacao", inicio);
        contexto.setAttribute("sessoesAtivas", 0);

        try (Connection con = new ConnectionFactory().getConnection()) {
            System.out.println("Conexão com o PostgreSQL realizada com sucesso.");
        } catch (Exception e) {
            System.out.println("Falha ao conectar com o PostgreSQL: " + e.getMessage());
        }
    }
}