package simulaciondearboles;
import arbol.ABMontonMaximo;
import arbol.ABMontonMinimo;
import arbol.ArbolBinario;
import arbol.ArbolBinarioBusqueda;
import arbol.Informacion;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;

public class frmUno extends javax.swing.JFrame {
    
    private static AreaGrafica dibujo;
    private JScrollPane barrasArea;
    private JScrollPane barrasDibujo;
    private static ArbolBinario binario = new ArbolBinario();
    private static ArbolBinarioBusqueda busqueda = new ArbolBinarioBusqueda();
    private static ABMontonMaximo montonMaximo = new ABMontonMaximo();
    private static ABMontonMinimo montonMinimo = new ABMontonMinimo();
    private static Informacion informacion = new Informacion();
    private static boolean lineable = true;
    private static int opcion = 1;

    public frmUno() {
        initComponents();
        this.setLocationRelativeTo(null); 
        dibujo = new AreaGrafica();
        dibujo.setBackground(java.awt.Color.black);
        dibujo.setForeground(java.awt.Color.green);
        dibujo.setCursor(new java.awt.Cursor(java.awt.Cursor.CROSSHAIR_CURSOR));        
        barrasDibujo = new JScrollPane(dibujo);
        barrasDibujo.setBounds(15, 72, 550, 350);       
        jpDatos.add(barrasDibujo);
        this.pack();
        jpDatos.repaint();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jpDatos = new javax.swing.JPanel();
        jcbArbol = new javax.swing.JComboBox();
        jlTitulo = new javax.swing.JLabel();
        jpControles = new javax.swing.JPanel();
        jbInicializar = new javax.swing.JButton();
        jbInsertar = new javax.swing.JButton();
        jbEliminar = new javax.swing.JButton();
        jbDestruir = new javax.swing.JButton();
        jbRecorridos = new javax.swing.JButton();
        jbSalir = new javax.swing.JButton();
        jbArbol = new javax.swing.JButton();
        jbIzquierda = new javax.swing.JButton();
        jbDerecha = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Simulacion de Arboles");
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowActivated(java.awt.event.WindowEvent evt) {
                formWindowActivated(evt);
            }
        });

        jpDatos.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, null, new java.awt.Color(0, 0, 0)));

        jcbArbol.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jcbArbol.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Arbol Binario", "Arbol Binario de Busqueda", "Arbol Binario de Monton Maximo", "Arbol Binario de Monton Minimo" }));
        jcbArbol.setToolTipText("Seleccione el Tipo de Arbol");
        jcbArbol.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jcbArbolActionPerformed(evt);
            }
        });

        jlTitulo.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jlTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jlTitulo.setText("Simulacion de Arboles");

        javax.swing.GroupLayout jpDatosLayout = new javax.swing.GroupLayout(jpDatos);
        jpDatos.setLayout(jpDatosLayout);
        jpDatosLayout.setHorizontalGroup(
            jpDatosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jpDatosLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(jcbArbol, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jlTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        jpDatosLayout.setVerticalGroup(
            jpDatosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jpDatosLayout.createSequentialGroup()
                .addGap(11, 11, 11)
                .addGroup(jpDatosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jcbArbol, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jlTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jpControles.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, null, new java.awt.Color(0, 0, 0)));

        jbInicializar.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jbInicializar.setText("Inicializar");
        jbInicializar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jbInicializar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbInicializarActionPerformed(evt);
            }
        });

        jbInsertar.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jbInsertar.setText("Insertar");
        jbInsertar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jbInsertar.setEnabled(false);
        jbInsertar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbInsertarActionPerformed(evt);
            }
        });

        jbEliminar.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jbEliminar.setText("Eliminar");
        jbEliminar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jbEliminar.setEnabled(false);
        jbEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbEliminarActionPerformed(evt);
            }
        });

        jbDestruir.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jbDestruir.setText("Destruir");
        jbDestruir.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jbDestruir.setEnabled(false);
        jbDestruir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbDestruirActionPerformed(evt);
            }
        });

        jbRecorridos.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jbRecorridos.setText("Recorridos");
        jbRecorridos.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jbRecorridos.setEnabled(false);
        jbRecorridos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbRecorridosActionPerformed(evt);
            }
        });

        jbSalir.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jbSalir.setText("Salir");
        jbSalir.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jbSalir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbSalirActionPerformed(evt);
            }
        });

        jbArbol.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jbArbol.setText("Arbol");
        jbArbol.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jbArbol.setEnabled(false);
        jbArbol.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbArbolActionPerformed(evt);
            }
        });

        jbIzquierda.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jbIzquierda.setText("Izquierda");
        jbIzquierda.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jbIzquierda.setEnabled(false);
        jbIzquierda.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbIzquierdaActionPerformed(evt);
            }
        });

        jbDerecha.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jbDerecha.setText("Derecha");
        jbDerecha.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jbDerecha.setEnabled(false);
        jbDerecha.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbDerechaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jpControlesLayout = new javax.swing.GroupLayout(jpControles);
        jpControles.setLayout(jpControlesLayout);
        jpControlesLayout.setHorizontalGroup(
            jpControlesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jpControlesLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jpControlesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jbArbol, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jpControlesLayout.createSequentialGroup()
                        .addGroup(jpControlesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jbInicializar, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jbInsertar, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jbEliminar, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jbDestruir, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jbSalir, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jbRecorridos, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 133, Short.MAX_VALUE))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(jbIzquierda, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jbDerecha, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jpControlesLayout.setVerticalGroup(
            jpControlesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jpControlesLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jbInicializar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jbInsertar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jbEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jbDestruir, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jbRecorridos, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jbArbol, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jbIzquierda, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jbDerecha, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jbSalir, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jpDatos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jpControles, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jpControles, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jpDatos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public static Informacion getInformacion(){
        if(opcion == 1){
            informacion = binario.inOrden();
        }else if(opcion == 2){
            informacion = busqueda.inOrden();
        }else if(opcion == 3){
            informacion = montonMaximo.inOrden();
        }else if(opcion == 4){
            informacion = montonMinimo.inOrden();
        }        
        return informacion;
    }
    
    public static boolean esLineable(){
        return lineable;
    }
    
    private void jcbArbolActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jcbArbolActionPerformed
        if(jcbArbol.getSelectedIndex() == 0){
            opcion = 1;
            if(binario.vacio() == true){
                jbInicializar.setEnabled(true);
                jbInsertar.setEnabled(false);
                jbEliminar.setEnabled(false);
                jbDestruir.setEnabled(false);
                jbRecorridos.setEnabled(false);
                jbIzquierda.setEnabled(false);
                jbDerecha.setEnabled(false);
            }else{
                jbInicializar.setEnabled(false);
                jbInsertar.setEnabled(true);
                jbEliminar.setEnabled(false);
                jbDestruir.setEnabled(true);
                jbRecorridos.setEnabled(true);
                jbIzquierda.setEnabled(true);
                jbDerecha.setEnabled(true);            
            }
        }else if(jcbArbol.getSelectedIndex() == 1){
            opcion = 2;
            if(busqueda.vacio() == true){
                jbInicializar.setEnabled(true);
                jbInsertar.setEnabled(false);
                jbEliminar.setEnabled(false);
                jbDestruir.setEnabled(false);
                jbRecorridos.setEnabled(false);
                jbIzquierda.setEnabled(false);
                jbDerecha.setEnabled(false);
            }else{
                jbInicializar.setEnabled(false);
                jbInsertar.setEnabled(true);
                jbEliminar.setEnabled(true);
                jbDestruir.setEnabled(true);
                jbRecorridos.setEnabled(false);
                jbIzquierda.setEnabled(true);
                jbDerecha.setEnabled(true);            
            }
        }else if(jcbArbol.getSelectedIndex() == 2){
            opcion = 3;
            if(montonMaximo.vacio() == true){
                jbInicializar.setEnabled(true);
                jbInsertar.setEnabled(false);
                jbEliminar.setEnabled(false);
                jbDestruir.setEnabled(false);
                jbRecorridos.setEnabled(false);
                jbIzquierda.setEnabled(false);
                jbDerecha.setEnabled(false);
            }else{
                jbInicializar.setEnabled(false);
                jbInsertar.setEnabled(true);
                jbEliminar.setEnabled(true);
                jbDestruir.setEnabled(true);
                jbRecorridos.setEnabled(false);
                jbIzquierda.setEnabled(true);
                jbDerecha.setEnabled(true);            
            }            
        }else if(jcbArbol.getSelectedIndex() == 3){
            opcion = 4;
            if(montonMinimo.vacio() == true){
                jbInicializar.setEnabled(true);
                jbInsertar.setEnabled(false);
                jbEliminar.setEnabled(false);
                jbDestruir.setEnabled(false);
                jbRecorridos.setEnabled(false);
                jbIzquierda.setEnabled(false);
                jbDerecha.setEnabled(false);
            }else{
                jbInicializar.setEnabled(false);
                jbInsertar.setEnabled(true);
                jbEliminar.setEnabled(true);
                jbDestruir.setEnabled(true);
                jbRecorridos.setEnabled(false);
                jbIzquierda.setEnabled(true);
                jbDerecha.setEnabled(true);            
            }            
        }
        dibujar();
    }//GEN-LAST:event_jcbArbolActionPerformed

    private void jbSalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbSalirActionPerformed
        System.exit(0);
    }//GEN-LAST:event_jbSalirActionPerformed

    private void jbInicializarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbInicializarActionPerformed
        if(opcion == 1){
            String cadena = JOptionPane.showInputDialog(null, "Ingrese la Raiz", "Simulacion de Arboles", 3);
            if(cadena != null){
                if(cadena.equals("") == false){
                    binario.construir(cadena);
                    dibujar();
                    jbInicializar.setEnabled(false);
                    jbInsertar.setEnabled(true);
                    jbEliminar.setEnabled(false);
                    jbDestruir.setEnabled(true);
                    jbRecorridos.setEnabled(true);
                    jbIzquierda.setEnabled(true);
                    jbDerecha.setEnabled(true); 
                }
            }
        }else if(opcion == 2){
            String cadena = JOptionPane.showInputDialog(null, "Ingrese la Raiz", "Simulacion de Arboles", 3);
            if(cadena != null){
                if(cadena.equals("") == false){
                    try{  
                        Double.parseDouble(cadena);
                        busqueda.construir(cadena);
                        dibujar();
                        jbInicializar.setEnabled(false);
                        jbInsertar.setEnabled(true);
                        jbEliminar.setEnabled(true);
                        jbDestruir.setEnabled(true);
                        jbRecorridos.setEnabled(false);
                        jbIzquierda.setEnabled(true);
                        jbDerecha.setEnabled(true); 
                    }
                    catch(NumberFormatException e){
                        JOptionPane.showMessageDialog(null, "Error: el arbol solo puede contener numeros", "Simulacion de Arboles", 0);
                    }
                }
            }
        }else if(opcion == 3){
            String cadena = JOptionPane.showInputDialog(null, "Ingrese la Raiz", "Simulacion de Arboles", 3);
            if(cadena != null){
                if(cadena.equals("") == false){
                    try{  
                        Double.parseDouble(cadena);
                        montonMaximo.construir(cadena);
                        dibujar();
                        jbInicializar.setEnabled(false);
                        jbInsertar.setEnabled(true);
                        jbEliminar.setEnabled(true);
                        jbDestruir.setEnabled(true);
                        jbRecorridos.setEnabled(false);
                        jbIzquierda.setEnabled(false);
                        jbDerecha.setEnabled(false); 
                    }
                    catch(NumberFormatException e){
                        JOptionPane.showMessageDialog(null, "Error: el arbol solo puede contener numeros", "Simulacion de Arboles", 0);
                    }
                }
            }
        }else if(opcion == 4){
            String cadena = JOptionPane.showInputDialog(null, "Ingrese la Raiz", "Simulacion de Arboles", 3);
            if(cadena != null){
                if(cadena.equals("") == false){
                    try{  
                        Double.parseDouble(cadena);
                        montonMinimo.construir(cadena);
                        dibujar();
                        jbInicializar.setEnabled(false);
                        jbInsertar.setEnabled(true);
                        jbEliminar.setEnabled(true);
                        jbDestruir.setEnabled(true);
                        jbRecorridos.setEnabled(false);
                        jbIzquierda.setEnabled(false);
                        jbDerecha.setEnabled(false); 
                    }
                    catch(NumberFormatException e){
                        JOptionPane.showMessageDialog(null, "Error: el arbol solo puede contener numeros", "Simulacion de Arboles", 0);
                    }
                }
            }
        }
    }//GEN-LAST:event_jbInicializarActionPerformed

    private void jbInsertarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbInsertarActionPerformed
        if(opcion == 1){
            int direccion = JOptionPane.showConfirmDialog(null, "Presione <<Si>> para insertar por la izquierda\nPresione <<No>> para insertar por la derecha", "Simulacion de Arboles", 1, 3);
            if(direccion != 2){
                if(direccion == 0){
                    direccion = -1;
                }else{
                    direccion = 1;
                }
                String cadena = JOptionPane.showInputDialog(null, "Ingrese un Dato", "Simulacion de Arboles", 3);
                if(cadena != null){
                    if(cadena.equals("") == false){
                        if(binario.insertar(cadena, direccion) == false){
                            JOptionPane.showMessageDialog(null, "Error: ya existe un nodo en esta posicion", "Simulacion de Arboles", 0);
                        }
                        dibujar();
                    }
                }
            }
        }else if(opcion == 2){           
            String cadena = JOptionPane.showInputDialog(null, "Ingrese la Clave", "Simulacion de Arboles", 3);
            if(cadena != null){
                if(cadena.equals("") == false){
                    try{
                        Double.parseDouble(cadena);
                        if(busqueda.añadir(cadena) == false){
                            JOptionPane.showMessageDialog(null, "Error: ya existe un nodo con la misma clave", "Simulacion de Arboles", 0);
                        }                        
                    }
                    catch(NumberFormatException e){
                        JOptionPane.showMessageDialog(null, "Error: el arbol solo puede contener numeros", "Simulacion de Arboles", 0);
                    }
                    dibujar();
                }            
            }
        }else if(opcion == 3){           
            String cadena = JOptionPane.showInputDialog(null, "Ingrese la Clave", "Simulacion de Arboles", 3);
            if(cadena != null){
                if(cadena.equals("") == false){
                    try{
                        Double.parseDouble(cadena);
                        if(montonMaximo.añadir(cadena) == false){
                            JOptionPane.showMessageDialog(null, "Error: ya existe un nodo con la misma clave", "Simulacion de Arboles", 0);
                        }                        
                    }
                    catch(NumberFormatException e){
                        JOptionPane.showMessageDialog(null, "Error: el arbol solo puede contener numeros", "Simulacion de Arboles", 0);
                    }
                    dibujar();
                }            
            }
        }else if(opcion == 4){           
            String cadena = JOptionPane.showInputDialog(null, "Ingrese la Clave", "Simulacion de Arboles", 3);
            if(cadena != null){
                if(cadena.equals("") == false){
                    try{
                        Double.parseDouble(cadena);
                        if(montonMinimo.añadir(cadena) == false){
                            JOptionPane.showMessageDialog(null, "Error: ya existe un nodo con la misma clave", "Simulacion de Arboles", 0);
                        }                        
                    }
                    catch(NumberFormatException e){
                        JOptionPane.showMessageDialog(null, "Error: el arbol solo puede contener numeros", "Simulacion de Arboles", 0);
                    }
                    dibujar();
                }            
            }
        }        
    }//GEN-LAST:event_jbInsertarActionPerformed

    private void jbDestruirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbDestruirActionPerformed
        if(opcion == 1){
            binario.destruir();
            dibujar();
            jbInicializar.setEnabled(true);
            jbInsertar.setEnabled(false);
            jbEliminar.setEnabled(false);
            jbDestruir.setEnabled(false);
            jbRecorridos.setEnabled(false);
            jbIzquierda.setEnabled(false);
            jbDerecha.setEnabled(false);            
        }else if(opcion == 2){
            busqueda.destruir();
            dibujar();
            jbInicializar.setEnabled(true);
            jbInsertar.setEnabled(false);
            jbEliminar.setEnabled(false);
            jbDestruir.setEnabled(false);
            jbRecorridos.setEnabled(false);
            jbIzquierda.setEnabled(false);
            jbDerecha.setEnabled(false);            
        }else if(opcion == 3){
            montonMaximo.destruir();
            dibujar();
            jbInicializar.setEnabled(true);
            jbInsertar.setEnabled(false);
            jbEliminar.setEnabled(false);
            jbDestruir.setEnabled(false);
            jbRecorridos.setEnabled(false);
            jbIzquierda.setEnabled(false);
            jbDerecha.setEnabled(false);            
        }else if(opcion == 4){
            montonMinimo.destruir();
            dibujar();
            jbInicializar.setEnabled(true);
            jbInsertar.setEnabled(false);
            jbEliminar.setEnabled(false);
            jbDestruir.setEnabled(false);
            jbRecorridos.setEnabled(false);
            jbIzquierda.setEnabled(false);
            jbDerecha.setEnabled(false);            
        }
    }//GEN-LAST:event_jbDestruirActionPerformed

    private void jbIzquierdaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbIzquierdaActionPerformed
        if(opcion == 1){
            binario.mover(-1);
        }else if(opcion == 2){
            busqueda.mover(-1);
        }else if(opcion == 3){
            montonMaximo.mover(-1);
        }else if(opcion == 4){
            montonMinimo.mover(-1);
        }
        dibujar();
    }//GEN-LAST:event_jbIzquierdaActionPerformed

    private void jbDerechaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbDerechaActionPerformed
        if(opcion == 1){
            binario.mover(1);
        }else if(opcion == 2){
            busqueda.mover(1);
        }else if(opcion == 3){
            montonMaximo.mover(1);
        }else if(opcion == 4){
            montonMinimo.mover(1);
        }
        dibujar();
    }//GEN-LAST:event_jbDerechaActionPerformed

    private void jbRecorridosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbRecorridosActionPerformed
        lineable = false;
        dibujo.removeAll();
        javax.swing.JTextArea areaTexto = new javax.swing.JTextArea();
        areaTexto.setFont(new java.awt.Font("Tahoma", 1, 16));
        areaTexto.setBackground(java.awt.Color.black);
        areaTexto.setForeground(new java.awt.Color(0, 255, 0));
        areaTexto.setBounds(10, 10, 530, 175);
        areaTexto.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 255, 0), 2));        
        areaTexto.setEditable(false);
        areaTexto.setColumns(34);
        areaTexto.setRows(6);
        barrasArea = new JScrollPane(areaTexto);
        barrasArea.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        String cadena = " Recorridos\n\n PreOrden:";
        informacion = binario.preOrden();        
        do{
            informacion.mover();
            if(informacion.getInformacionNodo()[0] != null){
                cadena = cadena + "   ( " + informacion.getInformacionNodo()[0] + " )";
            }
        }while(informacion.getInformacionNodo()[3].equals("1") != true);
        cadena = cadena + "\n InOrden:";
        informacion = binario.inOrden();        
        do{
            informacion.mover();
            if(informacion.getInformacionNodo()[0] != null){
                cadena = cadena + "   ( " + informacion.getInformacionNodo()[0] + " )";
            }
        }while(informacion.getInformacionNodo()[3].equals("1") != true);
        cadena = cadena + "\n PosOrden:";
        informacion = binario.posOrden();        
        do{
            informacion.mover();
            if(informacion.getInformacionNodo()[0] != null){
                cadena = cadena + "   ( " + informacion.getInformacionNodo()[0] + " )";
            }
        }while(informacion.getInformacionNodo()[3].equals("1") != true);
        cadena = cadena + "\n";
        areaTexto.setText(cadena);
        dibujo.setPreferredSize(new java.awt.Dimension(500, 300));
        dibujo.setLayout(new java.awt.FlowLayout());
        dibujo.add(barrasArea);
        this.pack();
        dibujo.repaint();
        jbRecorridos.setEnabled(false);
        jbArbol.setEnabled(true);
    }//GEN-LAST:event_jbRecorridosActionPerformed

    private void jbArbolActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbArbolActionPerformed
        dibujar();
        jbArbol.setEnabled(false);
        jbRecorridos.setEnabled(true);
    }//GEN-LAST:event_jbArbolActionPerformed

    private void formWindowActivated(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowActivated
        if(jbArbol.isEnabled() == false){
            dibujar();
        }
    }//GEN-LAST:event_formWindowActivated

    private void jbEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbEliminarActionPerformed
        if(opcion == 2){
            if(busqueda.eliminar() == false){
                JOptionPane.showMessageDialog(null, "Error: no se puede eliminar el nodo", "Simulacion de Arboles", 0);
            }
            if(busqueda.vacio() == true){
                    jbInicializar.setEnabled(true);
                    jbInsertar.setEnabled(false);
                    jbEliminar.setEnabled(false);
                    jbDestruir.setEnabled(false);
                    jbRecorridos.setEnabled(false);
                    jbIzquierda.setEnabled(false);
                    jbDerecha.setEnabled(false);        
            }
        }
        if(opcion == 3){
            if(montonMaximo.eliminar() == false){
                JOptionPane.showMessageDialog(null, "Error: no se puede eliminar el nodo", "Simulacion de Arboles", 0);
            }
            if(montonMaximo.vacio() == true){
                    jbInicializar.setEnabled(true);
                    jbInsertar.setEnabled(false);
                    jbEliminar.setEnabled(false);
                    jbDestruir.setEnabled(false);
                    jbRecorridos.setEnabled(false);
                    jbIzquierda.setEnabled(false);
                    jbDerecha.setEnabled(false);        
            }
        }  
        if(opcion == 4){
            if(montonMinimo.eliminar() == false){
                JOptionPane.showMessageDialog(null, "Error: no se puede eliminar el nodo", "Simulacion de Arboles", 0);
            }
            if(montonMinimo.vacio() == true){
                    jbInicializar.setEnabled(true);
                    jbInsertar.setEnabled(false);
                    jbEliminar.setEnabled(false);
                    jbDestruir.setEnabled(false);
                    jbRecorridos.setEnabled(false);
                    jbIzquierda.setEnabled(false);
                    jbDerecha.setEnabled(false);        
            }
        }        
        dibujar();        
    }//GEN-LAST:event_jbEliminarActionPerformed

    private void dibujar(){                
        if(opcion == 1){
            informacion = binario.inOrden();
        }else if(opcion == 2){
            informacion = busqueda.inOrden();
        }else if(opcion == 3){
            informacion = montonMaximo.inOrden();
        }else if(opcion == 4){
            informacion = montonMinimo.inOrden();
        }
        int x = -40;
        int mayorX = 0, mayorY = 0;
        do{
            informacion.mover();
            double tem = Double.parseDouble(informacion.getInformacionNodo()[1]);
            int y = 0;
            for(double aux = 0.1E-322; aux <= tem; aux += 0.1E-322){
                y++;
            }
            x += 50;
            if(x > mayorX){
                mayorX = x;
            }
            if(((y * 85) + 10) > mayorY){
                mayorY = ((y * 85) + 10);
            }            
        }while(informacion.getInformacionNodo()[3].equals("1") != true);
        dibujo.setPreferredSize(new java.awt.Dimension((mayorX + 60), (mayorY + 44)));
        dibujo.setLayout(null);
        this.pack();
        //Dibujar en el Panel
        lineable = true;
        dibujo.removeAll();
        if(opcion == 1){
            informacion = binario.inOrden();
        }else if(opcion == 2){
            informacion = busqueda.inOrden();
        }else if(opcion == 3){
            informacion = montonMaximo.inOrden();
        }else if(opcion == 4){
            informacion = montonMinimo.inOrden();
        }  
        x = -40;
        do{
            informacion.mover();
            javax.swing.JLabel nodoGrafico = new javax.swing.JLabel(informacion.getInformacionNodo()[0]);
            nodoGrafico.setFont(new java.awt.Font("Tahoma", 1, 16));
            nodoGrafico.setForeground(new java.awt.Color(0, 255, 0));
            nodoGrafico.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
            if(Boolean.valueOf(informacion.getInformacionNodo()[2]) == true){
                nodoGrafico.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 0, 0), 2));
            }else{
                nodoGrafico.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 255, 0), 2));
            }
            double tem = Double.parseDouble(informacion.getInformacionNodo()[1]);
            int y = 0;
            for(double aux = 0.1E-322; aux <= tem; aux += 0.1E-322){
                y++;
            }
            nodoGrafico.setBounds(x += 50, (y * 85) + 10, 50, 34);            
            dibujo.add(nodoGrafico);
            dibujo.repaint();
        }while(informacion.getInformacionNodo()[3].equals("1") != true);      
        jbArbol.setEnabled(false);
        if(opcion == 1 & jbInicializar.isEnabled() == false){
            jbRecorridos.setEnabled(true);
        }
    }
    
    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(frmUno.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                new frmUno().setVisible(true);
            }
        });
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jbArbol;
    private javax.swing.JButton jbDerecha;
    private javax.swing.JButton jbDestruir;
    private javax.swing.JButton jbEliminar;
    private javax.swing.JButton jbInicializar;
    private javax.swing.JButton jbInsertar;
    private javax.swing.JButton jbIzquierda;
    private javax.swing.JButton jbRecorridos;
    private javax.swing.JButton jbSalir;
    private javax.swing.JComboBox jcbArbol;
    private javax.swing.JLabel jlTitulo;
    private javax.swing.JPanel jpControles;
    private javax.swing.JPanel jpDatos;
    // End of variables declaration//GEN-END:variables
}
