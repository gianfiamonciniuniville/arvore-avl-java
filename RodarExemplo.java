public class RodarExemplo {

    // =========================================================
    // Impressão visual da árvore no console
    // =========================================================

    static void imprimirArvore(No no, String prefixo, boolean ehDireito) {
        if (no == null)
            return;
        System.out.println(prefixo + (ehDireito ? "└── " : "├── ") + no.valor
                + "  (h=" + no.altura + ", fb=" + fb(no) + ")");
        String novoPrefixo = prefixo + (ehDireito ? "    " : "│   ");
        if (no.esquerdo != null || no.direito != null) {
            imprimirArvore(no.esquerdo, novoPrefixo, false);
            imprimirArvore(no.direito, novoPrefixo, true);
        }
    }

    static int fb(No no) {
        if (no == null)
            return 0;
        return altura(no.esquerdo) - altura(no.direito);
    }

    static int altura(No no) {
        return no == null ? 0 : no.altura;
    }

    static void mostrarArvore(Arvore avl) {
        if (avl.getRaiz() == null) {
            System.out.println("  (árvore vazia)");
        } else {
            imprimirArvore(avl.getRaiz(), "  ", true);
        }
        System.out.println();
    }

    static void inserirEMostrar(Arvore avl, int valor) {
        System.out.println("  >>> inserir(" + valor + ")");
        avl.inserir(valor);
        mostrarArvore(avl);
    }

    static void removerEMostrar(Arvore avl, int valor) {
        System.out.println("  >>> remover(" + valor + ")");
        avl.remover(valor);
        mostrarArvore(avl);
    }

    static void titulo(String txt) {
        System.out.println("\n" + "=".repeat(55));
        System.out.println("  " + txt);
        System.out.println("=".repeat(55));
    }

    static void subtitulo(String txt) {
        System.out.println("\n── " + txt);
        System.out.println();
    }

    // =========================================================
    // main
    // =========================================================

    public static void main(String[] args) {

        // ─────────────────────────────────────────────────────
        // EXEMPLO 1 — Rotação Simples à Direita (LL)
        // ─────────────────────────────────────────────────────
        titulo("EXEMPLO 1 — Rotação Simples à Direita (Caso LL)");
        System.out.println("  Inserção: 30 → 20 → 10");
        System.out.println("  Ao inserir 10, o nó 30 fica com fb=+2 (desbalanceado).");
        System.out.println("  Solução: rotação simples à DIREITA em 30.\n");

        Arvore ex1 = new Arvore();
        inserirEMostrar(ex1, 30);
        inserirEMostrar(ex1, 20);
        inserirEMostrar(ex1, 10); // <-- dispara rotação direita

        // ─────────────────────────────────────────────────────
        // EXEMPLO 2 — Rotação Simples à Esquerda (RR)
        // ─────────────────────────────────────────────────────
        titulo("EXEMPLO 2 — Rotação Simples à Esquerda (Caso RR)");
        System.out.println("  Inserção: 10 → 20 → 30");
        System.out.println("  Ao inserir 30, o nó 10 fica com fb=-2 (desbalanceado).");
        System.out.println("  Solução: rotação simples à ESQUERDA em 10.\n");

        Arvore ex2 = new Arvore();
        inserirEMostrar(ex2, 10);
        inserirEMostrar(ex2, 20);
        inserirEMostrar(ex2, 30); // <-- dispara rotação esquerda

        // ─────────────────────────────────────────────────────
        // EXEMPLO 3 — Rotação Dupla Esquerda-Direita (LR)
        // ─────────────────────────────────────────────────────
        titulo("EXEMPLO 3 — Rotação Dupla Esquerda-Direita (Caso LR)");
        System.out.println("  Inserção: 30 → 10 → 20");
        System.out.println("  Ao inserir 20, o nó 30 fica com fb=+2,");
        System.out.println("  mas o filho esquerdo (10) tem fb=-1.");
        System.out.println("  Solução: rotação à ESQUERDA em 10, depois à DIREITA em 30.\n");

        Arvore ex3 = new Arvore();
        inserirEMostrar(ex3, 30);
        inserirEMostrar(ex3, 10);
        inserirEMostrar(ex3, 20); // <-- dispara rotação dupla LR

        // ─────────────────────────────────────────────────────
        // EXEMPLO 4 — Rotação Dupla Direita-Esquerda (RL)
        // ─────────────────────────────────────────────────────
        titulo("EXEMPLO 4 — Rotação Dupla Direita-Esquerda (Caso RL)");
        System.out.println("  Inserção: 10 → 30 → 20");
        System.out.println("  Ao inserir 20, o nó 10 fica com fb=-2,");
        System.out.println("  mas o filho direito (30) tem fb=+1.");
        System.out.println("  Solução: rotação à DIREITA em 30, depois à ESQUERDA em 10.\n");

        Arvore ex4 = new Arvore();
        inserirEMostrar(ex4, 10);
        inserirEMostrar(ex4, 30);
        inserirEMostrar(ex4, 20); // <-- dispara rotação dupla RL

        // ─────────────────────────────────────────────────────
        // EXEMPLO 5 — Sequência do Slide: 40,20,60,10,30,25
        // ─────────────────────────────────────────────────────
        titulo("EXEMPLO 5 — Sequência do Slide (Seq1)");
        System.out.println("  Inserção: 40 → 20 → 60 → 10 → 30 → 25");
        System.out.println("  Ao inserir 25, ocorre rotação dupla LR.");
        System.out.println("  Resultado esperado: raiz=30, esq=20, dir=40\n");

        Arvore ex5 = new Arvore();
        for (int v : new int[] { 40, 20, 60, 10, 30, 25 }) {
            inserirEMostrar(ex5, v);
        }

        // ─────────────────────────────────────────────────────
        // EXEMPLO 6 — Sequência do Slide: 60,40,80,35,50,90,20,38,37
        // ─────────────────────────────────────────────────────
        titulo("EXEMPLO 6 — Sequência do Slide (Seq2)");
        System.out.println("  Inserção: 60 → 40 → 80 → 35 → 50 → 90 → 20 → 38 → 37");
        System.out.println("  Ao inserir 37, ocorre rotação dupla RL em 40.");
        System.out.println("  Resultado esperado: raiz=60, 60.esq=38\n");

        Arvore ex6 = new Arvore();
        for (int v : new int[] { 60, 40, 80, 35, 50, 90, 20, 38, 37 }) {
            inserirEMostrar(ex6, v);
        }

        // ─────────────────────────────────────────────────────
        // EXEMPLO 7 — Sequência do Slide: 30,20,10,25,40,50,5,35,45
        // ─────────────────────────────────────────────────────
        titulo("EXEMPLO 7 — Sequência do Slide (Seq3)");
        System.out.println("  Inserção: 30 → 20 → 10 → 25 → 40 → 50 → 5 → 35 → 45");
        System.out.println("  Resultado esperado: raiz=30, 40.dir=50, 50.esq=45\n");

        Arvore ex7 = new Arvore();
        for (int v : new int[] { 30, 20, 10, 25, 40, 50, 5, 35, 45 }) {
            inserirEMostrar(ex7, v);
        }

        // ─────────────────────────────────────────────────────
        // EXEMPLO 8 — Remoção com rebalanceamento
        // ─────────────────────────────────────────────────────
        titulo("EXEMPLO 8 — Remoção com Rebalanceamento");
        System.out.println("  Parte da Seq3 e remove alguns nós.\n");

        Arvore ex8 = new Arvore();
        for (int v : new int[] { 30, 20, 10, 25, 40, 50, 5, 35, 45 })
            ex8.inserir(v);

        System.out.println("  Estado inicial:");
        mostrarArvore(ex8);

        removerEMostrar(ex8, 5);
        removerEMostrar(ex8, 25);
        removerEMostrar(ex8, 50);
        removerEMostrar(ex8, 30); // remoção da raiz

        // ─────────────────────────────────────────────────────
        // EXEMPLO 9 — Sequência crescente (estresse)
        // ─────────────────────────────────────────────────────
        titulo("EXEMPLO 9 — Inserção Crescente 1..10 (sem AVL seria degenerada)");
        System.out.println("  Uma BST simples viraria uma lista ligada.");
        System.out.println("  A AVL mantém a altura logarítmica.\n");

        Arvore ex9 = new Arvore();
        for (int i = 1; i <= 10; i++) {
            inserirEMostrar(ex9, i);
        }
        System.out.println("  Altura final: " + altura(ex9.getRaiz())
                + "  (máximo esperado para 10 nós: 4)");
    }
}
