package org.example.Service;

public class ClienteService {
    private int numConta;
    private String nomeTitular;
    private float saldo = 0;

    public void setNumConta(int numConta){
        this.numConta = numConta;
    }
    public int getNumConta(){
        return numConta;
    }

    public void setNomeTitular(String nomeTitular){
        this.nomeTitular = nomeTitular;
    }
    public String getNomeTitular(){
        return nomeTitular;
    }


    public float getSaldo(){
        return saldo;
    }
}
