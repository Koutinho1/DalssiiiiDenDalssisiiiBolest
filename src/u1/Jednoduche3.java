package u1;

public class Jednoduche3 {
    static void main() {

        System.out.println(stupnice(4));
        System.out.println(stupnice(0));
        System.out.println(stupnice(10));
    }
    public static String stupnice(int body) {
        int platneBody = Math.max(0, Math.min(10, body));

        StringBuilder sb = new StringBuilder("[");

        for (int i = 0; i < 10; i++) {
            if (i < platneBody) {
                sb.append('#');
            } else {
                sb.append('.');
            }
        }

        return sb.append(']').toString();
    }
}
