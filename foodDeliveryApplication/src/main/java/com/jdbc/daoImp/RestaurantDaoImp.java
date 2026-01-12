package com.jdbc.daoImp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.jdbc.dao.RestaurantDao;
import com.jdbc.model.RestaurantModel;
import com.jdbc.utility.Dbconnection;

public class RestaurantDaoImp implements RestaurantDao {
	Connection con = Dbconnection.connectionTodb();
	String add_restaurant = "INSERT INTO `restaurant` (`name`, `cuisine`, `deliveryTime`, `address`, `adminId`, `rating`, `isActive`, `imagePath`) VALUES (?,?,?,?,?,?,?,?)";
	String get_restaurant = "SELECT * FROM `restaurant` WHERE `idrest` = ?";
	String get_all_restaurant = "SELECT * FROM `restaurant`";
	String update_restaurant = "UPDATE `restaurant` SET `name`=?, `cuisine`=?, `deliveryTime`=?, `address`=?, `adminId`=?, `rating`=?, `isActive`=?, `imagePath`=? WHERE `idrest`=?";
	String delete_restaurant = "DELETE FROM `restaurant` WHERE `idrest` = ? ";


	@Override
	public void add(RestaurantModel rest) {
		try {
			PreparedStatement pstmt = con.prepareStatement(add_restaurant);
			    pstmt.setString(1, rest.getName());
		        pstmt.setString(2, rest.getCuisineType());
		        pstmt.setString(3, rest.getDeliveryTime());
		        pstmt.setString(4, rest.getAddress());
		        pstmt.setInt(5, rest.getAdminId());
		        pstmt.setInt(6, rest.getRating());
		        pstmt.setBoolean(7, rest.isActive());
		        pstmt.setString(8, rest.getImagePath());
		        
		        int res = pstmt.executeUpdate();
		        System.out.println(res);
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public RestaurantModel getRest(int id) {
		RestaurantModel r = null;
		try {
			PreparedStatement pstmt = con.prepareStatement(get_restaurant);
			pstmt.setInt(1, id);
			ResultSet res = pstmt.executeQuery();
			while(res.next()) {
				 int idrest = res.getInt("idrest");
		         String name = res.getString("name");
		         String cuisineType = res.getString("cuisine");
		         String deliveryTime = res.getString("deliveryTime");
		         String address = res.getString("address");
		         int adminId = res.getInt("adminId");
		         int rating = res.getInt("rating");
		         boolean isActive = res.getBoolean("isActive");
		         String imagePath = res.getString("imagePath");
				 r = new RestaurantModel(idrest,name,cuisineType,deliveryTime,address,adminId,rating,isActive,imagePath);
			}

			
			
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return r;
	}

	@Override
	public List<RestaurantModel> getAllRest() {
		List restaurants = new ArrayList<>();
		try {
			PreparedStatement pstmt = con.prepareStatement(get_all_restaurant);
			ResultSet res = pstmt.executeQuery();
			while(res.next()) {
				 int idrest = res.getInt("idrest");
				 String name = res.getString("name");
		         String cuisineType = res.getString("cuisine");
		         String deliveryTime = res.getString("deliveryTime");
		         String address = res.getString("address");
		         int adminId = res.getInt("adminId");
		         int rating = res.getInt("rating");
		         boolean isActive = res.getBoolean("isActive");
		         String imagePath = res.getString("imagePath");
				 RestaurantModel r = new RestaurantModel(idrest,name,cuisineType,deliveryTime,address,adminId,rating,isActive,imagePath);
				 restaurants.add(r);
				
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return restaurants;
	}

	@Override
	public void updateRest(RestaurantModel rest) {
		try {
			PreparedStatement pstmt = con.prepareStatement(update_restaurant);
			pstmt.setString(1, rest.getName());
	        pstmt.setString(2, rest.getCuisineType());
	        pstmt.setString(3, rest.getDeliveryTime());
	        pstmt.setString(4, rest.getAddress());
	        pstmt.setInt(5, rest.getAdminId());
	        pstmt.setInt(6, rest.getRating());
	        pstmt.setBoolean(7, rest.isActive());
	        pstmt.setString(8, rest.getImagePath());
	        pstmt.setInt(9, rest.getRestId());
	        
	        int res = pstmt.executeUpdate();
	        System.out.println(res);
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}

	@Override
	public void deleteRest(int id) {
		try {
			PreparedStatement pstmt = con.prepareStatement(delete_restaurant);
			pstmt.setInt(1, id);
			int res = pstmt.executeUpdate();
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}
	

}
