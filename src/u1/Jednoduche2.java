package u1;

import java.util.Scanner;

public class Jednoduche2 {
    static void main() {
        Scanner sc = new Scanner(System.in);

        String veta1 = "Růže | Přihlášena";
        vypisVete(veta1);
    }
    public static void vypisVete(String veta1) {
        StringBuilder vypis = new StringBuilder();

        vypis.append(veta1);
        vypis.insert(0, "[FINÁLE] ");
        int indexOf = vypis.indexOf("Přihlášena");
        vypis.replace(indexOf, vypis.length(), "na startu");

        System.out.println(vypis.toString());
    }
}
