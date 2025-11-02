package Bibiloteca;

    public class AVLNode {
        public Book book;
        public AVLNode left, right;
        public int height;

        public AVLNode(Book b) {
            this.book = b;
            this.height = 1;
        }
    }


