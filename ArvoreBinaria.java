import java.util.ArrayList;
import java.util.List;

public class ArvoreBinaria<E extends Comparable<E>> {
    protected TreeNode<E> root;
    protected int size = 0;

    public ArvoreBinaria() {
    }

    // Inserir um novo elemento na Árvore Binária de Busca
    public boolean insert(E e) {
        if (root == null) {
            root = new TreeNode<>(e);
        } else {
            TreeNode<E> parent = null;
            TreeNode<E> current = root;
            while (current != null) {
                int cmp = e.compareTo(current.element);
                if (cmp < 0) {
                    parent = current;
                    current = current.left;
                } else if (cmp > 0) {
                    parent = current;
                    current = current.right;
                } else {
                    return false; // Elemento duplicado (mesmo ID) não é inserido
                }
            }
            if (e.compareTo(parent.element) < 0) {
                parent.left = new TreeNode<>(e);
            } else {
                parent.right = new TreeNode<>(e);
            }
        }
        size++;
        return true;
    }

    // Pesquisa na Árvore (baseado na Aula 21)
    public E search(E e) {
        TreeNode<E> current = root;
        while (current != null) {
            int cmp = e.compareTo(current.element);
            if (cmp < 0) {
                current = current.left;
            } else if (cmp > 0) {
                current = current.right;
            } else {
                return current.element; // Encontrado!
            }
        }
        return null; // Não está na árvore
    }

    // Remoção na Árvore usando Predecessor (exatamente como na Aula 21)
    public boolean delete(E e) {
        TreeNode<E> parent = null;
        TreeNode<E> current = root;
        while (current != null) {
            int cmp = e.compareTo(current.element);
            if (cmp < 0) {
                parent = current;
                current = current.left;
            } else if (cmp > 0) {
                parent = current;
                current = current.right;
            } else {
                break; // Elemento encontrado e apontado por 'current'
            }
        }

        if (current == null) {
            return false; // Elemento não existe na árvore
        }

        // Caso 1: O nodo não possui filho à esquerda
        if (current.left == null) {
            if (parent == null) {
                root = current.right;
            } else {
                if (e.compareTo(parent.element) < 0) {
                    parent.left = current.right;
                } else {
                    parent.right = current.right;
                }
            }
        } 
        // Caso 2 e 3: O nodo possui filho à esquerda (usa o predecessor)
        else {
            TreeNode<E> parentOfRightMost = current;
            TreeNode<E> rightMost = current.left;

            while (rightMost.right != null) {
                parentOfRightMost = rightMost;
                rightMost = rightMost.right;
            }

            current.element = rightMost.element;

            if (parentOfRightMost.right == rightMost) {
                parentOfRightMost.right = rightMost.left;
            } else {
                parentOfRightMost.left = rightMost.left;
            }
        }

        size--;
        return true;
    }

    // Percurso In-ordem: exibe os elementos em ordem crescente de ID
    public void inorder() {
        if (root == null) {
            System.out.println("Não há jogos cadastrados no momento.");
            return;
        }
        inorder(root);
    }

    protected void inorder(TreeNode<E> root) {
        if (root == null) return;
        inorder(root.left);
        System.out.println(root.element);
        inorder(root.right);
    }

    // Método auxiliar para extrair todos os itens da árvore para uma Lista
    // (Necessário para aplicar o Quick Sort no Passo 3)
    public List<E> paraLista() {
        List<E> lista = new ArrayList<>();
        preencherListaInorder(root, lista);
        return lista;
    }

    private void preencherListaInorder(TreeNode<E> node, List<E> lista) {
        if (node == null) return;
        preencherListaInorder(node.left, lista);
        lista.add(node.element);
        preencherListaInorder(node.right, lista);
    }

    public int getSize() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }
}