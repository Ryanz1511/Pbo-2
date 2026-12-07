/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package crud;
//import java.sql.Connection;
//import java.sql.Driver;
//import java.sql.DriverManager;
//import java.sql.SQLException;
//import java.sql.PreparedStatement;
//import java.sql.Statement;
//import java.sql.ResultSet;
import java.sql.*;
import javax.swing.JOptionPane;
/**
 *
 * @author Ramdhani
 */
public class crud {
    
    private String username ="root";
    private String password ="";
    private String urlDatabase ="jdbc:mysql://localhost:3306/db_toko";
    public Connection koneksidb;
    public String VAR_JUDUL,VAR_GENRE,VAR_STOK,VAR_TAHUN=null;
    public boolean DUPLIKASIDATA=false;
    
    public crud(){
        try {
             //Driver driverku = new com.mysql.cj.jdbc.Driver();
            Driver driverku = new com.mysql.jdbc.Driver();
            DriverManager.registerDriver(driverku);
            this.koneksidb = DriverManager.getConnection(this.urlDatabase, this.username, this.password);
            System.out.print("database terkoneksi");
        } catch (SQLException e) {
            String msg = (e.getMessage() != null) ? e.getMessage() : e.toString();
    JOptionPane.showMessageDialog(null, msg);
        }
    }
    
    public crud(String username, String password){
          try {
            //Driver driverku = new com.mysql.cj.jdbc.Driver();
            Driver driverku = new com.mysql.jdbc.Driver();
            DriverManager.registerDriver(driverku);
            this.koneksidb = DriverManager.getConnection(this.urlDatabase, username, password);
            System.out.print("database terkoneksi");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
    }
    
    public void saveDVD(String kode,String judul,String genre,int quanty,int tahun){
        try {
            String sql ="INSERT INTO barangtbl (idbarang,nama,warna,stock,harga) value"+
                    "('"+kode+"', '"+judul+"', '"+genre+"', '"+quanty+"','"+tahun+"')";
            Statement stm = this.koneksidb.createStatement();
            stm.execute(sql);
            
        } catch (Exception e) {
        }
    }
    
    public void simpanDVD(String kode,String judul,String genre,int quanty,int tahun){
        
        try {
            String sqlSimpan ="insert into barangtbl (idbarang,nama,warna,stock,harga)"
                    + "value(?,?,?,?,?)";
            
            String duplikasi="SELECT idbarang AS KodeDVD, nama AS Judul, IFNULL(warna,'') AS genre, stock AS stok, CAST(harga AS SIGNED) AS tahun FROM barangtbl WHERE idbarang=?";
            
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setString(1, kode);//001
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()){
                this.VAR_JUDUL=data.getString("Judul");
                this.VAR_GENRE=data.getString("genre");
                this.VAR_STOK=data.getString("stok");
                this.VAR_TAHUN=data.getString("tahun");
                this.DUPLIKASIDATA=true;
                JOptionPane.showMessageDialog(null, "Data duplikasi bro");  
            }else{
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setString(1, kode);
                perintah.setString(2, judul);
                perintah.setString(3, genre);
                perintah.setInt(4, quanty);
                perintah.setInt(5, tahun);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan"); 
                this.DUPLIKASIDATA=false;
            }
            
          
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
    }
    
    
    public void hapusDVD(String kode){
        
        try {
            String sqlHapus ="delete from barangtbl where idbarang = ?";
               
            
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setString(1, kode);
        
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil dihapus");
          
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
       
        
    }
    
    
    public void ubahDVD(String kode,String judul,String genre,int quanty,int tahun){
        try {
            String sqlUbah ="UPDATE barangtbl SET nama=?, warna=?, stock=?, harga=? WHERE idbarang=?";
                   
            
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
            perintah.setString(5, kode);
            perintah.setString(1, judul);
            perintah.setString(2, genre);
            perintah.setInt(3, quanty);
            perintah.setInt(4, tahun);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil diubah");
          
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }    

}
