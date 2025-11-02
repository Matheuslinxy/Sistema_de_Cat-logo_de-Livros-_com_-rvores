package Principal;
import Bibiloteca.AVL;
import Bibiloteca.BST;
import Bibiloteca.Book;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.Scanner;

public class Main {
    static BST bst = new BST();
    static AVL avl = new AVL();

    public static void carregarArquivo(String nome, boolean carregarAmbos) {
        File f = new File(nome);
        if (!f.exists()) {
            System.out.println("Arquivo não encontrado: " + nome);
            return;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            int count = 0;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                // formato: id;title;author
                String[] parts = line.split(";", 3);
                if (parts.length < 3) continue;
                int id = Integer.parseInt(parts[0].trim());
                String title = parts[1].trim();
                String author = parts[2].trim();
                Book b = new Book(id, title, author);
                bst.insert(b);
                avl.insert(b);
                count++;
            }
            System.out.println("Carregados " + count + " livros de " + nome);
        } catch (Exception e) {
            System.out.println("Erro lendo arquivo: " + e.getMessage());
        }
    }

    public static void menu() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Escolha estrutura: 1 - BST | 2 - AVL | 3 - Comparar ambos");
        int modo = sc.nextInt(); sc.nextLine();

        int op;
        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1 - Inserir livro");
            System.out.println("2 - Buscar por ID");
            System.out.println("3 - Remover por ID");
            System.out.println("4 - Percursos (Pre, In, Post, Largura)");
            System.out.println("5 - Carregar de arquivo (livros.txt)");
            System.out.println("6 - Estatísticas (da(s) árvore(s))");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");
            op = sc.nextInt(); sc.nextLine();

            switch (op) {
                case 1 -> {
                    System.out.print("ID: "); int id = sc.nextInt(); sc.nextLine();
                    System.out.print("Título: "); String t = sc.nextLine();
                    System.out.print("Autor: "); String a = sc.nextLine();
                    Book b = new Book(id, t, a);
                    if (modo == 1) bst.insert(b);
                    else if (modo == 2) avl.insert(b);
                    else { bst.insert(b); avl.insert(b); }
                    System.out.println("Inserido.");
                }
                case 2 -> {
                    System.out.print("ID para buscar: "); int id = sc.nextInt(); sc.nextLine();
                    if (modo == 1) {
                        var r = bst.search(id);
                        System.out.println(r != null ? "Encontrado (BST): " + r.book : "Não encontrado (BST).");
                    } else if (modo == 2) {
                        var r = avl.search(id);
                        System.out.println(r != null ? "Encontrado (AVL): " + r.book : "Não encontrado (AVL).");
                    } else {
                        var r1 = bst.search(id);
                        var r2 = avl.search(id);
                        System.out.println(r1 != null ? "BST: " + r1.book : "BST: não encontrado.");
                        System.out.println(r2 != null ? "AVL: " + r2.book : "AVL: não encontrado.");
                    }
                }
                case 3 -> {
                    System.out.print("ID para remover: "); int id = sc.nextInt(); sc.nextLine();
                    if (modo == 1) bst.remove(id);
                    else if (modo == 2) avl.remove(id);
                    else { bst.remove(id); avl.remove(id); }
                    System.out.println("Remoção executada (se existia).");
                }
                case 4 -> {
                    System.out.println("Escolha percurso: 1-Pre 2-In 3-Post 4-Largura");
                    int p = sc.nextInt(); sc.nextLine();
                    if (modo == 1) {
                        switch (p) {
                            case 1 -> { System.out.println("--- BST Pre ---"); bst.preorder(); }
                            case 2 -> { System.out.println("--- BST In ---"); bst.inorder(); }
                            case 3 -> { System.out.println("--- BST Post ---"); bst.postorder(); }
                            case 4 -> { System.out.println("--- BST Level ---"); bst.levelOrder(); }
                        }
                    } else if (modo == 2) {
                        switch (p) {
                            case 1 -> { System.out.println("--- AVL Pre ---"); avl.preorder(); }
                            case 2 -> { System.out.println("--- AVL In ---"); avl.inorder(); }
                            case 3 -> { System.out.println("--- AVL Post ---"); avl.postorder(); }
                            case 4 -> { System.out.println("--- AVL Level ---"); avl.levelOrder(); }
                        }
                    } else {
                        switch (p) {
                            case 1 -> {
                                System.out.println("--- BST Pre ---"); bst.preorder();
                                System.out.println("--- AVL Pre ---"); avl.preorder();
                            }
                            case 2 -> {
                                System.out.println("--- BST In ---"); bst.inorder();
                                System.out.println("--- AVL In ---"); avl.inorder();
                            }
                            case 3 -> {
                                System.out.println("--- BST Post ---"); bst.postorder();
                                System.out.println("--- AVL Post ---"); avl.postorder();
                            }
                            case 4 -> {
                                System.out.println("--- BST Level ---"); bst.levelOrder();
                                System.out.println("--- AVL Level ---"); avl.levelOrder();
                            }
                        }
                    }
                }
                case 5 -> {
                    System.out.print("Nome do arquivo (ex: livros.txt): ");
                    String fname = sc.nextLine();
                    carregarArquivo(fname, modo != 1 && modo != 2);
                }
                case 6 -> {
                    if (modo == 1) {
                        System.out.println("BST stats:"); bst.stats.print();
                    } else if (modo == 2) {
                        System.out.println("AVL stats:"); avl.stats.print();
                    } else {
                        System.out.println("BST stats:"); bst.stats.print();
                        System.out.println("AVL stats:"); avl.stats.print();
                    }
                }
                case 0 -> System.out.println("Encerrando...");
                default -> System.out.println("Opção inválida.");
            }

            if (modo != 1) System.out.println("AVL rotações até agora: " + avl.stats.rotations);
        } while (op != 0);

        sc.close();
    }

    public static void main(String[] args) {
        // tenta carregar arquivo padrão se existir
        File f = new File("livros.txt");
        if (f.exists()) {
            System.out.println("Arquivo livros.txt detectado — carregando automaticamente.");
            carregarArquivo("livros.txt", true);
        }
        menu();
    }

}
