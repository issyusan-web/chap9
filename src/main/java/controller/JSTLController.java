package controller;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import domain.Login;

@WebServlet("/JSTLSample")
public class JSTLController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

		Login login1 = new Login("user01", "password");
		Login login2 = new Login("user02", "password");
		Login login3 = new Login("user03", "password");
		Login login4 = new Login("user04", "password");

		ArrayList<Login> userList = new ArrayList<>();
		userList.add(login1);
		userList.add(login2);
		userList.add(login3);
		userList.add(login4);

		// リクエストスコープにサンプルデータを保存 
		req.setAttribute("login", login1);
		req.setAttribute("userList", userList);

		// JSTLSample.jsp にフォワード 
		RequestDispatcher rd = req.getRequestDispatcher("/jsp/JSTLSample.jsp");
		rd.forward(req, res);
	}
}
