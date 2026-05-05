package dao;

import domain.Carro;

import java.util.List;

public interface ICarroDao {

    Carro cadastrar(Carro carro);

    Carro buscarPorId(Long id);

    List<Carro> buscarTodos();

    Carro atualizar(Carro carro);

    void excluir(Long id);
}