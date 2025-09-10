public class Filme {

    private String titulo;
    private int duracao;


    public Filme(String titulo, int duracao) {
        this.titulo = titulo;
        this.duracao = duracao;
    }


    public Filme () {
        this.titulo="Calabreso";
        this.duracao=0;

    }

    //getters
    public String getTitulo() {
        return titulo;
    }

    public int getDuracao() {
        return duracao;
    }

//setters
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setDuracao(int duracao) {
        this.duracao = duracao;
    }

    public void Exibirfilme(){
        System.out.println("Título: " + titulo);
        System.out.println("Duração: " + duracao);

    }

}
