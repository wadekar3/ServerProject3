package Com.sai.Servlet;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/BookServlet")
public class DisplayBookDetails extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Retrieve form data
        String bookCode = request.getParameter("bookCode");
        String bookName = request.getParameter("bookName");
        String bookAuthor = request.getParameter("bookAuthor");
        int bookQty = Integer.parseInt(request.getParameter("bookQty"));
        double bookPrice = Double.parseDouble(request.getParameter("bookPrice"));

        // Display book details
        out.println("<html>");
        out.println("<head><title>Book Details</title></head>");
        out.println("<body style='font-family: Arial, sans-serif; margin: 20px;'>");
        out.println("<h2>Book Details</h2>");
        out.println("<table border='1' cellpadding='10'>");
        out.println("<tr><th>Book Code</th><td>" + bookCode + "</td></tr>");
        out.println("<tr><th>Book Name</th><td>" + bookName + "</td></tr>");
        out.println("<tr><th>Book Author</th><td>" + bookAuthor + "</td></tr>");
        out.println("<tr><th>Book Quantity</th><td>" + bookQty + "</td></tr>");
        out.println("<tr><th>Book Price</th><td>" + bookPrice + "</td></tr>");
        out.println("</table>");
        out.println("</body></html>");
    }
}



