// SPDX-License-Identifier: GPL-3.0-or-later
package com.maigus.aynehaschool

import org.junit.Assert.assertEquals
import org.junit.Test

/** Règle de l'auteur (21 déc. 2026), en début de mot, n devant une consonne - comme sur ayneha.org. */
class TranscripteurTest {
    private fun cps(t: String) = Transcripteur.texteNaturel(Transcripteur.transcrire(t)).codePoints().toArray().toList()

    @Test fun nDevantConsonne() {
        assertEquals(listOf(0x10FFD2, 0x10FF8B, 0x10FF9C), cps("nda"))   // ŋda
        assertEquals(listOf(0x10FFD2, 0x10FF98, 0x10FF9C), cps("nga"))   // ŋga
        assertEquals(listOf(0x10FFB1, 0x10FF9C), cps("nma"))             // mma
        assertEquals(listOf(0x10FFB2, 0x10FF86, 0x10FF9C), cps("nba"))   // mba
    }

    @Test fun pointInterrogation() {
        assertEquals(true, cps("mey ?").contains(0x2E2E))
    }
}
