package app;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import model.Usuario;

public class Demo03 {

    public static void main(String[] args) {

        // 1. Crear EntityManagerFactory
        EntityManagerFactory fabrica =
                Persistence.createEntityManagerFactory("mysqlconex");

        // 2. Crear EntityManager
        EntityManager manager = fabrica.createEntityManager();

        try {
            // 3. Buscar usuario por su código (ej: cod_usua = 1)
            int codigo = 1;  // Cambia según el usuario que quieras buscar
            Usuario u = manager.find(Usuario.class, codigo);

            if (u != null) {
                // 4. Mostrar datos
                System.out.println("Usuario encontrado:");
                System.out.println("Código: " + u.getCodUsua());
                System.out.println("Nombre: " + u.getNomUsua());
                System.out.println("Apellido: " + u.getApeUsua());
                System.out.println("Usuario: " + u.getUsrUsua());
                System.out.println("Clave: " + u.getClaUsua());
                System.out.println("Fecha Nacimiento: " + u.getFnaUsua());
                System.out.println("Tipo: " + u.getTipo().getDescripcion());
                System.out.println("Estado: " + u.getEstUsua());
            } else {
                System.out.println("Usuario no encontrado con código: " + codigo);
            }

        } catch (Exception e) {
            System.err.println("Error al buscar usuario: " + e.getMessage());
        } finally {
            // 5. Cerrar recursos
            manager.close();
            fabrica.close();
        }
    }
}
