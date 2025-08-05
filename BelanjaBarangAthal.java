import java.util.Scanner;

public class BelanjaBarangAthal {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("Masukkan Nama Barang 1: ");
        String Barang = input.nextLine();
        System.out.println("Masukkan Harga Barang 1: ");
        Double Harga = input.nextDouble();
        
        System.out.println("Masukkan Nama Barang 2: ");
        String Barang2 = input.next();
        System.out.println("Masukkan Harga Barang 2: ");
        Double Harga2 = input.nextDouble();
        
        System.out.println("Masukkan Nama Barang 3: ");
        String Barang3 = input.next();
        System.out.println("Masukkan Harga Barang 3: ");
        Double Harga3= input.nextDouble();

        System.out.println(" ============================= ");
        System.out.println("Barang yang di beli: "+Barang);
        System.out.println("Harga: "+Harga);
        System.out.println("----------------------------------");
        System.out.println("Barang yang di beli: "+Barang2);
        System.out.println("Harga: "+Harga2);
        System.out.println("---------------------------------");
        System.out.println("Barang yang di beli: "+Barang3);
        System.out.println("Harga: "+Harga3);


        
        


        
      
    }
}