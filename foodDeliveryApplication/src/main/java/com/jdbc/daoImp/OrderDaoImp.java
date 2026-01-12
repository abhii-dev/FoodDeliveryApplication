//package com.jdbc.daoImp;
//
//import java.sql.*;
//import java.util.ArrayList;
//import java.util.List;
//import java.sql.Timestamp;
//
//import com.jdbc.model.OrderModel;
//import com.jdbc.utility.Dbconnection;
//
//public class OrderDaoImp {
//
//    Connection con = Dbconnection.connectionTodb();
//
//    String add_order = "INSERT INTO `order` (`userId`, `restId`, `orderDate`, `totalAmount`, `status`, `paymentMode`, `city`) VALUES (?,?,?,?,?,?,?)";
//    String get_order = "SELECT * FROM `order` WHERE `orderId` = ?";
//    String get_all_orders = "SELECT * FROM `order`";
//    String delete_order = "DELETE FROM `order` WHERE `orderId` = ?";
//    String update_order = "UPDATE `order` SET `status`=?, `paymentMode`=?, `city`=? WHERE `orderId`=?";
//
//    // ADD ORDER
//    public void add(OrderModel order) {
//        try {
//            PreparedStatement pstmt = con.prepareStatement(add_order);
//            pstmt.setInt(1, order.getUserId());
//            pstmt.setInt(2, order.getRestId());
//            pstmt.setTimestamp(3, Timestamp.valueOf(order.getOrderDate()));
//            pstmt.setInt(4, order.getTotalAmount());
//            pstmt.setString(5, order.getStatus());
//            pstmt.setString(6, order.getPaymentMode());
//            pstmt.setString(7, order.getCity());
//
//            int res = pstmt.executeUpdate();
//            System.out.println(res);
//
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//    }
//
//    // GET ORDER BY ID
//    public OrderModel getOrder(int id) {
//        OrderModel o = null;
//        try {
//            PreparedStatement pstmt = con.prepareStatement(get_order);
//            pstmt.setInt(1, id);
//            ResultSet res = pstmt.executeQuery();
//
//            while (res.next()) {
//                o = new OrderModel(
//                        res.getInt("orderId"),
//                        res.getInt("userId"),
//                        res.getInt("restId"),
//                        res.getString("orderDate"),
//                        res.getInt("totalAmount"),
//                        res.getString("status"),
//                        res.getString("paymentMode"),
//                        res.getString("city")
//                );
//            }
//
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return o;
//    }
//
//    // GET ALL ORDERS
//    public List<OrderModel> getAllOrders() {
//        List<OrderModel> orders = new ArrayList<>();
//
//        try {
//            PreparedStatement pstmt = con.prepareStatement(get_all_orders);
//            ResultSet res = pstmt.executeQuery();
//
//            while (res.next()) {
//                OrderModel o = new OrderModel(
//                        res.getInt("orderId"),
//                        res.getInt("userId"),
//                        res.getInt("restId"),
//                        res.getString("orderDate"),
//                        res.getInt("totalAmount"),
//                        res.getString("status"),
//                        res.getString("paymentMode"),
//                        res.getString("city")
//                );
//                orders.add(o);
//            }
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//
//        return orders;
//    }
//
//    // UPDATE ORDER
//    public void update(OrderModel order) {
//        try {
//            PreparedStatement pstmt = con.prepareStatement(update_order);
//            pstmt.setString(1, order.getStatus());
//            pstmt.setString(2, order.getPaymentMode());
//            pstmt.setString(3, order.getCity());
//            pstmt.setInt(4, order.getOrderId());
//
//            pstmt.executeUpdate();
//
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//    }
//
//    // DELETE ORDER
//    public void delete(int id) {
//        try {
//            PreparedStatement pstmt = con.prepareStatement(delete_order);
//            pstmt.setInt(1, id);
//            pstmt.executeUpdate();
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//    }
//}


package com.jdbc.daoImp;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.jdbc.model.OrderModel;
import com.jdbc.utility.Dbconnection;

public class OrderDaoImp {

    Connection con = Dbconnection.connectionTodb();

    String add_order = "INSERT INTO `order` (`userId`, `restId`, `orderDate`, `totalAmount`, `status`, `paymentMode`, `city`) VALUES (?,?,?,?,?,?,?)";
    String get_order = "SELECT * FROM `order` WHERE `orderId` = ?";
    String get_all_orders = "SELECT * FROM `order`";
    String delete_order = "DELETE FROM `order` WHERE `orderId` = ?";
    String update_order = "UPDATE `order` SET `status`=?, `paymentMode`=?, `city`=? WHERE `orderId`=?";

    // ---------------- ADD ORDER ----------------
    public int add(OrderModel order) {
    	int orderId = 0;
        try {
            PreparedStatement pstmt = con.prepareStatement(add_order, Statement.RETURN_GENERATED_KEYS);

            pstmt.setInt(1, order.getUserId());
            pstmt.setInt(2, order.getRestId());
            pstmt.setTimestamp(3, order.getOrderDate());   // ✔ Timestamp directly
            pstmt.setDouble(4, order.getTotalAmount());
            pstmt.setString(5, order.getStatus());
            pstmt.setString(6, order.getPaymentMode());
            pstmt.setString(7, order.getCity());
            
            int affectedRows = pstmt.executeUpdate();
            if(affectedRows==0) {
            	throw new SQLException("Creating order failed, no rows affected");
            }
            try(ResultSet generatedKeys=pstmt.getGeneratedKeys()){
            	if(generatedKeys.next()) {
            		orderId  = generatedKeys.getInt(1);
            	}else {
            		throw new SQLException("Creating order failed, no ID obtained");
            	}
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return orderId;
    }

    // ---------------- GET ORDER BY ID ----------------
    public OrderModel getOrder(int id) {
        OrderModel o = null;

        try {
            PreparedStatement pstmt = con.prepareStatement(get_order);
            pstmt.setInt(1, id);
            ResultSet res = pstmt.executeQuery();

            if (res.next()) {
                o = new OrderModel(
                        res.getInt("orderId"),
                        res.getInt("userId"),
                        res.getInt("restId"),
                        res.getTimestamp("orderDate"),   // ✔ Timestamp
                        res.getInt("totalAmount"),
                        res.getString("status"),
                        res.getString("paymentMode"),
                        res.getString("city")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return o;
    }

    // ---------------- GET ALL ORDERS ----------------
    public List<OrderModel> getAllOrders() {
        List<OrderModel> orders = new ArrayList<>();

        try {
            PreparedStatement pstmt = con.prepareStatement(get_all_orders);
            ResultSet res = pstmt.executeQuery();

            while (res.next()) {
                OrderModel o = new OrderModel(
                        res.getInt("orderId"),
                        res.getInt("userId"),
                        res.getInt("restId"),
                        res.getTimestamp("orderDate"),
                        res.getInt("totalAmount"),
                        res.getString("status"),
                        res.getString("paymentMode"),
                        res.getString("city")
                );
                orders.add(o);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return orders;
    }

    // ---------------- UPDATE ORDER ----------------
    public void update(OrderModel order) {
        try {
            PreparedStatement pstmt = con.prepareStatement(update_order);

            pstmt.setString(1, order.getStatus());
            pstmt.setString(2, order.getPaymentMode());
            pstmt.setString(3, order.getCity());
            pstmt.setInt(4, order.getOrderId());

            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ---------------- DELETE ORDER ----------------
    public void delete(int id) {
        try {
            PreparedStatement pstmt = con.prepareStatement(delete_order);
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}


