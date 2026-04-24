public class Arvore {

    private No raiz;

    public Arvore() {
        this.raiz = null;
    }

    private int altura(No no) {
        if (no == null)
            return 0;
        return no.altura;
    }

    private void atualizarAltura(No no) {
        no.altura = 1 + Math.max(altura(no.esquerdo), altura(no.direito));
    }

    private int fatorBalanceamento(No no) {
        if (no == null)
            return 0;
        return altura(no.esquerdo) - altura(no.direito);
    }

    private No rotacaoDireita(No y) {
        No x = y.esquerdo;
        No T2 = x.direito;

        x.direito = y;
        y.esquerdo = T2;

        atualizarAltura(y);
        atualizarAltura(x);

        return x;
    }

    private No rotacaoEsquerda(No x) {
        No y = x.direito;
        No T2 = y.esquerdo;

        y.esquerdo = x;
        x.direito = T2;

        atualizarAltura(x);
        atualizarAltura(y);

        return y;
    }

    private No balancear(No no) {
        atualizarAltura(no);
        int fb = fatorBalanceamento(no);

        if (fb > 1 && fatorBalanceamento(no.esquerdo) >= 0) {
            return rotacaoDireita(no);
        }

        if (fb > 1 && fatorBalanceamento(no.esquerdo) < 0) {
            no.esquerdo = rotacaoEsquerda(no.esquerdo);
            return rotacaoDireita(no);
        }

        if (fb < -1 && fatorBalanceamento(no.direito) <= 0) {
            return rotacaoEsquerda(no);
        }

        if (fb < -1 && fatorBalanceamento(no.direito) > 0) {
            no.direito = rotacaoDireita(no.direito);
            return rotacaoEsquerda(no);
        }

        return no;
    }

    public void inserir(int valor) {
        raiz = inserir(raiz, valor);
    }

    private No inserir(No no, int valor) {
        if (no == null)
            return new No(valor);

        if (valor < no.valor) {
            no.esquerdo = inserir(no.esquerdo, valor);
        } else if (valor > no.valor) {
            no.direito = inserir(no.direito, valor);
        } else {
            return no;
        }

        return balancear(no);
    }

    public void remover(int valor) {
        raiz = remover(raiz, valor);
    }

    private No remover(No no, int valor) {
        if (no == null)
            return null;

        if (valor < no.valor) {
            no.esquerdo = remover(no.esquerdo, valor);
        } else if (valor > no.valor) {
            no.direito = remover(no.direito, valor);
        } else {
            if (no.esquerdo == null || no.direito == null) {
                No filho = (no.esquerdo != null) ? no.esquerdo : no.direito;
                no = filho;
            } else {
                No sucessor = minimo(no.direito);
                no.valor = sucessor.valor;
                no.direito = remover(no.direito, sucessor.valor);
            }
        }

        if (no == null)
            return null;

        return balancear(no);
    }

    private No minimo(No no) {
        No atual = no;
        while (atual.esquerdo != null) {
            atual = atual.esquerdo;
        }
        return atual;
    }

    public boolean buscar(int valor) {
        return buscar(raiz, valor) != null;
    }

    private No buscar(No no, int valor) {
        if (no == null)
            return null;
        if (valor == no.valor)
            return no;
        if (valor < no.valor)
            return buscar(no.esquerdo, valor);
        return buscar(no.direito, valor);
    }

    public No getRaiz() {
        return raiz;
    }

    public void imprimir() {
        if (raiz == null) {
            System.out.println("(arvore vazia)");
            return;
        }
        imprimir(raiz, "", true);
    }

    private void imprimir(No no, String prefixo, boolean ehEsquerdo) {
        if (no == null)
            return;
        String conector = ehEsquerdo ? "+-- " : "\\-- ";
        System.out.println(prefixo + conector + no.valor
                + "  (h=" + no.altura + ", fb=" + fatorBalanceamento(no) + ")");
        String novoPrefixo = prefixo + (ehEsquerdo ? "|   " : "    ");
        imprimir(no.esquerdo, novoPrefixo, true);
        imprimir(no.direito, novoPrefixo, false);
    }

    public void emOrdem() {
        System.out.print("Em-ordem: ");
        emOrdem(raiz);
        System.out.println();
    }

    private void emOrdem(No no) {
        if (no != null) {
            emOrdem(no.esquerdo);
            System.out.print(no.valor + " ");
            emOrdem(no.direito);
        }
    }

    public int altura() {
        return altura(raiz);
    }
}