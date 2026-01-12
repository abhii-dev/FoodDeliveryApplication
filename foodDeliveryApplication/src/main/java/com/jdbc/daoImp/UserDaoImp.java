//package com.jdbc.daoImp;
//import java.sql.Connection;
//import java.sql.PreparedStatement;
//import java.sql.ResultSet;
//import java.sql.SQLException;
//import java.util.ArrayList;
//import java.util.List;
//
//import com.jdbc.dao.UserDao;
//import com.jdbc.model.UserModel;
//import com.jdbc.utility.Dbconnection;
//
//public class UserDaoImp implements UserDao {
//	Connection con = Dbconnection.connectionTodb();
//	String add_user = "INSERT INTO `user` (`name`, `email`, `password`, `phone`, `city`) VALUES (?,?,?,?,?)";
//	String get_user = "SELECT * from `user` WHERE `id` = ?";
//	String update_user = "UPDATE `user` SET `password` = ?, `email` = ?, `city` = ? WHERE `id` = ?";
//	String delete_user = "DELETE FROM `user` WHERE `id` = ? ";
//	String getAll_user = "SELECT * FROM `user`";
//	String get_user_by_email = "SELECT * FROM `user` WHERE `email` = ?";
//
//	
//
//
//	
//	@Override
//	public int add(UserModel user) {
//	    try {
//	        PreparedStatement pstmt = con.prepareStatement(add_user);
//	        pstmt.setString(1, user.getName());
//	        pstmt.setString(2, user.getEmail());
//	        pstmt.setString(3, user.getPassword());
//	        pstmt.setLong(4, user.getPhone());
//	        pstmt.setString(5, user.getCity());
//
//	        return pstmt.executeUpdate();
//	    } catch (SQLException e) {
//	        e.printStackTrace();
//	    }
//	    return 0;   // 👈 mandatory return
//	}
//
//	
//	
//	@Override
//	public UserModel getUser(int id) {
//		UserModel u = null;
//		try {
//			PreparedStatement pstmt = con.prepareStatement(get_user);
//			pstmt.setInt(1, id);
//			ResultSet res = pstmt.executeQuery();
//			while(res.next()) {
//				int id1 = res.getInt("id");
//				String name = res.getString("name");
//				String email = res.getString("email");
//				String password = res.getString("password");
//				long phone = res.getLong("phone");
//				String city = res.getString("city");
//				u = new UserModel(name, email, password, phone, city);
//				
//			}
//			
//		} catch (SQLException e) {
//			e.printStackTrace();
//		}
//		return u;
//		
//	}
//	
//	@Override
//	public UserModel getUserByEmail(String email) {
//	    UserModel u = null;
//
//	    try {
//	        PreparedStatement pstmt = con.prepareStatement(get_user_by_email);
//	        pstmt.setString(1, email);
//
//	        ResultSet res = pstmt.executeQuery();
//
//	        if (res.next()) {
//	            int id = res.getInt("id");
//	            String name = res.getString("name");
//	            String password = res.getString("password");
//	            long phone = res.getLong("phone");
//	            String city = res.getString("city");
//
//	            u = new UserModel(name, email, password, phone, city);
//	        }
//
//	    } catch (SQLException e) {
//	        e.printStackTrace();
//	    }
//
//	    return u;
//	}
//
//	
//	
//	@Override
//	public void updateUser(UserModel user) {
//		try {
//			PreparedStatement pstmt = con.prepareStatement(update_user);
//			pstmt.setString(1, user.getPassword()); 
//	        pstmt.setString(2, user.getEmail());   
//	        pstmt.setString(3, user.getCity());   
//	        pstmt.setInt(4, user.getId()); 
//			pstmt.executeUpdate();
//		} catch (SQLException e) {
//			e.printStackTrace();
//		}
//		
//	}
//	
//	
//	@Override
//	public void deleteUser(int id) {
//		try {
//			PreparedStatement pstmt = con.prepareStatement(delete_user);
//			pstmt.setInt(1, id);
//			int res = pstmt.executeUpdate();
//		} catch (SQLException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//		
//	}
//	
//
//	@Override
//	public List<UserModel> getAllUsers(){
//		List<UserModel> users = new ArrayList<>();
//		
//		try {
//			PreparedStatement pstmt = con.prepareStatement(getAll_user);
//			ResultSet res = pstmt.executeQuery();
//			while(res.next()) {
//				int id = res.getInt("id");
//				String name = res.getString("name");
//				String email = res.getString("email");
//	            String password = res.getString("password");
//	            long phone = res.getLong("phone");
//	            String city = res.getString("city");
//	            
//	            UserModel user = new UserModel(name, email, password, phone, city);
//	            users.add(user);
//			}
//		} catch (SQLException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//		return users;
//	}
//}
//	
//
//

