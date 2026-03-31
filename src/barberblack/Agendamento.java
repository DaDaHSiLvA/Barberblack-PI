package barberblack;

public class Agendamento {
    
    private Cliente cliente;
    private Profissional profissional;
    private Servico servico;
    private String dataHora;

    public Agendamento() {
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Profissional getProfissional() {
        return profissional;
    }

    public void setProfissional(Profissional profissional) {
        this.profissional = profissional;
    }

    // Métodos novos para o Serviço
    public Servico getServico() {
        return servico;
    }

    public void setServico(Servico servico) {
        this.servico = servico;
    }

    public String getDataHora() {
        return dataHora;
    }

    public void setDataHora(String dataHora) {
        this.dataHora = dataHora;
    }
    
    public String getDetalhes() {
        return """
               
               === COMPROVANTE DE AGENDAMENTO ===
               Cliente: %s
               Profissional: %s
               Serviço: %s (R$ %.2f)
               Data: %s
               ==================================
               """.formatted(cliente.getNome(), 
                             profissional.getNome(), 
                             servico.getNome(), 
                             servico.getPreco(), 
                             dataHora);
    }
}