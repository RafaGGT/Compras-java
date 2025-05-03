package template;

import modelos.Producto;
import modelos.Tarjeta;

import java.util.Collections;

public class Menu extends MenuTemplate{
    Tarjeta tarjeta;
    @Override
    public void credito() {
        System.out.println("Escriba el límite de la tarjeta: ");
        double limite = leer.nextDouble();
        leer.nextLine();
        this.tarjeta = new Tarjeta(limite);
    }

    @Override
    public void comprar() {
        System.out.println("Escriba la descripción de la compra:");
        String descripcion = leer.next();

        System.out.println("Escriba el valor de la compra:");
        //Double.valueOf(): Convierte la cadena leída a un tipo double (número decimal), ya que el precio puede tener decimales.
        double valor = Double.valueOf(leer.next());
        leer.nextLine();

        Producto compra = new Producto(valor, descripcion);

        // Aquí haces el intento de lanzar la compra
        if (tarjeta.lanzarCompra(compra)) {
            System.out.println("Compra realizada!");
        } else {
            System.out.println("Saldo insuficiente!");
        }
    }

    @Override
    public void verCompras() {
        System.out.println("***********************");
        System.out.println("COMPRAS REALIZADAS:\n");
        Collections.sort(tarjeta.getListaDeCompras());
        for (Producto compra : tarjeta.getListaDeCompras()) {
            System.out.println(compra.getDescripcion() + " - " +compra.getValor());
        }
        System.out.println("\n***********************");
        System.out.println("\nSaldo de la tarjeta: " +tarjeta.getSaldo());
    }
    }

