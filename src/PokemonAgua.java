class PokemonAgua extends Pokemon {

    public PokemonAgua(String nome, int nivel, int hp) {
        super(nome, nivel, hp);
    }

    public void atacar(Pokemon adversario) {
        int dano = 10;

        if (adversario instanceof PokemonFogo) {
            dano = 15;
        }

        System.out.println(nome + " (Água) ataca");
        adversario.receberDano(dano);
    }
}