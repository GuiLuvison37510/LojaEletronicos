/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author guilherme.freitas4
 */
public class Produto {

    //Atributos
    private int codigo;
    private String nome;
    private String classificacao;
    private double preco;
    private int qtdeEstoque;

    //Método Construtor
    public Produto(String nome, String classificacao, double preco, int qtdeEstoque) {
        this.nome = nome;
        this.classificacao = classificacao;
        this.preco = preco;
        this.qtdeEstoque = qtdeEstoque;
    }

    public Produto() {

    }

    //Setters e Getters
    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getClassificacao() {
        return classificacao;
    }

    public void setClassificacao(String classificacao) {
        this.classificacao = classificacao;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public int getQtdeEstoque() {
        return qtdeEstoque;
    }

    public void setQtdeEstoque(int qtdeEstoque) {
        this.qtdeEstoque = qtdeEstoque;
    }

    //Outros métodos
    public void imprimeAtributos() {
        System.out.println("DETALHES DO PRODUTO:");
        System.out.println("Código: " + codigo);
        System.out.println("Nome: " + nome);
        System.out.println("Classificação: " + classificacao);
        System.out.println("Preço: " + preco);
        System.out.println("Quantidade em Estoque: " + qtdeEstoque);
        System.out.println("");
    }
}
