package Exercicio1;

import java.util.ArrayList;

public class Main{
    public static void main(String[] args) {
        ArrayList<Aluno> alunos = new ArrayList<>();
        alunos.add(new Aluno("João", "001", "Engenharia"));
        alunos.add(new Aluno("Maria", "002", "Direito"));
        alunos.add(new Aluno("Pedro", "003", "Medicina"));

        for (Aluno a : alunos) {
            System.out.println(a);
        }
    }
}

