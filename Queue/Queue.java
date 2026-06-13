public class Queue {
    private String [] data;
    private int palingdepan, palingbelakang;
    private int maksElement;
    public Queue(int ukuran){
        palingdepan =0;
        palingbelakang=0;
        maksElement = ukuran;
        data= new String[ukuran];
    }


    public void insert(String x) {
        if(palingbelakang==maksElement){
            System.out.println("Antrian Penuh");
            System.out.println(x+" Tidak Masuk dalam Antrian");

        } else {
            data[palingbelakang] = x;
            palingbelakang++;
        }
    }

    public String infopalingbelakang() {
        return data[palingbelakang-1];
        
    }

    public String infopalingdepan(){
        return data[palingdepan];
    }

    public String remove(){
        String d = data[palingdepan];
        data[palingdepan]=null;
        palingdepan++;
        return d;
    }


    public void infoQueue(){
        for(int i=0;i<data.length;i++){
            System.out.println(i + 1 +"."+ data[i]);
        }
    }

    public class Queuebank {
        public static void main(String[] args) {
            Queue antri = new Queue(5);

            antri.insert("Pisisi 1");
            antri.insert("Pisisi 2");
            antri.insert("Pisisi 3");
            antri.insert("Pisisi 4");
            antri.insert("Pisisi 5");
            antri.insert("Pisisi 6");

            antri.infoQueue();
            System.out.println(antri.infopalingbelakang());
            System.out.println(antri.infopalingdepan());
            System.out.println("-----------------------");
            System.out.println(antri.remove());
            System.out.println("-----------------------");
            System.out.println(antri.remove());
            System.out.println("-----------------------");
            System.out.println(antri.remove());
            antri.infoQueue();


        }
    }
}