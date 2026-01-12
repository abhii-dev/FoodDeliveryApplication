package com.jdbc.daoImp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.jdbc.dao.OrderItemDao;
import com.jdbc.model.OrderItemModel;
import com.jdbc.utility.Dbconnection;

public class OrderItemImp implements OrderItemDao {

    Connection con = Dbconnection.connectionTodb();

    String ADD_ITEM =
        "INSERT INTO order_item (orderId, menuId, quantity, totalAmount) VALUES (?, ?, ?, ?)";

    String GET_BY_ORDER =
        "SELECT * FROM order_item WHERE orderId = ?";

    String DELETE_ITEM =
        "DELETE FROM order_item WHERE orderItemId = ?";

    // ---------------- ADD ITEM ----------------
    @Override
    public void add(OrderItemModel item) {
        try {
            PreparedStatement pstmt = con.prepareStatement(ADD_ITEM);

            pstmt.setInt(1, item.getOrderId());
            pstmt.setInt(2, item.getMenuId());
            pstmt.setInt(3, item.getQuantity());
            pstmt.setDouble(4, item.getTotalAmount());

            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ---------------- GET ITEMS BY ORDER ----------------
    @Override
    public List<OrderItemModel> getItemsByOrder(int orderId) {

        List<OrderItemModel> list = new ArrayList<>();

        try {
            PreparedStatement pstmt = con.prepareStatement(GET_BY_ORDER);
            pstmt.setInt(1, orderId);

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                OrderItemModel item = new OrderItemModel(
                        rs.getInt("orderItemId"),
                        rs.getInt("orderId"),
                        rs.getInt("menuId"),
                        rs.getInt("quantity"),
                        rs.getDouble("totalAmount")
                );

                list.add(item);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    // ---------------- DELETE ----------------
    @Override
    public void delete(int id) {
        try {
            PreparedStatement pstmt = con.prepareStatement(DELETE_ITEM);
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
