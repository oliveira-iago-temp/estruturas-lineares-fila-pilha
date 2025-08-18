package src;

public class Fila {
    private ExemploObjeto[] elementos;

    public Fila() {
        elementos = new ExemploObjeto[0];
    }

    public void adicionar(ExemploObjeto elemento) {
        // Cria um array maior
        ExemploObjeto[] novo = new ExemploObjeto[elementos.length + 1];
        for (int i = 0; i < elementos.length; i++) {
            novo[i] = elementos[i];
        }
        novo[elementos.length] = elemento;
        elementos = novo;
    }

    public ExemploObjeto remover() {
        if (elementos.length == 0) {
            System.out.println("Fila vazia!");
            return null;
        }
        ExemploObjeto removido = elementos[0];
        // Cria array menor e desloca os elementos
        ExemploObjeto[] novo = new ExemploObjeto[elementos.length - 1];
        for (int i = 1; i < elementos.length; i++) {
            novo[i - 1] = elementos[i];
        }
        elementos = novo;
        return removido;
    }

    public void percorrer() {
        for (int i = 0; i < elementos.length; i++) {
            elementos[i].imprimir();
        }
    }
}
