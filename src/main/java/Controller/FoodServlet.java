package Controller;

import java.io.IOException;
import java.io.PrintWriter;
//import java.util.ArrayList;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Impl.FoodDaoImpl;
import POJO.Food;

/**
 * Servlet implementation class FoodServlet
 */
@WebServlet("/FoodServlet")
public class FoodServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	
	FoodDaoImpl fdi=new FoodDaoImpl();
	
	boolean flag;
	String msg,errmsg;
	List<Food> list=null;
	Food f=null;
      
	HttpSession session=null;
    /**
     * @see HttpServlet#HttpServlet()
     */
    public FoodServlet() {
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
		if(process!=null && process.equals("allFood"))
		{
			
			list=fdi.getAllFood();
			session.setAttribute("list",list);
			response.sendRedirect("FoodList.jsp");
			
			
			
			
			
		}
		else if(process!=null && process.equals("updateFood"))
		{
			int foodId=Integer.parseInt(request.getParameter("foodId"));
			f=fdi.searchFood(foodId);
			session.setAttribute("foodObj",f);
			response.sendRedirect("UpdateFood.jsp");
			
			
		}
		else if(process !=null && process.equals("deleteFood"))
		{
			int foodId=Integer.parseInt(request.getParameter("foodId"));
			flag=fdi.deleteFood(foodId);
			if(flag)
			{
				msg="Successfully Deleted from Database";
				session.setAttribute("msg", msg);
				
				list=fdi.getAllFood();
				session.setAttribute("list", list);
				response.sendRedirect("FoodList.jsp");
			}
			else
			{
				errmsg="Not Deleted! Try Again";
				session.setAttribute("errmsg", errmsg);
				response.sendRedirect("FoodList.jsp");
			}
		}
		
		
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		
		session=request.getSession();
		PrintWriter out=response.getWriter();
		String process=request.getParameter("process");
		if(process!=null && process.equals("addFood"))
		{
			String foodName=request.getParameter("foodName");
			String foodType=request.getParameter("foodType");
			String foodCategory=request.getParameter("foodCategory");
			String foodDesc=request.getParameter("foodDesc");
			double foodPrice=Integer.parseInt(request.getParameter("foodPrice"));
			String image=request.getParameter("image");
			
			Food f=new Food(foodName,foodType,foodCategory,foodDesc,foodPrice,image);
			flag=fdi.addFood(f);
			
			if(flag)
			{
				
				msg="Successfully inserted in database";
				session.setAttribute("msg", msg);
				list=fdi.getAllFood();
				session.setAttribute("list" , list); 
				response.sendRedirect("FoodList.jsp");
			
			}
			
			else
				
			{
				
				errmsg="NOt added";
				request.setAttribute("errmsg",errmsg);
				RequestDispatcher rd=request.getRequestDispatcher("AddFood.jsp");
				rd.forward(request, response);
			}
			
			
			
			
		}
		else if(process!=null && process.equals("editFood"))
		{
			String foodName=request.getParameter("foodName");
			String foodType=request.getParameter("foodType");
			String foodCategory=request.getParameter("foodCategory");
			String foodDesc=request.getParameter("foodDesc");
			double foodPrice=Integer.parseInt(request.getParameter("foodPrice"));
			String image=request.getParameter("image");
			int foodId=Integer.parseInt(request.getParameter("foodId"));
			Food f=new Food(foodId,foodName,foodType,foodCategory,foodDesc,foodPrice,image);
			flag=fdi.updateFood(f);
			if(flag)
			{
				msg="Successfully Updated";
				session.setAttribute("msg", msg);
				list=fdi.getAllFood();
				session.setAttribute("list", list);
				response.sendRedirect("FoodList.jsp");
			}
			else
			{
				errmsg="Not Updated in Database";
				session.setAttribute("errmsg", errmsg);
				response.sendRedirect("MyIndex.jsp");
				
				
			}
			
		}
		
		
		
	}

}
