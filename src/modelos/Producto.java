package modelos;


public class Producto implements Comparable<Producto> {
    private Double valor;
    private String descripcion;

    public Producto(Double valor, String descripcion) {
        this.valor = valor;
        this.descripcion = descripcion;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    @Override
    public String toString() {
        return "Productos{" +
                "valor=" + valor +
                ", descripcion='" + descripcion + '\'' +
                '}';
    }

    // Compara productos por valor
    @Override
    public int compareTo(Producto otraCompra) {
        // Compara el valor de este producto con el del otro producto
        return Double.compare(this.valor, otraCompra.getValor());
    }
}
