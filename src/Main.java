import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        double boy;
        int kilo;

        Scanner input= new Scanner(System.in);

        System.out.print("Lütfen boyunuzu (metre cinsinden) giriniz:");
        boy=input.nextDouble();

        System.out.print("Lütfen Kilonuzu giriniz:");
        kilo=input.nextInt();

        double index= kilo / (boy * boy);
        System.out.println("Vücut kitle indeksiniz:" +index);

    }
}