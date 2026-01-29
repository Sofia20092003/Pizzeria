public class Pizza {
    private String nombre;
    private boolean esFamiliar;
    private int numIngredientes;
    private double precioFinal;

    private static double totalCaja=0;

    public Pizza(String nombre, boolean esFamiliar, int numIngredientes){
        this.nombre = nombre;
        this.esFamiliar = esFamiliar;
        this.numIngredientes = numIngredientes;

        double precioBase=5.0;

        if(esFamiliar){
            precioBase+=4.0;
        }

        precioBase+= numIngredientes*1.5;
        this.precioFinal = precioBase;

        totalCaja+=precioBase;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public boolean isEsFamiliar() {
        return esFamiliar;
    }

    public void setEsFamiliar(boolean esFamiliar) {
        this.esFamiliar = esFamiliar;
    }

    public int getNumIngredientes() {
        return numIngredientes;
    }

    public void setNumIngredientes(int numIngredientes) {
        this.numIngredientes = numIngredientes;
    }

    public double getPrecioFinal() {
        return precioFinal;
    }

    public static double getTotalCaja() {
        return totalCaja;
    }

    public void servir(){
        System.out.println("Sirviendo la pizza "+nombre+".....¡Lista!");
    }

    @Override
    public String toString() {
        return "Pizza: " +
                "nombre='" + nombre +
                "| esFamiliar=" + esFamiliar +
                "| numIngredientes=" + numIngredientes +
                "| precioFinal=" + precioFinal +
                '€';
    }
}
