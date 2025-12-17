import javax.swing.*;

public class PruebaFormulario {
    private JPanel mainform;
    private JLabel etNombre;
    private JTextField JTNombre;
    private JLabel etCorreo;
    private JTextField JTCorreo;
    private JLabel etMensaje;
    private JTextArea AreaMensaje;
    private JButton etBoton;

    public PruebaFormulario() {
        etBoton.addActionListener(e -> {
            String nombre = JTNombre.getText().trim();
            String correo = JTCorreo.getText().trim();
            String mensaje = AreaMensaje.getText().trim();

            // Validación: campos vacíos
            if (nombre.isEmpty() || correo.isEmpty() || mensaje.isEmpty()) {
                JOptionPane.showMessageDialog(
                        mainform,
                        "Por favor, completa todos los campos.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
                return; // Detiene la ejecución
            }

            // Validación: correo con arroba
            if (!correo.contains("@")) {
                JOptionPane.showMessageDialog(
                        mainform,
                        "El correo electrónico debe contener un '@'.",
                        "Error en el correo",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            // Si todo está correcto
            JOptionPane.showMessageDialog(
                    mainform,
                    "Mensaje enviado por: " + nombre + "\nEmail: " + correo + "\nMensaje: " + mensaje,
                    "Éxito",
                    JOptionPane.INFORMATION_MESSAGE
            );
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Formulario de contacto");
            PruebaFormulario formulario = new PruebaFormulario();

            frame.setContentPane(formulario.mainform);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
            frame.setResizable(false);
            frame.setSize(500, 400);
        });
    }
}
