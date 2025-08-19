package arbol;

final class Nodo {
    
    private String dato;
    private Nodo izquierda, derecha;
    
    public Nodo(String dato){
        this.dato = dato;
        izquierda = derecha = null;
    }
    
    public Nodo(Nodo nodo){
        this.dato = nodo.dato;
        this.izquierda = nodo.izquierda;
        this.derecha = nodo.derecha;
    }
    
    public void setDato(String dato){
        this.dato = dato;
    }
    
    public void setIzquierda(Nodo izquierda){
        this.izquierda = izquierda;
    }
    
    public void setDerecha(Nodo derecha){
        this.derecha = derecha;
    }

    public String getDato(){
        return dato;
    }

    public Nodo getIzquierda(){
        return izquierda;
    }

    public Nodo getDerecha(){
        return derecha;
    }        

}
