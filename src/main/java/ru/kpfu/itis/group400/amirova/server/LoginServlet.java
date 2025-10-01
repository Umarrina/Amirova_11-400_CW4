package ru.kpfu.itis.group400.amirova.server;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.Map;

@WebServlet(name = "Login", urlPatterns = "/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
        req.getRequestDispatcher("login.ftl").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
        String login = req.getParameter("login");
        String password = req.getParameter("password");

        if (checkLogin(login, password)) {
            // logic to authenticate user

            // session
            HttpSession httpSession = req.getSession();
            httpSession.setAttribute("user", login);
            httpSession.setMaxInactiveInterval(60 * 60);

            // cookie
            Cookie cookie = new Cookie("user", login);
            cookie.setMaxAge(24 * 60 * 60);

            resp.addCookie(cookie);

            req.getRequestDispatcher("main.ftl").forward(req, resp);
        } else {
            req.getRequestDispatcher("login.ftl").forward(req, resp);
        }
    }

    private boolean checkLogin(String login, String password) throws IOException {
        for (Map.Entry<String, String> entry : SignUpServlet.saveLoginPassword.entrySet()) {
            if (entry.getKey().equalsIgnoreCase(login) && entry.getValue().equalsIgnoreCase(password)) {
                return true;
            }
        }
        return false;
    }

}