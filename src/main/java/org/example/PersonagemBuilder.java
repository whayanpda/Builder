package org.example;

public class PersonagemBuilder {

    private Personagem personagem;

    public PersonagemBuilder() {
        personagem = new Personagem();
    }

    public Personagem build() {
        if (personagem.getNome().equals("")) {
            throw new IllegalArgumentException("Nome inválido: O personagem precisa de um nome.");
        }
        if (personagem.getClasse().equals("")) {
            throw new IllegalArgumentException("Classe inválida: Escolha uma classe para o personagem.");
        }
        if (personagem.getNivel() <= 0) {
            throw new IllegalArgumentException("Nível inválido.");
        }
        return personagem;
    }

    public PersonagemBuilder setNome(String nome) {
        personagem.setNome(nome);
        return this;
    }

    public PersonagemBuilder setClasse(String classe) {
        personagem.setClasse(classe);
        return this;
    }

    public PersonagemBuilder setRaca(String raca) {
        personagem.setRaca(raca);
        return this;
    }

    public PersonagemBuilder setAtributos(int forca, int destreza, int inteligencia) {
        personagem.setForca(forca);
        personagem.setDestreza(destreza);
        personagem.setInteligencia(inteligencia);
        return this;
    }

    public PersonagemBuilder setEquipamento(String maoDireita, String maoEsquerda, String armadura) {
        personagem.setItemMaoDireita(maoDireita);
        personagem.setItemMaoEsquerda(maoEsquerda);
        personagem.setArmadura(armadura);
        return this;
    }

    public PersonagemBuilder setBiografia(String historia, String alinhamento) {
        personagem.setHistoriaFundo(historia);
        personagem.setAlinhamento(alinhamento);
        return this;
    }
}