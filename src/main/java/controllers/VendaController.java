/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import java.util.ArrayList;
import models.Produto;
import models.Venda;
import resources.Entrada;

/**
 *
 * @author guilherme.freitas4
 */
public class VendaController {

    //Atributos
    private ArrayList<Venda> vendas = new ArrayList();
    private int codigo = 1;

    //Metódo de Criação
    public void salvar(Venda v) {
        v.setCodigo(codigo);
        vendas.add(v);
        codigo++;
    }

    //Método de Leitura
    public void imprimirCadastros() {
        for (int cont = 0; cont < vendas.size(); cont++) {
            vendas.get(cont).imprimeAtributos();
        }
    }

    //Método de Procura
    public Venda procurar(int codigo) {
        for (int cont = 0; cont < vendas.size(); cont++) {
            Venda vendaTemp = vendas.get(cont);
            if (vendaTemp.getCodigo() == codigo) {
                return vendaTemp;
            }
        }
        return null;
    }

    //Método de Edição
    public void editar(Venda v, ProdutoController pc) {
        v.setCliente(Entrada.leiaString("[Edição] Nome do Cliente:"));
        v.getProdutos().clear();
        int codProduto = Entrada.leiaInt("[Edição] Código do Produto a ser Vendido (Digite 0 para parar):");
        while (codProduto != 0) {
            Produto p = pc.procurar(codProduto);
            if (p != null) {
                v.getProdutos().add(p);
                System.out.println("Produto " + p.getNome() + " adicionado!");
            } else {
                System.out.println("Produto não encontrado!");
            }
            codProduto = Entrada.leiaInt("[Edição] Código do Produto a ser Vendido (Digite 0 para parar):");
        }
        v.setDataVenda(Entrada.leiaString("[Edição] Data da Venda:"));
        v.setValorTotal(Entrada.leiaDouble("[Edição] Valor Total:"));
    }

    //Método de Exclusão
    public void excluir(Venda v) {
        vendas.remove(v);
    }
}
