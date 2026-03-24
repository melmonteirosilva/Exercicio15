/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.exercicio15;

import javax.swing.JOptionPane;

/**
 *
 * @author Luiz
 */
public class Exercicio15 {

    public static void main(String[] args) {
        int Idade;
        String Nome;
        
        Nome = JOptionPane.showInputDialog("Digite o Nome");
        Idade = Integer.parseInt(JOptionPane.showInputDialog("Digite a idade"));
        
        if ( Idade >= 15 && Idade <= 25 ){
           JOptionPane.showMessageDialog(null,Nome + ": Aceito!");
        }else{
            JOptionPane.showMessageDialog(null,Nome + ": Não Aceito!");
        }
    }  
}
