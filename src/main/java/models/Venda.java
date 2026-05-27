/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import java.util.ArrayList;

/**
 *
 * @author guilherme.freitas4
 */
public class Venda {

    //Atributos
    private int codigo;
    private String cliente;
    private ArrayList<Produto> produtos = new ArrayList();
    private String dataVenda;
    private double valorTotal;

    //Métodos Construtores
    public Venda(String cliente, String dataVenda, double valorTotal) {
        this.cliente = cliente;
        this.dataVenda = dataVenda;
        this.valorTotal = valorTotal;
    }

    public Venda() {

    }

    //Setters e Getters
    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public ArrayList<Produto> getProdutos() {
        return produtos;
    }

    public void setProdutos(ArrayList<Produto> produtos) {
        this.produtos = produtos;
    }

    public String getDataVenda() {
        return dataVenda;
    }

    public void setDataVenda(String dataVenda) {
        this.dataVenda = dataVenda;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(double valorTotal) {
        this.valorTotal = valorTotal;
    }

    //Outros métodos
    public void imprimeAtributos() {
        System.out.println("DETALHES DA VENDA:");
        System.out.println("Código: " + codigo);
        System.out.println("Cliente: " + cliente);
        System.out.println("Produtos vendidos: " + produtos.size());
        System.out.println("###");
        for (int cont = 0; cont < this.produtos.size(); cont++) {
            Produto p = produtos.get(cont);
            p.imprimeAtributos();
        }
        System.out.println("###");
        System.out.println("Data da Venda: " + dataVenda);
        System.out.println("Valor Total: " + valorTotal);
        System.out.println("");
    }
}
