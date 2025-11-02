package Bibiloteca;

import java.util.LinkedList;
import java.util.Queue;

    public class BST {
        public BSTNode root;
        public Stats stats = new Stats();

        public void insert(Book b) {
            long t0 = System.nanoTime();
            root = insertRec(root, b);
            long t1 = System.nanoTime();
            stats.addTime(t1 - t0);
        }

        private BSTNode insertRec(BSTNode node, Book b) {
            stats.inserts++;
            if (node == null) return new BSTNode(b);
            stats.comps++;
            if (b.id < node.book.id) node.left = insertRec(node.left, b);
            else if (b.id > node.book.id) node.right = insertRec(node.right, b);
            else node.book = b; // sobrescrever
            return node;
        }

        public BSTNode search(int id) {
            long t0 = System.nanoTime();
            BSTNode r = searchRec(root, id);
            long t1 = System.nanoTime();
            stats.addTime(t1 - t0);
            return r;
        }

        private BSTNode searchRec(BSTNode node, int id) {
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

        private BSTNode removeRec(BSTNode node, int id) {
            if (node == null) return null;
            stats.deletes++;
            stats.comps++;
            if (id < node.book.id) node.left = removeRec(node.left, id);
            else if (id > node.book.id) node.right = removeRec(node.right, id);
            else {
                // encontrado
                if (node.left == null) return node.right;
                else if (node.right == null) return node.left;
                // dois filhos
                BSTNode succ = minValueNode(node.right);
                node.book = succ.book;
                node.right = removeRec(node.right, succ.book.id);
            }
            return node;
        }

        private BSTNode minValueNode(BSTNode node) {
            BSTNode cur = node;
            while (cur != null && cur.left != null) cur = cur.left;
            return cur;
        }

        /* Traversals */
        public void preorder() { preorderRec(root); }
        private void preorderRec(BSTNode n) {
            if (n == null) return;
            System.out.println(n.book);
            preorderRec(n.left);
            preorderRec(n.right);
        }

        public void inorder() { inorderRec(root); }
        private void inorderRec(BSTNode n) {
            if (n == null) return;
            inorderRec(n.left);
            System.out.println(n.book);
            inorderRec(n.right);
        }

        public void postorder() { postorderRec(root); }
        private void postorderRec(BSTNode n) {
            if (n == null) return;
            postorderRec(n.left);
            postorderRec(n.right);
            System.out.println(n.book);
        }

        public void levelOrder() {
            if (root == null) return;
            Queue<BSTNode> q = new LinkedList<>();
            q.add(root);
            while (!q.isEmpty()) {
                BSTNode cur = q.poll();
                System.out.println(cur.book);
                if (cur.left != null) q.add(cur.left);
                if (cur.right != null) q.add(cur.right);
            }
        }

        public void free() {
            root = null; // GC cuida do resto
            stats.reset();
        }
    }


