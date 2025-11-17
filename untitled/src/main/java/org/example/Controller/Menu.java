package org.example.Controller;

import java.util.Scanner;

public class Menu {

    Scanner scanner = new Scanner(System.in);
    ClienteController cliente = new ClienteController();

    public void Menu(){
        System.out.println("Escolha opcao:\n1 - Cadastrar Cliente\n2 - Depositar\n3 - Sacar\n4 - Relatorio");
        int op = scanner.nextInt();

        if (op == 1){
            cliente.CadastrarCliente();
        }

    }
}
