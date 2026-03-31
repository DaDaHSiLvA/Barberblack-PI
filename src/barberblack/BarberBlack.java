package barberblack;

import java.util.Scanner;

public class BarberBlack {

    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        int opcao = 0;
        
        Cliente clienteCadastrado = null;
        Profissional profissionalCadastrado = null;
        Servico servicoCadastrado = null;
        Agendamento agendamentoRealizado = null;

        System.out.println("=== SISTEMA BARBERBLACK COMPLETO (FINAL) ===");

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1 - Cadastrar Cliente");
            System.out.println("2 - Cadastrar Profissional");
            System.out.println("3 - Cadastrar Serviço (COM PREÇO)");
            System.out.println("4 - Fazer Agendamento");
            System.out.println("5 - Ver Comprovante");
            System.out.println("0 - Sair");
            System.out.print("Opcao: ");
            
            opcao = input.nextInt();
            input.nextLine();

            switch (opcao) {
                case 1:
                    System.out.println("--- Novo Cliente ---");
                    clienteCadastrado = new Cliente();
                    clienteCadastrado.setId(1);
                    System.out.print("Nome: ");
                    clienteCadastrado.setNome(input.nextLine());
                    System.out.print("Telefone: ");
                    clienteCadastrado.setTelefone(input.nextLine());
                    System.out.println("Cliente OK!");
                    break;

                case 2:
                    System.out.println("--- Novo Profissional ---");
                    profissionalCadastrado = new Profissional();
                    profissionalCadastrado.setId(1);
                    System.out.print("Nome: ");
                    profissionalCadastrado.setNome(input.nextLine());
                    System.out.print("Email: ");
                    profissionalCadastrado.setEmail(input.nextLine());
                    System.out.println("Profissional OK!");
                    break;

                case 3:
                    System.out.println("--- Novo Serviço ---");
                    servicoCadastrado = new Servico();
                    servicoCadastrado.setId(1);
                    System.out.print("Nome do Serviço (ex: Corte): ");
                    servicoCadastrado.setNome(input.nextLine());
                    System.out.print("Preço (ex: 30,00): ");
                    servicoCadastrado.setPreco(input.nextDouble());
                    input.nextLine(); // Limpa buffer
                    System.out.println("Serviço OK!");
                    break;

                case 4:
                    System.out.println("--- Agendando ---");
                    if (clienteCadastrado == null || profissionalCadastrado == null || servicoCadastrado == null) {
                        System.out.println("ERRO: Cadastre Cliente(1), Profissional(2) e Serviço(3) antes!");
                    } else {
                        agendamentoRealizado = new Agendamento();
                        agendamentoRealizado.setCliente(clienteCadastrado);
                        agendamentoRealizado.setProfissional(profissionalCadastrado);
                        agendamentoRealizado.setServico(servicoCadastrado);
                        System.out.print("Data e Hora: ");
                        agendamentoRealizado.setDataHora(input.nextLine());
                        System.out.println("Agendamento Concluído!");
                    }
                    break;

                case 5:
                    if (agendamentoRealizado != null) {
                        System.out.println(agendamentoRealizado.getDetalhes());
                    } else {
                        System.out.println("Nada agendado ainda.");
                    }
                    break;
                    
                case 0:
                    System.out.println("Saindo...");
                    break;
                    
                default:
                    System.out.println("Opcao invalida!");
                    break;
            }

        } while (opcao != 0);
    }
}