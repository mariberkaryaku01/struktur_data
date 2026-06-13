public class Customstack {
    //membuat pengenal
    private int[] arr;
    private int top;

    // ini untuk mengaktifkan pencabangan waktu input stack
    public boolean isFull() {
        return top == arr.length - 1;
    }


    // ini untuk cek dan setting kondisi
    public Customstack(int size){
        arr = new int[size];    // Array tempat menampung data
        
        top =-1;                // cek posisi awal
    }

    // ini metode memasukkan data : kalau penuh warning, kalau tidak tambah data
    public void push(int nilai) {
        if (isFull()) {
            System.out.println("stack penuh");
            return;
        }
        arr[++top] = nilai;
        System.out.println("Nilai : "+nilai + " telah dimasukan ke stack");
    }

    // ini untuk menampilkan isi stack yang sudah masuk
    public void tampilkan1() {
        System.out.print("Isi Stack ke 1 saat ini: ");
        for (int i = 0; i <= top; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    public void tampilkan2() {
        System.out.print(" dibandingkan dengan Isi Stack ke 2 saat ini: ");
        for (int i = 0; i <= top; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    //boolean untuk mengaktifkan kode pembandingan stack 1 dan stack 2
    public boolean equal(Customstack arr2) { //arr2 adalah stack yang ke 2
        // Cek jika ukuran top berbeda // menggunakan this.top artinya membaca data paling atas
        if (this.top != arr2.top) {
            return false;
        }
        // Cek kalau ada elememen yang berbeda
        for (int i = 0; i <= top; i++) {
            if (this.arr[i] != arr2.arr[i]) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        // ini untuk memasukan isi stack ada 2 tumpukkan
        Customstack stackke1 = new Customstack(10); // set ukuran stack
        Customstack stackke2 = new Customstack(10);

        // Kode untuk mengisi stack ke 2
        stackke1.push(10);
        stackke1.push(20);
        stackke1.push(30);
        stackke1.push(40);

        // Kode untuk mengisi stack ke 2
        stackke2.push(10);
        stackke2.push(20);
        stackke2.push(30);
        stackke2.push(40);


        // Kode untuk menampilkan hasil
        stackke1.tampilkan1();
        stackke1.tampilkan2();
    

        // kode untuk menampilkan hasil perbandingan
        if (stackke1.equal(stackke2)) {
            System.out.println("Hasil: Stack ke 1 dan ke 2 sama.");
        } else {
            System.out.println("Hasil: Stack ke 1 dan ke 2 beda.");
        }
    
    }


}