package app;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import model.Tipo;
import model.Usuario;

public class Demo01 {

	public static void main(String[] args) {
        // 1. Crear la fábrica de EntityManager
        EntityManagerFactory fabrica =
                Persistence.createEntityManagerFactory("mysqlconex");//nombre_unidad_persistencia

        // 2. Crear el EntityManager
        EntityManager manager = fabrica.createEntityManager();

        // 3. Crear el objeto a persistir
        Usuario u = new Usuario();
        // u.setCodUsua(...)  // NO se asigna porque es AUTO_INCREMENT
        u.setNomUsua("Nombre");
        u.setApeUsua("Apellido");
        u.setUsrUsua("correo_unico222223@mail.com");
        u.setClaUsua("clave");
        u.setFnaUsua(java.sql.Date.valueOf("2000-05-20"));
        u.setEstUsua(1);  // valor default
        
        // --- Para Tipo ---
        // En lugar de u.setTipo(2), buscamos el objeto Tipo con ID 2 en la BD
        Tipo t = manager.find(Tipo.class, 2); 
        
        if (t != null) {
            u.setTipo(t); // Pasamos el objeto completo, no el número
        } else {
            System.err.println("El tipo con ID 2 no existe en la base de datos.");
            return; 
        }
        // -------------------

        // 4. Proceso de persistencia
        try {
            manager.getTransaction().begin();
            manager.persist(u);
            manager.getTransaction().commit();
            System.out.println("Registro OK");

        } catch (Exception e) {
            manager.getTransaction().rollback();
            System.err.println("Error: " + e.getMessage());
            System.out.println("No se pudo realizar el registro");
        } finally {
            manager.close();
            fabrica.close();
        }

	}

}
