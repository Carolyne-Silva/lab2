class PokemonPlanta extends Pokemon {

    public PokemonPlanta(String nome, int nivel, int hp) {
        super(nome, nivel, hp);
    }

    public void atacar(Pokemon adversario) {
        int dano = 10;

        if (adversario instanceof PokemonAgua) {
            dano = 15;
        }

        System.out.println(nome + " (Planta) ataca");
        adversario.receberDano(dano);
    }
}