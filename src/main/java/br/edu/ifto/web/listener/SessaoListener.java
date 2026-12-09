package br.edu.ifto.web.listener;

import javax.servlet.ServletContext;
import javax.servlet.annotation.WebListener;
import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionListener;

@WebListener
public class SessaoListener implements HttpSessionListener {

    @Override
    public void sessionCreated(HttpSessionEvent se) {
        ServletContext contexto = se.getSession().getServletContext();

        synchronized (contexto) {
            Integer total = (Integer) contexto.getAttribute("sessoesAtivas");
            contexto.setAttribute("sessoesAtivas", total + 1);
        }
    }

    @Override
    public void sessionDestroyed(HttpSessionEvent se) {
        ServletContext contexto = se.getSession().getServletContext();

        synchronized (contexto) {
            Integer total = (Integer) contexto.getAttribute("sessoesAtivas");
            contexto.setAttribute("sessoesAtivas", total - 1);
        }
    }
}