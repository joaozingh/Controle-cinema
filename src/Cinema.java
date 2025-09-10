public class Cinema {

    public String nome;
    public String endereco;


    //com parãmetros
    public Cinema(String nome, String endereco) {
        this.nome = nome;
        this.endereco = endereco;
    }
   //sem parãmetros
   public Cinema() {
        this.nome="Moviecon";
        this.endereco="Rua Six, abaixo do morro jalinrabei";


   }
   //getters
    public String getNome() {
        return nome;
    }

    public String getEndereco() {
        return endereco;
    }
    //setters
    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public void sinema () {
        System.out.println("Cinema: " + nome);
        System.out.println("endereço: " + endereco);

    }




}
