package Dominio;

public class Jogador {
    private String nome;
    private Time time;

    public void imprimir() {
        System.out.println(this.nome);
        if (time != null){
            System.out.println(time.getNome());
        }
    }

    public Jogador(String jogador) {
        this.nome = jogador;
    }

    public Time getTime() {
        return time;
    }

    public void setTime(Time time) {
        this.time = time;
    }

    public String getJogador() {
        return nome;
    }

    public void setJogador(String jogador) {
        this.nome = jogador;
    }
}
