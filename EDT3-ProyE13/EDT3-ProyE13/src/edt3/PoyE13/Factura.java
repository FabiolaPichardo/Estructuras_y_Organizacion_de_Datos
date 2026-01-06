package edt3.PoyE13;

public class Factura {
    private int numFactura;
    private double precioUnitario;
    private double cantidad;
    private String producto;
    private double importe;

    public Factura(int numFactura, double precioUnitario, double cantidad, String producto, double importe) {
        this.numFactura = numFactura;
        this.precioUnitario = precioUnitario;
        this.cantidad = cantidad;
        this.producto = producto;
        this.importe = importe;
    }

    public int getNumFactura() {
        return numFactura;
    }

    public void setNumFactura(int numFactura) {
        this.numFactura = numFactura;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public double getCantidad() {
        return cantidad;
    }

    public void setCantidad(double cantidad) {
        this.cantidad = cantidad;
    }

    public String getProducto() {
        return producto;
    }

    public void setProducto(String producto) {
        this.producto = producto;
    }

    public double getImporte() {
        return importe;
    }

    public void setImporte(double importe) {
        this.importe = importe;
    }
    
    public void calcularImporte() {
        this.importe = precioUnitario * cantidad;
    }
    
    public void ConsultarFactura (){
        System.out.printf("%15s %10s %10s %30s %10s %n", this.numFactura, this.precioUnitario, this.cantidad, this.producto, this.importe);
    }
}