public class Ingresso {
    private String tipo;


    public Ingresso(String tipo) {
        this.tipo = tipo;
    }

    public Ingresso (){
        this.tipo="";
    }
    //getters
    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public void ExibirIngresso(){
        System.out.println("tipos: " + tipo);
    }
}
