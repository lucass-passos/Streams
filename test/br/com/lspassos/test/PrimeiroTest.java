package br.com.lspassos.test;

import static org.junit.Assert.*;
import org.junit.Test;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import br.com.lspassos.model.Pessoa;

public class PrimeiroTest {

    @Test
    public void deveFiltrarApenasGeneroFeminino() {
        // Lista original
        List<Pessoa> pessoas = Arrays.asList(
                new Pessoa("Juan","Masculino"),
                new Pessoa("Julia","Feminino"),
                new Pessoa("Quezia", "Feminino")
        );

        // Filtrando feminino
        List<Pessoa> feminino = pessoas.stream()
                .filter(p -> p.getGenero().equalsIgnoreCase("Feminino"))
                .collect(Collectors.toList());

        // Testando tamanho
        assertEquals(2, feminino.size());

        // Testando nomes
        assertTrue(feminino.stream().anyMatch(p -> p.getNome().equals("Julia")));
        assertTrue(feminino.stream().anyMatch(p -> p.getNome().equals("Quezia")));
    }
}