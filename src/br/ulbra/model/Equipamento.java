
package br.ulbra.model;

public class Equipamento {
    private int id_equipamento;
    private String tag_patrimonio;
    private String tipo;
    private String sala;

    public Equipamento() {
    }
    
    

    public Equipamento(int id_equipamento, String tag_patrimonio, String tipo, String sala) {
        this.id_equipamento = id_equipamento;
        this.tag_patrimonio = tag_patrimonio;
        this.tipo = tipo;
        this.sala = sala;
    }
    
    

    public int getId_equipamento() {
        return id_equipamento;
    }

    public void setId_equipamento(int id_equipamento) {
        this.id_equipamento = id_equipamento;
    }

    public String getTag_patrimonio() {
        return tag_patrimonio;
    }

    public void setTag_patrimonio(String tag_patrimonio) {
        this.tag_patrimonio = tag_patrimonio;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getSala() {
        return sala;
    }

    public void setSala(String sala) {
        this.sala = sala;
    }
    
    
}
