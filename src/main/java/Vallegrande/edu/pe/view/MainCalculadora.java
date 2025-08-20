package Vallegrande.edu.pe.view;

import Vallegrande.edu.pe.controller.CalculadoraController;

import javax.swing.*;
import java.awt.*;

public class MainCalculadora extends JFrame {
    private JTextField pantalla;
    private double numero1, numero2;
    private String operador;
    private CalculadoraController controller;

    public MainCalculadora() {
        controller = new CalculadoraController();

        // Ventana
        setTitle("Calculadora Realista");
        setSize(350, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(60, 63, 65));

        // Pantalla estilo LCD
        pantalla = new JTextField();
        pantalla.setFont(new Font("Digital-7", Font.BOLD, 40)); // fuente tipo calculadora
        pantalla.setHorizontalAlignment(JTextField.RIGHT);
        pantalla.setEditable(false);
        pantalla.setBackground(Color.BLACK);
        pantalla.setForeground(new Color(0, 255, 100));
        pantalla.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 5));
        add(pantalla, BorderLayout.NORTH);

        // Panel de botones
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(60, 63, 65));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.weightx = 1;
        gbc.weighty = 1;

        // Botones con diseño realista
        String[][] botones = {
                {"7","8","9","/"},
                {"4","5","6","*"},
                {"1","2","3","-"},
                {"0",".","C","+"},
                {"√","^","%","="}
        };

        for (int fila = 0; fila < botones.length; fila++) {
            for (int col = 0; col < botones[fila].length; col++) {
                String texto = botones[fila][col];
                JButton boton = new JButton(texto);
                boton.setFont(new Font("Arial", Font.BOLD, 22));
                boton.setFocusPainted(false);

                // Estilos por tipo
                if ("0123456789.".contains(texto)) {
                    boton.setBackground(new Color(230, 230, 230)); // gris claro
                } else if ("C".equals(texto)) {
                    boton.setBackground(new Color(220, 53, 69)); // rojo
                    boton.setForeground(Color.WHITE);
                } else if ("=".equals(texto)) {
                    boton.setBackground(new Color(255, 140, 0)); // naranja
                    boton.setForeground(Color.WHITE);
                    gbc.gridheight = 2; // ocupa dos filas como en calculadoras reales
                } else {
                    boton.setBackground(new Color(100, 149, 237)); // azul
                    boton.setForeground(Color.WHITE);
                }

                boton.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
                gbc.gridx = col;
                gbc.gridy = fila;
                panel.add(boton, gbc);

                // Acción de botones
                boton.addActionListener(e -> {
                    if ("0123456789.".contains(texto)) {
                        pantalla.setText(pantalla.getText() + texto);
                    } else if ("+-*/√^%".contains(texto)) {
                        numero1 = Double.parseDouble(pantalla.getText());
                        operador = texto;
                        pantalla.setText("");
                    } else if ("=".equals(texto)) {
                        numero2 = pantalla.getText().isEmpty() ? 0 : Double.parseDouble(pantalla.getText());
                        double resultado = controller.operar(numero1, numero2, operador);
                        pantalla.setText(String.valueOf(resultado));
                    } else if ("C".equals(texto)) {
                        pantalla.setText("");
                    }
                });

                if ("=".equals(texto)) {
                    gbc.gridheight = 1; // reset después de usar
                }
            }
        }

        add(panel, BorderLayout.CENTER);
        setVisible(true);
    }
}
