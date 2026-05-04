import java.util.*;

public class Main {

    public static void main(String[] args) {

        int[] tailles = {100, 1000, 10000};

        System.out.println("=== Hauteur d’un BST non équilibré ===\n");

        System.out.printf("%-8s | %-22s | %-22s%n",
                "n", "h (insertions triées)", "h (aléatoires, seed=42)");

        System.out.println("-------------------------------------------------------------");

        for (int n : tailles) {
            int hTrie = hauteurInsertionsTriees(n);
            int hAleat = hauteurInsertionsAleatoires(n, 42);

            System.out.printf("%-8d | %-22d | %-22d%n", n, hTrie, hAleat);
        }

        System.out.println();

        System.out.println("Prédictions théoriques :");
        System.out.println("- Insertions triées : h = n - 1 (pire cas)");
        System.out.println("- Insertions aléatoires : h ~ 2.99 * ln(n)");

        System.out.println("\nValeurs prédites pour les aléatoires :");

        for (int n : tailles) {
            System.out.printf("n = %-6d -> ~ %.1f%n", n, 2.99 * Math.log(n));
        }
    }

    static int hauteurInsertionsTriees(int n) {
        SimpleBST<Integer, Integer> t = new SimpleBST<>();

        for (int i = 1; i <= n; i++) {
            t.put(i, i);
        }

        return t.height();
    }

    static int hauteurInsertionsAleatoires(int n, long seed) {
        List<Integer> cles = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            cles.add(i);
        }

        Collections.shuffle(cles, new Random(seed));

        SimpleBST<Integer, Integer> t = new SimpleBST<>();

        for (int k : cles) {
            t.put(k, k);
        }

        return t.height();
    }
}