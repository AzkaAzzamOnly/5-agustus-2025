
import java.util.Scanner;

public class BelanjaBarangAzzam {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        System.out.println("Nama Barang");
        String namabarang = input.nextLine();
        System.out.println("Harga Barang");
        int hargabarang = input.nextInt();
        System.out.println("Nama Barang2");
        String namabarang2 = input.next();
        System.out.println("Harga Barang2");
        int hargabarang2 = input.nextInt();

        System.out.println("Barang "+namabarang);
        System.out.println("Harga "+hargabarang);
        System.out.println("Barang "+namabarang2);
        System.out.println("Harga "+hargabarang2);
    }
}
