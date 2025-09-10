public class Funcionario {
    private String nome;
    private int matricula;


    public Funcionario(String nome, int matricula) {
        this.nome = nome;
        this.matricula = matricula;
    }

    public Funcionario(){
        this.nome="";
        this.matricula=0;
    }


    public String getNome() {
        return nome;
    }

    public int getMatricula() {
        return matricula;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }


    public void ExibirFuncionario(){
        System.out.println("nome: " + nome);
        System.out.println("Matrícula: " + matricula);
    }
}
