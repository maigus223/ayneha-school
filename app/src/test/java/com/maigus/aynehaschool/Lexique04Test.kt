// SPDX-License-Identifier: GPL-3.0-or-later
// Copyright (C) 2026 MAIGUS
package com.maigus.aynehaschool

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/** Le contenu repris du lexique 04 : bons nombres d'entrées, et chaque entrée a son écriture AYNEHA. */
class Lexique04Test {
    @Test fun nombres() {
        assertEquals(1501, Lexique04.LEXIQUE.size)
        assertEquals(188, Lexique04.LOCALITES.size)
        assertEquals(95, Lexique04.PATRONYMES.size)
        assertEquals(12, Contenu.MOIS.size)
        assertEquals(7, Contenu.JOURS.size)
        assertEquals(20, Contenu.REGIONS.size)
    }

    @Test fun ecritureAyneha() {
        (Lexique04.LEXIQUE + Lexique04.LOCALITES + Lexique04.PATRONYMES + Contenu.TOUS_LES_MOTS + Contenu.PHRASES + Contenu.REGIONS).forEach { m ->
            assertTrue(m.latin, m.ayneha != null && m.ayneha!!.isNotEmpty())
            assertTrue(m.latin, m.points.any { Ayneha.estAyneha(it) })
        }
    }
}

class HymneEtSyllabesTest {
    @Test fun hymne() {
        assertEquals(19, Contenu.HYMNE.lignes.size)
        assertEquals("biney ga ɲali ŋda naaneyyã.", Contenu.HYMNE.lignes.last().latin)
        // chaque ligne (sauf le titre) a autant de mots AYNEHA que de mots latins
        Contenu.HYMNE.lignes.drop(1).forEach { assertEquals(it.latin, it.latin.split(" ").size, it.mots.size) }
    }

    @Test fun syllabes() {
        assertTrue(Lexique04.SYLLABES.size > 50)
        Lexique04.SYLLABES.forEach { s ->
            assertTrue(Ayneha.CONSONNES.any { it.base == s[0] })
        }
    }

    @Test
    fun anciensMotsAjoutes() {
        val latins = Lexique04.LEXIQUE.map { it.latin }.toSet()
        for (m in listOf("hãdara", "sɔŋɔy", "hɛnna", "jiibi", "hujja", "kãkamãte", "bõshãdey", "buznaynay"))
            assertTrue("$m manque", m in latins)
        assertEquals("sale, saleté", Lexique04.LEXIQUE.first { it.latin == "jiibi" }.francais)
    }
}
