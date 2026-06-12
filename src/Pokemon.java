abstract class Pokemon {
    protected String nome;
    protected int nivel;
    protected int hp;

    public Pokemon(String nome, int nivel, int hp) {
        this.nome = nome;
        this.nivel = nivel;
        this.hp = hp;
    }

    public abstract void atacar(Pokemon adversario);

    public void receberDano(int dano) {
        hp -= dano;
        if (hp < 0) hp = 0;
        System.out.println(nome + " recebeu " + dano + " de dano. HP: " + hp);
    }

    public void recuperarHp() {
        recuperarHp(10); 
    }

    public void recuperarHp(int quantidade) {
        hp += quantidade;
        System.out.println(nome + " recuperou " + quantidade + " HP. HP atual: " + hp);
    }

    public boolean estaVivo() {
        return hp > 0;
    }

    public String getNome() {
        return nome;
    }
}