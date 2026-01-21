package app;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import java.util.Scanner;

import model.Usuario;

public class Demo05 {

    public static void main(String[] args) {

        // 1️. Crear EntityManagerFactory
        EntityManagerFactory fabrica =
                Persistence.createEntityManagerFactory("mysqlconex");

        // 2️. Crear EntityManager
        EntityManager manager = fabrica.createEntityManager();

        // 3️. Scanner para entrada de datos
        Scanner sc = new Scanner(System.in);

        try {
            // 4️. Pedir código del usuario
            System.out.print("Ingrese el código del usuario a eliminar: ");
            int codigo = sc.nextInt();
            sc.nextLine(); // Limpiar buffer

            // 5️. Buscar usuario por su código
            Usuario u = manager.find(Usuario.class, codigo);

            if (u != null) {
                System.out.println("Usuario encontrado:");
                System.out.println("Nombre: " + u.getNomUsua());
                System.out.println("Apellido: " + u.getApeUsua());
                System.out.println("Usuario: " + u.getUsrUsua());

                // 6️. Confirmar eliminación
                System.out.print("¿Desea eliminar este usuario? (S/N): ");
                String opcion = sc.nextLine();

                if (opcion.equalsIgnoreCase("S")) {
                    // 7️. Iniciar transacción y eliminar
                    manager.getTransaction().begin();
                    manager.remove(u);
                    manager.getTransaction().commit();

                    System.out.println("Usuario eliminado correctamente.");
                } else {
                    System.out.println("Operación cancelada.");
                }

            } else {
                System.out.println("Usuario no existe con código: " + codigo);
            }

        } catch (Exception e) {
            manager.getTransaction().rollback();
            System.err.println("Error: " + e.getMessage());

        } finally {
            // 8️. Cerrar recursos
            manager.close();
            fabrica.close();
            sc.close();
        }
    }
}