package login.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet implementation class Hellologin
 */

//Gắn Servlet vào URL /helloform
@WebServlet(urlPatterns = {"/helloform"})
public class Hellologin extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Hellologin() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse
	response) throws ServletException, IOException {
	// Set response content type
	 response.setContentType("text/html");
	 response.setCharacterEncoding("UTF-8");
	 request.setCharacterEncoding("UTF-8");
	 //Nhận dữ liệu từ request URL
	 String ten = request.getParameter("ten");
	 String sdt = request.getParameter("sdt");
	//Hiển thị dữ liệu ra web bằng đối tượng PrintWriter
	 PrintWriter out = response.getWriter();
	out.println("<h2>Đăng ký thành công!</h2><br/><b>First Name</b>: " + ten + "<br/><b>Last Name</b>: "+ sdt);
	}

}
