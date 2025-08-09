package controller;

import dao.ProductDao;
import model.Cart;
import model.Products;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/add-to-cart")
public class AddToCartServlet extends HttpServlet {
    private ProductDao productDAO = new ProductDao(); // DAO để lấy sản phẩm từ DB

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Lấy dữ liệu từ form
        int productId = Integer.parseInt(request.getParameter("product_id"));
        int quantity = Integer.parseInt(request.getParameter("quantity"));

        // Lấy thông tin sản phẩm từ DB
        Products product = null;
        try {
            product = productDAO.findProductById(productId);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        if (product == null) {
            response.sendRedirect("error.jsp");
            return;
        }

        // Lấy giỏ hàng từ session
        HttpSession session = request.getSession();
        List<Cart> cartList = (List<Cart>) session.getAttribute("cart");

        if (cartList == null) {
            cartList = new ArrayList<>();
        }

        // Kiểm tra nếu sản phẩm đã tồn tại trong giỏ thì tăng số lượng
        boolean found = false;
        for (Cart item : cartList) {
//            if (item.getProduct().getProduct_id() == productId) {
//                item.setQuantity(item.getQuantity() + quantity);
//                found = true;
//                break;
//            }
        }

        // Nếu chưa có thì thêm mới
        if (!found) {
            cartList.add(new Cart(product, quantity));
        }

        // Lưu lại vào session
        session.setAttribute("cart", cartList);

        // Quay lại trang giỏ hàng
        response.sendRedirect("view/cart");
    }
}
