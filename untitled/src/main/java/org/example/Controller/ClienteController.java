package org.example.Controller;

import org.example.Service.ClienteService;

import java.util.List;
import java.util.Scanner;

public class ClienteController {

    ClienteService cliente = new ClienteService();
    Scanner scanner = new Scanner(System.in);

    public void CadastrarCliente(){
        System.out.println("Numero da conta: ");
        cliente.setNumConta(scanner.nextInt());

        System.out.println("Digite seu nome: ");
        cliente.setNomeTitular(scanner.next());
    }
}
