import java.util.ArrayList;
import java.util.List;

public class ListaDeAtendidos {
    private List<Paciente> pacientesAtendidos;
    
    public ListaDeAtendidos() {
        this.pacientesAtendidos = new ArrayList<>();
    }
    
    public void adicionarAtendido(Paciente paciente) {
        if (paciente == null) {
            throw new IllegalArgumentException("Paciente não pode ser nulo");
        }
        
        pacientesAtendidos.add(paciente);
        System.out.println("Paciente " + paciente.getNome() + " foi adicionado à lista de atendidos.");
    }
    
    public void exibirAtendidos() {
        if (pacientesAtendidos.isEmpty()) {
            System.out.println("\n=== LISTA DE ATENDIDOS ===");
            System.out.println("Nenhum paciente foi atendido ainda.");
            System.out.println("==========================\n");
            return;
        }
        
        System.out.println("\n=== LISTA DE PACIENTES ATENDIDOS ===");
        System.out.println("Total de pacientes atendidos: " + pacientesAtendidos.size());
        System.out.println("Ordem de atendimento:");
        
        for (int i = 0; i < pacientesAtendidos.size(); i++) {
            System.out.println((i + 1) + ". " + pacientesAtendidos.get(i));
        }
        System.out.println("=====================================\n");
    }
    
    public boolean pesquisarPaciente(String nomePaciente) {
        if (nomePaciente == null || nomePaciente.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome do paciente não pode ser nulo ou vazio");
        }
        
        for (Paciente paciente : pacientesAtendidos) {
            if (paciente.getNome().equalsIgnoreCase(nomePaciente.trim())) {
                return true;
            }
        }
        return false;
    }
    
    public Paciente buscarPaciente(String nomePaciente) {
        if (nomePaciente == null || nomePaciente.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome do paciente não pode ser nulo ou vazio");
        }
        
        for (Paciente paciente : pacientesAtendidos) {
            if (paciente.getNome().equalsIgnoreCase(nomePaciente.trim())) {
                return paciente;
            }
        }
        return null;
    }
    
    public void exibirPaciente(String nomePaciente) {
        Paciente paciente = buscarPaciente(nomePaciente);
        
        if (paciente != null) {
            System.out.println("\n=== INFORMAÇÕES DO PACIENTE ===");
            System.out.println("Nome: " + paciente.getNome());
            System.out.println("Idade: " + paciente.getIdade());
            System.out.println("Motivo da consulta: " + paciente.getMotivoConsulta());
            System.out.println("Status: ATENDIDO");
            System.out.println("===============================\n");
        } else {
            System.out.println("\nPaciente '" + nomePaciente + "' não foi encontrado na lista de atendidos.\n");
        }
    }
    
    public int getQuantidadeAtendidos() {
        return pacientesAtendidos.size();
    }
    
    public boolean isEmpty() {
        return pacientesAtendidos.isEmpty();
    }
    
    public List<Paciente> getPacientesAtendidos() {
        return new ArrayList<>(pacientesAtendidos);
    }
    
    public void limpar() {
        pacientesAtendidos.clear();
        System.out.println("Lista de pacientes atendidos foi limpa.");
    }
    
