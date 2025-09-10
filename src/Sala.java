public class Sala {

  private  String Sala;
    private int numero;


  //Com parãmetreos


    public Sala(String sala, int numero) {
        Sala = sala;
        this.numero = numero;
    }

    //sem parâmetros
    public Sala(){
        this.numero=1;
        this.Sala="106";

    }
//getters
    public String getSala() {
        return Sala;
    }

    public int getNumero() {
        return numero;
    }
    //setters


    public void setSala(String sala) {
        Sala = sala;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public void ExibirSala (){
        System.out.println("Sala" + Sala);
        System.out.println("0" + numero);


    }
}
