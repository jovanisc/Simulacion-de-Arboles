package arbol;

final class NodoInformacion {
    
    private String dato;
    private double nivel;
    boolean seleccionado;
    private NodoInformacion siguiente;
    
    public NodoInformacion(String dato, double nivel, boolean seleccionado){
        this.dato = dato;
        this.nivel = nivel;
        this.seleccionado = seleccionado;
        siguiente = null;
    }
    
    public NodoInformacion(NodoInformacion informacion){
        this.dato = informacion.getDato();
        this.nivel = informacion.getNivel();
        this.seleccionado = informacion.seleccionado;
        this.siguiente = informacion.getSiguiente();
    }

    public void setDato(String dato) {
        this.dato = dato;
    }

    public void setNivel(double nivel) {
        this.nivel = nivel;
    }
    
    public void setSeleccionado(boolean seleccionado){
        this.seleccionado = seleccionado;
    }

    public void setSiguiente(NodoInformacion siguiente) {
        this.siguiente = siguiente;
    }

    public String getDato() {
        return dato;
    }

    public double getNivel() {
        return nivel;
    }
    
    public boolean getSeleccionado(){
        return seleccionado;
    }

    public NodoInformacion getSiguiente() {
        return siguiente;
    }
         
}
