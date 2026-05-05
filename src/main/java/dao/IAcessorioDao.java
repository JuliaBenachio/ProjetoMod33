package dao;

import domain.Acessorio;

import java.util.List;

public interface IAcessorioDao {

    Acessorio cadastrar(Acessorio acessorio);

    Acessorio buscarPorId(Long id);

    List<Acessorio> buscarTodos();

    Acessorio atualizar(Acessorio acessorio);

    void excluir(Long id);
}