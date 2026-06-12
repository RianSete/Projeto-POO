package main.java.model.db;

import java.io.File;
import java.io.IOException;

public class DB {
    public static void init() {
        createFileIfNotExists(DataBaseConfig.FUNCIONARIOS_FILE);
        createFileIfNotExists(DataBaseConfig.PETS_FILE);
        createFileIfNotExists(DataBaseConfig.SERVICOS_FILE);
    }

    private static void createFileIfNotExists(String filePath) {
        File file = new File(filePath);
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                throw new RuntimeException("Erro ao criar arquivo: " + filePath, e);
            }
        }
    }
}