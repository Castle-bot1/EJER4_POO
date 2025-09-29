//Creador Diego Castillo
//Fecha de Creación: 28/09/2025
//Última Modificación: 28/09/2025
//Clase abstracta que representa un combatiente en el juego

public abstract class Combatiente {
    protected String nombre;
    protected int puntosVida;
    protected int poderAtaque;
    protected boolean esJugador;
    
    public Combatiente(String nombre, int puntosVida, int poderAtaque, boolean esJugador) {
        this.nombre = nombre;
        this.puntosVida = puntosVida;
        this.poderAtaque = poderAtaque;
        this.esJugador = esJugador;
    }
    
    public abstract void habilidadEspecial(Combatiente objetivo);
    public abstract String getDescripcionHabilidad();
    
    public void atacar(Combatiente objetivo) {
        if (objetivo != null && this.puntosVida > 0) {
            objetivo.recibirDanio(this.poderAtaque);
        }
    }
    
    public void recibirDanio(int danio) {
        this.puntosVida -= danio;
        if (this.puntosVida < 0) {
            this.puntosVida = 0;
        }
    }
    
    public boolean estaVivo() {
        return this.puntosVida > 0;
    }
    
    // Getters
    public String getNombre() {
        return nombre;
    }
    
    public int getPuntosVida() {
        return puntosVida;
    }
    
    public int getPoderAtaque() {
        return poderAtaque;
    }
    
    public boolean esJugador() {
        return esJugador;
    }
    
    // Setters
    public void setPuntosVida(int puntosVida) {
        this.puntosVida = Math.max(0, puntosVida);
    }
    
    public void setPoderAtaque(int poderAtaque) {
        this.poderAtaque = poderAtaque;
    }
}