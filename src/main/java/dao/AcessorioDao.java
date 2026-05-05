package dao;

import domain.Acessorio;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.TypedQuery;
import java.util.List;

public class AcessorioDao implements IAcessorioDao {

    @Override
    public Acessorio cadastrar(Acessorio acessorio) {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("exemplo-jpa");
        EntityManager em = emf.createEntityManager();

        em.getTransaction().begin();
        em.persist(acessorio);
        em.getTransaction().commit();

        em.close();
        emf.close();

        return acessorio;
    }

    @Override
    public Acessorio buscarPorId(Long id) {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("exemplo-jpa");
        EntityManager em = emf.createEntityManager();

        Acessorio acessorio = em.find(Acessorio.class, id);

        em.close();
        emf.close();

        return acessorio;
    }

    @Override
    public List<Acessorio> buscarTodos() {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("exemplo-jpa");
        EntityManager em = emf.createEntityManager();

        TypedQuery<Acessorio> query =
                em.createQuery("SELECT a FROM Acessorio a", Acessorio.class);

        List<Acessorio> lista = query.getResultList();

        em.close();
        emf.close();

        return lista;
    }

    @Override
    public Acessorio atualizar(Acessorio acessorio) {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("exemplo-jpa");
        EntityManager em = emf.createEntityManager();

        em.getTransaction().begin();
        acessorio = em.merge(acessorio);
        em.getTransaction().commit();

        em.close();
        emf.close();

        return acessorio;
    }

    @Override
    public void excluir(Long id) {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("exemplo-jpa");
        EntityManager em = emf.createEntityManager();

        em.getTransaction().begin();

        Acessorio acessorio = em.find(Acessorio.class, id);
        if (acessorio != null) {
            em.remove(acessorio);
        }

        em.getTransaction().commit();

        em.close();
        emf.close();
    }
}