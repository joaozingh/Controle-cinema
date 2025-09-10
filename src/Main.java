//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Cinema Cinema0 = new Cinema();
        System.out.println("Local:");
        Cinema0.sinema();
        System.out.println();

        Filme filme1 = new Filme("Calabreso", 120);
        System.out.println("Filmes: ");
        filme1.Exibirfilme();
        System.out.println();

        Sessao Sessao1 = new Sessao();
        System.out.println("Filme em cartaz!!!");
        Sessao1.exibirhoraio();
        System.out.println();

        Ingresso ingresso1 = new Ingresso("interia");
        System.out.println("Só inteira.");
        ingresso1.ExibirIngresso();
        System.out.println();

        Cliente cliente1 = new Cliente("Ronaldo", "098098765-14");
        System.out.println("Clientes:");
        cliente1.ExibirCliente();
        System.out.println();

        Funcionario funcionario00 = new Funcionario("Berinjela", 876);
        System.out.println("Funcionário do mês: ");
        funcionario00.ExibirFuncionario();
        System.out.println();









    }
}