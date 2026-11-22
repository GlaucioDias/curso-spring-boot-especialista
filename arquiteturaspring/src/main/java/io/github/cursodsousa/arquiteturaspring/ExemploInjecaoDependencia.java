package io.github.cursodsousa.arquiteturaspring;

import io.github.cursodsousa.arquiteturaspring.todos.*;
import jakarta.persistence.EntityManager;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import java.sql.Connection;

/*
    Classe de exemplo de arquitetura sem injeção de dependências.
 */
public class ExemploInjecaoDependencia {
    public static void main(String[] args) throws Exception {
        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        dataSource.setUrl("url");
        dataSource.setUsername("username");
        dataSource.setPassword("password");

        Connection connection =dataSource.getConnection();

        EntityManager entityManager = null;

        TodoRepository repository = null; // new SimpleJpaRepository<TodoEntity, Integer>();
        TodoValidator todoValidator = new TodoValidator(repository);
        MailSender mailSender = new MailSender();
        TodoService todoService = new TodoService(repository, todoValidator, mailSender);

        // Aqui utiliza-se a injeção via setter, que se torna opcional e pode mudar a implementação, diferente do construtor que é obrigatório sendo fundamental para o funcionamento
        BeanGerenciado beanGerenciado = new BeanGerenciado(null);
        beanGerenciado.setValidator(todoValidator);
        boolean condicao = false;
        if(condicao == true) {
            beanGerenciado.setValidator(null);
        }

    }
}
