package main.java.model.dao;

import main.java.model.db.DataBaseConfig;
import main.java.model.entity.Servico;
import main.java.model.entity.TipoServico;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ServicoDAO {
    public boolean salvar(Servico s) {
        String linha = s.getNomePet() + ";" + s.getTipo().name() + ";" + s.getData().toString() + "\n";
        try {
            Files.write(Paths.get(DataBaseConfig.SERVICOS_FILE), linha.getBytes(), StandardOpenOption.APPEND);
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    public List<Servico> listarTodos() {
        List<Servico> lista = new ArrayList<>();
        try {
            List<String> linhas = Files.readAllLines(Paths.get(DataBaseConfig.SERVICOS_FILE));
            for (String linha : linhas) {
                String[] partes = linha.split(";");
                if (partes.length == 3) {
                    lista.add(new Servico(partes[0], TipoServico.valueOf(partes[1]), LocalDate.parse(partes[2])));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return lista;
    }
}