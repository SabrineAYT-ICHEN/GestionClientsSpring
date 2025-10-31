package com.estn.presentation.controller;

import com.estn.dao.entities.Client;
import com.estn.metier.IClientService;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.io.IOException;
import java.util.List;

@WebServlet("*.do")
public class ClientServletController extends HttpServlet {

    private IClientService metier;

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        ApplicationContext ac = new AnnotationConfigApplicationContext("com.estn.dao", "com.estn.metier");
        metier = ac.getBean(IClientService.class);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getServletPath();

        switch (action) {
            case "/acceuil.do":
                String motCle = request.getParameter("motCle");
                List<Client> clients = (motCle != null && !motCle.trim().isEmpty())
                        ? metier.chercherParNom(motCle)
                        : metier.afficherTous();

                request.setAttribute("clients", clients);
                request.setAttribute("motCle", motCle);
                request.getRequestDispatcher("/vues/index.jsp").forward(request, response);
                break;

            case "/ajouter.do":
                if ("POST".equals(request.getMethod())) {
                    Client nouveau = new Client();
                    nouveau.setId(Integer.parseInt(request.getParameter("idClient")));
                    nouveau.setNom(request.getParameter("nom"));
                    nouveau.setPrenom(request.getParameter("prenom"));
                    nouveau.setAge(Integer.parseInt(request.getParameter("age")));
                    metier.ajouter(nouveau);
                    response.sendRedirect(request.getContextPath() + "/acceuil.do");
                } else {
                    request.getRequestDispatcher("/vues/ajouter.jsp").forward(request, response);
                }
                break;

            case "/modifier.do":
                if ("POST".equalsIgnoreCase(request.getMethod())) {
                    Client modifie = new Client();
                    modifie.setId(Integer.parseInt(request.getParameter("idClient")));
                    modifie.setNom(request.getParameter("nom"));
                    modifie.setPrenom(request.getParameter("prenom"));
                    modifie.setAge(Integer.parseInt(request.getParameter("age")));
                    metier.modifier(modifie);
                    response.sendRedirect(request.getContextPath() + "/acceuil.do");
                } else {
                    int idMod = Integer.parseInt(request.getParameter("id"));
                    Client cMod = metier.chercherParId(idMod);
                    request.setAttribute("client", cMod);
                    request.getRequestDispatcher("/vues/modifier.jsp").forward(request, response);
                }
                break;

            case "/supprimer.do":
                int idSup = Integer.parseInt(request.getParameter("id"));
                metier.supprimer(idSup);
                response.sendRedirect(request.getContextPath() + "/acceuil.do");
                break;

            default:
                request.getRequestDispatcher("/vues/404.jsp").forward(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }
}






















