package main.java.view;

import main.java.controller.PetShopService;
import main.java.model.entity.Pet;
import main.java.model.entity.Servico;
import main.java.model.entity.TipoServico;
import java.util.List;

public class MenuPrincipal {
    private final PetShopService service = new PetShopService();

    public void exibir() {
        boolean logado = false;

        System.out.println("=== SISTEMA PETSHOP SERVICE ===");
        
        while (!logado) {
            System.out.println("\n1. Fazer Login");
            System.out.println("2. Cadastrar Novo Funcionario");
            System.out.println("3. Sair do Sistema");
            System.out.print("Escolha uma opcao: ");
            int opcao = EntradaTeclado.lerInteiro();

            if (opcao == 1) {
                logado = executarLogin();
            } else if (opcao == 2) {
                executarCadastroFuncionario();
            } else if (opcao == 3) {
                System.out.println("Encerrando aplicacao...");
                return;
            } else {
                System.out.println("Opcao incorreta. Tente novamente.");
            }
        }

        menuPainelControle();
    }

    private boolean executarLogin() {
        System.out.print("E-mail: ");
        String email = EntradaTeclado.lerTexto();
        System.out.print("Senha: ");
        String senha = EntradaTeclado.lerTexto();

        if (service.realizarLogin(email, senha)) {
            System.out.println("Autenticacao bem-sucedida!");
            return true;
        } else {
            System.out.println("Usuario ou senha incorretos.");
            return false;
        }
    }

    private void executarCadastroFuncionario() {
        System.out.print("Digite o e-mail: ");
        String email = EntradaTeclado.lerTexto();
        System.out.print("Digite a senha: ");
        String senha = EntradaTeclado.lerTexto();

        if (service.cadastrarFuncionario(email, senha)) {
            System.out.println("Funcionario registrado no banco de dados!");
        } else {
            System.out.println("Falha ao registrar. E-mail invalido ou ja cadastrado.");
        }
    }

    private void menuPainelControle() {
        int opcao;
        do {
            System.out.println("\n=== PAINEL OPERACIONAL ===");
            System.out.println("1. Cadastrar Novo Pet");
            System.out.println("2. Listar Pets Cadastrados (Ordem Alfabetica - MergeSort)");
            System.out.println("3. Modificar Dados de um Pet");
            System.out.println("4. Remover Pet do Sistema");
            System.out.println("5. Agendar um Servico");
            System.out.println("6. Ver Agenda de Servicos");
            System.out.println("7. Logout");
            System.out.print("Selecione a acao desejada: ");
            opcao = EntradaTeclado.lerInteiro();

            switch (opcao) {
                case 1:
                    System.out.print("Nome do Animal: ");
                    String nome = EntradaTeclado.lerTexto();
                    System.out.print("Especie: ");
                    String especie = EntradaTeclado.lerTexto();
                    System.out.print("Idade: ");
                    int idade = EntradaTeclado.lerInteiro();
                    System.out.print("Nome do Tutor: ");
                    String dono = EntradaTeclado.lerTexto();
                    service.cadastrarPet(nome, especie, idade, dono);
                    System.out.println("Animal salvo com sucesso.");
                    break;

                case 2:
                    System.out.println("\n--- ANIMAIS CADASTRADOS ---");
                    List<Pet> pets = service.listarPetsOrdenados();
                    for (Pet p : pets) {
                        System.out.println("Pet: " + p.getNome() + " | Especie: " + p.getEspecie() + " | Idade: " + p.getIdade() + " | Tutor: " + p.getNomeDono());
                    }
                    break;

                case 3:
                    System.out.print("Nome do Pet que deseja alterar: ");
                    String busca = EntradaTeclado.lerTexto();
                    System.out.print("Novo Nome: ");
                    String nNome = EntradaTeclado.lerTexto();
                    System.out.print("Nova Especie: ");
                    String nEspecie = EntradaTeclado.lerTexto();
                    System.out.print("Nova Idade: ");
                    int nIdade = EntradaTeclado.lerInteiro();
                    System.out.print("Novo Tutor: ");
                    String nDono = EntradaTeclado.lerTexto();

                    if (service.editarPet(busca, nNome, nEspecie, nIdade, nDono)) {
                        System.out.println("Registro atualizado com sucesso no banco.");
                    } else {
                        System.out.println("Pet nao localizado.");
                    }
                    break;

                case 4:
                    System.out.print("Nome do Pet para remocao: ");
                    String nomeExcluir = EntradaTeclado.lerTexto();
                    if (service.excluirPet(nomeExcluir)) {
                        System.out.println("Registro removido do banco de dados.");
                    } else {
                        System.out.println("Pet nao encontrado.");
                    }
                    break;

                case 5:
                    System.out.print("Nome do Pet: ");
                    String pNome = EntradaTeclado.lerTexto();
                    System.out.println("Servicos: 1-BANHO | 2-TOSA | 3-CONSULTA | 4-VACINA");
                    System.out.print("Opcao de servico: ");
                    int tOpcao = EntradaTeclado.lerInteiro();
                    
                    TipoServico tipo = null;
                    if (tOpcao == 1) tipo = TipoServico.BANHO;
                    else if (tOpcao == 2) tipo = TipoServico.TOSA;
                    else if (tOpcao == 3) tipo = TipoServico.CONSULTA;
                    else if (tOpcao == 4) tipo = TipoServico.VACINA;

                    System.out.print("Data da agenda (DD/MM/AAAA): ");
                    String dataStr = EntradaTeclado.lerTexto();

                    if (tipo != null && service.agendarServico(pNome, tipo, dataStr)) {
                        System.out.println("Procedimento agendado.");
                    } else {
                        System.out.println("Erro no agendamento. Verifique o formato da data.");
                    }
                    break;

                case 6:
                    System.out.println("\n--- CRONOGRAMA DE ATENDIMENTOS ---");
                    List<Servico> servicos = service.listarServicos();
                    for (Servico s : servicos) {
                        System.out.println("Paciente: " + s.getNomePet() + " | Procedimento: " + s.getTipo() + " | Data: " + s.getData());
                    }
                    break;

                case 7:
                    System.out.println("Efetuando encerramento da sessao...");
                    break;

                default:
                    System.out.println("Opcao invalida no menu.");
            }
        } while (opcao != 7);
    }
}