import java.util.ArrayList;
import java.util.List;

public class ArvoreBinaria<E extends Comparable<E>> {
    protected TreeNode<E> root;
    protected int size = 0;

    public ArvoreBinaria() {
    }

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
                    return false;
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

    public E search(E e) {
        TreeNode<E> current = root;
        while (current != null) {
            int cmp = e.compareTo(current.element);
            if (cmp < 0) {
                current = current.left;
            } else if (cmp > 0) {
                current = current.right;
            } else {
                return current.element;
            }
        }
        return null;
    }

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
                break;
            }
        }

        if (current == null) {
            return false;
        }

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
