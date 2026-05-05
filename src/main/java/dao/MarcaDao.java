package dao;

import domain.Marca;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.TypedQuery;
import java.util.List;

public class MarcaDao implements IMarcaDao {

    @Override
    public Marca cadastrar(Marca marca) {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("exemplo-jpa");
        EntityManager em = emf.createEntityManager();

        em.getTransaction().begin();
        em.persist(marca);
        em.getTransaction().commit();

        em.close();
        emf.close();

        return marca;
    }

    @Override
    public Marca buscarPorId(Long id) {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("exemplo-jpa");
        EntityManager em = emf.createEntityManager();

        Marca marca = em.find(Marca.class, id);

        em.close();
        emf.close();

        return marca;
    }

    @Override
    public List<Marca> buscarTodos() {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("exemplo-jpa");
        EntityManager em = emf.createEntityManager();

        TypedQuery<Marca> query =
                em.createQuery("SELECT m FROM Marca m", Marca.class);

        List<Marca> lista = query.getResultList();

        em.close();
        emf.close();

        return lista;
    }

    @Override
    public Marca atualizar(Marca marca) {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("exemplo-jpa");
        EntityManager em = emf.createEntityManager();

        em.getTransaction().begin();
        marca = em.merge(marca);
        em.getTransaction().commit();

        em.close();
        emf.close();

        return marca;
    }

    @Override
    public void excluir(Long id) {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("exemplo-jpa");
        EntityManager em = emf.createEntityManager();

        em.getTransaction().begin();

        Marca marca = em.find(Marca.class, id);
        if (marca != null) {
            em.remove(marca);
        }

        em.getTransaction().commit();

        em.close();
        emf.close();
    }
}