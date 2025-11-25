package PERPUSTAKAAN;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MainApp {
    private static List<LibraryItem> items = new ArrayList<>();

    public static void main(String[] args) {
        // inisialisasi contoh item sesuai ilustrasi tugas
        items.add(new Book("Clean Code", 2008, "Robert C. Martin"));
        items.add(new Magazine("National Geographic", 2023, "September 2023"));
        items.add(new DigitalMedia("Data Science Series", 2021, 512.5, "PDF"));

        Scanner sc = new Scanner(System.in);
        boolean exit = false;

        System.out.println("=== Sistem Perpustakaan ===");

        while (!exit) {
            System.out.println("\nDaftar Item:");
            for (int i = 0; i < items.size(); i++) {
                System.out.print((i + 1) + ". ");
                items.get(i).showInfo();
            }
            System.out.println((items.size() + 1) + ". Keluar");

            System.out.print("\nPilih item (" + 1 + "/" + items.size() + ") atau pilih " + (items.size() + 1) + " untuk keluar: ");
            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Masukan tidak valid. Silakan masukkan angka.");
                continue;
            }

            if (choice == items.size() + 1) {
                exit = true;
                System.out.println("Terima kasih. Program selesai.");
                continue;
            }

            if (choice < 1 || choice > items.size()) {
                System.out.println("Pilihan tidak dikenali. Coba lagi.");
                continue;
            }

            LibraryItem selected = items.get(choice - 1);

            System.out.println("\nAksi:");
            System.out.println("1. Pinjam");
            System.out.println("2. Kembalikan");
            System.out.println("3. Kembali ke menu utama");
            System.out.print("Masukkan pilihan: ");

            int action;
            try {
                action = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Masukan tidak valid. Kembali ke menu.");
                continue;
            }

            if (action == 1) {
                if (selected instanceof Borrowable) {
                    ((Borrowable) selected).borrow();
                } else {
                    System.out.println("Item ini tidak bisa dipinjam.");
                }
            } else if (action == 2) {
                if (selected instanceof Borrowable) {
                    ((Borrowable) selected).returnItem();
                } else {
                    System.out.println("Item ini tidak punya mekanisme pengembalian.");
                }
            } else {
                // kembali ke menu utama
            }
        }

        sc.close();
    }
}

