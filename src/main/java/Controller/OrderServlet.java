package Controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Impl.OrderDaoImpl;
import POJO.OrderFood;

/**
 * Servlet implementation class OrderServlet
 */
@WebServlet("/OrderServlet")
public class OrderServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       HttpSession session=null;
       String orderStatus,msg,errmsg;
       OrderFood o;
       OrderDaoImpl oimpl=new OrderDaoImpl();
       boolean flag;
       List<OrderFood>olist;
    /**
     * @see HttpServlet#HttpServlet()
     */
    public OrderServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String process=request.getParameter("process");
		session=request.getSession();
		
		if(process!=null && process.equals("myOrders")) {
			String cEmail=(String)session.getAttribute("username");
			olist=oimpl.showMyOrderHistory(cEmail);
			if(olist==null || olist.isEmpty()) {
				errmsg="You have not ordered anything till now !!!";
				session.setAttribute("errmsg", errmsg);
				response.sendRedirect("MyIndex.jsp");
			}
			else {
				msg="Your Orders";
				session.setAttribute("msg", msg);
				session.setAttribute("olist", olist);
				response.sendRedirect("OrderList.jsp");
			}
			
			
			
			
			
			
			
			
			
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		PrintWriter out=response.getWriter();
		String process=request.getParameter("process");
		session=request.getSession();
		if(process!=null && process.equals("placeOrder")) {
			String cEmail=(String)session.getAttribute("username");
			orderStatus="Order confirmed";
			o=new OrderFood();
			o.setEmailId(cEmail);
			o.setOrderStatus(orderStatus);
			flag=oimpl.placeOrder(o);
			
			
			if(flag) {
				msg="your order has been placed Successfully";
				session.setAttribute("msg", msg);
				response.sendRedirect("MyIndex.jsp");
			}
			else {
				errmsg="Error plzz try again";
				session.setAttribute("errmsg", errmsg);
			}
			
			
	}
		
		
	}

}
