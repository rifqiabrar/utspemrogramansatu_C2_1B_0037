import java.util.Scanner;

public class uts {
    public static void main(String[] args) {
        Scanner ns = new Scanner(System.in);
        
        System.out.println("Proyek yang selesai");
        Double Pselesai = ns.nextDouble();

        System.out.println("Tarif perproyek");
        Double Tproyek = ns.nextDouble();

        System.out.println("Bonus revisi");
        Double Bonus = ns.nextDouble();

        System.out.println("Biaya langganan apk desain");
        Double Biayalangganan = ns.nextDouble();

        System.out.println("Biaya internet");
        Double Binternet = ns.nextDouble();

        System.out.println("Potongan platform");
        Double platform = ns.nextDouble();

        Double Potongan = platform * 0.12;

        Double PendapatanBersih = platform;
        PendapatanBersih = platform + Bonus;

        
    }

}
