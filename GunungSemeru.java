import java.util.Scanner;
public class GunungSemeru {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // 1. Peta/Mapping code
        // 0 = Jurang (X), 1 = Jalur Hijau, 2 = Pos Istirahat, 3 = Puncak
        int[][] peta = {
            // KLM: 0  1  2  3  4  5  6  7  8  9  10 11
            /*B0*/ {3, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1}, // Puncak
            /*B1*/ {1, 0, 1, 1, 1, 0, 0, 2, 0, 1, 0, 1}, // Pos 3
            /*B2*/ {1, 0, 0, 0, 1, 2, 1, 1, 1, 1, 0, 1}, // Pos 4
            /*B3*/ {1, 2, 1, 1, 1, 0, 1, 1, 0, 0, 0, 1}, // TC
            /*B4*/ {1, 1, 0, 1, 1, 0, 2, 0, 0, 0, 0, 1}, // Pos 2
            /*B5*/ {2, 1, 0, 2, 1, 0, 1, 1, 1, 1, 1, 2}  // Pos 5, RK, Pos 1
        };

        // 2. Input dari User/Pengguna
        System.out.print("Masukkan Tenaga: ");
        int tenaga = input.nextInt();
        System.out.print("Masukkan Jalur: ");
        String jalur = input.next();

        // 3. Posisi Koordinat Awal di P1 (Post 1)
        int b = 5; 
        int k = 11;

        // 4. Proses Jalur
        for (int i = 0; i < jalur.length(); i++) {
            char langkah = jalur.charAt(i);

            if (langkah == 'r') {
                // Cek apakah sedang di titik Pos = 2 (P1,P2,P3,P4,P5,RK,TC)
                if (peta[b][k] == 2) {
                    tenaga += 10;
                } else {
                    System.out.println("Maaf, istirahat jangan sembarangan kecuali di Pos-pos yang tersedia, yang udah udah kesambet loh!");
                    return;
                }
            } else {
                // Pergerakan = 1 (Jalur Hijau)
                if (langkah == 'L') k--;
                else if (langkah == 'R') k++;
                else if (langkah == 'U') b--;
                else if (langkah == 'D') b++;

                tenaga--; // Setiap langkah kurangi tenaga 1 

                // Cek Batas Map (agar tidak error)
                if (b < 0 || b > 5 || k < 0 || k > 11) {
                    System.out.println("WUOPP!!, lur kamu salah, kamu keluar dari peta, yuk cek lagi peta doranya");
                    return;
                }

                // Cek Jurang = 0 (x)
                if (peta[b][k] == 0) {
                    System.out.println("Astagahh!!!, Kamu masuk jurang/blank 45");
                    return;
                }

                // Cek Tenaga Habis
                if (tenaga < 0) {
                    System.out.println("Jalurmu udah bener, cuman tenaga kamu tuh kelelahan, udah istirahat aja dulu atau mau coba jalur lain?");
                    return;
                }
            }
        }

        // 5. Cek Kondisi Akhir = 3 (Puncak/Gagal Summit)
        if (peta[b][k] == 3) {
            System.out.println("Selamat kamu berhasil mencapai Puncak Mahameru, sisa tenaga mu " + tenaga);
        } else {
            System.out.println("Lur kamu bener jalurnya, cuman kamu belum nyampe di Puncak Mahameru. 5 menit lagi nyampe, yuk semangatt!");
        }
    }
}

