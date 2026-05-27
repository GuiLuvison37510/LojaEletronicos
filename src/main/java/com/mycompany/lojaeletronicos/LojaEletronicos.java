/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.lojaeletronicos;

import controllers.ClienteController;
import controllers.ProdutoController;
import controllers.VendaController;
import models.Cliente;
import models.Produto;
import models.Venda;
import resources.Entrada;

/**
 *
 * @author guilherme.freitas4
 */
public class LojaEletronicos {

    public static void main(String[] args) {
        ClienteController cc = new ClienteController();
        ProdutoController pc = new ProdutoController();
        VendaController vc = new VendaController();

        int opcao = 0;
        while (opcao != 14) {
            opcao = Entrada.leiaInt("Loja de Eletrônicos:\n"
                    + "[1] Cadastrar um novo cliente\n"
                    + "[2] Listar clientes cadastrados\n"
                    + "[3] Editar um cliente\n"
                    + "[4] Apagar um cliente do sistema\n"
                    + "\n"
                    + "[5] Cadastrar um novo produto\n"
                    + "[6] Buscar produto especifico\n"
                    + "[7] Listar produtos cadastrados\n"
                    + "[8] Editar um produto\n"
                    + "[9] Apagar um produto do sistema\n"
                    + "\n"
                    + "[10] Registrar uma nova venda\n"
                    + "[11] Listar todas as vendas registradas\n"
                    + "[12] Editar um registro de venda\n"
                    + "[13] Apagar um registro de venda\n"
                    + "\n"
                    + "[14] Sair do sistema");

            //Opções para Cliente
            if (opcao == 1) {
                Cliente c = new Cliente();

                c.setNome(Entrada.leiaString("Nome do Cliente:"));
                c.setCpf(Entrada.leiaString("CPF:"));
                c.setEmail(Entrada.leiaString("Email:"));
                c.setTelefone(Entrada.leiaString("Número de Telefone:"));

                cc.salvar(c);
            } else if (opcao == 2) {
                cc.imprimirCadastros();
            } else if (opcao == 3) {
                Cliente c = cc.procurar(Entrada.leiaInt("Digite o código do Cliente:"));
                if (c != null) {
                    cc.editar(c);
                } else {
                    System.out.println("Cliente não encontrado!");
                }
            } else if (opcao == 4) {
                Cliente c = cc.procurar(Entrada.leiaInt("Digite o código do Cliente:"));
                if (c != null) {
                    cc.excluir(c);
                } else {
                    System.out.println("Cliente não encontrado!");
                }
            }

            //Opções para Produto
            if (opcao == 5) {
                Produto p = new Produto();

                p.setNome(Entrada.leiaString("Nome do Produto:"));
                p.setClassificacao(Entrada.leiaString("Classificação:"));
                p.setPreco(Entrada.leiaDouble("Preço:"));
                p.setQtdeEstoque(Entrada.leiaInt("Quantidade em Estoque:"));

                pc.salvar(p);
            } else if (opcao == 6) {
                Produto p = pc.buscar(Entrada.leiaString("Digite o nome do Produto:"));
            } else if (opcao == 7) {
                pc.imprimirCadastros();
            } else if (opcao == 8) {
                Produto p = pc.procurar(Entrada.leiaInt("Digite o código do Produto:"));
                if (p != null) {
                    pc.editar(p);
                } else {
                    System.out.println("Produto não encontrado!");
                }
            } else if (opcao == 9) {
                Produto p = pc.procurar(Entrada.leiaInt("Digite o código do Produto:"));
                if (p != null) {
                    pc.excluir(p);
                } else {
                    System.out.println("Produto não encontrado!");
                }
            }

            //Opções para Venda
            if (opcao == 10) {
                Venda v = new Venda();

                v.setCliente(Entrada.leiaString("Nome do Cliente:"));
                int codProduto = Entrada.leiaInt("Código do Produto a ser Vendido (Digite 0 para parar):");
                while (codProduto != 0) {
                    Produto p = pc.procurar(codProduto);
                    if (p != null) {
                        v.getProdutos().add(p);
                        System.out.println("Produto " + p.getNome() + " adicionado!");
                    } else {
                        System.out.println("Produto não encontrado!");
                    }
                    codProduto = Entrada.leiaInt("Código do Produto a ser Vendido (Digite 0 para parar):");
                }
                v.setDataVenda(Entrada.leiaString("Data da Venda:"));
                v.setValorTotal(Entrada.leiaDouble("Valor Total:"));

                vc.salvar(v);
            } else if (opcao == 11) {
                vc.imprimirCadastros();
            } else if (opcao == 12) {
                Venda v = vc.procurar(Entrada.leiaInt("Digite o código do registro de Venda:"));
                if (v != null) {
                    vc.editar(v, pc);
                } else {
                    System.out.println("Registro de Venda não encontrado!");
                }
            } else if (opcao == 13) {
                Venda v = vc.procurar(Entrada.leiaInt("Digite o código do registro de Venda:"));
                if (v != null) {
                    vc.excluir(v);
                } else {
                    System.out.println("Registro de Venda não encontrado!");
                }
            }
        }

        System.exit(0);
    }
}
