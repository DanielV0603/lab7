package com.example.lab7.servlets;

import com.example.lab7.Beans.*;
import com.example.lab7.Daos.*;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.ArrayList;

@WebServlet(name = "libroServlet", value = "/libroServlet")
public class libroServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        String action = request.getParameter("action") == null ? "lista" : request.getParameter("action");
        libroDao libroDao = new libroDao();


        response.sendRedirect(request.getContextPath() + "/libroServlet");


    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String action = request.getParameter("action") == null ? "lista" : request.getParameter("action");
        libroDao libroDao = new libroDao();
        RequestDispatcher view;

        switch (action) {
            case "lista":
                ArrayList<libro> listaLibros = libroDao.lista();
                request.setAttribute("lista", listaLibros);
                view = request.getRequestDispatcher("libros/listaLibros.jsp");
                view.forward(request, response);
                break;
            case "formCrear":
                request.setAttribute("listaGeneros",libroDao.listaGenero());
                request.setAttribute("listaEditorial",libroDao.listaEditorial());
                view = request.getRequestDispatcher("libros/nuevoLibro.jsp");
                view.forward(request, response);
                break;

        }


    }
}

