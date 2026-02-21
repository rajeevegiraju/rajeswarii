package rajeswari;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class registrationservlet extends HttpServlet  {
	private static final String driver="com.mysql.cj.jdbc.Driver";
	private static final String url="jdbc:mysql://localhost:3306/";
	private static final String username="root";
	private static final String password="rajee@3993";
	private static Connection conn;
	private static PreparedStatement pmst;

@Override
protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	String pin = req.getParameter("pin");
	String email=req.getParameter("email");
	String password=req.getParameter("password");
	String name=req.getParameter("name");
		try {
			Scanner src=new Scanner(System.in);
			Class.forName(driver);
			conn=DriverManager.getConnection(url,username,password);
			String sql=("insert into register(pin,email,password,name)values(????)");
			pmst.setString(1, pin);
			pmst.setString(2, email);
			pmst.setString(3, password);
			pmst.setString(4, name);
			pmst=conn.prepareStatement(sql);
			
			int i= pmst.executeUpdate();
			if(i>0) {
				resp.sendRedirect("welcome.jsp");
			}else {
				resp.sendRedirect("register.jsp");
			}
			pmst.close();
			conn.close();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}

