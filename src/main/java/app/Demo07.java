package app;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.TypedQuery;

import model.Usuario;

public class Demo07 {

	public static void main(String[] args) {
        EntityManagerFactory fabrica =
                Persistence.createEntityManagerFactory("mysqlconex");
        EntityManager manager = fabrica.createEntityManager();

        try {
            // JPQL: usuarios cuyo tipo.descripcion = 'cliente' y apellido empiece con 'A'
            String jpql = "SELECT u FROM Usuario u " +
                          "WHERE u.tipo.descripcion = :tipoDesc " +
                          "AND u.apeUsua LIKE :apellido";

            TypedQuery<Usuario> query = manager.createQuery(jpql, Usuario.class);
            query.setParameter("tipoDesc", "cliente");
            query.setParameter("apellido", "A%");  // empieza con A

            List<Usuario> lista = query.getResultList();

            System.out.println("Usuarios clientes con apellido que empieza con A:");
            System.out.println("Cantidad: " + lista.size());
            for (Usuario u : lista) {
                System.out.println("Código: " + u.getCodUsua() + 
                                   ", Nombre: " + u.getNomUsua() +
                                   ", Apellido: " + u.getApeUsua());
            }

        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        } finally {
            manager.close();
            fabrica.close();
        }
    }

	

}
