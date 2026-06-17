package servelet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletConfig;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class TestServelet
 */
@WebServlet("/test")
public class TestServelet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public TestServelet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String name=request.getParameter("usernamee");
	    PrintWriter pw=response.getWriter();
	    pw.print("doGet-Name :" +name);
	    
	    String id=request.getParameter("id");
	    String value=request.getParameter("value");
	    
	    if(id!=null && value!=null ) {
	      int idValue=Integer.parseInt(id);
	      pw.print("id :"+idValue+"\nvalue :" +value);
	    }
	    
	   // if(value!=null) {
	    	//pw.print("value :"+value);
	  //  }
	    
	    ServletConfig config=getServletConfig();
	 String language= config.getInitParameter("language");
	 pw.println("language "+language);
	    
	    
	 ServletContext context=getServletContext();
	 String country=context.getInitParameter("country");
	 pw.println("country :"+country);
	 
	 
	// pw.print("<p style='color:red'>Test<p>")
	}

	
	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		PrintWriter pw=response.getWriter();
		String name=request.getParameter("name");
		String[]classes=request.getParameterValues("classes");
		if(classes!=null) {
			for(String c:classes) {
				pw.println(c);
				
			}
		}
		pw.println("doPost.Name:"+name);
		String name2=request.getParameter("key");
		String[]gender=request.getParameterValues("gender");
		if(classes!=null) {
			for(String g:classes) {
				pw.println(g);
			}
		}
		
		pw.println("passward ="+name2);
		String name3=request.getParameter("Date");
		pw.println("Date ="+name3);
		String name4=request.getParameter("email");
		pw.println("Email ="+name4);
		String name5=request.getParameter("file");
		pw.println("File ="+name5);
				
		
		
		
	
		
		
	
	}

}
