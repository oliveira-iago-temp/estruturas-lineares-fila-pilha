package src;

public class Main {
    public static void main(String[] args) {
        System.out.println("\nTestando FILA (FIFO)");
        Fila fila = new Fila();
        fila.adicionar(new ExemploObjeto(1, "Elemento 1", 10));
        fila.adicionar(new ExemploObjeto(2, "Elemento 2", 15));
        fila.adicionar(new ExemploObjeto(3, "Elemento 3", 20));
        fila.percorrer();
        System.out.println("Removido um elemento da fila: " + fila.remover());
        fila.percorrer();

        System.out.println("\n-------------------");

        System.out.println("\nTestando PILHA (LIFO)");
        Pilha pilha = new Pilha();
        pilha.adicionar(new ExemploObjeto(4, "Elemento 4", 25));
        pilha.adicionar(new ExemploObjeto(5, "Elemento 5", 30));
        pilha.adicionar(new ExemploObjeto(6, "Elemento 6", 35));
        pilha.percorrer();
        System.out.println("Removido item da pilha: " + pilha.remover());
        pilha.percorrer();
    }
}
