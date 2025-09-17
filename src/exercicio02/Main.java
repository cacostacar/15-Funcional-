package exercicio02;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;


public class Main {
    public static void main(String[] args) {
        List<Empregado> lista = new ArrayList<>();
        lista.add(new Empregado("D", 10, 10));
        lista.add(new Empregado("C", 2, 100));
        lista.add(new Empregado("A", 3, 100));
        lista.add(new Empregado("B", 20, 1000));
        //cria quatro empregados.

        //Um Predicate<T> é uma função que retorna verdadeiro ou falso.
        //Nesse caso, retorna true se o empregado tem 5 anos ou mais de experiência.
        // predicado --> filtro lógico --> armazenado como um objeto
        Predicate<Empregado> filtro = e -> e.anosExperiencia() >= 5;

        /*lista.stream()
                .map(e -> new Empregado(e.nome(), e.anosExperiencia(),
                        e.salario() * (filtro.test(e) ? 1.2 : 1.1)))
                .sorted(Comparator.comparing(Empregado::nome))
                .forEach(System.out::println);*/

        List<Empregado> aux = lista.stream()
                .map(e -> new Empregado(e.nome(), e.anosExperiencia(),
                        e.salario() * (filtro.test(e) ? 1.2 : 1.1)))
                //Para cada Empregado, cria um novo Empregado com:
                //O mesmo nome, o mesmo anosExperiencias
                //O salário multiplicado por: 1.2 se passou no filtro de (>= 5 anos de experiência)
                //1.1 se não passou (< 5 anos de experiência)

                //Ordena a lista pelo nome em ordem alfabética.
                //Comparator.comparing(Empregado::nome) é uma referência de método.
                .sorted(Comparator.comparing(Empregado::nome))
                .toList(); // coleta a stream de volta numa lista
        aux.forEach(System.out::println); // imprime cada empregado

    }
}
