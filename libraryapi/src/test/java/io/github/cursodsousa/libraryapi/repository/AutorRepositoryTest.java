package io.github.cursodsousa.libraryapi.repository;

import io.github.cursodsousa.libraryapi.AutorReposiroty;
import io.github.cursodsousa.libraryapi.model.Autor;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@SpringBootTest
public class AutorRepositoryTest {
    @Autowired
    AutorReposiroty reposiroty;

    @Test
    public void salvarTest() {
        Autor autor = new Autor();
        autor.setName("José");
        autor.setNacionalidade("Brasileira");
        autor.setDataNascimento(LocalDate.of(1951, 1, 31));

        Autor autorSalvo = reposiroty.save(autor);
        System.out.println("Autor salvo: " + autorSalvo);
    }

    @Test
    public void atualizarTest() {
        UUID id = UUID.fromString("90427eaa-1e28-4ddc-8410-82d276eb0468");

        Optional<Autor> possivelAutor = reposiroty.findById(id);

        if(possivelAutor.isPresent()) {
            Autor autorEncontrado = possivelAutor.get();
            System.out.println("Dados do Autor:");
            System.out.println(autorEncontrado);
            autorEncontrado.setDataNascimento(LocalDate.of(1960, 1,30));

            reposiroty.save(autorEncontrado);
        }

    }

    @Test
    public void listarTest() {
        List<Autor> lista = reposiroty.findAll();
        lista.forEach(System.out::println);
    }

    @Test
    public void countTest() {
        System.out.println("Contagem de autores: " + reposiroty.count());
    }

    @Test
    public void deletePorIdTest() {
        UUID id = UUID.fromString("90427eaa-1e28-4ddc-8410-82d276eb0468");
        reposiroty.deleteById(id);
    }

    @Test
    public void deleteTest() {
        UUID id = UUID.fromString("2629f25f-93ed-40ec-abd0-1b1c85ec2631");
        var oliver = reposiroty.findById(id).get();
        reposiroty.delete(oliver);
    }
}
