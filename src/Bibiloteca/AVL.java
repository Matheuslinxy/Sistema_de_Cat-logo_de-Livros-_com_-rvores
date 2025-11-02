package Bibiloteca;

import java.util.LinkedList;
import java.util.Queue;

    public class AVL {
        public AVLNode root;
        public Stats stats = new Stats();

        private int height(AVLNode n) { return n == null ? 0 : n.height; }
        private int max(int a, int b) { return a > b ? a : b; }

        public void insert(Book b) {
            long t0 = System.nanoTime();
            root = insertRec(root, b);
            long t1 = System.nanoTime();
            stats.addTime(t1 - t0);
        }

        private AVLNode insertRec(AVLNode node, Book b) {
            stats.inserts++;
            if (node == null) return new AVLNode(b);
            stats.comps++;
            if (b.id < node.book.id) node.left = insertRec(node.left, b);
            else if (b.id > node.book.id) node.right = insertRec(node.right, b);
            else { node.book = b; return node; }

            node.height = 1 + max(height(node.left), height(node.right));
            int balance = getBalance(node);

            // LL
            if (balance > 1 && b.id < node.left.book.id) return rightRotate(node);
            // RR
            if (balance < -1 && b.id > node.right.book.id) return leftRotate(node);
            // LR
            if (balance > 1 && b.id > node.left.book.id) {
                node.left = leftRotate(node.left);
                return rightRotate(node);
            }
            // RL
            if (balance < -1 && b.id < node.right.book.id) {
                node.right = rightRotate(node.right);
                return leftRotate(node);
            }
            return node;
        }

        private AVLNode rightRotate(AVLNode y) {
            stats.rotations++;
            AVLNode x = y.left;
            AVLNode T2 = x.right;
            x.right = y;
            y.left = T2;
            y.height = 1 + max(height(y.left), height(y.right));
            x.height = 1 + max(height(x.left), height(x.right));
            return x;
        }

        private AVLNode leftRotate(AVLNode x) {
            stats.rotations++;
            AVLNode y = x.right;
            AVLNode T2 = y.left;
            y.left = x;
            x.right = T2;
            x.height = 1 + max(height(x.left), height(x.right));
            y.height = 1 + max(height(y.left), height(y.right));
            return y;
        }

        private int getBalance(AVLNode n) {
            return n == null ? 0 : height(n.left) - height(n.right);
        }

        public AVLNode search(int id) {
            long t0 = System.nanoTime();
            AVLNode r = searchRec(root, id);
            long t1 = System.nanoTime();
            stats.addTime(t1 - t0);
            return r;
        }

        private AVLNode searchRec(AVLNode node, int id) {
            stats.searches++;
            while (node != null) {
                stats.comps++;
                if (id == node.book.id) return node;
                if (id < node.book.id) node = node.left;
                else node = node.right;
            }
            return null;
        }

        public void remove(int id) {
            long t0 = System.nanoTime();
            root = removeRec(root, id);
            long t1 = System.nanoTime();
            stats.addTime(t1 - t0);
        }

        private AVLNode removeRec(AVLNode node, int id) {
            if (node == null) return null;
            stats.deletes++;
            stats.comps++;
            if (id < node.book.id) node.left = removeRec(node.left, id);
            else if (id > node.book.id) node.right = removeRec(node.right, id);
            else {
                // encontrado
                if (node.left == null || node.right == null) {
                    AVLNode temp = node.left != null ? node.left : node.right;
                    if (temp == null) { // sem filhos
                        node = null;
                        return null;
                    } else {
                        node = temp;
                    }
                } else {
                    // dois filhos: pegar sucessor
                    AVLNode succ = minValueNode(node.right);
                    node.book = succ.book;
                    node.right = removeRec(node.right, succ.book.id);
                }
            }

            if (node == null) return null;

            node.height = 1 + max(height(node.left), height(node.right));
            int balance = getBalance(node);

            // balancear
            if (balance > 1 && getBalance(node.left) >= 0) return rightRotate(node);
            if (balance > 1 && getBalance(node.left) < 0) {
                node.left = leftRotate(node.left);
                return rightRotate(node);
            }
            if (balance < -1 && getBalance(node.right) <= 0) return leftRotate(node);
            if (balance < -1 && getBalance(node.right) > 0) {
                node.right = rightRotate(node.right);
                return leftRotate(node);
            }
            return node;
        }

        private AVLNode minValueNode(AVLNode node) {
            AVLNode cur = node;
            while (cur.left != null) cur = cur.left;
            return cur;
        }

        /* Traversals */
        public void inorder() { inorderRec(root); }
        private void inorderRec(AVLNode n) {
            if (n == null) return;
            inorderRec(n.left);
            System.out.println(n.book);
            inorderRec(n.right);
        }

        public void preorder() { preorderRec(root); }
        private void preorderRec(AVLNode n) {
            if (n == null) return;
            System.out.println(n.book);
            preorderRec(n.left);
            preorderRec(n.right);
        }

        public void postorder() { postorderRec(root); }
        private void postorderRec(AVLNode n) {
            if (n == null) return;
            postorderRec(n.left);
            postorderRec(n.right);
            System.out.println(n.book);
        }

        public void levelOrder() {
            if (root == null) return;
            Queue<AVLNode> q = new LinkedList<>();
            q.add(root);
            while (!q.isEmpty()) {
                AVLNode cur = q.poll();
                System.out.println(cur.book);
                if (cur.left != null) q.add(cur.left);
                if (cur.right != null) q.add(cur.right);
            }
        }

        public void free() {
            root = null;
            stats.reset();
        }
    }

