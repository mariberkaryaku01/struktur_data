public class Array3 {

    public static void main(String[] args) {
        

        // data harga dan data menu
        int dataharga [] = {15000,20000,10000,12500,25000};
        String daftarmenu [] = {"Soto","Rawon","Pecel","Bakso","Siaomay"};

        //Cetak daftar menu
        System.out.println("-----Daftar Harga Makanan---");
        System.out.println("Harga "+ daftarmenu[0]+ " : " + dataharga[0]);
        System.out.println("Harga "+ daftarmenu[1]+ " : " + dataharga[1]);
        System.out.println("Harga "+ daftarmenu[2]+ " : " + dataharga[2]);    
        System.out.println("Harga "+ daftarmenu[3]+ " : " + dataharga[3]);
        System.out.println("Harga "+ daftarmenu[4]+ " : " + dataharga[4]);
        System.out.println("-----Silahkan Pesan---");


        //Tabel Pesanan
        String order1 = "Soto"; int jumlahpesan1 = 0;       
        String order2 = "Rawon"; int jumlahpesan2 = 0;
        String order3 = "Pecel"; int jumlahpesan3 = 0;
        String order4 = "Bakso"; int jumlahpesan4 = 0;
        String order5 = "Siaomay"; int jumlahpesan5 = 1;

        
        //Tes hitung harga total
        int total = 0;

      
        for (int i = 0; i < daftarmenu.length; i++) {
            if (order1.equals(daftarmenu[i])) {
                total = total + (dataharga[i] * jumlahpesan1);
            }

            if (order2.equals(daftarmenu[i])) {
                total = total + (dataharga[i] * jumlahpesan2);
            }
        
            if (order3.equals(daftarmenu[i])) {
                total = total + (dataharga[i] * jumlahpesan3);
            }

            if (order4.equals(daftarmenu[i])) {
                total = total + (dataharga[i] * jumlahpesan4);
            }

           if (order5.equals(daftarmenu[i])) {
                total = total + (dataharga[i] * jumlahpesan5);
            } 

        }
        System.out.println("Total Harga yang Harus Dibayar Order 2: "+ total);
    
    
    }
}