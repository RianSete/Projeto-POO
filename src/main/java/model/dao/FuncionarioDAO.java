package main.java.model.dao;

import main.java.model.db.DataBaseConfig;
import main.java.model.entity.Funcionario;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.List;

public class FuncionarioDAO {
    public boolean salvar(Funcionario f) {
        String linha = f.getEmail() + ";" + f.getSenha() + "\n";
        try {
            Files.write(Paths.get(DataBaseConfig.FUNCIONARIOS_FILE), linha.getBytes(), StandardOpenOption.APPEND);
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    public Funcionario buscarPorEmail(String email) {
        try {
            List<String> linhas = Files.readAllLines(Paths.get(DataBaseConfig.FUNCIONARIOS_FILE));
            for (String linha : linhas) {
                String[] partes = linha.split(";");
                if (partes.length == 2 && partes[0].equals(email)) {
                    return new Funcionario(partes[0], partes[1]);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }
}