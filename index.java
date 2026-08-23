// ============================================
// FILE 3: ProductServlet.java
// ============================================
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/products")
public class ProductServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        // Dynamic product data (yeh database se bhi aa sakta hai)
        String[] productNames = {"Midnight Rose", "Ocean Breeze", "Golden Amber", "Velvet Orchid"};
        double[] prices = {120.00, 95.00, 150.00, 180.00};
        String[] descriptions = {
            "A romantic blend of rose and musk",
            "Fresh aquatic notes with citrus",
            "Warm amber with vanilla undertones",
            "Rich floral with spicy accents"
        };
        
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Scentora - Our Products</title>");
        out.println("<link rel='stylesheet' href='style.css'>");
        out.println("</head>");
        out.println("<body>");
        
        // Header
        out.println("<header>");
        out.println("<div class='logo'>");
        out.println("<h1>SCENTORA</h1>");
        out.println("<p>Luxury Fragrances</p>");
        out.println("</div>");
        out.println("<nav>");
        out.println("<ul>");
        out.println("<li><a href='index.html'>Home</a></li>");
        out.println("<li><a href='products'>Products</a></li>");
        out.println("<li><a href='about.html'>About</a></li>");
        out.println("<li><a href='contact.html'>Contact</a></li>");
        out.println("</ul>");
        out.println("</nav>");
        out.println("</header>");
        
        // Products Section
        out.println("<section class='featured-products'>");
        out.println("<h2>All Our Products</h2>");
        out.println("<div class='product-grid'>");
        
        // Dynamic product generation
        for (int i = 0; i < productNames.length; i++) {
            out.println("<div class='product-card'>");
            out.println("<h3>" + productNames[i] + "</h3>");
            out.println("<p>" + descriptions[i] + "</p>");
            out.println("<p class='price'>$" + prices[i] + "</p>");
            out.println("<button>Add to Cart</button>");
            out.println("</div>");
        }
        
        out.println("</div>");
        out.println("</section>");
        
        // Footer
        out.println("<footer>");
        out.println("<p>&copy; 2026 Scentora. All rights reserved.</p>");
        out.println("</footer>");
        
        out.println("</body>");
        out.println("</html>");
    }
}