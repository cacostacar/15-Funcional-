import java.util.Arrays;
import java.util.List;

public class Exercicio01 {
    public static void main(String[] args) {
        String[] aux = {"Antonio", "Beto", "Ana", "Carlos", "Anabella"};
        List<String> lista = Arrays.asList(aux);

        lista.stream().filter(nome -> nome.startsWith("A"))
                .map(String::toLowerCase)
                .sorted()
                .forEach(System.out::println);
    }
}
