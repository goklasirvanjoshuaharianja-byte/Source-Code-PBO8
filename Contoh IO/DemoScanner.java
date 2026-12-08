import java.util.Scanner;

public class DemoScanner {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nama anda : ");
        String nama = input.nextLine();

        System.out.print("Masukkan umur anda : ");
        int umur = input.nextInt();

        System.out.println("Nama : " + nama);
        System.out.println("Umur : " + umur);
    }
}