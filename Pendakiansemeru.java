public class GunungSemeru {
static String[][] peta = {
{" ","X","X","X","X","X","X","X","X"," "," "," "},
{" ","X"," "," "," ","X","X"," ","X"," ","X"," "},
{" ","X","X","X"," "," "," "," "," "," ","X"," "},
{" "," "," "," "," ","X"," "," ","X","X","X"," "},
{" "," ","X"," "," ","X"," ","X","X","X","X"," "},
{" "," ","X"," "," ","X"," "," "," "," "," "," "}
};

public static boolean isPos(int baris, int kolom) {
    if(baris== 5 && kolom== 11) return true;
    if(baris== 5 && kolom== 3) return true;
    if(baris== 4 && kolom== 6) return true;
    if(baris== 1 && kolom== 7) return true;
    if(baris== 2 && kolom== 5) return true;
    if(baris== 5 && kolom== 0) return true;
    return false;
}

public static void CekProsesPendakian(int tenaga, String jalur) {
    int baris = 5;
    int kolom = 11;

    for (int i = 0; i < jalur.length(); i++) {
        String langkah = jalur.substring(i, i + 1);

        if (langkah.equals("r")) {
            if (isPos(baris, kolom)) {
            tenaga += 10;
            } else {
                System.out.println("Mohon maaf, istirahat hanya diperbolehkan di Pos-pos yang tersedia");
                return;
            }
    } else {
        if (langkah.equals("U")) baris--;
        else if (langkah.equals("D")) baris++;
        else if (langkah.equals("L")) kolom--;
        else if (langkah.equals("R")) kolom++;

        if (baris < 0 || baris >= 6 || kolom < 0 || kolom >= 12 || peta[baris][kolom].equals("X")) {
            System.out.println("Jalur anda salah, anda masuk ke jurang/blank 45");
        }
        tenaga--;    }
    }
}

if (baris == 0 && kolom == 0) {
    if( tenaga >= 0) {System.out.println("Selamat Pendakian anda berhasil mencapai puncak Mahameru, sisa tenaga anda " + tenaga);
    } else {System.out.println("Jalur anda benar, tapi tenaga anda tidak akan kuat, coba jalur lain atau sempatkan istirahat terlebih dahulu");
    } else {System.out.println("Jalur aman, tapi Anda belum mencapai Puncak Mahameru.")
    };
}

public static void main(String[] args) {
    System.out.println("Sistem Pengecekan Jalur Pendakian Semeru");
    System.out.println{"Soal 1:"}
    CekProsesPendakian(12,"LLLLLUUULrLDDLDrUULLLUUU")

    System.out.println{"Soal 2:"}
    CekProsesPendakian(100,"LLLLLUUULLDDDrLUULLLUUU")

    System.out.println{"Soal 3:"}
    CekProsesPendakian(15,"LLLLUUUUR")

    System.out.println{"Soal 4:"}
    CekProsesPendakian(10,"LLLLLUUULLDDLDUULLLUUU")

    System.out.println("------------------------------------")
}
}