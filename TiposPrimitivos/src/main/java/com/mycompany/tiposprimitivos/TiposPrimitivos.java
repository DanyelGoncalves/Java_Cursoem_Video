/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tiposprimitivos;

import java.util.Scanner;

/**
 *
 * @author naila
 */
public class TiposPrimitivos {

    public static void main(String[] args) {
       /* Scanner teclado = new Scanner(System.in);
        System.out.println("Digite o nome:");    
        String nome = teclado.nextLine();
        System.out.println("Digite a Nota:");
        float nota = teclado.nextFloat();
        ok
        System.out.format("A nota de %s é %.2f \n", nome, nota );     
              */
       String valor = "30.5";
       float idade = Float.parseFloat(valor);
        System.out.printf("idade %.1f", idade);
    }
}
