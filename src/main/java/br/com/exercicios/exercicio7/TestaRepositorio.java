package br.com.exercicios.exercicio7;

import java.util.List;

class Usuario implements Identificavel<Integer> {
    private final Integer id;
    private final String nome;

    public Usuario(Integer id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    @Override
    public Integer getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public String toString() {
        return "Usuario{id=" + id + ", nome='" + nome + "'}";
    }
}

public class TestaRepositorio {
    public static void main(String[] args) {
        IRepository<Usuario, Integer> repo = new InMemoryRepository<>();

        // Salvar usuários
        repo.salvar(new Usuario(1, "Alice"));
        repo.salvar(new Usuario(2, "Bob"));
        repo.salvar(new Usuario(3, "Carol"));

        // Listar todos
        List<Usuario> usuarios = repo.listarTodos();
        System.out.println("Todos os usuários: " + usuarios);

        // Buscar por ID
        System.out.println("Buscar ID 2: " + repo.buscarPorId(2).orElse(null));

        // Remover usuário
        repo.remover(2);

        System.out.println("Após remover ID 2: " + repo.listarTodos());

        // Tentar remover um ID inexistente
        try {
            repo.remover(10);
        } catch (EntidadeNaoEncontradaException e) {
            System.out.println("Exceção capturada: " + e.getMessage());
        }
    }
}
