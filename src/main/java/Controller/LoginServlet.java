package Controller;

import java.io.PrintWriter;
import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Impl.LoginDaoImpl;

/**
 * Servlet implementation class LoginServlet
 */
@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	String msg,errmsg,login;
	HttpSession session=null;
	RequestDispatcher rd=null;
	
	
	
	LoginDaoImpl ldi=new LoginDaoImpl();
	boolean flag;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public LoginServlet() {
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
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		PrintWriter out=response.getWriter();
		session=request.getSession();
		
		String username=request.getParameter("username");
		String password=request.getParameter("pass");
		
		flag=ldi.userLogin(username, password);
		if(flag)
		{
			
			login="customer";
			msg="Welcome to our website. You have logged in as customer";
			session.setAttribute("msg",msg);
			session.setAttribute("login", login);
			session.setAttribute("username", username);
			rd=request.getRequestDispatcher("MyIndex.jsp");
			rd.forward(request, response);
			
			
			
		}
		else
		{
            flag=ldi.adminLogin(username, password);			
			if(flag) {
				
				login="admin";
				msg="Welcome to our website. You have logged in as admin";
				
				session.setAttribute("login", login);
				session.setAttribute("msg", msg);
				session.setAttribute("username", username);
				
				rd=request.getRequestDispatcher("MyIndex.jsp");
				rd.forward(request, response);
				
			}
			else {
				login=null;
				errmsg="Could not login. Please check the username and password given!!!";
				
				request.setAttribute("errorMsg", errmsg);
				session.setAttribute("login", login);
				
				rd=request.getRequestDispatcher("Login.jsp");
				rd.forward(request, response);
				
			}
		}
	}

}
