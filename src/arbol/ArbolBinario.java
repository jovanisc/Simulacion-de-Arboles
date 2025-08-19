package arbol;

public class ArbolBinario {

    private Nodo raiz, iterator;
    
    public ArbolBinario(){
        raiz = iterator = null;
    }
    
    public ArbolBinario(String raiz){
        iterator = this.raiz = new Nodo(raiz);        
    }
    
    public boolean vacio(){
        return (raiz == null) ? true: false;
    }
    
    public boolean construir(String raiz){
        if(this.raiz == null){
            iterator = this.raiz = new Nodo(raiz);
            return true;
        }else{
            return false;
        }
    }
    
    public boolean destruir(){
        if(raiz != null){
            iterator = raiz = null;
            return true;
        }else{
            return false;
        }
    }
    
    public boolean insertar(String dato, int direccion){
        if(direccion >= 0){
            if(iterator.getDerecha() == null){
                Nodo aux = iterator;
                aux.setDerecha(new Nodo(dato));
                raiz = enlazarDerecha(raiz, iterator, aux);
                iterator = aux.getDerecha();
                return true;
            }else{
                return false;
            }
        }else{
            if(iterator.getIzquierda() == null){
                Nodo aux = iterator;
                aux.setIzquierda(new Nodo(dato));
                raiz = enlazarIzquierda(raiz, iterator, aux);
                iterator = aux.getIzquierda();
                return true;
            }else{
                return false;
            }            
        }
    }
    
    public void mover(int direccion){
        if(direccion >= 0){
            if(iterator.getDerecha() != null){
                iterator = iterator.getDerecha();
            }else{
                iterator = raiz;
            }
        }else{
            if(iterator.getIzquierda() != null){
                iterator = iterator.getIzquierda();
            }else{
                iterator = raiz;
            }
        }
    }
    
    public Informacion inOrden(){
        return rInOrden(raiz, 0, new Informacion("null", 0, false));
    }
    
    public Informacion preOrden(){
        return rPreOrden(raiz, 0, new Informacion("null", 0, false));
    }
    
    public Informacion posOrden(){
        return rPosOrden(raiz, 0, new Informacion("null", 0, false));
    }    
    
    private Nodo enlazarDerecha(Nodo raiz, Nodo iterator, Nodo iteratorInsertado){
        if(raiz != null){
            if(raiz == iterator){
                raiz = iteratorInsertado;
            }
            raiz.setIzquierda(enlazarDerecha(raiz.getIzquierda(), iterator, iteratorInsertado));
            raiz.setDerecha(enlazarDerecha(raiz.getDerecha(), iterator, iteratorInsertado));
        }
        return raiz;
    }
    
    private Nodo enlazarIzquierda(Nodo raiz, Nodo iterator, Nodo iteratorInsertado){
        if(raiz != null){
            if(raiz == iterator){
                raiz = iteratorInsertado;
            }
            raiz.setIzquierda(enlazarIzquierda(raiz.getIzquierda(), iterator, iteratorInsertado));
            raiz.setDerecha(enlazarIzquierda(raiz.getDerecha(), iterator, iteratorInsertado));
        }
        return raiz;
    }
    
    private Informacion rInOrden(Nodo raiz, double nivel, Informacion informacion){
        if(raiz != null){
            informacion = rInOrden(raiz.getIzquierda(), nivel + 0.1E-322, informacion);
            informacion.insertar(raiz.getDato(), nivel, (raiz == iterator));
            informacion = rInOrden(raiz.getDerecha(), nivel + 0.1E-322, informacion);
        }
        return informacion;
    }
    
    private Informacion rPreOrden(Nodo raiz, double nivel, Informacion informacion){
        if(raiz != null){
            informacion.insertar(raiz.getDato(), nivel, (raiz == iterator));            
            informacion = rPreOrden(raiz.getIzquierda(), nivel + 0.1E-322, informacion);
            informacion = rPreOrden(raiz.getDerecha(), nivel + 0.1E-322, informacion);
        }
        return informacion;
    }
    
    private Informacion rPosOrden(Nodo raiz, double nivel, Informacion informacion){
        if(raiz != null){                        
            informacion = rPosOrden(raiz.getIzquierda(), nivel + 0.1E-322, informacion);
            informacion = rPosOrden(raiz.getDerecha(), nivel + 0.1E-322, informacion);
            informacion.insertar(raiz.getDato(), nivel, (raiz == iterator));
        }
        return informacion;
    }    

}
