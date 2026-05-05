package dao;

import domain.Marca;

import java.util.List;

public interface IMarcaDao {

    Marca cadastrar(Marca marca);

    Marca buscarPorId(Long id);

    List<Marca> buscarTodos();

    Marca atualizar(Marca marca);

    void excluir(Long id);
}