package u1;

import java.util.Scanner;

public class Jednoduche1 {
    static void main() {
        Scanner sc = new Scanner(System.in);

        String kvetina1 = "Sedmikráska";
        int draha1 = 4;
        int body1 = 12;
        vypisHlaseni(kvetina1, draha1, body1);

        String kvetina2 = "Vlčí mák";
        int draha2 = 1;
        int body2 = 0;
        vypisHlaseni(kvetina2, draha2, body2);
    }
    public static void vypisHlaseni(String kvetina, int draha, int body) {
        StringBuilder hlaseni = new StringBuilder();

        hlaseni.append("Dráha ").append(draha).append(" | ").append(kvetina).append("  |  ").append(body).append(" bodů.");

        System.out.println(hlaseni.toString());
    }
}