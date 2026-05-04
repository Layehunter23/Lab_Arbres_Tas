import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SimpleBSTTest {

    @Test
    void testPutGet() {
        SimpleBST<Integer, String> t = new SimpleBST<>();

        t.put(50, "Dakar");
        t.put(30, "Thies");
        t.put(70, "Saint-Louis");

        assertEquals("Dakar", t.get(50));
        assertEquals("Thies", t.get(30));
        assertEquals("Saint-Louis", t.get(70));
        assertNull(t.get(999));
    }

    @Test
    void testContainsEtSize() {
        SimpleBST<Integer, Integer> t = new SimpleBST<>();

        assertEquals(0, t.size());

        t.put(1, 10);
        t.put(2, 20);
        t.put(3, 30);

        assertEquals(3, t.size());
        assertTrue(t.contains(2));
        assertFalse(t.contains(4));
    }

    @Test
    void testRemplacementValeur() {
        SimpleBST<Integer, String> t = new SimpleBST<>();

        t.put(1, "ancien");
        t.put(1, "nouveau");

        assertEquals("nouveau", t.get(1));
        assertEquals(1, t.size(), "size ne doit pas augmenter lors d’un remplacement");
    }

    @Test
    void testHauteurEquilibree() {
        SimpleBST<Integer, Integer> t = new SimpleBST<>();

        int[] cles = {50, 30, 70, 20, 40, 60, 80};

        for (int k : cles) {
            t.put(k, k);
        }

        // arbre équilibré parfait → hauteur = 2
        assertEquals(2, t.height());
    }

    @Test
    void testForcerCasDegenere() {
        SimpleBST<Integer, Integer> t = new SimpleBST<>();

        int n = 10;

        for (int i = 1; i <= n; i++) {
            t.put(i, i);
        }

        // arbre dégénéré (liste chaînée)
        assertEquals(n - 1, t.height(),
            "Insertions triées doivent produire un arbre dégénéré");
    }
}