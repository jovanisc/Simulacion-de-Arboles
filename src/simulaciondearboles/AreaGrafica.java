package simulaciondearboles;
import arbol.Informacion;
import java.awt.Graphics;
import javax.swing.JPanel;

class AreaGrafica extends JPanel {
    
    public AreaGrafica(){
        super();
    }
    
    @Override
    public void paint(Graphics grafico){
        super.paint(grafico);
        if(frmUno.esLineable()){
            Informacion informacion = frmUno.getInformacion();
            //Obtener Cantidad de Nodos
            int cantidad = 0;
            int[] niveles;
            do{
                informacion.mover();
                cantidad++;
            }while(informacion.getInformacionNodo()[3].equals("1") != true);
            //Pasar los Niveles a un Arreglo
            niveles = new int[cantidad];
            informacion = frmUno.getInformacion();
            for(int i = 0; i < niveles.length; i++){
                informacion.mover();
                double tem = Double.parseDouble(informacion.getInformacionNodo()[1]);
                int y = 0;
                for(double aux = 0.1E-322; aux <= tem; aux += 0.1E-322){
                    y++;
                }
                niveles[i] = y;
            }
            //dibujar lineas
            int x1 = -40, x2;
            for(int i = 0; i < niveles.length; i++){
                x1 += 50;
                x2 = x1;
                if(i != 0){
                    if(niveles[i] < niveles[i - 1]){
                        for(int j = (i - 1); j >= 0; j--){
                            x2 -= 50;
                            if(niveles[j] == (niveles[i] + 1)){
                                grafico.drawLine((x1 + 25), ((niveles[i] * 85) + 44), (x2 + 25), ((niveles[j] * 85) + 10));
                                break;
                            }
                        }
                    }
                }
                x2 = x1;
                if(i != (niveles.length - 1)){
                    if(niveles[i] < niveles[i + 1]){
                        for(int j = (i + 1); j < niveles.length; j++){
                            x2 += 50;
                            if(niveles[j] == (niveles[i] + 1)){
                                grafico.drawLine((x1 + 25), ((niveles[i] * 85) + 44), (x2 + 25), ((niveles[j] * 85) + 10));
                                break;
                            }
                        }
                    }
                }            
            }
        }
    }    
    
}
