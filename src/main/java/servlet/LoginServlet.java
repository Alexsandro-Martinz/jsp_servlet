package servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import models.Account;
import services.AccountService;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		Account account = (Account) request.getSession().getAttribute("account");
		String urlToRedirect = (account == null) ? "/index.jsp" : "/site/home.jsp";
		response.sendRedirect(urlToRedirect);
	}
    
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		Account account = AccountService.authenticate(
				request.getParameter("username"),
				request.getParameter("password"));

		String url = getUrlValid(request.getParameter("url"));
		
		HttpSession session = request.getSession(true);
		
		if(account != null) {
			session.setAttribute("account", account);
			response.sendRedirect(url);
		} else {
			session.setAttribute("message", "Infome o Usuário e Senha corretas!");
			response.sendRedirect("index.jsp");
		}
	}
	
	private static String getUrlValid(String urlRequested) {
		return isNullOrBlank(urlRequested) ? "site/home.jsp" : urlRequested;
	}
	
	private static boolean isNullOrBlank(String url) {
		return url == null || url.equals("null") || url.isEmpty();
	}

}
