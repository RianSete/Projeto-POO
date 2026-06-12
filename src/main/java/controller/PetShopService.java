package main.java.controller;

import main.java.model.dao.FuncionarioDAO;
import main.java.model.dao.PetDAO;
import main.java.model.dao.ServicoDAO;
import main.java.model.entity.Funcionario;
import main.java.model.entity.Pet;
import main.java.model.entity.Servico;
import main.java.model.entity.TipoServico;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class PetShopService {
    private final FuncionarioDAO funcionarioDAO = new FuncionarioDAO();
    private final PetDAO petDAO = new PetDAO();
    private final ServicoDAO servicoDAO = new ServicoDAO();

    public boolean cadastrarFuncionario(String email, String senha) {
        if (!validarEmail(email) || funcionarioDAO.buscarPorEmail(email) != null) {
            return false;
        }
        return funcionarioDAO.salvar(new Funcionario(email, senha));
    }

    public boolean realizarLogin(String email, String senha) {
        Funcionario f = funcionarioDAO.buscarPorEmail(email);
        return f != null && f.getSenha().equals(senha);
    }

    public void cadastrarPet(String nome, String especie, int idade, String nomeDono) {
        petDAO.salvar(new Pet(nome, especie, idade, nomeDono));
    }

    public List<Pet> listarPetsOrdenados() {
        List<Pet> list = petDAO.listarTodos();
        executarMergeSort(list);
        return list;
    }

    public boolean editarPet(String nomeBusca, String novoNome, String novaEspecie, int novaIdade, String novoDono) {
        Pet novoPet = new Pet(novoNome, novaEspecie, novaIdade, novoDono);
        return petDAO.atualizar(nomeBusca, novoPet);
    }

    public boolean excluirPet(String nomeBusca) {
        return petDAO.excluir(nomeBusca);
    }

    public boolean agendarServico(String nomePet, TipoServico tipo, String dataStr) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate dataParsed = LocalDate.parse(dataStr, formatter);
            return servicoDAO.salvar(new Servico(nomePet, tipo, dataParsed));
        } catch (Exception e) {
            return false;
        }
    }

    public List<Servico> listarServicos() {
        return servicoDAO.listarTodos();
    }

    public boolean validarEmail(String email) {
        return email != null && email.contains("@") && email.contains(".");
    }

    private void executarMergeSort(List<Pet> lista) {
        if (lista.size() < 2) {
            return;
        }
        int mid = lista.size() / 2;
        List<Pet> left = new ArrayList<>(lista.subList(0, mid));
        List<Pet> right = new ArrayList<>(lista.subList(mid, lista.size()));

        executarMergeSort(left);
        executarMergeSort(right);

        int i = 0, j = 0, k = 0;
        while (i < left.size() && j < right.size()) {
            if (left.get(i).compareTo(right.get(j)) <= 0) {
                lista.set(k++, left.get(i++));
            } else {
                lista.set(k++, right.get(j++));
            }
        }
        while (i < left.size()) {
            lista.set(k++, left.get(i++));
        }
        while (j < right.size()) {
            lista.set(k++, right.get(j++));
        }
    }
}