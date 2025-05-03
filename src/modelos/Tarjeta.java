package modelos;

import java.util.ArrayList;
import java.util.List;

public class Tarjeta {
    private Double saldo;
    private Double limite;
    private List<Producto> listaDeCompras;

    // Crea la tarjeta con un límite inicial (el saldo parte igual al límite)
    public Tarjeta(double limite) {
        this.limite = limite;
        this.saldo = limite;
        this.listaDeCompras = new ArrayList<>();
    }
    // Intenta hacer una compra. Si hay saldo, se descuenta y se guarda.
    public boolean lanzarCompra(Producto compra){
        // Verificación del saldo
        if(this.saldo >= compra.getValor()){
            // Descontar el valor de la compra
            this.saldo -= compra.getValor();
            // Agregar la compra a la lista
            this.listaDeCompras.add(compra);
            return true;
        }
        return false;
    }

    public double getLimite() {
        return limite;
    }

    public double getSaldo() {
        return saldo;
    }

    public List<Producto> getListaDeCompras() {
        return listaDeCompras;
    }
}
