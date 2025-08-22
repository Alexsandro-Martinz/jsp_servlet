package filters;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;

import connections.SingleConnection;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import models.Account;


@WebFilter(urlPatterns = {"/site/*"})
public class AuthenticationFilter extends HttpFilter implements Filter {

    private static final long serialVersionUID = 1L;
    private static Connection connection;

	public void destroy() {
		try {
			if(connection != null) {
				connection.close();				
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
		try {
			
			HttpServletRequest req = (HttpServletRequest) request;
			HttpSession session = req.getSession();
			
			Account account = (Account) session.getAttribute("account");
			String urlRequired = req.getServletPath();
			
			if(urlRequired.contains("login")) {
				chain.doFilter(request, response);
				return;
			}
			
			if(account == null ) {
				RequestDispatcher redirect = request.getRequestDispatcher("/index.jsp?url-"+urlRequired);
				request.setAttribute("message", "Por favor, realize o login!");
				redirect.forward(request, response);
				return;
			}
			
			chain.doFilter(request, response);
			connection.commit();
		}catch (Exception e) {
			e.printStackTrace();
			try {
				connection.rollback();
			} catch (Exception e2) {
				e2.printStackTrace();
			}
		}
	}

	public void init(FilterConfig fConfig) throws ServletException {
		connection = SingleConnection.getConnection();
	}

}
