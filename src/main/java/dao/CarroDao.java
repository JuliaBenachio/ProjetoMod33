package dao;

import domain.Carro;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.TypedQuery;
import java.util.List;

public class CarroDao implements ICarroDao {

    @Override
    public Carro cadastrar(Carro carro) {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("exemplo-jpa");
        EntityManager em = emf.createEntityManager();

        em.getTransaction().begin();
        em.persist(carro);
        em.getTransaction().commit();

        em.close();
        emf.close();

        return carro;
    }

    @Override
    public Carro buscarPorId(Long id) {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("exemplo-jpa");
        EntityManager em = emf.createEntityManager();

        Carro carro = em.find(Carro.class, id);

        em.close();
        emf.close();

        return carro;
    }

    @Override
    public List<Carro> buscarTodos() {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("exemplo-jpa");
        EntityManager em = emf.createEntityManager();

        TypedQuery<Carro> query =
                em.createQuery("SELECT c FROM Carro c", Carro.class);

        List<Carro> lista = query.getResultList();

        em.close();
        emf.close();

        return lista;
    }

    @Override
    public Carro atualizar(Carro carro) {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("exemplo-jpa");
        EntityManager em = emf.createEntityManager();

        em.getTransaction().begin();
        carro = em.merge(carro);
        em.getTransaction().commit();

        em.close();
        emf.close();

        return carro;
    }

    @Override
    public void excluir(Long id) {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("exemplo-jpa");
        EntityManager em = emf.createEntityManager();

        em.getTransaction().begin();

        Carro carro = em.find(Carro.class, id);
        if (carro != null) {
            em.remove(carro);
        }

        em.getTransaction().commit();

        em.close();
        emf.close();
    }
}