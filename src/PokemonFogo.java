class PokemonFogo extends Pokemon {

    public PokemonFogo(String nome, int nivel, int hp) {
        super(nome, nivel, hp);
    }

    public void atacar(Pokemon adversario) {
        int dano = 10;

        if (adversario instanceof PokemonPlanta) {
            dano = 15;
        }

        System.out.println(nome + " (Fogo) ataca");
        adversario.receberDano(dano);
    }
}