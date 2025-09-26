import java.util.*;

public class PokerDeck {

    // Clase interna que representa una carta
    static class Card {
        private String palo;
        private String color;
        private String valor;

        public Card(String palo, String color, String valor) {
            this.palo = palo;
            this.color = color;
            this.valor = valor;
        }

        @Override
        public String toString() {
            return palo + "," + color + "," + valor;
        }
    }

    // Clase interna que representa el deck
    static class Deck {
        private List<Card> cartas;
        private Set<Card> descartadas;

        public Deck() {
            cartas = new ArrayList<>();
            descartadas = new HashSet<>();
            inicializarDeck();
        }

        private void inicializarDeck() {
            String[] palos = {"Tréboles", "Corazones", "Picas", "Diamantes"};
            String[] valores = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "A", "J", "Q", "K"};

            for (String palo : palos) {
                String color = (palo.equals("Corazones") || palo.equals("Diamantes")) ? "Rojo" : "Negro";
                for (String valor : valores) {
                    cartas.add(new Card(palo, color, valor));
                }
            }
        }

        public void shuffle() {
            Collections.shuffle(cartas);
            System.out.println("Se mezcló el Deck.");
        }

        public void head() {
            if (!cartas.isEmpty()) {
                Card carta = cartas.remove(0);
                descartadas.add(carta);
                System.out.println(carta);
                System.out.println("Quedan " + cartas.size());
            }
        }

        public void pick() {
            if (!cartas.isEmpty()) {
                int index = new Random().nextInt(cartas.size());
                Card carta = cartas.remove(index);
                descartadas.add(carta);
                System.out.println(carta);
                System.out.println("Quedan " + cartas.size());
            }
        }

        public void hand() {
            if (cartas.size() >= 5) {
                for (int i = 0; i < 5; i++) {
                    Card carta = cartas.remove(0);
                    descartadas.add(carta);
                    System.out.println(carta);
                }
                System.out.println("Quedan " + cartas.size());
            } else {
                System.out.println("No hay suficientes cartas para una mano.");
            }
        }
    }

    // Método principal
    public static void main(String[] args) {
        Deck deck = new Deck();
        deck.shuffle();
        deck.head();
        deck.pick();
        deck.hand();
    }
}