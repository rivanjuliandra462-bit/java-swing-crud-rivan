package javatutorial;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class CConnection {
    public Connection cn;

    public void openConnection() {
        // Nama database db_rivan, user root untuk XAMPP
        String url = "jdbc:mysql://localhost:3306/db_rivan";
        String user = "root";
        String pass = "";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            cn = DriverManager.getConnection(url, user, pass);
            System.out.println("Koneksi Berhasil ke Database: db_rivan");
        } catch (ClassNotFoundException | SQLException e) {
            System.err.println("Koneksi Gagal: " + e.getMessage());
        }
    }

    // Fungsi ini wajib ada supaya CKaryawan.java tidak error
    public void closeConnection() {
        try {
            if (cn != null && !cn.isClosed()) {
                cn.close();
                System.out.println("Koneksi Ditutup.");
            }
        } catch (SQLException e) {
            System.err.println("Gagal menutup koneksi: " + e.getMessage());
        }
    }
}