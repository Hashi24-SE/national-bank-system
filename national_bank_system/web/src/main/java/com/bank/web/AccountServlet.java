package com.bank.web;

import com.bank.core.dto.AccountDTO;
import com.bank.core.interfaces.AccountManager;
import jakarta.ejb.EJB;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/account")
public class AccountServlet extends HttpServlet {

    @EJB
    private AccountManager accountManager;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accNo = request.getParameter("accNo");
        AccountDTO acc = accountManager.getAccount(accNo);
        request.setAttribute("account", acc);
        RequestDispatcher rd = request.getRequestDispatcher("account.jsp");
        rd.forward(request, response);
    }
}
