package io.github.cursodsousa.libraryapi;

import io.github.cursodsousa.libraryapi.model.Autor;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import java.time.LocalDate;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(Application.class, args);
		AutorReposiroty reposiroty = context.getBean(AutorReposiroty.class);

		exemploSalvarRegistro(reposiroty);
	}

	public static void exemploSalvarRegistro(AutorReposiroty autorReposiroty) {
		Autor autor = new Autor();
		autor.setName("Oliver Green");
		autor.setNacionalidade("Brasileira");
		autor.setDataNascimento(LocalDate.of(1950, 1, 31));

		Autor autorSalvo = autorReposiroty.save(autor);
		System.out.println("Autor salvo: " + autorSalvo);
	}
}
