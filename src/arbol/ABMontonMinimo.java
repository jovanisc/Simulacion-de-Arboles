package arbol;

public class ABMontonMinimo {

    private Nodo raiz, iterator;
    
    public ABMontonMinimo(){
        raiz = iterator = null;
    }
    
    public ABMontonMinimo(String raiz){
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
    
    public boolean añadir(String dato){
        insertar2();
        if(iterator.getIzquierda() == null){
            return insertar(dato, -1);            
        }else{
            return insertar(dato, 1);
        }        
    }
    
    public boolean eliminar(){
        eliminar1();
        if(iterator == raiz){
            destruir();
        }else{
            raiz.setDato(iterator.getDato());
            eliminacion1(raiz);
            Informacion nodos = inOrden();
            double altura = 0;
            do{
                nodos.mover();
                if(Double.parseDouble(nodos.getInformacionNodo()[1]) > altura){
                    altura = Double.parseDouble(nodos.getInformacionNodo()[1]);
                }            
            }while(nodos.getInformacionNodo()[3].endsWith("1") != true);
            for(double i = 0; i <= altura; i += 0.1E-322){
                amontonar(raiz);
            }
            iterator = raiz;
        }
        return true;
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
    
    private InformacionAux inOrdenAux(){
        return rInOrdenAux(raiz, new InformacionAux(null));
    }
    
    private InformacionAux rInOrdenAux(Nodo raiz, InformacionAux informacion){
        if(raiz != null){
            informacion = rInOrdenAux(raiz.getIzquierda(), informacion);
            informacion.insertar(raiz);
            informacion = rInOrdenAux(raiz.getDerecha(), informacion);
        }
        return informacion;
    }    
    
    private void insertar1(Nodo raiz, Nodo nodo){
        if(raiz != null){
            if(raiz.equals(nodo) == true){
                iterator = raiz;
            }else{
                insertar1(raiz.getIzquierda(), nodo);
                insertar1(raiz.getDerecha(), nodo);
            }
        }
    }
    
    private void insertar2(){
        Informacion nodos = inOrden();
        double altura = 0;
        do{
            nodos.mover();
            if(Double.parseDouble(nodos.getInformacionNodo()[1]) > altura){
                altura = Double.parseDouble(nodos.getInformacionNodo()[1]);
            }            
        }while(nodos.getInformacionNodo()[3].endsWith("1") != true);        
        for(double i = 0; i <= altura; i += 0.1E-322){
            nodos = inOrden();
            InformacionAux nodoConcreto = inOrdenAux();
            do{
                nodos.mover();
                nodoConcreto.mover();
                if(Double.parseDouble(nodos.getInformacionNodo()[1]) == i){
                    insertar1(raiz, nodoConcreto.getInformacionNodo());
                    if(iterator.getIzquierda() == null | iterator.getDerecha() == null){
                        i = altura + 0.0E-322;
                        break;
                    }
                }
            }while(nodos.getInformacionNodo()[3].endsWith("1") != true);                        
        }
    }
    
    private boolean insertar(String dato, int direccion){
        if(direccion >= 0){
            if(iterator.getDerecha() == null){
                Nodo aux = iterator;
                aux.setDerecha(new Nodo(dato));
                raiz = enlazarDerecha(raiz, iterator, aux);
                iterator = raiz;
                amontonar(raiz);
                return true;
            }else{
                return false;
            }
        }else{
            if(iterator.getIzquierda() == null){
                Nodo aux = iterator;
                aux.setIzquierda(new Nodo(dato));
                raiz = enlazarIzquierda(raiz, iterator, aux);
                iterator = raiz;
                amontonar(raiz);
                return true;
            }else{
                return false;
            }            
        }
    }
    
    private void amontonar(Nodo raiz){
        if(raiz != null){
            amontonar(raiz.getIzquierda());
            amontonar(raiz.getDerecha());
            if(raiz.getIzquierda() != null){
                if(Double.parseDouble(raiz.getIzquierda().getDato()) < Double.parseDouble(raiz.getDato())){
                    double tem = Double.parseDouble(raiz.getDato());
                    raiz.setDato(raiz.getIzquierda().getDato());
                    raiz.getIzquierda().setDato(String.valueOf(tem));
                }                
            }
            if(raiz.getDerecha() != null){
                if(Double.parseDouble(raiz.getDerecha().getDato()) < Double.parseDouble(raiz.getDato())){
                    double tem = Double.parseDouble(raiz.getDato());
                    raiz.setDato(raiz.getDerecha().getDato());
                    raiz.getDerecha().setDato(String.valueOf(tem));
                }                
            }            
        }
    }
    
    private void amontonar1(Nodo raiz){
        if(raiz != null){
            if(raiz.getIzquierda() != null){
                if(Double.parseDouble(raiz.getIzquierda().getDato()) < Double.parseDouble(raiz.getDato())){
                    double tem = Double.parseDouble(raiz.getDato());
                    raiz.setDato(raiz.getIzquierda().getDato());
                    raiz.getIzquierda().setDato(String.valueOf(tem));
                }                
            }
            if(raiz.getDerecha() != null){
                if(Double.parseDouble(raiz.getDerecha().getDato()) < Double.parseDouble(raiz.getDato())){
                    double tem = Double.parseDouble(raiz.getDato());
                    raiz.setDato(raiz.getDerecha().getDato());
                    raiz.getDerecha().setDato(String.valueOf(tem));
                }                
            }
            amontonar(raiz.getIzquierda());
            amontonar(raiz.getDerecha());            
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
    
    private void eliminar1(){
        Informacion nodos = inOrden();
        double altura = 0;
        do{
            nodos.mover();
            if(Double.parseDouble(nodos.getInformacionNodo()[1]) > altura){
                altura = Double.parseDouble(nodos.getInformacionNodo()[1]);
            }            
        }while(nodos.getInformacionNodo()[3].endsWith("1") != true);        
        for(double i = 0; i <= altura; i += 0.1E-322){
            nodos = inOrden();
            InformacionAux nodoConcreto = inOrdenAux();
            do{
                nodos.mover();
                nodoConcreto.mover();
                if(Double.parseDouble(nodos.getInformacionNodo()[1]) == i){
                    insertar1(raiz, nodoConcreto.getInformacionNodo());
                }
            }while(nodos.getInformacionNodo()[3].endsWith("1") != true);                        
        }
    }    
    
}
