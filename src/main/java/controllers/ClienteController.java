/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import java.util.ArrayList;
import models.Cliente;
import resources.Entrada;

/**
 *
 * @author guilherme.freitas4
 */
public class ClienteController {

    //Atributos
    private ArrayList<Cliente> clientes = new ArrayList();
    private int codigo = 1;

    //Metódo de Criação
    public void salvar(Cliente c) {
        c.setCodigo(codigo);
        clientes.add(c);
        codigo++;
    }

    //Método de Leitura
    public void imprimirCadastros() {
        for (int cont = 0; cont < clientes.size(); cont++) {
            clientes.get(cont).imprimeAtributos();
        }
    }

    //Método de Procura
    public Cliente procurar(int codigo) {
        for (int cont = 0; cont < clientes.size(); cont++) {
            Cliente clienteTemp = clientes.get(cont);
            if (clienteTemp.getCodigo() == codigo) {
                return clienteTemp;
            }
        }
        return null;
    }

    //Método de Edição
    public void editar(Cliente c) {
        c.setNome(Entrada.leiaString("[Edição] Nome do Cliente:"));
        c.setCpf(Entrada.leiaString("[Edição] CPF:"));
        c.setEmail(Entrada.leiaString("[Edição] Email:"));
        c.setTelefone(Entrada.leiaString("[Edição] Número de Telefone:"));
    }

    //Método de Exclusão
    public void excluir(Cliente c) {
        clientes.remove(c);
    }
}
