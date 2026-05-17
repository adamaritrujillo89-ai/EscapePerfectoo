import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class EscapePerfectoo extends JFrame implements ActionListener {

    JLabel titulo;
    JLabel marcador;
    JLabel tiempoLabel;
    JLabel pregunta;
    JLabel regalo;

    JButton op1;
    JButton op2;
    JButton op3;

    Timer timer;

    int tiempo = 60;
    int puntos = 0;
    int indice = 0;

    String[][] preguntas = {

            {"¿Cuánto es 12 x 2?", "22", "24", "26", "24"},

            {"¿Capital de Francia?", "Roma", "Madrid", "París", "París"},

            {"¿Qué instrumento tiene teclas?", "Guitarra", "Piano", "Tambor", "Piano"},

            {"¿Cuál es el color de una esmeralda?", "Rojo", "Azul", "Verde", "Verde"},

            {"¿Cuánto es 100 / 10?", "5", "10", "20", "10"},

            {"¿Qué animal vive en el agua?", "Pez", "Perro", "Caballo", "Pez"},

            {"¿Cuántos meses tiene un año?", "10", "11", "12", "12"},

            {"¿Qué gas respiramos?", "Oxígeno", "Helio", "Hidrógeno", "Oxígeno"},

            {"¿Qué estrella ilumina la Tierra?", "Luna", "Sol", "Marte", "Sol"},

            {"¿Cuál es el resultado de 7 x 8?", "54", "56", "64", "56"},

            {"¿Qué animal tiene trompa?", "León", "Elefante", "Perro", "Elefante"},

            {"¿Qué país tiene forma de bota?", "España", "Italia", "México", "Italia"},

            {"¿Qué aparato sirve para llamar?", "Televisión", "Celular", "Radio", "Celular"},

            {"¿Qué color resulta de azul y amarillo?", "Rojo", "Verde", "Negro", "Verde"}

    };

    String[] regalos = {

            " DINERO",
            " CELULAR",
            " LAPTOP",
            " PLAYSTATION",
            " RELOJ",
            " AUDIFONOS",
            " TELEVISION",
            " BICICLETA",
            "SCOOTER",
            " CAJA SORPRESA",
            " TENIS",
            " CAMARA",
            "️ XBOX",
            "TARJETA DE REGALO"

    };

    public EscapePerfectoo() {

        setTitle("Escape Perfecto");
        setSize(1366, 768);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        getContentPane().setBackground(new Color(15, 15, 15));

        titulo = new JLabel("HAZ CLICK SOLO SOBRE LA RESPUESTA CORRECTA");
        titulo.setBounds(300, 20, 760, 40);
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        add(titulo);

        marcador = new JLabel("00");
        marcador.setBounds(40, 20, 200, 60);
        marcador.setForeground(Color.YELLOW);
        marcador.setFont(new Font("Arial", Font.BOLD, 50));
        add(marcador);

        tiempoLabel = new JLabel("01:00");
        tiempoLabel.setBounds(1080, 20, 220, 60);
        tiempoLabel.setForeground(Color.YELLOW);
        tiempoLabel.setFont(new Font("Arial", Font.BOLD, 50));
        add(tiempoLabel);

        pregunta = new JLabel("", SwingConstants.CENTER);
        pregunta.setBounds(250, 120, 850, 140);
        pregunta.setOpaque(true);
        pregunta.setBackground(new Color(25, 25, 25));
        pregunta.setForeground(Color.WHITE);
        pregunta.setFont(new Font("Arial", Font.BOLD, 34));
        pregunta.setBorder(BorderFactory.createLineBorder(Color.YELLOW, 4));
        add(pregunta);

        regalo = new JLabel("", SwingConstants.CENTER);
        regalo.setBounds(350, 300, 650, 80);
        regalo.setForeground(Color.GREEN);
        regalo.setFont(new Font("Arial", Font.BOLD, 40));
        add(regalo);

        op1 = crearBoton(100, 450);
        op2 = crearBoton(500, 450);
        op3 = crearBoton(900, 450);

        add(op1);
        add(op2);
        add(op3);

        cargarPregunta();

        timer = new Timer(1000, new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                tiempo--;

                int minutos = tiempo / 60;
                int segundos = tiempo % 60;

                tiempoLabel.setText(String.format("%02d:%02d", minutos, segundos));

                if (tiempo <= 0) {

                    timer.stop();

                    JOptionPane.showMessageDialog(null,
                            " SE TERMINÓ EL TIEMPO\n\nPREMIOS OBTENIDOS: " + puntos);

                    System.exit(0);
                }
            }
        });

        timer.start();

        setVisible(true);
    }

    public JButton crearBoton(int x, int y) {

        JButton boton = new JButton();

        boton.setBounds(x, y, 300, 180);

        boton.setBackground(new Color(25, 25, 25));
        boton.setForeground(Color.WHITE);

        boton.setFont(new Font("Arial", Font.BOLD, 28));

        boton.setFocusPainted(false);

        boton.setBorder(BorderFactory.createLineBorder(Color.YELLOW, 4));

        boton.addActionListener(this);

        return boton;
    }

    public void cargarPregunta() {

        indice = (int)(Math.random() * preguntas.length);

        pregunta.setText("<html><center>" + preguntas[indice][0] + "</center></html>");

        op1.setText(preguntas[indice][1]);
        op2.setText(preguntas[indice][2]);
        op3.setText(preguntas[indice][3]);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        JButton boton = (JButton) e.getSource();

        String correcta = preguntas[indice][4];

        if (boton.getText().equals(correcta)) {

            puntos++;

            marcador.setText("" + puntos);

            boton.setBackground(Color.GREEN);

            regalo.setForeground(Color.GREEN);

            regalo.setText("TOMASTE: " + regalos[indice]);

        } else {

            boton.setBackground(Color.RED);

            regalo.setForeground(Color.RED);

            regalo.setText("NO Hay premio");
        }

        Timer cambio = new Timer(1500, new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                regalo.setText("");

                op1.setBackground(new Color(25, 25, 25));
                op2.setBackground(new Color(25, 25, 25));
                op3.setBackground(new Color(25, 25, 25));

                cargarPregunta();
            }
        });

        cambio.setRepeats(false);

        cambio.start();
    }

    public static void main(String[] args) {

        new EscapePerfectoo();
    }
}