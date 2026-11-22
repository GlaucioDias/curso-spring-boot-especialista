package io.github.cursodsousa.arquiteturaspring;

import io.github.cursodsousa.arquiteturaspring.todos.TodoEntity;
import io.github.cursodsousa.arquiteturaspring.todos.TodoValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.springframework.web.context.WebApplicationContext;

// Sigleton - Toda Bean tem o escopo singleton como padrão, mas podemos definir de forma propositada
@Component
/*
Para evitar possíveis erros de escrita, podemos utilizar as constantes das classes BeanDefinitions para singleton e WebApplicationContext para as demais
@Scope(BeanDefinition.SCOPE_SINGLETON)
@Scope(BeanDefinition.SCOPE_PROTOTYPE)
@Scope(WebApplicationContext.SCOPE_REQUEST)
@Scope(WebApplicationContext.SCOPE_SESSION)
@Scope(WebApplicationContext.SCOPE_APPLICATION)
@Scope("singleton")
@Scope("request")
@Scope("session")
@Scope("application")
 */
// @Lazy() por padrão é false, mas pode receber um boolean como parâmetro.
// Vale mencionar que podemos ativar o Lazy de forma global de duas maneiras:
// A primeira definindo builder.lazyInitialization como true ou false na classe Application.
// A segunda definindo spring.main.lazy-initialization=true ou false  no application.properties.
// Para casos onde a definição é global, cabe utilizar a anotação @Scope(false) quando definido true globalmente
public class BeanGerenciado {
    // Bean é uma instância que é criada quando a aplicação é inicializada e é gerenciado pelo Spring
    // Existem três formas de injetar o objeto. Na verdade 4, mas duas das quatro formas são bem parecidas.

    @Autowired // A primeira é anotando a propriedade com @Autowired
    // esse é o menos recomendado de se utilizar, porque não denota obrigatoriedade e nem a opcionalidade, além da instância não poder ser alterada.
    // Sempre injeta a mesma instância
    private TodoValidator validator;

    @Autowired // Também pode via construtor que recebe o validator como parâmetro. Não é obrigatório a anotação @Autowired.
    // Injeção via construtor é a mais recomendada
    public BeanGerenciado(TodoValidator validator) {
        this.validator = validator;
    }

    public void utilizar() {
        var todo = new TodoEntity();
        validator.validar(todo);
    }

    @Autowired // A segunda é via setter. Também requer a anotação @Autowired
    public void setValidator(TodoValidator validator) {
        this.validator = validator;
    }
}
