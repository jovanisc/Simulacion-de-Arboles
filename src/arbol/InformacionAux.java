package arbol;

final class InformacionAux {

    private NodoInformacionAux inicio, fin, iterator;
    
    public InformacionAux(){
        inicio = fin = iterator = null;
    }
    
    public InformacionAux(Nodo dato){
        fin = iterator = inicio = new NodoInformacionAux(dato);        
    }
    
    public boolean inicializar(Nodo dato){
        if(this.inicio == null){
            iterator = fin = this.inicio = new NodoInformacionAux(dato);
            return true;
        }else{
            return false;
        }
    }
    
    public boolean insertar(Nodo dato){
        if(fin.getSiguiente() == null){
            NodoInformacionAux aux = fin;
            aux.setSiguiente(new NodoInformacionAux(dato));
            inicio = enlazar(inicio, fin, aux);
            fin = aux.getSiguiente();
            return true;
        }else{
            return false;
        }                   
    }
    
    public void mover(){
        if(iterator.getSiguiente() != null){
            iterator = iterator.getSiguiente();
        }else{
            iterator = inicio;
        }
    }
    
    public Nodo getInformacionNodo(){        
        return iterator.getDato();
    }
    
    private NodoInformacionAux enlazar(NodoInformacionAux inicio, NodoInformacionAux iterator, NodoInformacionAux iteratorInsertado){
        if(inicio != null){
            if(inicio == iterator){
                inicio = iteratorInsertado;
            }
            inicio.setSiguiente(enlazar(inicio.getSiguiente(), iterator, iteratorInsertado));
        }
        return inicio;
    }
       
}
