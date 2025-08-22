package filters;

import java.io.IOException;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import models.Account;


@WebFilter("/index.jsp")
public class IndexPageAccessFilter extends HttpFilter implements Filter {
	private static final long serialVersionUID = 1L;

	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
		HttpServletRequest req = (HttpServletRequest) request;
		
		Account account = (Account) req.getSession().getAttribute("account");
		
		if(account != null) {
			HttpServletResponse res = (HttpServletResponse) response;
			res.sendRedirect("site/home.jsp");
			return;
		}
		
		chain.doFilter(request, response);
	}

}
