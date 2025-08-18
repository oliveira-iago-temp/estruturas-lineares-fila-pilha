package src;

public class Pilha {
    private ExemploObjeto[] elementos;

    public Pilha() {
        elementos = new ExemploObjeto[0];
    }

    public void adicionar(ExemploObjeto elemento) {
        // Cria um array maior
        ExemploObjeto[] novo = new ExemploObjeto[elementos.length + 1];
        // Copia elementos existentes
        for (int i = 0; i < elementos.length; i++) {
            novo[i] = elementos[i];
        }
        // Adiciona o novo elemento no topo
        novo[elementos.length] = elemento;
        elementos = novo;
    }

    public ExemploObjeto remover() {
        if (elementos.length == 0) {
            System.out.println("Pilha vazia!");
            return null;
        }
        ExemploObjeto removido = elementos[elementos.length - 1];
        // Cria array menor sem o elemento removido
        ExemploObjeto[] novo = new ExemploObjeto[elementos.length - 1];
        for (int i = 0; i < novo.length; i++) {
            novo[i] = elementos[i];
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
