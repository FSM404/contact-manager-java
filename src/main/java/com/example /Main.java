package com.example;

import java.util.Scanner;
import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;
import java.util.ArrayList;


public class Main{
public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    boolean Y = true;
    try{
       while(Y){
           System.out.println("1 = buat kontak baru.");
    System.out.println("2 = tampilkan semua kontak.");
    System.out.println("3 = hapus kontak berdasarkan nama.");
    System.out.println("4 = cari kontak");       
    System.out.println("---------------------------------");
    System.out.print("Masukkan angka diatas untuk melakukan aksi: ");
    String opsi = input.nextLine();
    if(opsi.equals("1")){
            
    System.out.println("==========Kontak Baru==========");
    System.out.print("Masukkan Nama Kontak: ");
    String nama = input.nextLine();
    System.out.print("Masukkan Nomor Kontak: ");
    int nomor = input.nextInt();
        input.nextLine();
      String sql = "INSERT INTO contacts (nama, nomor) VALUES (?, ?)";
try (Connection conn = DatabaseConfig.getConnection();
     PreparedStatement pstmt = conn.prepareStatement(sql)) {   
    pstmt.setString(1, nama);
    pstmt.setString(2, String.valueOf(nomor));
    pstmt.executeUpdate();     
System.out.println(ConsoleColor.GREEN + "Berhasil disimpan ke Database!"  + ConsoleColor.RESET);
} catch (SQLException e) {
    System.out.println("Gagal simpan: " + e.getMessage());
}         
    } else if (opsi.equals("2")){
        String sql = "SELECT * FROM contacts";
        System.out.println("==========Daftar Kontak==========");
        try (Connection conn = DatabaseConfig.getConnection();
     Statement stmt = conn.createStatement();
     ResultSet rs = stmt.executeQuery(sql)) {
         while (rs.next()) {
        System.out.println("Nama: " + rs.getString("nama"));
        System.out.println(" | Nomor: " + rs.getString("nomor"));
    }
} catch (SQLException e) {
    e.printStackTrace();
}
    }else if(opsi.equals("3")){
        
        System.out.println("==========Hapus Kontak==========");
    System.out.print("Kontak yang ingin dihapus: ");
    String nama = input.nextLine();
           String sql = "delete from contacts where nama = ?";
           try(Connection conn = DatabaseConfig.getConnection();
           PreparedStatement pstmt = conn.prepareStatement(sql)){
               pstmt.setString(1, nama);
               int barisTerhapus = pstmt.executeUpdate();
            if (barisTerhapus > 0) {
                System.out.println("Data berhasil dihapus!");
            } else {System.out.println("tidak ada kontak dengan nama tersebut!");}
           } catch  (SQLException e){
               e.printStackTrace();
           }
    }else if (opsi.equals("4")) {
    System.out.println("========== Cari Kontak (Stream) ==========");
    System.out.print("Masukkan kata kunci nama: ");
    String keyword = input.nextLine();
           
    ArrayList<Contact> allContacts = new ArrayList<>();
    String sql = "SELECT * FROM contacts";
    
    try (Connection conn = DatabaseConfig.getConnection();
         Statement stmt = conn.createStatement();
         ResultSet rs = stmt.executeQuery(sql)) {
        
        while (rs.next()) {
            Contact c = new Contact();
            c.setName(rs.getString("nama"));
            c.setNomorTelepon(rs.getInt("nomor"));
            allContacts.add(c);
        }

        
        System.out.println("Hasil Pencarian:");
        allContacts.stream()
            .filter(c -> c.getName().toLowerCase().contains(keyword.toLowerCase()))
            .forEach(c -> System.out.println("🔍 " + c.getName() + " [" + c.getNomorTelepon() + "]"));

    } catch (SQLException e) {
        e.printStackTrace();
    }
}
           
           else {System.out.println("input tidak diizinkan!");}
       System.out.println("Lanjut? yes/no");
       String yn = input.nextLine();
       
       if(yn.equalsIgnoreCase("yes")){
           Y = true;
       }
       else if (yn.equalsIgnoreCase("no")){
           Y = false;
       } else{
           System.out.println(ConsoleColor.RED + "input tidak diizinkan!"+ ConsoleColor.RESET);
       }
       }
   }catch(Exception e){
       e.printStackTrace();
   }
}
}