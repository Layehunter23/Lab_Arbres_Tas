public class SimpleBST<K extends Comparable<K>, V> implements BinarySearchTree<K, V> {

    /** Noeud interne de l’arbre. */
    private static class Node<K, V> {
        K cle;
        V valeur;
        Node<K, V> left, right;

        Node(K k, V v) {
            this.cle = k;
            this.valeur = v;
        }
    }

    private Node<K, V> root = null;
    private int size = 0;

    @Override
    public void put(K cle, V valeur) {
        if (cle == null)
            throw new IllegalArgumentException("clé null interdite");

        root = putRec(root, cle, valeur);
    }

    private Node<K, V> putRec(Node<K, V> n, K cle, V valeur) {
        if (n == null) {
            size++;
            return new Node<>(cle, valeur);
        }

        int cmp = cle.compareTo(n.cle);

        if (cmp < 0) {
            n.left = putRec(n.left, cle, valeur);
        } else if (cmp > 0) {
            n.right = putRec(n.right, cle, valeur);
        } else {
            n.valeur = valeur; // remplacement
        }

        return n;
    }

    @Override
    public V get(K cle) {
        if (cle == null) return null;

        Node<K, V> n = root;

        while (n != null) {
            int cmp = cle.compareTo(n.cle);

            if (cmp < 0) {
                n = n.left;
            } else if (cmp > 0) {
                n = n.right;
            } else {
                return n.valeur;
            }
        }

        return null;
    }

    @Override
    public boolean contains(K cle) {
        return get(cle) != null;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public int height() {
        return heightRec(root);
    }

    private int heightRec(Node<K, V> n) {
        if (n == null) return -1;
        return 1 + Math.max(heightRec(n.left), heightRec(n.right));
    }
}