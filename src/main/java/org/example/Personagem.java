package org.example;

public class Personagem {

    private String nome;
    private String classe;
    private String raca;
    private int nivel;
    private int forca;
    private int destreza;
    private int inteligencia;
    private String itemMaoDireita;
    private String itemMaoEsquerda;
    private String armadura;
    private String historiaFundo;
    private String alinhamento;

    public Personagem() {
        this.nome = "";
        this.classe = "";
        this.nivel = 1;
    }

    // Getters e Setters
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getClasse() { return classe; }
    public void setClasse(String classe) { this.classe = classe; }

    public String getRaca() { return raca; }
    public void setRaca(String raca) { this.raca = raca; }

    public int getNivel() { return nivel; }
    public void setNivel(int nivel) { this.nivel = nivel; }

    public int getForca() { return forca; }
    public void setForca(int forca) { this.forca = forca; }

    public int getDestreza() { return destreza; }
    public void setDestreza(int destreza) { this.destreza = destreza; }

    public int getInteligencia() { return inteligencia; }
    public void setInteligencia(int inteligencia) { this.inteligencia = inteligencia; }

    public String getItemMaoDireita() { return itemMaoDireita; }
    public void setItemMaoDireita(String itemMaoDireita) { this.itemMaoDireita = itemMaoDireita; }

    public String getItemMaoEsquerda() { return itemMaoEsquerda; }
    public void setItemMaoEsquerda(String itemMaoEsquerda) { this.itemMaoEsquerda = itemMaoEsquerda; }

    public String getArmadura() { return armadura; }
    public void setArmadura(String armadura) { this.armadura = armadura; }

    public String getHistoriaFundo() { return historiaFundo; }
    public void setHistoriaFundo(String historiaFundo) { this.historiaFundo = historiaFundo; }

    public String getAlinhamento() { return alinhamento; }
    public void setAlinhamento(String alinhamento) { this.alinhamento = alinhamento; }
}
