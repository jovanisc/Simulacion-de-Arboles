package arbol;

final class NodoInformacionAux {
 
    private Nodo dato;
    private NodoInformacionAux siguiente;
    
    public NodoInformacionAux(Nodo dato){
        this.dato = dato;
        siguiente = null;
    }
    
    public NodoInformacionAux(NodoInformacionAux informacionAux){
        this.dato = informacionAux.getDato();
        this.siguiente = informacionAux.getSiguiente();
    }

    public void setDato(Nodo dato) {
        this.dato = dato;
    }

    public void setSiguiente(NodoInformacionAux siguiente) {
        this.siguiente = siguiente;
    }

    public Nodo getDato() {
        return dato;
    }
    
    public NodoInformacionAux getSiguiente() {
        return siguiente;
    }
             
}
