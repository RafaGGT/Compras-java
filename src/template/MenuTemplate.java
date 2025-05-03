package template;

import interfaces.ILector;
import modelos.Tarjeta;

public abstract class MenuTemplate implements ILector {
    String op;

    public abstract void credito();
    public abstract void comprar();
    public abstract void verCompras();

    public final void iniciarMenu() {
        credito();
        do {
            System.out.println("---- Tienda de Ropa ----");
            System.out.println("1. Comprar");
            System.out.println("2. Consultar Compra");
            System.out.println("0. Salir");
            System.out.println("Seleccione una opción: ");
            op = leer.nextLine();
            System.out.println("-------------------------------------");
            switch (op) {
                case "1":
                    comprar();
                    break;
                case "2":
                    verCompras();
                    break;
                case "0":
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Escoge una opcion valida");
            }
        } while (!op.equals("0"));
    }
}
