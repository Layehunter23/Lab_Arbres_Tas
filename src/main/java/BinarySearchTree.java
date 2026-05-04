public interface BinarySearchTree<K extends Comparable<K>, V> {

    /**
     * Insère la paire (clé, valeur).
     * Si la clé existe déjà, remplace la valeur.
     */
    void put(K cle, V valeur);

    /**
     * Retourne la valeur associée à la clé,
     * ou null si absente.
     */
    V get(K cle);

    /**
     * Teste l’appartenance de la clé.
     */
    boolean contains(K cle);

    /**
     * Nombre de clés stockées.
     */
    int size();

    /**
     * Hauteur :
     * arbre vide = -1, feuille = 0.
     */
    int height();
}