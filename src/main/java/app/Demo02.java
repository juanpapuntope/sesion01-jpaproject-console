package app;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import model.Usuario;

public class Demo02 {

    public static void main(String[] args) {

        // 1. Crear EntityManagerFactory
        EntityManagerFactory fabrica =
                Persistence.createEntityManagerFactory("mysqlconex");

        // 2. Crear EntityManager
        EntityManager manager = fabrica.createEntityManager();

        try {
            // 3. Buscar el usuario existente (ID = 1)
            Usuario u = manager.find(Usuario.class, 1);

            if (u != null) {

                // 4. Modificar datos
                u.setNomUsua("NombreUpdate");
                u.setApeUsua("ApellidoActualizado");
                u.setClaUsua("nuevaClave");

                // 5. Iniciar transacción
                manager.getTransaction().begin();

                // 6. Actualizar usando merge
                manager.merge(u);

                // 7. Confirmar transacción
                manager.getTransaction().commit();

                System.out.println("Usuario actualizado correctamente");

            } else {
                System.out.println("Usuario no encontrado");
            }

        } catch (Exception e) {
            manager.getTransaction().rollback();
            System.err.println("Error al actualizar: " + e.getMessage());
        } finally {
            manager.close();
            fabrica.close();
        }
    }
}
