package servelet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class ChooseSubjectServlet
 */
@WebServlet("/ChooseSubjectServlet")
public class ChooseSubjectServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ChooseSubjectServlet() {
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
		
		PrintWriter pw=response.getWriter();
		response.setContentType("text/html");
		 ServletConfig config=getServletConfig();
		 String[] subject=request.getParameterValues("subject");
		 if(subject==null) {
			 pw.println("Choose one!!!");
			 request.getRequestDispatcher("choosesub.html").include(request, response);
		 }
		 
		 
		 if(subject!=null) {
			 pw.println("Your Professional is:");
			 for(String s:subject)
				 pw.println(s);
			
		 }
		
		
		
		doGet(request, response);
	}

}
