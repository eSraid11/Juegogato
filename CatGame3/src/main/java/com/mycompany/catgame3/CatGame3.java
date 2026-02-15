/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.catgame3;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CatGame3 extends JFrame implements ActionListener {

    JButton[][] botones = new JButton[3][3];
    boolean turnoX = true; // true = X, false = O
    JButton reiniciar;
    JLabel titulo;
    JLabel contadorVictorias; // Label para mostrar victorias
    int victoriasX = 0; // Contador de victorias de X
    int victoriasO = 0; // Contador de victorias de O

    public CatGame3() {
        setTitle("₍^. .^₎⟆ CAT GAME 2 ₍^. .^₎⟆");
        setSize(1080, 720);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
       
        // Panel superior con título y contador
        JPanel panelSuperior = new JPanel();
        panelSuperior.setLayout(new BorderLayout());
        panelSuperior.setBackground(new Color(240, 248, 255));
        
        // Título
        titulo = new JLabel(" CAT GAME 2 ", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        titulo.setForeground(new Color(70, 130, 180));
        titulo.setBackground(new Color(240, 248, 255));
        titulo.setOpaque(true);
        titulo.setBorder(BorderFactory.createEmptyBorder(10, 0, 5, 0));
        
        // Contador de victorias
        contadorVictorias = new JLabel("X: 0  |  O: 0", SwingConstants.CENTER);
        contadorVictorias.setFont(new Font("Arial", Font.BOLD, 18));
        contadorVictorias.setForeground(new Color(70, 130, 180));
        contadorVictorias.setBackground(new Color(240, 248, 255));
        contadorVictorias.setOpaque(true);
        contadorVictorias.setBorder(BorderFactory.createEmptyBorder(5, 0, 10, 0));
        
        panelSuperior.add(titulo, BorderLayout.NORTH);
        panelSuperior.add(contadorVictorias, BorderLayout.SOUTH);
        
        add(panelSuperior, BorderLayout.NORTH);
        
        // Panel del tablero
        JPanel tablero = new JPanel();
        tablero.setLayout(new GridLayout(3, 3, 5, 5));
        tablero.setBackground(new Color(70, 130, 180));
        
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                botones[i][j] = new JButton("");
                botones[i][j].setFont(new Font("Arial", Font.BOLD, 50));
                botones[i][j].setFocusPainted(false);
                botones[i][j].setBackground(Color.WHITE);
                botones[i][j].setForeground(new Color(70, 130, 180));
                botones[i][j].setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 2));
                botones[i][j].addActionListener(this);
                tablero.add(botones[i][j]);
            }
        }
        
        // Botón reiniciar
        reiniciar = new JButton("🔄 Reiniciar Cat Game 2");
        reiniciar.setFont(new Font("Arial", Font.BOLD, 16));
        reiniciar.setBackground(new Color(70, 130, 180));
        reiniciar.setForeground(Color.WHITE);
        reiniciar.setFocusPainted(false);
        reiniciar.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        reiniciar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        reiniciar.addActionListener(e -> reiniciarJuego());
        
        add(tablero, BorderLayout.CENTER);
        add(reiniciar, BorderLayout.SOUTH);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JButton btn = (JButton) e.getSource();

        if (!btn.getText().equals("")) return;

        // Colocar X o O con sus respectivos colores
        if (turnoX) {
            btn.setText("X");
            btn.setForeground(new Color(220, 20, 60)); // Rojo (Crimson) para X
        } else {
            btn.setText("O");
            btn.setForeground(new Color(30, 144, 255)); // Azul (Dodger Blue) para O
        }
        
        turnoX = !turnoX;

        if (verificarGanador()) {
            String ganador = turnoX ? "O" : "X";
            
            // Incrementar el contador del ganador
            if (ganador.equals("X")) {
                victoriasX++;
            } else {
                victoriasO++;
            }
            
            // Actualizar el label del contador
            actualizarContador();
            
            JOptionPane.showMessageDialog(this,
                    "¡Ganó " + ganador + " 🐱!");
            bloquearTablero();
        } else if (tableroLleno()) {
            JOptionPane.showMessageDialog(this, "¡Empate Gatuno!");
        }
    }

    public boolean verificarGanador() {
        // Verificar filas y columnas
        for (int i = 0; i < 3; i++) {
            if (igual(botones[i][0], botones[i][1], botones[i][2])) return true;
            if (igual(botones[0][i], botones[1][i], botones[2][i])) return true;
        }
        // Verificar diagonales
        if (igual(botones[0][0], botones[1][1], botones[2][2])) return true;
        if (igual(botones[0][2], botones[1][1], botones[2][0])) return true;
        return false;
    }

    public boolean igual(JButton a, JButton b, JButton c) {
        return !a.getText().equals("") &&
               a.getText().equals(b.getText()) &&
               b.getText().equals(c.getText());
    }

    public boolean tableroLleno() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                if (botones[i][j].getText().equals(""))
                    return false;
        return true;
    }

    public void bloquearTablero() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                botones[i][j].setEnabled(false);
    }

    public void reiniciarJuego() {
        turnoX = true;
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++) {
                botones[i][j].setText("");
                botones[i][j].setEnabled(true);
                botones[i][j].setForeground(new Color(70, 130, 180)); // Resetear color
            }
    }
    
    public void actualizarContador() {
        contadorVictorias.setText("🔴 X: " + victoriasX + "  |  🔵 O: " + victoriasO);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CatGame3());
    }
}