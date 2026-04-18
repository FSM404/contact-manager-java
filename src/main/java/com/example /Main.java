package com.example;
import java.util.ArrayList;
import java.util.Scanner;

public class Main{
public static void main(String[] args){
    ArrayList<Contact> contact = new ArrayList<>();
    
    Scanner input = new Scanner(System.in);
    boolean Y = true;
   try{
       while(Y){
           Contact contact0 = new Contact();
       System.out.println("1 = buat kontak baru.");
    System.out.println("2 = tampilkan semua kontak.");
    System.out.println("3 = hapus kontak berdasarkan nama.");
    System.out.println("---------------------------------");
    System.out.print("Masukkan angka diatas untuk melakukan aksi: ");
    String opsi = input.nextLine();
    if(opsi.equals("1")){
    System.out.println("==========Kontak Baru==========");
    System.out.print("Masukkan Nama Kontak: ");
    String nama = input.nextLine();
    contact0.setName(nama);
    System.out.print("Masukkan Nomor Kontak: ");
    int nomor = input.nextInt();
        input.nextLine();
    contact0.setNomorTelepon(nomor);
    contact.add(contact0);        
    } else if (opsi.equals("2")){
        System.out.println("==========Daftar Kontak==========");
    for (Contact c : contact){
        System.out.println("Nama: " + c.getName());
        System.out.println("Nomor: " + c.getNomorTelepon());
    }
    }else if(opsi.equals("3")){
        System.out.println("==========Hapus Kontak==========");
    System.out.print("Kontak yang ingin dihapus: ");
    String nama = input.nextLine();
    contact.removeIf(c -> c.getName().equalsIgnoreCase(nama));
    }else {System.out.println("input tidak diizinkan!");}
       System.out.println("Lanjut? yes/no");
       String yn = input.nextLine();
       
       if(yn.equalsIgnoreCase("yes")){
           Y = true;
       }
       else if (yn.equalsIgnoreCase("no")){
           Y = false;
       } else{
           System.out.println("input tidak diizinkan!");
       }
       }
   }catch(Exception e){
       e.printStackTrace();
   }
}
}