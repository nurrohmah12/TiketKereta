/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tiket;

import javax.swing.JOptionPane;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author rohmah
 */


public class Koneksi {
    private static Connection koneksi;
    public static Connection getKoneksi(){
        if(koneksi == null){
            try{
                // 1. Gunakan nama driver versi 8
                String driverName = "com.mysql.cj.jdbc.Driver";
                Class.forName(driverName);

                // 2. Detail koneksi tetap sama
                String url = "jdbc:mysql://localhost:3306/01kereta_api";
                String user = "root";
                String pass = ""; // Pastikan ini benar

                // 3. Tipe data koneksi menggunakan standar java.sql.Connection
                koneksi = DriverManager.getConnection(url, user, pass);
                System.out.println("Koneksi Berhasil (v8)");

            } catch(ClassNotFoundException | SQLException ex){
                JOptionPane.showMessageDialog(null,"Koneksi Gagal: " + ex.getMessage());
            }
        }
        return koneksi;
    }
}
