package Crud;
import jakarta.persistence.*;
import java.util.List;
import Modelo.Cliente;
import java.security.MessageDigest;

public class ClienteCrud {

    private static final EntityManagerFactory emf = 
        Persistence.createEntityManagerFactory("persistencia");

    public void crear(Cliente ci) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(ci);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    public void actualizar(Cliente ci) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(ci);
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
            Cliente cliente = em.find(Cliente.class, id);
            if (cliente == null) {
                System.out.println("No se encontró el cliente con ID " + id);
                return;
            }
            em.getTransaction().begin();
            em.remove(cliente);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    public Cliente obtenerPorID(int id) {
        EntityManager em = emf.createEntityManager();
        Cliente libro = em.find(Cliente.class, id);
        em.close();
        return libro;
    }

    public List<Cliente> obtenerClientes() {
        EntityManager em = emf.createEntityManager();
        TypedQuery<Cliente> query = em.createQuery("SELECT l FROM Cliente l", Cliente.class);
        List<Cliente> lista = query.getResultList();
        em.close();
        return lista;
    }

    public List<Cliente> obtenerclienteporedad(float edad) {
        EntityManager em = emf.createEntityManager();
        TypedQuery<Cliente> query = em.createQuery(
            "SELECT l FROM Libro l WHERE l.precio > :precio", Cliente.class);
        query.setParameter("edad", edad);
        List<Cliente> lista = query.getResultList();
        em.close();
        return lista;
    }
    

public String guardarContrasenaHash(String contrasena) {
    try {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        byte[] hash = md.digest(contrasena.getBytes("UTF-8"));
        StringBuilder sb = new StringBuilder();
        for (byte b : hash) {
            sb.append(String.format("%02x", b));
        }
        return sb.toString(); // devuelve el hash
    } catch (Exception e) {
        System.out.println("Error al generar hash: " + e.getMessage());
        return null;
    }
}
}
   
