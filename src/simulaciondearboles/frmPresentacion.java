package simulaciondearboles;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.Timer;

public class frmPresentacion extends javax.swing.JFrame {

    private Timer timer = new Timer(4000, new ActionListener(){
        @Override
        public void actionPerformed(ActionEvent e) {
            cambiarVentana();
        }
    });            

    public frmPresentacion() {
        initComponents();        
        this.setLocationRelativeTo(null);
        timer.start();
        this.setLayout(null);
    }
    
    private void cambiarVentana(){
        timer.stop();
        frmUno.main(null);        
        this.dispose();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jpFondo = new javax.swing.JPanel();
        jlbTitulo = new javax.swing.JLabel();
        jlbVersion = new javax.swing.JLabel();
        jlbAutor = new javax.swing.JLabel();
        jlbDerechos = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);
        setType(java.awt.Window.Type.UTILITY);

        jpFondo.setBackground(new java.awt.Color(0, 0, 0));

        jlbTitulo.setFont(new java.awt.Font("Tahoma", 3, 36)); // NOI18N
        jlbTitulo.setForeground(new java.awt.Color(0, 255, 0));
        jlbTitulo.setText("Simulacion de Arboles");

        jlbVersion.setFont(new java.awt.Font("Tahoma", 3, 18)); // NOI18N
        jlbVersion.setForeground(new java.awt.Color(0, 255, 0));
        jlbVersion.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jlbVersion.setText("Version: 1.0");

        jlbAutor.setFont(new java.awt.Font("Tahoma", 3, 18)); // NOI18N
        jlbAutor.setForeground(new java.awt.Color(0, 255, 0));
        jlbAutor.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jlbAutor.setText("Por: Jovanis Calderón");

        jlbDerechos.setFont(new java.awt.Font("Tahoma", 3, 18)); // NOI18N
        jlbDerechos.setForeground(new java.awt.Color(255, 0, 0));
        jlbDerechos.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jlbDerechos.setText("Advertencia: todos los derechos reservados");

        javax.swing.GroupLayout jpFondoLayout = new javax.swing.GroupLayout(jpFondo);
        jpFondo.setLayout(jpFondoLayout);
        jpFondoLayout.setHorizontalGroup(
            jpFondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jpFondoLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jpFondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jlbVersion, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jlbAutor, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jlbDerechos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jlbTitulo, javax.swing.GroupLayout.DEFAULT_SIZE, 412, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jpFondoLayout.setVerticalGroup(
            jpFondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jpFondoLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jlbTitulo)
                .addGap(18, 18, 18)
                .addComponent(jlbVersion)
                .addGap(18, 18, 18)
                .addComponent(jlbAutor)
                .addGap(51, 51, 51)
                .addComponent(jlbDerechos)
                .addContainerGap(19, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jpFondo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jpFondo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(frmPresentacion.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                new frmPresentacion().setVisible(true);
            }
        });
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jlbAutor;
    private javax.swing.JLabel jlbDerechos;
    private javax.swing.JLabel jlbTitulo;
    private javax.swing.JLabel jlbVersion;
    private javax.swing.JPanel jpFondo;
    // End of variables declaration//GEN-END:variables
}
