package Crud;

import jakarta.persistence.*;
import java.util.List;
import Modelo.Libro;

public class LibroCrud {

    private static final EntityManagerFactory emf = 
        Persistence.createEntityManagerFactory("persistencia");

    public void crear(Libro li) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(li);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    public void actualizar(Libro li) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(li);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    public void eliminar(int id) {
        EntityManager em = emf.createEntityManager();
        try {
            Libro libro = em.find(Libro.class, id);
            if (libro == null) {
                System.out.println("No se encontró el libro con ID " + id);
                return;
            }
            em.getTransaction().begin();
            em.remove(libro);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    public Libro obtenerPorID(int id) {
        EntityManager em = emf.createEntityManager();
        Libro libro = em.find(Libro.class, id);
        em.close();
        return libro;
    }

    public List<Libro> obtenerLibros() {
        EntityManager em = emf.createEntityManager();
        TypedQuery<Libro> query = em.createQuery("SELECT l FROM Libro l", Libro.class);
        List<Libro> lista = query.getResultList();
        em.close();
        return lista;
    }

    public List<Libro> obtenerLibrosPorPrecioMayor(float precio) {
        EntityManager em = emf.createEntityManager();
        TypedQuery<Libro> query = em.createQuery(
            "SELECT l FROM Libro l WHERE l.precio > :precio", Libro.class);
        query.setParameter("precio", precio);
        List<Libro> lista = query.getResultList();
        em.close();
        return lista;
    }
    
}

