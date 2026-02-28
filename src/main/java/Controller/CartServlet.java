package Controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Impl.CartDaoImpl;
import Impl.FoodDaoImpl;
import POJO.Cart;
import POJO.Food;

/**
 * Servlet implementation class CartServlet
 */
@WebServlet("/CartServlet")
public class CartServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	int quantity;
	HttpSession session=null;
	Cart c=null;
	CartDaoImpl cimpl=new CartDaoImpl();
	boolean flag;
	String msg,errmsg;
	FoodDaoImpl fimpl=new FoodDaoImpl();
	List <Food>list;
	List<Cart>clist;
	
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public CartServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		session=request.getSession();
		String process=request.getParameter("process");
		if(process!=null && process.equals("addToCart"))
		{
			int foodId=Integer.parseInt(request.getParameter("foodId"));
			
			quantity=1;
			String Email=(String)session.getAttribute("username");
			c=new Cart();
			c.setFoodid(foodId);
			c.setFquantity(quantity);
			c.setcEmail(Email);
			flag=cimpl.addToCart(c);
		
	
			if(flag) {
				msg="Successfully added into cart";
				session.setAttribute("msg", msg);
				
			}
			
				
			
			else {
				errmsg="Not Added into the cart";
				session.setAttribute("msg", msg);
				
			}
		
			
			list=fimpl.getAllFood();
			session.setAttribute("list", list);
			response.sendRedirect("FoodList.jsp");
	}
	
		else if(process !=null && process.equals("showMyCart")) {
			String cEmail =(String)session.getAttribute("username");
			clist=cimpl.searchCartByEmailId(cEmail);
			if(clist==null && list.isEmpty())
			{
				msg="Error while Adding in cart";
				session.setAttribute("msg", msg);
				list=fimpl.getAllFood();
				session.setAttribute("list", list);
				response.sendRedirect("FoodList.jsp");
			}
			else {
				session.setAttribute("clist", clist);
				response.sendRedirect("CartList.jsp");
			}
			
		}
		

}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
