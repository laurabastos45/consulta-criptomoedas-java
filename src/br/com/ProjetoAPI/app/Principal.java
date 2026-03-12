package br.com.ProjetoAPI.app;
import br.com.ProjetoAPI.model.CriptoMoeda;
import br.com.ProjetoAPI.service.ConsultaCriptoService;
import br.com.ProjetoAPI.service.HistoricoService;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Principal {
     static void main(String[] args){
        Scanner lerCript = new Scanner(System.in);
        List<CriptoMoeda> lista = new ArrayList<>();
        ConsultaCriptoService service = new ConsultaCriptoService();
        HistoricoService historicoService = new HistoricoService();

        System.out.println("== Consultas de Criptomoeda ==");
        System.out.println("Moedas populares:");
        System.out.println("bitcoin");
        System.out.println("ethereum");
        System.out.println("solana");
        System.out.println("cardano");
        System.out.println("dogecoin");
        System.out.println("Digite 'sair' para encerrar.\n");

        while (true) {
            System.out.println("Informe a criptomoeda que deseja utilizar: ");

            String moeda = lerCript.nextLine();
            moeda = moeda.toLowerCase();

            if(moeda.equalsIgnoreCase("Sair")){
                break;
            }
            try {
                CriptoMoeda cripto = service.buscarMoeda(moeda);

                if (cripto != null) {
                    lista.add(cripto);
                    System.out.println("Moeda encontrada!");
                } else {
                    System.out.println("Moeda não encontrada");
                }

            } catch (IOException | InterruptedException e) {
                System.out.println("Erro ao consultar API");
                e.printStackTrace();
            }

        }
        System.out.println("\nConsultas realizadas:");
        lista.forEach(System.out::println);
        try {
            historicoService.salvarHistorico(lista);
            System.out.println("Histórico salvo no arquivo historico-cripto.txt");
        }catch (IOException e){
            System.out.println("Erro ao consultar historico");
            e.printStackTrace();
        }
        lerCript.close();
    }

}
