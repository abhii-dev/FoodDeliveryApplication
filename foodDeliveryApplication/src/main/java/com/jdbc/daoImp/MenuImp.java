package com.jdbc.daoImp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.jdbc.dao.MenuDao;
import com.jdbc.model.MenuModel;
import com.jdbc.utility.Dbconnection;

public class MenuImp implements MenuDao {

    private Connection con = Dbconnection.connectionTodb();

    // ---------------- SQL QUERIES ----------------
    private static final String ADD_MENU =
        "INSERT INTO menu (idrest, itemname, description, price, isAvailable, imagepath, rating) " +
        "VALUES (?,?,?,?,?,?,?)";

    private static final String GET_MENU =
        "SELECT * FROM menu WHERE idmenu=?";

    private static final String GET_ALL_MENU =
        "SELECT * FROM menu";

    private static final String UPDATE_MENU =
        "UPDATE menu SET idrest=?, itemname=?, description=?, price=?, isAvailable=?, imagepath=?, rating=? " +
        "WHERE idmenu=?";

    private static final String DELETE_MENU =
        "DELETE FROM menu WHERE idmenu=?";

    private static final String GET_MENU_BY_RESTAURANT =
        "SELECT * FROM menu WHERE idrest=?";

    // ---------------- ADD MENU ----------------
    @Override
    public void add(MenuModel menu) {
        try (PreparedStatement pstmt = con.prepareStatement(ADD_MENU)) {

            pstmt.setInt(1, menu.getRestaurantId());
            pstmt.setString(2, menu.getItemName());
            pstmt.setString(3, menu.getDescription());
            pstmt.setDouble(4, menu.getPrice());
            pstmt.setBoolean(5, menu.isAvailable());
            pstmt.setString(6, menu.getImagePath());
            pstmt.setDouble(7, menu.getRating());

            int res = pstmt.executeUpdate();
            System.out.println("Rows inserted: " + res);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ---------------- GET SINGLE MENU ----------------
    @Override
    public MenuModel getMenu(int id) {
        MenuModel menu = null;

        try (PreparedStatement pstmt = con.prepareStatement(GET_MENU)) {

            pstmt.setInt(1, id);
            ResultSet res = pstmt.executeQuery();

            if (res.next()) {
                menu = new MenuModel(
                        res.getInt("idmenu"),
                        res.getInt("idrest"),
                        res.getString("itemname"),
                        res.getString("description"),
                        res.getInt("price"),
                        res.getBoolean("isAvailable"),
                        res.getString("imagepath"),
                        res.getDouble("rating")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return menu;
    }

    // ---------------- GET ALL MENU ----------------
    @Override
    public List<MenuModel> getAllMenu() {
        List<MenuModel> menuList = new ArrayList<>();

        try (PreparedStatement pstmt = con.prepareStatement(GET_ALL_MENU);
             ResultSet res = pstmt.executeQuery()) {

            while (res.next()) {
                MenuModel menu = new MenuModel(
                        res.getInt("idmenu"),
                        res.getInt("idrest"),
                        res.getString("itemname"),
                        res.getString("description"),
                        res.getInt("price"),
                        res.getBoolean("isAvailable"),
                        res.getString("imagepath"),
                        res.getDouble("rating")
                );
                menuList.add(menu);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return menuList;
    }

    // ---------------- UPDATE MENU ----------------
    @Override
    public void updateMenu(MenuModel menu) {
        try (PreparedStatement pstmt = con.prepareStatement(UPDATE_MENU)) {

            pstmt.setInt(1, menu.getRestaurantId());
            pstmt.setString(2, menu.getItemName());
            pstmt.setString(3, menu.getDescription());
            pstmt.setDouble(4, menu.getPrice());
            pstmt.setBoolean(5, menu.isAvailable());
            pstmt.setString(6, menu.getImagePath());
            pstmt.setDouble(7, menu.getRating());
            pstmt.setInt(8, menu.getMenuId());

            int res = pstmt.executeUpdate();
            System.out.println("Rows updated: " + res);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ---------------- DELETE MENU ----------------
    @Override
    public void deleteMenu(int id) {
        try (PreparedStatement pstmt = con.prepareStatement(DELETE_MENU)) {

            pstmt.setInt(1, id);
            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ---------------- GET MENU BY RESTAURANT ID ----------------
    @Override
    public List<MenuModel> getAllMenuRestaurantId(int restaurantId) {
        List<MenuModel> menuList = new ArrayList<>();

        try (PreparedStatement pstmt = con.prepareStatement(GET_MENU_BY_RESTAURANT)) {

            pstmt.setInt(1, restaurantId);
            ResultSet res = pstmt.executeQuery();

            while (res.next()) {
                MenuModel menu = new MenuModel(
                        res.getInt("idmenu"),
                        res.getInt("idrest"),
                        res.getString("itemname"),
                        res.getString("description"),
                        res.getInt("price"),
                        res.getBoolean("isAvailable"),
                        res.getString("imagepath"),
                        res.getDouble("rating")
                );
                menuList.add(menu);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return menuList;
    }
}

