package controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import domain.Login;

@WebServlet("/login")
public class LoginController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		// result.jsp にフォワード 
		RequestDispatcher rd = req.getRequestDispatcher("/jsp/result.jsp");
		rd.forward(req, res);
	}

	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		// リクエストパラメータを取得 
		String userId = req.getParameter("userId");
		String password = req.getParameter("password");

		// Domain に値を保存 
		Login login = new Login(userId, password);

		// リクエストスコープに値を保存 
		req.setAttribute("login", login);

		// セッションスコープに値を保存 
		HttpSession session = req.getSession();
		session.setAttribute("login", login);

		// アプリケーションスコープに値を保存 
		ServletContext application = this.getServletContext();
		application.setAttribute("login", login);

		// result.jsp にフォワード 
		RequestDispatcher rd = req.getRequestDispatcher("/jsp/result.jsp");
		rd.forward(req, res);
	}

}
