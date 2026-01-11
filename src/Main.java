import Lezione.ElementoMultimediale;
import Lezione.Immagine;
import Lezione.Video;
import interfaccia.InterfacciaRiproducibile;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ElementoMultimediale[] elementi = new ElementoMultimediale[5];

        for (int i = 0; i < 5; i++) {
            System.out.println("Elemento " + (i + 1));
            System.out.println("1 = Audio, 2 = Video, 3 = Immagine");
            int tipo = sc.nextInt();
            sc.nextLine();

            System.out.print("Titolo: ");
            String titolo = sc.nextLine();

            if (tipo == 1) {
                System.out.print("Durata: ");
                int durata = sc.nextInt();
                System.out.print("Volume: ");
                int volume = sc.nextInt();
                elementi[i] = new ElementoMultimediale(titolo, durata, volume);

            } else if (tipo == 2) {
                System.out.print("Durata: ");
                int durata = sc.nextInt();
                System.out.print("Volume: ");
                int volume = sc.nextInt();
                System.out.print("Luminosità: ");
                int lum = sc.nextInt();
                elementi[i] = new Video(titolo, durata, volume, lum);

            } else if (tipo == 3) {
                System.out.print("Luminosità: ");
                int lum = sc.nextInt();
                elementi[i] = new Immagine(titolo, lum);
            }
        }

    }
}



