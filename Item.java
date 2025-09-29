//Creador Diego Castillo
//Fecha de Creación: 28/09/2025
//Última Modificación: 28/09/2025
//Clase abstracta para items utilizables en batalla

public abstract class Item {
    protected String nombre;
    protected String descripcion;
    protected int cantidad;
    
    public Item(String nombre, String descripcion, int cantidad) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.cantidad = cantidad;
    }
    
    public abstract void usar(Combatiente objetivo);
    
    public boolean tieneUsos() {
        return cantidad > 0;
    }
    
    public void consumir() {
        if (cantidad > 0) {
            cantidad--;
        }
    }
    

    public String getNombre() {
        return nombre;
    }
    
    public String getDescripcion() {
        return descripcion;
    }
    
    public int getCantidad() {
        return cantidad;
    }
    
    public void setCantidad(int cantidad) {
        this.cantidad = Math.max(0, cantidad);
    }
}