package app;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import java.util.Scanner;

import model.Usuario;

public class Demo04 {

    public static void main(String[] args) {

        // 1️. Crear EntityManagerFactory
        EntityManagerFactory fabrica =
                Persistence.createEntityManagerFactory("mysqlconex");

        // 2️. Crear EntityManager
        EntityManager manager = fabrica.createEntityManager();

        // 3️. Scanner para entrada de datos
        Scanner sc = new Scanner(System.in);

        try {
            // 4️. Pedir código de usuario
            System.out.print("Ingrese el código del usuario: ");
            int codigo = sc.nextInt();
            sc.nextLine(); // Limpiar buffer

            // 5️. Buscar usuario
            Usuario u = manager.find(Usuario.class, codigo);

            if (u != null) {
                System.out.println("Usuario encontrado:");
                System.out.println("Nombre actual: " + u.getNomUsua());
                System.out.println("Apellido actual: " + u.getApeUsua());
                System.out.println("Usuario actual: " + u.getUsrUsua());
                System.out.println("Clave actual: " + u.getClaUsua());

                // 6️. Pedir nuevos datos
                System.out.print("Nuevo nombre: ");
                u.setNomUsua(sc.nextLine());

                System.out.print("Nuevo apellido: ");
                u.setApeUsua(sc.nextLine());

                System.out.print("Nuevo usuario: ");
                u.setUsrUsua(sc.nextLine());

                System.out.print("Nueva clave: ");
                u.setClaUsua(sc.nextLine());

                // 7️. Iniciar transacción y actualizar
                manager.getTransaction().begin();
                manager.merge(u);
                manager.getTransaction().commit();

                System.out.println("Usuario actualizado correctamente.");

            } else {
                System.out.println("Usuario no existe con código: " + codigo);
            }

        } catch (Exception e) {
            manager.getTransaction().rollback();
            System.err.println("Error: " + e.getMessage());

        } finally {
            // 8️⃣ Cerrar recursos
            manager.close();
            fabrica.close();
            sc.close();
        }
    }
}