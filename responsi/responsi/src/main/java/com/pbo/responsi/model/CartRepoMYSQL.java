/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pbo.responsi.model;

import com.pbo.responsi.utils.DbConnection;
import com.pbo.responsi.dto.CartItemDTO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Lab Informatika
 */
public class CartRepoMYSQL implements CartRepository{
    private final DbConnection conn;
    
    public CartRepoMYSQL() {
        this.conn = DbConnection.getInstance();
    }
    
    @Override
    public List<CartItemDTO> findAll() {
        List<CartItemDTO> cart = new ArrayList<>();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        try {
            String sql = " SELECT name, price, quantity FROM cart";
            Connection connection = this.conn.getConnection();
            
            stmt = connection.prepareStatement(sql);
            rs = stmt.executeQuery();
            
            while (rs.next()) {
                CartItemDTO cartItem = new CartItemDTO(
                    rs.getString("name"),
                    rs.getDouble("price"),
                    rs.getInt("quantity")
                );
                cart.add(cartItem);
            }
        } catch (Exception e) {
            System.out.println("ERROR SAAT MENGAMBIL DATA : " + e.getMessage());
        }
        return cart;
    }

    @Override
    public void save(CartItemDTO item) {
       PreparedStatement stmt = null;
        
        try {
            String sql = "INSERT INTO cart (name, price, quantity) VALUES (?, ?, ?)";
            Connection connection = this.conn.getConnection();
            stmt = connection.prepareStatement(sql);
            stmt.setString(1, item.getName());
            stmt.setDouble(2, item.getPrice());
            stmt.setInt(3, item.getQuantity());
            stmt.executeUpdate();
        } catch (Exception e) {
            System.out.println("ERROR MENYIMPAN DATA : " + e.getMessage());
        }
    }

    @Override
    public void updateQuantity(String name, int newQty) {
       PreparedStatement stmt = null;
       
        try {
            String sql = "UPDATE cart SET quantity = ? WHERE name = ?";
            Connection connection = this.conn.getConnection();
            
            stmt = connection.prepareStatement(sql);
            stmt.setInt(1, newQty);
            stmt.setString(2, name);
            
            int rowAffected = stmt.executeUpdate();
            if (rowAffected > 0) {
                System.out.println("berhasil update quantity");
            } else {
                System.out.println("item tidak ditemukan");
            }
        } catch (SQLException e) {
            System.out.println("ERROR UPDATE QUANTITY :" + e.getMessage());
            e.printStackTrace();
        }
    }

    @Override
    public void delete(String name) {
        PreparedStatement stmt = null;
       
        try {
            String sql = "DELETE FROM cart WHERE name = ?";
            Connection connection = this.conn.getConnection();
            
            stmt = connection.prepareStatement(sql);
            stmt.setString(1, name);
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("ERROR MENGHAPUS DATA :" + e.getMessage());
            e.printStackTrace();
        }
    }
    
}
