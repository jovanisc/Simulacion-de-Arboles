package arbol;

public class ArbolBinarioBusqueda {

    private Nodo raiz, iterator;
    
    public ArbolBinarioBusqueda(){
        raiz = iterator = null;
    }
    
    public ArbolBinarioBusqueda(String raiz){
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
    
    public boolean añadir(String dato){
        iterator = raiz;
        boolean resultado = false;
        boolean salir = false;        
        do{
            if(Double.parseDouble(dato) < Double.parseDouble(iterator.getDato())){
                if(iterator.getIzquierda() == null){
                    resultado = insertar(dato, -1);
                    salir = true;
                }else{
                    mover(-1);
                }
            }else if(Double.parseDouble(dato) > Double.parseDouble(iterator.getDato())){
                if(iterator.getDerecha() == null){
                    resultado = insertar(dato, 1);
                    salir = true;
                }else{
                    mover(1);
                }
            }else{
                resultado = false;
                salir = true;
            }
        }while(salir != true);
        return resultado;
    }
    
    public boolean eliminar(){
        if(iterator.getIzquierda() == null & iterator.getDerecha() == null){
                raiz = eliminacion1(raiz);
                iterator = raiz;            
        }else if((iterator.getIzquierda() == null & iterator.getDerecha() != null) | (iterator.getDerecha() == null & iterator.getIzquierda() != null)){
            raiz = eliminacion2(raiz);
            iterator = raiz;
        }else{
            raiz = eliminacion3(raiz);
            iterator = raiz;
        }
        return true;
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
    
    private Informacion rInOrden(Nodo raiz, double nivel, Informacion informacion){
        if(raiz != null){
            informacion = rInOrden(raiz.getIzquierda(), nivel + 0.1E-322, informacion);
            informacion.insertar(raiz.getDato(), nivel, (raiz == iterator));
            informacion = rInOrden(raiz.getDerecha(), nivel + 0.1E-322, informacion);
        }
        return informacion;
    }    
    
    private boolean insertar(String dato, int direccion){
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
    
    private Nodo eliminacion1(Nodo raiz){
        if(raiz != null){
            if(raiz == iterator){
                raiz = null;
            }else{
                raiz.setIzquierda(eliminacion1(raiz.getIzquierda()));
                raiz.setDerecha(eliminacion1(raiz.getDerecha()));
            }
        }
        return raiz;
    }
    
    private Nodo eliminacion2(Nodo raiz){
        if(raiz != null){
            if(raiz == iterator){
                if(raiz.getIzquierda() != null){
                    raiz = raiz.getIzquierda();
                }else{
                    raiz = raiz.getDerecha();
                }
            }
            raiz.setIzquierda(eliminacion2(raiz.getIzquierda()));
            raiz.setDerecha(eliminacion2(raiz.getDerecha()));            
        }
        return raiz;
    }
    
    private Nodo eliminacion3(Nodo raiz){
        if(raiz != null){
            if(raiz == iterator){
                for(Nodo aux = raiz.getDerecha(); aux != null; aux = aux.getIzquierda()){
                    if(aux.getIzquierda() == null){
                        raiz.setDato(aux.getDato());
                        iterator = aux;
                        if(iterator.getIzquierda() == null & iterator.getDerecha() == null){
                                raiz.setDerecha(eliminacion1(raiz.getDerecha()));            
                        }else{
                            raiz.setDerecha(eliminacion2(raiz.getDerecha()));                       
                        }
                        iterator = null;
                    }
                }
            }
            raiz.setIzquierda(eliminacion3(raiz.getIzquierda()));
            raiz.setDerecha(eliminacion3(raiz.getDerecha()));
        }
        return raiz;
    }
    
}
