package br.com.ProjetoAPI.service;
import br.com.ProjetoAPI.model.CriptoMoeda;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class HistoricoService {
    public void salvarHistorico(List<CriptoMoeda> lista)throws IOException {

        try (FileWriter writer = new FileWriter("historico-cripto.txt",true)) {

            writer.write("Historico de consultas\n");
            writer.write("---------------------\n");

            for (CriptoMoeda item : lista) {
                writer.write(item.toString() + "\n");
            }

        }
    }
}

