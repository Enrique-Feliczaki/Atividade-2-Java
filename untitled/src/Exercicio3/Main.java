package Exercicio3;

public class Main{
    public static void main(String[] args) {
        Departamento ti = new Departamento("TI");
        Departamento rh = new Departamento("RH");

        Funcionario f1 = new Funcionario("Ana", 3000.0, ti);
        Funcionario f2 = new Funcionario("Carlos", 3500.0, rh);
        Funcionario f3 = new Funcionario("Lucas", 4000.0, ti);

        ti.adicionarFuncionario(f1);
        ti.adicionarFuncionario(f3);
        rh.adicionarFuncionario(f2);

        System.out.println("Funcionários do TI:");
        ti.listarFuncionarios();

        System.out.println("Funcionários do RH:");
        rh.listarFuncionarios();
    }
}

