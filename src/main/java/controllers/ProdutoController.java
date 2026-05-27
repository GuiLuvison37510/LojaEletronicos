/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import java.util.ArrayList;
import models.Produto;
import resources.Entrada;

/**
 *
 * @author guilherme.freitas4
 */
public class ProdutoController {

    //Atributos
    private ArrayList<Produto> produtos = new ArrayList();
    private int codigo = 1;

    //Metódo de Criação
    public void salvar(Produto p) {
        p.setCodigo(codigo);
        produtos.add(p);
        codigo++;
    }

    //Método de Busca
    public Produto buscar(String nome) {
        for (int cont = 0; cont < produtos.size(); cont++) {
            Produto produtoTemp = produtos.get(cont);
            if (produtoTemp.getNome().equals(nome)) {
                produtoTemp.imprimeAtributos();
            }
        }
        return null;
    }

    //Método de Leitura
    public void imprimirCadastros() {
        for (int cont = 0; cont < produtos.size(); cont++) {
            produtos.get(cont).imprimeAtributos();
        }
    }

    //Método de Procura
    public Produto procurar(int codigo) {
        for (int cont = 0; cont < produtos.size(); cont++) {
            Produto produtoTemp = produtos.get(cont);
            if (produtoTemp.getCodigo() == codigo) {
                return produtoTemp;
            }
        }
        return null;
    }

    //Método de Edição
    public void editar(Produto p) {
        p.setNome(Entrada.leiaString("[Edição] Nome do Produto:"));
        p.setClassificacao(Entrada.leiaString("[Edição] Classificação:"));
        p.setPreco(Entrada.leiaDouble("[Edição] Preço:"));
        p.setQtdeEstoque(Entrada.leiaInt("[Edição] Quantidade em estoque:"));
    }

    //Método de Exclusão
    public void excluir(Produto p) {
        produtos.remove(p);
    }
}
