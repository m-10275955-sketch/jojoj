//Latihan PASARAYACERIA
import java.util.*;
public class namaAnda{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String namaPelanggan;
        int bilanganBarang;
        int kadarPoint = 3;
        int jumlahPoint;

        System.out.println("Masukkan nama pelanggan:");
        namaPelanggan = input.nextLine();

        
        do {
            System.out.println("Masukkan bilangan barang yang dibeli:");
            bilanganBarang = input.nextInt();

            if (bilanganBarang < 5) {
                System.out.println("Bilangan barang yang dibeli tidak boleh kurang daripada 5 barang");
                System.out.println("Masukkan semula bilangan barang yang dibeli oleh pelanggan:");
            }

        } while (bilanganBarang < 5);

        jumlahPoint = bilanganBarang * kadarPoint;

        System.out.println();
        System.out.println("Rumusan Jumlah Point bagi " + namaPelanggan);
        System.out.println("Bilangan barang yang dibeli oleh pelanggan di pasaraya Ceria  adalah sebanyak " + bilanganBarang);
        System.out.println("Jumlah Point adalah " + jumlahPoint);
    }
}
