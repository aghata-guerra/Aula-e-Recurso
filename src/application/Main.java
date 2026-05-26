package application;

import program.Aula;
import program.Recurso;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        List<Recurso> listaRecursos = new ArrayList<>();
        Recurso recurso;
        String descricao;
        char tipo;

        System.out.println("Digite os recursos que você precisa: ");

        for (int i = 0; i < 3; i++) {
            System.out.println();
            System.out.printf("Descrição do %dº recurso: ", i + 1);
            descricao = scanner.nextLine();
            System.out.println();

            System.out.println("Tipo do recurso (D - digital ou F - físico),: ");
            tipo = scanner.next().charAt(0);
            tipo = Character.toUpperCase(tipo);
            recurso = new Recurso(descricao, tipo);
            listaRecursos.add(recurso);
            scanner.nextLine();
        }

        Aula aula = new Aula("Aula de Matemática", LocalDate.parse("24/12/2004", fmt));

        System.out.println();
        for (int i = 0; i < 3; i++) {

            aula.adicionarRecurso(listaRecursos.get(i));
        }
        System.out.println(aula);
        System.out.println();

        aula.removerRecurso(listaRecursos.get(1));
        System.out.println(aula);

    }
}
