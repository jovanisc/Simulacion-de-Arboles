package arbol;

public class Informacion {
    
    private NodoInformacion inicio, fin, iterator;
    
    public Informacion(){
        inicio = fin = iterator = null;
    }
    
    public Informacion(String dato, double nivel, boolean seleccionado){
        fin = iterator = inicio = new NodoInformacion(dato, nivel, seleccionado);        
    }
    
    public boolean inicializar(String dato, double nivel, boolean seleccionado){
        if(this.inicio == null){
            iterator = fin = this.inicio = new NodoInformacion(dato, nivel, seleccionado);
            return true;
        }else{
            return false;
        }
    }
    
    public boolean insertar(String dato, double nivel, boolean seleccionado){
        if(fin.getSiguiente() == null){
            NodoInformacion aux = fin;
            aux.setSiguiente(new NodoInformacion(dato, nivel, seleccionado));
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
    
    public String[] getInformacionNodo(){
        String[] aux = new String[4];
        aux[0] = iterator.getDato();
        aux[1] = String.valueOf(iterator.getNivel());
        aux[2] = String.valueOf(iterator.getSeleccionado());
        if(iterator.getSiguiente() == null){
            aux[3] = "1";            
        }else{
            aux[3] = "0";
        }
        return aux;
    }
    
    private NodoInformacion enlazar(NodoInformacion inicio, NodoInformacion iterator, NodoInformacion iteratorInsertado){
        if(inicio != null){
            if(inicio == iterator){
                inicio = iteratorInsertado;
            }
            inicio.setSiguiente(enlazar(inicio.getSiguiente(), iterator, iteratorInsertado));
        }
        return inicio;
    }
    
}
