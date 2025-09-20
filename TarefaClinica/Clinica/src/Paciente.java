public class Paciente {
    private String nome;
    private int idade;
    private String motivoConsulta;
    private Prioridade prioridade;
    
    public Paciente(String nome, int idade, String motivoConsulta) {
        this.nome = nome;
        this.idade = idade;
        this.motivoConsulta = motivoConsulta;
        this.prioridade = calcularPrioridade(idade, motivoConsulta);
    }
    
    public Paciente(String nome, int idade, String motivoConsulta, Prioridade prioridade) {
        this.nome = nome;
        this.idade = idade;
        this.motivoConsulta = motivoConsulta;
        this.prioridade = prioridade;
    }
    
    private Prioridade calcularPrioridade(int idade, String motivoConsulta) {
        if (idade >= 65) {
            return Prioridade.IDOSO;
        }
        
        String motivo = motivoConsulta.toLowerCase();
        if (motivo.contains("urgente") || motivo.contains("emergência") || 
            motivo.contains("dor") || motivo.contains("febre") || 
            motivo.contains("acidente")) {
            return Prioridade.URGENTE;
        }
        
        return Prioridade.NORMAL;
    }
    
    public String getNome() {
        return nome;
    }
    
    public int getIdade() {
        return idade;
    }
    
    public String getMotivoConsulta() {
        return motivoConsulta;
    }
    
    public Prioridade getPrioridade() {
        return prioridade;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public void setIdade(int idade) {
        this.idade = idade;
        this.prioridade = calcularPrioridade(idade, this.motivoConsulta);
    }
    
    public void setMotivoConsulta(String motivoConsulta) {
        this.motivoConsulta = motivoConsulta;
        this.prioridade = calcularPrioridade(this.idade, motivoConsulta);
    }
    
    public void setPrioridade(Prioridade prioridade) {
        this.prioridade = prioridade;
    }
    
    @Override
    public String toString() {
        return "Paciente: " + nome + " (Idade: " + idade + ", Motivo: " + motivoConsulta + ", Prioridade: " + prioridade.getDescricao() + ")";
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Paciente paciente = (Paciente) obj;
        return nome != null ? nome.equals(paciente.nome) : paciente.nome == null;
    }
    
    @Override
    public int hashCode() {
        return nome != null ? nome.hashCode() : 0;
    }
}