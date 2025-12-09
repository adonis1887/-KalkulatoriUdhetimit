import java.util.Scanner;

public class KalkulatoriUdhetimit {
public static void main(String[] args) {
Scanner scanner = new Scanner(System.in);

    // Leximi i distancës
    System.out.print("Sheno distancen ne kilometra: ");
    double distanca = scanner.nextDouble();
    
    if (distanca <= 0) {
        System.out.println("Gabim: Distanca duhet të jetë me e madhe se 0!");
        scanner.close();
        return;
    }
    
    System.out.print("Sheno moshen: ");
    int mosha = scanner.nextInt();
    
    if (mosha <= 0) {
        System.out.println("Gabim: Mosha duhet të jete me e madhe se 0!");
        scanner.close();
        return;
    }
    
    System.out.println("Zgjedh tipin e udhetimit:");
    System.out.println("1. Urban");
    System.out.println("2. Nderurban");
    System.out.println("3. Internacional");
    System.out.print("Zgjedhja: ");
    int lloji = scanner.nextInt();
    
    if (lloji < 1 || lloji > 3) {
        System.out.println("Gabim: Lloji i udhetimit duhet të jete 1, 2 ose 3!");
        scanner.close();
        return;
    }
    
    String lloji_udhetimit = "";
    if (lloji == 1) {
        lloji_udhetimit = "Urban";
    } else if (lloji == 2) {
        lloji_udhetimit = "Nderurban";
    } else {
        lloji_udhetimit = "Internacional";
    }
    
    // Pyetja për kartën anëtarësie
    System.out.print("A ke karte anetaresie? (po/jo): ");
    String karte = scanner.next();
    
    // Llogaritja e çmimit bazë
    double cmimi_fillestare = distanca * 0.20;
    
    // Aplikimi i zbritjes sipas moshës
    double zbritja_moshe = 0;
    if (mosha < 12) {
        zbritja_moshe = 0.50; // 50% zbritje
    } else if (mosha >= 12 && mosha <= 24) {
        zbritja_moshe = 0.10; // 10% zbritje
    } else if (mosha > 65) {
        zbritja_moshe = 0.30; // 30% zbritje
    }
    
    double cmimi_pas_moshe = cmimi_fillestare * (1 - zbritja_moshe);
    
    double zbritja_totale = zbritja_moshe;
    double cmimi_perfundimtar = cmimi_pas_moshe;
    
    if (karte.equalsIgnoreCase("po")) {
        cmimi_perfundimtar = cmimi_pas_moshe * 0.85; // 15% zbritje shtesë
        zbritja_totale = 1 - ((1 - zbritja_moshe) * 0.85);
    }
    
    System.out.println("\n--- FATURA E UDHETIMIT ---");
    System.out.println("Distanca: " + distanca + " km");
    System.out.println("Lloji i udhetimit: " + lloji_udhetimit);
    System.out.println("Cmimi fillestar: " + String.format("%.1f", cmimi_fillestare) + " €");
    System.out.println("Zbritja totale: " + String.format("%.17f", zbritja_totale) + " €");
    System.out.println("Cmimi perfundimtar: " + String.format("%.1f", cmimi_perfundimtar) + " €");
    System.out.println("-----------------------------");
    
    scanner.close();
}

}