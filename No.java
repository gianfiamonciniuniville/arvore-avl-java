public class No {
    public int valor;
    public No esquerdo;
    public No direito;
    public int altura;

    public No(int valor) {
        this.valor = valor;
        this.esquerdo = null;
        this.direito = null;
        this.altura = 1;
    }
}