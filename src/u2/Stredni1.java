package u2;

import java.util.ArrayList;
import java.util.Arrays;

public class Stredni1 {

    public static void main(String[] args) {

        ArrayList<String> seznam1 = new ArrayList<>(
                Arrays.asList(" Růže ", null, " ", "Vlčí mák", "Kosatec")
        );
        System.out.println(finalistky(seznam1));

        ArrayList<String> seznam2 = new ArrayList<>(
                Arrays.asList(null, "   ", "  Slunečnice  ", "")
        );
        System.out.println(finalistky(seznam2));


        ArrayList<String> seznam3 = new ArrayList<>(
                Arrays.asList(null, "   ", "")
        );
        System.out.println(finalistky(seznam3));
        System.out.println(finalistky(null));
    }

    public static String finalistky(ArrayList<String> kvety) {
        if (kvety == null) {
            return "Finalistky: nikdo";
        }

        StringBuilder sb = new StringBuilder("Finalistky: ");
        boolean prvniPridana = false;

        for (String kvet : kvety) {
            if (kvet == null) {
                continue;
            }

            String ocisteny = kvet.strip();
            if (ocisteny.isEmpty()) {
                continue;
            }

            if (prvniPridana) {
                sb.append(", ");
            }
            sb.append(ocisteny);
            prvniPridana = true;
        }

        if (!prvniPridana) {
            return "Finalistky: nikdo";
        }

        return sb.toString();
    }
}

