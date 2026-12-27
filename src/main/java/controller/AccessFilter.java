package controller;

import jakarta.inject.Inject;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Locale;
import java.util.Set;

/**
 * Lets everyone open the shop pages listed here. Any other page needs an admin log in,
 * so a new page is private until it is added to the list.
 */
@WebFilter("/*")
public class AccessFilter extends HttpFilter {

    private static final Set<String> PUBLIC_PAGES = Set.of("/index.xhtml", "/products.xhtml", "/cart.xhtml",
            "/pay.xhtml", "/login.xhtml", "/register.xhtml", "/loginAdmin.xhtml");

    @Inject
    private adminBean admin;

    @Override
    protected void doFilter(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        String page = request.getPathInfo();
        if (!"/faces".equals(request.getServletPath())) {
            // Without /faces the server would send the page's source code.
            if (request.getServletPath().toLowerCase(Locale.ROOT).contains(".xhtml")) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
                return;
            }
        } else if (page != null && !PUBLIC_PAGES.contains(page) && !page.startsWith("/jakarta.faces.resource/")) {
            if (!admin.isLoggedIn()) {
                response.sendRedirect(request.getContextPath() + "/faces/loginAdmin.xhtml");
                return;
            }
            response.setHeader("Cache-Control", "no-store");
        }
        chain.doFilter(request, response);
    }
}
