package com.ecommerce.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.ecommerce.db.DBConnection;

@WebServlet("/health")
public class HealthServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        boolean databaseHealthy = false;
        try (Connection connection = DBConnection.getConnection()) {
            databaseHealthy = (connection != null && !connection.isClosed());
        } catch (Exception ex) {
            databaseHealthy = false;
        }

        boolean applicationHealthy = true;

        response.setContentType("application/json");
        int status = (applicationHealthy && databaseHealthy) ? 200 : 503;
        response.setStatus(status);

        PrintWriter writer = response.getWriter();
        writer.write("{\"status\":\"" + (status == 200 ? "UP" : "DOWN") + "\",\"db\":" + (databaseHealthy ? "true" : "false") + "}");
        writer.flush();
    }
}