    public void exibirEstatisticas() {
        System.out.println("\n=== ESTATÍSTICAS DE ATENDIMENTO ===");
        System.out.println("Total de pacientes atendidos hoje: " + getQuantidadeAtendidos());
        
        if (!isEmpty()) {
            double idadeMedia = pacientesAtendidos.stream()
                    .mapToInt(Paciente::getIdade)
                    .average()
                    .orElse(0.0);
            
            int idadeMinima = pacientesAtendidos.stream()
                    .mapToInt(Paciente::getIdade)
                    .min()
                    .orElse(0);
            
            int idadeMaxima = pacientesAtendidos.stream()
                    .mapToInt(Paciente::getIdade)
                    .max()
                    .orElse(0);
            
            System.out.println("Idade média dos pacientes: " + String.format("%.1f", idadeMedia) + " anos");
            System.out.println("Faixa etária: " + idadeMinima + " - " + idadeMaxima + " anos");
            
            long normais = pacientesAtendidos.stream().filter(p -> p.getPrioridade() == Prioridade.NORMAL).count();
            long idosos = pacientesAtendidos.stream().filter(p -> p.getPrioridade() == Prioridade.IDOSO).count();
            long urgentes = pacientesAtendidos.stream().filter(p -> p.getPrioridade() == Prioridade.URGENTE).count();
            
            System.out.println("\nDistribuição por prioridade:");
            System.out.println("- Pacientes normais: " + normais + " (" + String.format("%.1f", (normais * 100.0 / getQuantidadeAtendidos())) + "%)");
            System.out.println("- Pacientes idosos (65+): " + idosos + " (" + String.format("%.1f", (idosos * 100.0 / getQuantidadeAtendidos())) + "%)");
            System.out.println("- Pacientes urgentes: " + urgentes + " (" + String.format("%.1f", (urgentes * 100.0 / getQuantidadeAtendidos())) + "%)");
            
            System.out.println("\nMotivos de consulta mais frequentes:");
            pacientesAtendidos.stream()
                    .collect(java.util.stream.Collectors.groupingBy(
                            Paciente::getMotivoConsulta,
                            java.util.stream.Collectors.counting()))
                    .entrySet()
                    .stream()
                    .sorted((e1, e2) -> Long.compare(e2.getValue(), e1.getValue()))
                    .forEach(entry -> System.out.println("- " + entry.getKey() + ": " + entry.getValue() + " paciente(s)"));
            
            System.out.println("\nTempo médio de atendimento estimado:");
            System.out.println("- Pacientes normais: 20-30 minutos");
            System.out.println("- Pacientes idosos: 30-45 minutos");
            System.out.println("- Pacientes urgentes: 10-15 minutos");
        }
        System.out.println("===================================\n");
    }
    
    public void exibirRelatorioDetalhado() {
        System.out.println("\n=== RELATÓRIO DETALHADO DE ATENDIMENTOS ===");
        System.out.println("Data/Hora: " + java.time.LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")));
        System.out.println("Total de atendimentos: " + getQuantidadeAtendidos());
        
        if (!isEmpty()) {
            System.out.println("\n--- RESUMO POR PRIORIDADE ---");
            for (Prioridade prioridade : Prioridade.values()) {
                List<Paciente> pacientesPrioridade = pacientesAtendidos.stream()
                        .filter(p -> p.getPrioridade() == prioridade)
                        .collect(java.util.stream.Collectors.toList());
                
                if (!pacientesPrioridade.isEmpty()) {
                    System.out.println("\n" + prioridade.getDescricao() + ":");
                    pacientesPrioridade.forEach(p -> System.out.println("  • " + p.getNome() + " (" + p.getIdade() + " anos) - " + p.getMotivoConsulta()));
                }
            }
            
            System.out.println("\n--- ANÁLISE ESTATÍSTICA ---");
            double idadeMedia = pacientesAtendidos.stream().mapToInt(Paciente::getIdade).average().orElse(0.0);
            System.out.println("Idade média: " + String.format("%.1f", idadeMedia) + " anos");
            
            long pacientesIdosos = pacientesAtendidos.stream().filter(p -> p.getIdade() >= 65).count();
            System.out.println("Pacientes idosos (65+): " + pacientesIdosos + " (" + String.format("%.1f", (pacientesIdosos * 100.0 / getQuantidadeAtendidos())) + "%)");
            
            long pacientesCriancas = pacientesAtendidos.stream().filter(p -> p.getIdade() < 18).count();
            System.out.println("Pacientes menores de 18 anos: " + pacientesCriancas + " (" + String.format("%.1f", (pacientesCriancas * 100.0 / getQuantidadeAtendidos())) + "%)");
        }
        System.out.println("==========================================\n");
    }
}