package main.java.model.dao;

import main.java.model.db.DataBaseConfig;
import main.java.model.entity.Pet;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

public class PetDAO {
    public boolean salvar(Pet pet) {
        String linha = pet.getNome() + ";" + pet.getEspecie() + ";" + pet.getIdade() + ";" + pet.getNomeDono() + "\n";
        try {
            Files.write(Paths.get(DataBaseConfig.PETS_FILE), linha.getBytes(), StandardOpenOption.APPEND);
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    public List<Pet> listarTodos() {
        List<Pet> lista = new ArrayList<>();
        try {
            List<String> linhas = Files.readAllLines(Paths.get(DataBaseConfig.PETS_FILE));
            for (String linha : linhas) {
                String[] partes = linha.split(";");
                if (partes.length == 4) {
                    lista.add(new Pet(partes[0], partes[1], Integer.parseInt(partes[2]), partes[3]));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public boolean atualizar(String nomeBusca, Pet novoPet) {
        try {
            List<String> linhas = Files.readAllLines(Paths.get(DataBaseConfig.PETS_FILE));
            List<String> novasLinhas = new ArrayList<>();
            boolean encontrou = false;
            for (String linha : linhas) {
                String[] partes = linha.split(";");
                if (partes.length == 4 && partes[0].equals(nomeBusca)) {
                    String novaLinha = novoPet.getNome() + ";" + novoPet.getEspecie() + ";" + novoPet.getIdade() + ";" + novoPet.getNomeDono();
                    novasLinhas.add(novaLinha);
                    encontrou = true;
                } else {
                    novasLinhas.add(linha);
                }
            }
            if (encontrou) {
                Files.write(Paths.get(DataBaseConfig.PETS_FILE), novasLinhas);
                return true;
            }
            return false;
        } catch (IOException e) {
            return false;
        }
    }

    public boolean excluir(String nomeBusca) {
        try {
            List<String> linhas = Files.readAllLines(Paths.get(DataBaseConfig.PETS_FILE));
            List<String> novasLinhas = new ArrayList<>();
            boolean encontrou = false;
            for (String linha : linhas) {
                String[] partes = linha.split(";");
                if (partes.length == 4 && partes[0].equals(nomeBusca)) {
                    encontrou = true;
                } else {
                    novasLinhas.add(linha);
                }
            }
            if (encontrou) {
                Files.write(Paths.get(DataBaseConfig.PETS_FILE), novasLinhas);
                return true;
            }
            return false;
        } catch (IOException e) {
            return false;
        }
    }
}