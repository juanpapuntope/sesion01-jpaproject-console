package app;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.TypedQuery;

import java.util.List;

import model.Usuario;

public class Demo06 {

    public static void main(String[] args) {

        // 1️. Crear EntityManagerFactory
        EntityManagerFactory fabrica =
                Persistence.createEntityManagerFactory("mysqlconex");

        // 2️. Crear EntityManager
        EntityManager manager = fabrica.createEntityManager();

        try {
            // 3️. Crear consulta JPQL
            String jpql = "SELECT u FROM Usuario u";  // "Usuario" = entidad
            TypedQuery<Usuario> query = manager.createQuery(jpql, Usuario.class);

            // 4️. Ejecutar la consulta y obtener lista
            List<Usuario> listaUsuarios = query.getResultList();

            // 5️. Mostrar resultados en consola
            System.out.println("Listado de Usuarios ----------");

            for (Usuario u : listaUsuarios) {
                System.out.println("Codigo.....: " + u.getCodUsua());
                System.out.println("Nombre.....: " + u.getNomUsua());
                System.out.println("Apellido...: " + u.getApeUsua());
                System.out.println("Usuario....: " + u.getUsrUsua());
                System.out.println("Clave......: " + u.getClaUsua());
                System.out.println("Fecha Nac..: " + u.getFnaUsua());
                System.out.println("Tipo.......: " + u.getTipo().getDescripcion());
                System.out.println("Estado.....: " + u.getEstUsua());
                System.out.println("-------------------------------");
            }

        } catch (Exception e) {
            System.err.println("Error al listar usuarios: " + e.getMessage());

        } finally {
            // 6️⃣ Cerrar recursos
            manager.close();
            fabrica.close();
        }
    }
}
