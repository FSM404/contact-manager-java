package com.example;

import java.util.Scanner;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ContactDAO dao = new ContactDAO();
        boolean running = true;

        while (running) {
            System.out.println("\n1. Tambah | 2. Lihat | 3. Hapus | 4. Cari | 5. Update | 6. Keluar");
            System.out.print("Pilih: ");
            String opsi = input.nextLine();

            try {
                if (opsi.equals("1")) {
                    System.out.print("Nama: ");
                    String nama = input.nextLine();
                    System.out.print("Nomor: ");
                    int nomor = input.nextInt();
                    input.nextLine();
                    dao.insert(nama, nomor);
                    System.out.println(ConsoleColor.GREEN + "Berhasil!" + ConsoleColor.RESET);

                } else if (opsi.equals("2")) {
                    List<Contact> daftar = dao.getAll();
                    daftar.forEach(c -> System.out.println(c.getName() + " : " + c.getNomorTelepon()));

                } else if (opsi.equals("3")) {
                    System.out.print("Nama yang dihapus: ");
                    String nama = input.nextLine();
                    if (dao.delete(nama)) {
                        System.out.println(ConsoleColor.GREEN + "Terhapus!" + ConsoleColor.RESET);
                    } else {
                        System.out.println(ConsoleColor.RED + "Tidak ditemukan!" + ConsoleColor.RESET);
                    }

                } else if (opsi.equals("4")) {
                    System.out.print("Cari nama: ");
                    String keyword = input.nextLine();
                    dao.getAll().stream()
                        .filter(c -> c.getName().toLowerCase().contains(keyword.toLowerCase()))
                        .forEach(c -> System.out.println("🔍 " + c.getName()));

                } else if (opsi.equals("5")) {
    System.out.println("========== Update Nomor ==========");
    System.out.print("Nama kontak yang akan diubah: ");
    String nama = input.nextLine();
    System.out.print("Masukkan nomor baru: ");
    int nomorBaru = input.nextInt();
    input.nextLine();

    if (dao.update(nama, nomorBaru)) {
        System.out.println(ConsoleColor.GREEN + "Berhasil diperbarui!" + ConsoleColor.RESET);
    } else {
        System.out.println(ConsoleColor.RED + "Kontak tidak ditemukan!" + ConsoleColor.RESET);
    }
} else if (opsi.equals("6")) {running = false;}
            } catch (Exception e) {
                System.out.println(ConsoleColor.RED + "Error: " + e.getMessage() + ConsoleColor.RESET);
            }
        }
    }
}
