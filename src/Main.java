import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random rand = new Random();

        Pokemon p1 = new PokemonAgua("Squirtle", 5, 50);
        Pokemon p2 = new PokemonFogo("Charmander", 5, 50);

        System.out.println("Batalha iniciada: " + p1.getNome() + " vs " + p2.getNome());
        System.out.println();

        while (p1.estaVivo() && p2.estaVivo()) {
            p1.atacar(p2);

            if (!p2.estaVivo()) break;

            p2.atacar(p1);

            // Cura aleatória (demonstra sobrecarga)
            if (rand.nextBoolean()) {
                p1.recuperarHp();
            } else {
                p1.recuperarHp(rand.nextInt(10) + 5);
            }

            System.out.println("----------------------");
        }

        System.out.println();
        System.out.println("Vencedor: " + (p1.estaVivo() ? p1.getNome() : p2.getNome()));
    }
}