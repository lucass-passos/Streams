import br.com.lspassos.model.Pessoa;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Pessoa> pessoas = Arrays.asList(
                new Pessoa("Juan","Masculino"),
                new Pessoa("Julia","Feminino"),
                new Pessoa("Quezia", "Feminino")
        );

        List<Pessoa> feminino = pessoas.stream()
                .filter(pessoa -> pessoa.getGenero().equalsIgnoreCase("Feminino"))
                .collect(Collectors.toList());

        System.out.println("Lista de Pessoas Feminino");
        feminino.forEach(pessoa -> System.out.println(pessoa.getNome()));
    }
}