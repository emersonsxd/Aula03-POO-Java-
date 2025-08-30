package com.mycompany.aula03;

import javax.swing.*;
import java.awt.event.*;

public class Aula03 {

    public static void main(String[] args) {
        JFrame janela= new JFrame();
        
        janela.setSize(800,600);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setLayout(null);
        janela.setLocationRelativeTo(null);
        janela.setVisible(true);
        janela.setTitle("Primeira janela");
        
        JButton btnAbrir = new JButton("Abrir");
        btnAbrir.setBounds(300,260,200,30);
        
        JTextField campoTexto = new JTextField(20);
        campoTexto.setVisible(true);
        campoTexto.setSize(300,30);
        
        JLabel resultado = new JLabel();
        resultado.setBounds(300,150,80,20);

        janela.add(btnAbrir);
        janela.add(campoTexto);
        janela.add(resultado);
        
                
        
        btnAbrir.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e) {
                String texto = campoTexto.getText();
                resultado.setText(texto);
                JFrame novaJanela = new JFrame();
                novaJanela.setSize(300,300);
                novaJanela.setVisible(true);
                novaJanela.add(resultado);
                resultado.setBounds(300,150,80,20);
               
               
               
                 
                
            }

        });
    }
}