package com.jdbc.daoImp;

import java.sql.*;
import java.util.*;

import com.jdbc.dao.UserDao;
import com.jdbc.model.UserModel;
import com.jdbc.utility.Dbconnection;

public class UserDaoImp implements UserDao {

    Dbconnection db = new Dbconnection();
    private Connection connect = db.connectionTodb();

    private final String ADD_USER =
            "INSERT INTO `user` (name, password, email, phone, city) VALUES (?, ?, ?, ?, ?)";

    private final String GET_USER =
            "SELECT * FROM `user` WHERE email = ?";

    private final String GET_ALL_USER =
            "SELECT * FROM `user`";

    private final String DELETE_USER =
            "DELETE FROM `user` WHERE id = ?";

    private final String UPDATE_USER =
            "UPDATE `user` SET password=?, email=?, phone=?, city=? WHERE id=?";

    // ---------------- ADD USER ----------------
    @Override
    public int add(UserModel user) {
        try (PreparedStatement ps = connect.prepareStatement(ADD_USER)) {

            ps.setString(1, user.getName());
            ps.setString(2, user.getPassword());
            ps.setString(3, user.getEmail());
            ps.setLong(4, user.getPhone());
            ps.setString(5, user.getCity());

            return ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    // ---------------- GET USER BY EMAIL ----------------
    @Override
    public UserModel getUserByEmail(String userEmail) {

        UserModel user = null;

        try (PreparedStatement ps = connect.prepareStatement(GET_USER)) {

            ps.setString(1, userEmail);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                user = new UserModel(
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("password"),
                        rs.getLong("phone"),
                        rs.getString("city")
                );
                user.setId(rs.getInt("id"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return user;
    }

    // ---------------- GET USER BY ID ----------------
    @Override
    public UserModel getUser(int id) {

        UserModel user = null;

        try (PreparedStatement ps = connect.prepareStatement("SELECT * FROM `user` WHERE id=?")) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                user = new UserModel(
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("password"),
                        rs.getLong("phone"),
                        rs.getString("city")
                );
                user.setId(rs.getInt("id"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return user;
    }

    // ---------------- GET ALL USERS ----------------
    @Override
    public List<UserModel> getAllUsers() {

        List<UserModel> list = new ArrayList<>();

        try (PreparedStatement ps = connect.prepareStatement(GET_ALL_USER);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                UserModel user = new UserModel(
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("password"),
                        rs.getLong("phone"),
                        rs.getString("city")
                );
                user.setId(rs.getInt("id"));
                list.add(user);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // ---------------- DELETE ----------------
    @Override
    public void deleteUser(int id) {

        try (PreparedStatement ps = connect.prepareStatement(DELETE_USER)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ---------------- UPDATE ----------------
    @Override
    public void updateUser(UserModel user) {

        try (PreparedStatement ps = connect.prepareStatement(UPDATE_USER)) {

            ps.setString(1, user.getPassword());
            ps.setString(2, user.getEmail());
            ps.setLong(3, user.getPhone());
            ps.setString(4, user.getCity());
            ps.setInt(5, user.getId());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

