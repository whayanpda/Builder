package org.example;

import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PersonagemBuilderTest {

    @Test
    void deveCriarPersonagemComCamposObrigatorios() {
        Personagem personagem = new PersonagemBuilder()
                .setNome("Arthas")
                .setClasse("Paladino")
                .build();

        assertNotNull(personagem);
        assertEquals("Arthas", personagem.getNome());
        assertEquals("Paladino", personagem.getClasse());
        assertEquals(1, personagem.getNivel());
    }

    @Test
    void deveCriarPersonagemCompletoUsandoBuilderFluente() {
        Personagem personagem = new PersonagemBuilder()
                .setNome("Lyra")
                .setClasse("Maga")
                .setRaca("Elfa")
                .setAtributos(8, 14, 18)
                .setEquipamento("Cajado", "Grimorio", "Manto arcano")
                .setBiografia("Estudiosa da torre antiga", "Neutra")
                .build();

        assertEquals("Lyra", personagem.getNome());
        assertEquals("Maga", personagem.getClasse());
        assertEquals("Elfa", personagem.getRaca());
        assertEquals(8, personagem.getForca());
        assertEquals(14, personagem.getDestreza());
        assertEquals(18, personagem.getInteligencia());
        assertEquals("Cajado", personagem.getItemMaoDireita());
        assertEquals("Grimorio", personagem.getItemMaoEsquerda());
        assertEquals("Manto arcano", personagem.getArmadura());
        assertEquals("Estudiosa da torre antiga", personagem.getHistoriaFundo());
        assertEquals("Neutra", personagem.getAlinhamento());
    }

    @Test
    void deveLancarExcecaoQuandoNomeNaoForInformado() {
        IllegalArgumentException excecao = assertThrows(
                IllegalArgumentException.class,
                () -> new PersonagemBuilder()
                        .setClasse("Guerreiro")
                        .build()
        );

        assertTrue(excecao.getMessage().contains("Nome"));
    }

    @Test
    void deveLancarExcecaoQuandoClasseNaoForInformada() {
        IllegalArgumentException excecao = assertThrows(
                IllegalArgumentException.class,
                () -> new PersonagemBuilder()
                        .setNome("Doran")
                        .build()
        );

        assertTrue(excecao.getMessage().contains("Classe"));
    }

    @Test
    void deveLancarExcecaoQuandoNivelForInvalido() throws Exception {
        PersonagemBuilder builder = new PersonagemBuilder()
                .setNome("Mira")
                .setClasse("Cleriga");
        Personagem personagem = obterPersonagemInterno(builder);
        personagem.setNivel(0);

        IllegalArgumentException excecao = assertThrows(
                IllegalArgumentException.class,
                builder::build
        );

        assertTrue(excecao.getMessage().contains("N"));
    }

    @Test
    void deveManterValoresPadraoQuandoCamposOpcionaisNaoForemDefinidos() {
        Personagem personagem = new PersonagemBuilder()
                .setNome("Kael")
                .setClasse("Ladino")
                .build();

        assertEquals(0, personagem.getForca());
        assertEquals(0, personagem.getDestreza());
        assertEquals(0, personagem.getInteligencia());
        assertNull(personagem.getRaca());
        assertNull(personagem.getItemMaoDireita());
        assertNull(personagem.getItemMaoEsquerda());
        assertNull(personagem.getArmadura());
        assertNull(personagem.getHistoriaFundo());
        assertNull(personagem.getAlinhamento());
    }

    private Personagem obterPersonagemInterno(PersonagemBuilder builder) throws Exception {
        Field campoPersonagem = PersonagemBuilder.class.getDeclaredField("personagem");
        campoPersonagem.setAccessible(true);
        return (Personagem) campoPersonagem.get(builder);
    }
}
