package tugasJava;
import java.util.Scanner;
public class HitungGajiKaryawan {
	
	
	    public static void main(String[] args) {
	        // 1. Inisialisasi Array Gaji dan Array Lembur (Persentase)
	        int[] arrayGaji = {5000000, 6500000, 9500000};
	        double[] arrayLembur = {0.30, 0.32, 0.34, 0.36, 0.38};

	        // Membuat objek Scanner untuk input data
	        Scanner input = new Scanner(System.in);

	        System.out.println("=== PROGRAM HITUNG GAJI & LEMBUR KARYAWAN ===");
	        
	        // 2. Input Golongan
	        System.out.print("Masukkan Golongan Karyawan (A/B/C): ");
	        char golongan = input.next().toUpperCase().charAt(0);

	        // 3. Input Jam Lembur
	        System.out.print("Masukkan Jumlah Jam Lembur: ");
	        int jamLembur = input.nextInt();

	        // Variabel untuk menyimpan data terpilih
	        int gajiPokok = 0;
	        double persenLembur = 0;
	        boolean valid = true;

	        // 4. Logika IF untuk menentukan Gaji Pokok berdasarkan Array
	        if (golongan == 'A') {
	            gajiPokok = arrayGaji[0];
	        } else if (golongan == 'B') {
	            gajiPokok = arrayGaji[1];
	        } else if (golongan == 'C') {
	            gajiPokok = arrayGaji[2];
	        } else {
	            System.out.println("Golongan tidak valid!");
	            valid = false;
	        }

	        // 5. Logika IF untuk menentukan Persentase Lembur berdasarkan Array
	        if (valid) {
	            if (jamLembur == 0) {
	                persenLembur = 0; // Tidak lembur
	            } else if (jamLembur == 1) {
	                persenLembur = arrayLembur[0];
	            } else if (jamLembur == 2) {
	                persenLembur = arrayLembur[1];
	            } else if (jamLembur == 3) {
	                persenLembur = arrayLembur[2];
	            } else if (jamLembur == 4) {
	                persenLembur = arrayLembur[3];
	            } else if (jamLembur >= 5) {
	                persenLembur = arrayLembur[4];
	            } else {
	                System.out.println("Jam lembur tidak valid!");
	                valid = false;
	            }
	        }

	        // 6. Hitung Total Gaji menggunakan Operator Aritmatika
	        if (valid) {
	            double totalUangLembur = gajiPokok * persenLembur;
	            double totalGajiDiterima = gajiPokok + totalUangLembur;

	            // Output Hasil
	            System.out.println("\n--- RINCIAN GAJI ---");
	            System.out.println("Golongan          : " + golongan);
	            System.out.println("Gaji Pokok        : Rp " + gajiPokok);
	            System.out.println("Jam Lembur        : " + jamLembur + " Jam");
	            System.out.println("Persentase Lembur : " + (persenLembur * 100) + "%");
	            System.out.println("Uang Lembur       : Rp " + (int)totalUangLembur);
	            System.out.println("--------------------");
	            System.out.println("Total Gaji        : Rp " + (int)totalGajiDiterima);
	        }

	        input.close();
	    }
	}

