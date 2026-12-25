// SPDX-License-Identifier: GPL-3.0-or-later
// Copyright (C) 2026 MAIGUS
// AYNEHA School - logiciel conçu et développé par Mahamadou Issiaka MAIGA (MAIGUS)
package com.maigus.aynehaschool

/**
 * Contenu de lecture : de vrais mots songhay, validés par l'auteur de AYNEHA (13 oct. 2026).
 *
 * RÈGLE : un mot ou un texte n'apparaît dans la version publiée que si valide = true. Dans la
 * version de test (debug), tout s'affiche, avec un badge « à valider » sur ce qui ne l'est pas.
 *
 * [ayneha] : l'écriture exacte de l'auteur, mot par mot, dans l'ordre de lecture (nouvelle plage
 * U+10FF7C - U+10FFDD). S'il est absent, l'écriture vient du transcripteur.
 */
data class MotLecture(
    val latin: String,
    val francais: String,
    val valide: Boolean = false,
    val ayneha: List<List<Int>>? = null,
    /** Thème du lexique (« La famille », « Les animaux »...), vide pour les autres listes. */
    val theme: String = "",
) {
    /** Les mots AYNEHA (ordre de lecture). */
    val mots: List<List<Int>>
        get() = ayneha ?: Transcripteur.transcrire(latin).flatten().map { it.points }

    /** Tous les points de code, mots mis bout à bout. */
    val points: List<Int> get() = mots.flatten()

    /** Un seul mot, uniquement des glyphes AYNEHA (utilisable dans l'exercice de composition). */
    val composable: Boolean get() = mots.size == 1 && points.all { Ayneha.estAyneha(it) }
}

/** Une ligne de texte : le latin et l'écriture AYNEHA (mots, ordre de lecture). */
data class LigneTexte(val latin: String, val mots: List<List<Int>>)

data class TexteLecture(
    val titre: String,
    val lignes: List<LigneTexte>,
    val valide: Boolean = false,
    val note: String? = null,
)

object Contenu {

    /** Mots du lexique latin-songhay du projet (Carnet, Convertisseur). */
    val MOTS: List<MotLecture> = listOf(
        MotLecture("hãtumtiira", "carnet (feuille, cahier, bouquin, etc)", valide = true, ayneha = Lexique04.a("\uDBFF\uDF9A\uDBFF\uDFA2\uDBFF\uDF8C\uDBFF\uDFA0\uDBFF\uDFB2\uDBFF\uDF8C\uDBFF\uDFA6\uDBFF\uDF8F\uDBFF\uDF9C")),
        MotLecture("tiira", "note (feuille, cahier, livre, etc)", valide = true, ayneha = Lexique04.a("\uDBFF\uDF8C\uDBFF\uDFA6\uDBFF\uDF8F\uDBFF\uDF9C")),
        MotLecture("gaabu", "enregistrer (garder, etc)", valide = true, ayneha = Lexique04.a("\uDBFF\uDF98\uDBFF\uDFA1\uDBFF\uDF86\uDBFF\uDFA0")),
        MotLecture("naŋ", "annuler (laisser, relâcher, relaxer, etc)", valide = true, ayneha = Lexique04.a("\uDBFF\uDF8D\uDBFF\uDF9C\uDBFF\uDFD2")),
        MotLecture("tuusu", "supprimer (effacer, nettoyer, etc)", valide = true, ayneha = Lexique04.a("\uDBFF\uDF8C\uDBFF\uDFAB\uDBFF\uDF90\uDBFF\uDFA0")),
        MotLecture("kãdji", "épingler (clouer, fixer, etc)", valide = true, ayneha = Lexique04.a("\uDBFF\uDF99\uDBFF\uDFA2\uDBFF\uDF95\uDBFF\uDF9E")),
        MotLecture("zumãdi", "désépingler (faire descendre, etc)", valide = true, ayneha = Lexique04.a("\uDBFF\uDF91\uDBFF\uDFA0\uDBFF\uDF88\uDBFF\uDFA2\uDBFF\uDF8B\uDBFF\uDF9E")),
        MotLecture("fey-fey", "partager (distribuer, etc)", valide = true, ayneha = Lexique04.a("\uDBFF\uDF89\uDBFF\uDF9D\uDBFF\uDFCC-\uDBFF\uDF89\uDBFF\uDF9D\uDBFF\uDFCC")),
        MotLecture("ayyo", "oui", valide = true, ayneha = Lexique04.a("\uDBFF\uDF9C\uDBFF\uDFCB\uDBFF\uDF9F")),
        MotLecture("kala", "non", valide = true, ayneha = Lexique04.a("\uDBFF\uDF99\uDBFF\uDF9C\uDBFF\uDF8E\uDBFF\uDF9C")),
        MotLecture("boori", "OK, bien", valide = true, ayneha = Lexique04.a("\uDBFF\uDF86\uDBFF\uDFA8\uDBFF\uDF8F\uDBFF\uDF9E")),
        MotLecture("ceeci", "rechercher", valide = true, ayneha = Lexique04.a("\uDBFF\uDF93\uDBFF\uDFA3\uDBFF\uDF93\uDBFF\uDF9E")),
        MotLecture("hima", "Titre (ressembler, etc.)", valide = true, ayneha = Lexique04.a("\uDBFF\uDF9A\uDBFF\uDF9E\uDBFF\uDF88\uDBFF\uDF9C")),
        MotLecture("hũkuna", "aujourd'hui (version Zarma), hõ = version de Gao", valide = true, ayneha = Lexique04.a("\uDBFF\uDF9A\uDBFF\uDFAC\uDBFF\uDF99\uDBFF\uDFA0\uDBFF\uDF8D\uDBFF\uDF9C")),
        MotLecture("bi", "hier", valide = true, ayneha = Lexique04.a("\uDBFF\uDF86\uDBFF\uDF9E")),
        MotLecture("naasãte", "gras (bien gras, gros, etc)", valide = true, ayneha = Lexique04.a("\uDBFF\uDF8D\uDBFF\uDFA1\uDBFF\uDF90\uDBFF\uDFA2\uDBFF\uDF8C\uDBFF\uDF9D")),
        MotLecture("margari", "liste (Rassemblement, cumul, collection, etc)", valide = true, ayneha = Lexique04.a("\uDBFF\uDF88\uDBFF\uDF9C\uDBFF\uDFC0\uDBFF\uDF98\uDBFF\uDF9C\uDBFF\uDF8F\uDBFF\uDF9E")),
        MotLecture("kabu-izey", "chiffres", valide = true, ayneha = Lexique04.a("\uDBFF\uDF99\uDBFF\uDF9C\uDBFF\uDF86\uDBFF\uDFA0-\uDBFF\uDF9E\uDBFF\uDF91\uDBFF\uDF9D\uDBFF\uDFCC")),
        MotLecture("kabu-ize", "chiffre", valide = true, ayneha = Lexique04.a("\uDBFF\uDF99\uDBFF\uDF9C\uDBFF\uDF86\uDBFF\uDFA0-\uDBFF\uDF9E\uDBFF\uDF91\uDBFF\uDF9D")),
        MotLecture("gãgani", "espace (zone désherbée, sans herbe, parcelle non aménagée, inoccupée, etc)", valide = true, ayneha = Lexique04.a("\uDBFF\uDF98\uDBFF\uDFA2\uDBFF\uDF98\uDBFF\uDF9C\uDBFF\uDF8D\uDBFF\uDF9E")),
        MotLecture("yee", "retour (reprendre)", valide = true, ayneha = Lexique04.a("\uDBFF\uDF97\uDBFF\uDFA3")),
        MotLecture("goykasiney", "réglages (détail d'un travail, procédure, etc)", valide = true, ayneha = Lexique04.a("\uDBFF\uDF98\uDBFF\uDF9F\uDBFF\uDFCC\uDBFF\uDF99\uDBFF\uDF9C\uDBFF\uDF90\uDBFF\uDF9E\uDBFF\uDF8D\uDBFF\uDF9D\uDBFF\uDFCC")),
        MotLecture("willãdi", "Réinitialiser (faire retourner, faire demi-tour, etc)", valide = true, ayneha = Lexique04.a("\uDBFF\uDF8A\uDBFF\uDF9E\uDBFF\uDFBD\uDBFF\uDFA2\uDBFF\uDF8B\uDBFF\uDF9E")),
        MotLecture("kãbãdo", "sauvegarde (fait de garder sous la main)", valide = true, ayneha = Lexique04.a("\uDBFF\uDF99\uDBFF\uDFA2\uDBFF\uDF86\uDBFF\uDFA2\uDBFF\uDF8B\uDBFF\uDF9F")),
        MotLecture("fattãdi", "exporter (faire sortir)", valide = true, ayneha = Lexique04.a("\uDBFF\uDF89\uDBFF\uDF9C\uDBFF\uDFB9\uDBFF\uDFA2\uDBFF\uDF8B\uDBFF\uDF9E")),
        MotLecture("daŋãdi", "importer (faire entrer, faire mettre, etc)", valide = true, ayneha = Lexique04.a("\uDBFF\uDF8B\uDBFF\uDF9C\uDBFF\uDF9B\uDBFF\uDFA2\uDBFF\uDF8B\uDBFF\uDF9E")),
        MotLecture("yɛ̃gey", "corbeille", valide = true, ayneha = Lexique04.a("\uDBFF\uDF97\uDBFF\uDFA4\uDBFF\uDF98\uDBFF\uDF9D\uDBFF\uDFCC")),
        MotLecture("yeeti", "Restaurer (faire reprendre, faire retourner, faire recommencer, etc)", valide = true, ayneha = Lexique04.a("\uDBFF\uDF97\uDBFF\uDFA3\uDBFF\uDF8C\uDBFF\uDF9E")),
        MotLecture("barmey-ko", "Convertisseur (barmey = changer, ko = propriétaire)", valide = true, ayneha = Lexique04.a("\uDBFF\uDF86\uDBFF\uDF9C\uDBFF\uDFC0\uDBFF\uDF88\uDBFF\uDF9D\uDBFF\uDFCC-\uDBFF\uDF99\uDBFF\uDF9F")),
        MotLecture("kãdjãte", "Épinglée (qui est cloué, fixé, etc)", valide = true, ayneha = Lexique04.a("\uDBFF\uDF99\uDBFF\uDFA2\uDBFF\uDF95\uDBFF\uDFA2\uDBFF\uDF8C\uDBFF\uDF9D")),
        MotLecture("jiibi", "sale", valide = true, ayneha = Lexique04.a("\uDBFF\uDF94\uDBFF\uDFA6\uDBFF\uDF86\uDBFF\uDF9E")),
        MotLecture("hujja", "argument", valide = true, ayneha = Lexique04.a("\uDBFF\uDF9A\uDBFF\uDFA0\uDBFF\uDFC7\uDBFF\uDF9C")),
    )

    /** Les 12 mois de l'année. */
    val MOIS: List<MotLecture> = listOf(
        MotLecture("dadawbeeri", "Janvier", valide = true, ayneha = Lexique04.a("\uDBFF\uDF8B\uDBFF\uDF9C\uDBFF\uDF8B\uDBFF\uDF9C\uDBFF\uDFB6\uDBFF\uDF86\uDBFF\uDFA3\uDBFF\uDF8F\uDBFF\uDF9E")),
        MotLecture("dadawkayna", "Février", valide = true, ayneha = Lexique04.a("\uDBFF\uDF8B\uDBFF\uDF9C\uDBFF\uDF8B\uDBFF\uDF9C\uDBFF\uDFB6\uDBFF\uDF99\uDBFF\uDF9C\uDBFF\uDFCC\uDBFF\uDF8D\uDBFF\uDF9C")),
        MotLecture("gaani", "Mars", valide = true, ayneha = Lexique04.a("\uDBFF\uDF98\uDBFF\uDFA1\uDBFF\uDF8D\uDBFF\uDF9E")),
        MotLecture("gaanibãda", "Avril", valide = true, ayneha = Lexique04.a("\uDBFF\uDF98\uDBFF\uDFA1\uDBFF\uDF8D\uDBFF\uDF9E\uDBFF\uDF86\uDBFF\uDFA2\uDBFF\uDF8B\uDBFF\uDF9C")),
        MotLecture("bĩkuna", "Mai", valide = true, ayneha = Lexique04.a("\uDBFF\uDF86\uDBFF\uDFA7\uDBFF\uDF99\uDBFF\uDFA0\uDBFF\uDF8D\uDBFF\uDF9C")),
        MotLecture("bĩbina", "Juin", valide = true, ayneha = Lexique04.a("\uDBFF\uDF86\uDBFF\uDFA7\uDBFF\uDF86\uDBFF\uDF9E\uDBFF\uDF8D\uDBFF\uDF9C")),
        MotLecture("woyzena", "Juillet", valide = true, ayneha = Lexique04.a("\uDBFF\uDF8A\uDBFF\uDF9F\uDBFF\uDFCC\uDBFF\uDF91\uDBFF\uDF9D\uDBFF\uDF8D\uDBFF\uDF9C")),
        MotLecture("cekɔnna", "Août", valide = true, ayneha = Lexique04.a("\uDBFF\uDF93\uDBFF\uDF9D\uDBFF\uDF99\uDBFF\uDFAA\uDBFF\uDFBB\uDBFF\uDF9C")),
        MotLecture("meehaw", "Septembre", valide = true, ayneha = Lexique04.a("\uDBFF\uDF88\uDBFF\uDFA3\uDBFF\uDF9A\uDBFF\uDF9C\uDBFF\uDFB6")),
        MotLecture("meefeeri", "Octobre", valide = true, ayneha = Lexique04.a("\uDBFF\uDF88\uDBFF\uDFA3\uDBFF\uDF89\uDBFF\uDFA3\uDBFF\uDF8F\uDBFF\uDF9E")),
        MotLecture("hunãzam", "Novembre", valide = true, ayneha = Lexique04.a("\uDBFF\uDF9A\uDBFF\uDFA0\uDBFF\uDF8D\uDBFF\uDFA2\uDBFF\uDF91\uDBFF\uDF9C\uDBFF\uDFB2")),
        MotLecture("cibsi", "Décembre", valide = true, ayneha = Lexique04.a("\uDBFF\uDF93\uDBFF\uDF9E\uDBFF\uDFAE\uDBFF\uDF90\uDBFF\uDF9E")),
    )

    /** Les 7 jours de la semaine, en commençant par samedi (premier jour chez les Songhay). */
    val JOURS: List<MotLecture> = listOf(
        MotLecture("duhãtedji", "Samedi", valide = true, ayneha = Lexique04.a("\uDBFF\uDF8B\uDBFF\uDFA0\uDBFF\uDF9A\uDBFF\uDFA2\uDBFF\uDF8C\uDBFF\uDF9D\uDBFF\uDF95\uDBFF\uDF9E")),
        MotLecture("fahãtedji", "Dimanche", valide = true, ayneha = Lexique04.a("\uDBFF\uDF89\uDBFF\uDF9C\uDBFF\uDF9A\uDBFF\uDFA2\uDBFF\uDF8C\uDBFF\uDF9D\uDBFF\uDF95\uDBFF\uDF9E")),
        MotLecture("mahãtedji", "Lundi", valide = true, ayneha = Lexique04.a("\uDBFF\uDF88\uDBFF\uDF9C\uDBFF\uDF9A\uDBFF\uDFA2\uDBFF\uDF8C\uDBFF\uDF9D\uDBFF\uDF95\uDBFF\uDF9E")),
        MotLecture("bohãtedji", "Mardi", valide = true, ayneha = Lexique04.a("\uDBFF\uDF86\uDBFF\uDF9F\uDBFF\uDF9A\uDBFF\uDFA2\uDBFF\uDF8C\uDBFF\uDF9D\uDBFF\uDF95\uDBFF\uDF9E")),
        MotLecture("woyhãtedji", "Mercredi", valide = true, ayneha = Lexique04.a("\uDBFF\uDF8A\uDBFF\uDF9F\uDBFF\uDFCC\uDBFF\uDF9A\uDBFF\uDFA2\uDBFF\uDF8C\uDBFF\uDF9D\uDBFF\uDF95\uDBFF\uDF9E")),
        MotLecture("tohãtedji", "Jeudi", valide = true, ayneha = Lexique04.a("\uDBFF\uDF8C\uDBFF\uDF9F\uDBFF\uDF9A\uDBFF\uDFA2\uDBFF\uDF8C\uDBFF\uDF9D\uDBFF\uDF95\uDBFF\uDF9E")),
        MotLecture("zĩbuza", "Vendredi", valide = true, ayneha = Lexique04.a("\uDBFF\uDF91\uDBFF\uDFA7\uDBFF\uDF86\uDBFF\uDFA0\uDBFF\uDF91\uDBFF\uDF9C")),
    )

    /** Petites phrases du lexique. */
    val PHRASES: List<MotLecture> = listOf(
        MotLecture("tiira tedji", "nouvelle note (tedji = nouveau)", valide = true, ayneha = listOf(listOf(0x10FF8C, 0x10FFA6, 0x10FF8F, 0x10FF9C), listOf(0x10FF8C, 0x10FF9D, 0x10FF95, 0x10FF9E))),
        MotLecture("tiira ceeci", "rechercher une note", valide = true, ayneha = listOf(listOf(0x10FF8C, 0x10FFA6, 0x10FF8F, 0x10FF9C), listOf(0x10FF93, 0x10FFA3, 0x10FF93, 0x10FF9E))),
        MotLecture("ayneha hãtum ne", "écris ici en AYNEHA", valide = true, ayneha = listOf(listOf(0x10FF9C, 0x10FFCC, 0x10FF8D, 0x10FF9D, 0x10FF9A, 0x10FF9C), listOf(0x10FF9A, 0x10FFA2, 0x10FF8C, 0x10FFA0, 0x10FFB2), listOf(0x10FF8D, 0x10FF9D))),
        MotLecture("tiira kul si", "aucune note", valide = true, ayneha = Lexique04.a("\uDBFF\uDF8C\uDBFF\uDFA6\uDBFF\uDF8F\uDBFF\uDF9C \uDBFF\uDF99\uDBFF\uDFA0\uDBFF\uDFBE \uDBFF\uDF90\uDBFF\uDF9E")),
        MotLecture("tiira tuusãte", "note supprimée", valide = true, ayneha = Lexique04.a("\uDBFF\uDF8C\uDBFF\uDFA6\uDBFF\uDF8F\uDBFF\uDF9C \uDBFF\uDF8C\uDBFF\uDFAB\uDBFF\uDF90\uDBFF\uDFA2\uDBFF\uDF8C\uDBFF\uDF9D")),
        MotLecture("tiira gaabãdo", "note enregistrée", valide = true, ayneha = Lexique04.a("\uDBFF\uDF8C\uDBFF\uDFA6\uDBFF\uDF8F\uDBFF\uDF9C \uDBFF\uDF98\uDBFF\uDFA1\uDBFF\uDF86\uDBFF\uDFA2\uDBFF\uDF8B\uDBFF\uDF9F")),
        MotLecture("ceeciro si", "aucun résultat", valide = true, ayneha = Lexique04.a("\uDBFF\uDF93\uDBFF\uDFA3\uDBFF\uDF93\uDBFF\uDF9E\uDBFF\uDF8F\uDBFF\uDF9F \uDBFF\uDF90\uDBFF\uDF9E")),
        MotLecture("hãtum fondo", "sens d'écriture (fondo = voix, chemin, route, etc)", valide = true, ayneha = Lexique04.a("\uDBFF\uDF9A\uDBFF\uDFA2\uDBFF\uDF8C\uDBFF\uDFA0\uDBFF\uDFB2 \uDBFF\uDF89\uDBFF\uDFA9\uDBFF\uDF8B\uDBFF\uDF9F")),
        MotLecture("wo ma tuusa ?", "supprimer cette note ?", valide = true, ayneha = Lexique04.a("\uDBFF\uDF8A\uDBFF\uDF9F \uDBFF\uDF88\uDBFF\uDF9C \uDBFF\uDF8C\uDBFF\uDFAB\uDBFF\uDF90\uDBFF\uDF9C\u2E2E")),
        MotLecture("goyo wo si yeeti koyne", "cette action est irréversible", valide = true, ayneha = Lexique04.a("\uDBFF\uDF98\uDBFF\uDF9F\uDBFF\uDF97\uDBFF\uDF9F \uDBFF\uDF8A\uDBFF\uDF9F \uDBFF\uDF90\uDBFF\uDF9E \uDBFF\uDF97\uDBFF\uDFA3\uDBFF\uDF8C\uDBFF\uDF9E \uDBFF\uDF99\uDBFF\uDF9F\uDBFF\uDFCC\uDBFF\uDF8D\uDBFF\uDF9D")),
        MotLecture("hãtum bõ", "taille du texte (bõ = tête, taille)", valide = true, ayneha = Lexique04.a("\uDBFF\uDF9A\uDBFF\uDFA2\uDBFF\uDF8C\uDBFF\uDFA0\uDBFF\uDFB2 \uDBFF\uDF86\uDBFF\uDFA9")),
    )

    /** La capitale et les 19 régions du Mali. */
    val REGIONS: List<MotLecture> = listOf(
        MotLecture("bamako", "Bamako (capitale)", valide = true, ayneha = Lexique04.a("\uDBFF\uDF86\uDBFF\uDF9C\uDBFF\uDF88\uDBFF\uDF9C\uDBFF\uDF99\uDBFF\uDF9F")),
        MotLecture("kay", "Kayes (1re région)", valide = true, ayneha = Lexique04.a("\uDBFF\uDF99\uDBFF\uDF9C\uDBFF\uDFCC")),
        MotLecture("kulikoro", "Koulikoro (2e région)", valide = true, ayneha = Lexique04.a("\uDBFF\uDF99\uDBFF\uDFA0\uDBFF\uDF8E\uDBFF\uDF9E\uDBFF\uDF99\uDBFF\uDF9F\uDBFF\uDF8F\uDBFF\uDF9F")),
        MotLecture("sikaso", "Sikasso (3e région)", valide = true, ayneha = Lexique04.a("\uDBFF\uDF90\uDBFF\uDF9E\uDBFF\uDF99\uDBFF\uDF9C\uDBFF\uDF90\uDBFF\uDF9F")),
        MotLecture("segu", "Ségou (4e région)", valide = true, ayneha = Lexique04.a("\uDBFF\uDF90\uDBFF\uDF9D\uDBFF\uDF98\uDBFF\uDFA0")),
        MotLecture("mɔpti", "Mopti (5e région)", valide = true, ayneha = Lexique04.a("\uDBFF\uDF88\uDBFF\uDFAA\uDBFF\uDFB0\uDBFF\uDF8C\uDBFF\uDF9E")),
        MotLecture("tõbuktu", "Tombouctou (6e région)", valide = true, ayneha = Lexique04.a("\uDBFF\uDF8C\uDBFF\uDFA9\uDBFF\uDF86\uDBFF\uDFA0\uDBFF\uDFD0\uDBFF\uDF8C\uDBFF\uDFA0")),
        MotLecture("gaawo", "Gao (7e région)", valide = true, ayneha = Lexique04.a("\uDBFF\uDF98\uDBFF\uDFA1\uDBFF\uDF8A\uDBFF\uDF9F")),
        MotLecture("kidal", "Kidal (8e région)", valide = true, ayneha = Lexique04.a("\uDBFF\uDF99\uDBFF\uDF9E\uDBFF\uDF8B\uDBFF\uDF9C\uDBFF\uDFBE")),
        MotLecture("tawdeni", "Taoudénit (9e région)", valide = true, ayneha = Lexique04.a("\uDBFF\uDF8C\uDBFF\uDF9C\uDBFF\uDFB6\uDBFF\uDF8B\uDBFF\uDF9D\uDBFF\uDF8D\uDBFF\uDF9E")),
        MotLecture("menaka", "Ménaka (10e région)", valide = true, ayneha = Lexique04.a("\uDBFF\uDF88\uDBFF\uDF9D\uDBFF\uDF8D\uDBFF\uDF9C\uDBFF\uDF99\uDBFF\uDF9C")),
        MotLecture("ɲooro", "Nioro (11e région)", valide = true, ayneha = Lexique04.a("\uDBFF\uDF96\uDBFF\uDFA8\uDBFF\uDF8F\uDBFF\uDF9F")),
        MotLecture("kita", "Kita (12e région)", valide = true, ayneha = Lexique04.a("\uDBFF\uDF99\uDBFF\uDF9E\uDBFF\uDF8C\uDBFF\uDF9C")),
        MotLecture("djoyila", "Dioïla (13e région)", valide = true, ayneha = Lexique04.a("\uDBFF\uDF95\uDBFF\uDF9F\uDBFF\uDF97\uDBFF\uDF9E\uDBFF\uDF8E\uDBFF\uDF9C")),
        MotLecture("naara", "Nara (14e région)", valide = true, ayneha = Lexique04.a("\uDBFF\uDF8D\uDBFF\uDFA1\uDBFF\uDF8F\uDBFF\uDF9C")),
        MotLecture("buguni", "Bougouni (15e région)", valide = true, ayneha = Lexique04.a("\uDBFF\uDF86\uDBFF\uDFA0\uDBFF\uDF98\uDBFF\uDFA0\uDBFF\uDF8D\uDBFF\uDF9E")),
        MotLecture("kucaala", "Koutiala (16e région)", valide = true, ayneha = Lexique04.a("\uDBFF\uDF99\uDBFF\uDFA0\uDBFF\uDF93\uDBFF\uDFA1\uDBFF\uDF8E\uDBFF\uDF9C")),
        MotLecture("sã", "San (17e région)", valide = true, ayneha = Lexique04.a("\uDBFF\uDF90\uDBFF\uDFA2")),
        MotLecture("duwãza", "Douentza (18e région)", valide = true, ayneha = Lexique04.a("\uDBFF\uDF8B\uDBFF\uDFA0\uDBFF\uDF8A\uDBFF\uDFA2\uDBFF\uDF91\uDBFF\uDF9C")),
        MotLecture("bãdjagara", "Bandiagara (19e région)", valide = true, ayneha = Lexique04.a("\uDBFF\uDF86\uDBFF\uDFA2\uDBFF\uDF95\uDBFF\uDF9C\uDBFF\uDF98\uDBFF\uDF9C\uDBFF\uDF8F\uDBFF\uDF9C")),
    )

    /** Lexique 04 de l'auteur, rangé par thème (tous les thèmes sauf « Lexique informatique »). */
    val LEXIQUE: List<MotLecture> get() = Lexique04.LEXIQUE

    /** Cercles et communes du Mali, du lexique 04. */
    val LOCALITES: List<MotLecture> get() = Lexique04.LOCALITES

    /** Patronymes songhay du lexique 04 (latin phonétique, orthographe française, AYNEHA de l'auteur). */
    val PATRONYMES: List<MotLecture> get() = Lexique04.PATRONYMES

    /** Tous les mots isolés (niveau « Mots »). */
    val TOUS_LES_MOTS: List<MotLecture> get() = MOTS + MOIS + JOURS

    /** Noms propres (niveau « Noms »). */
    val NOMS: List<MotLecture> get() = REGIONS + LOCALITES + PATRONYMES

    /** Hymne national du Mali en songhay, dans l'écriture AYNEHA de l'auteur (document « Hymne du Mali (Songhay) », version du 20 déc. 2026). */
    val HYMNE = TexteLecture(
        titre = "Hymne national du Mali",
        valide = true,
        lignes = listOf(
            LigneTexte("Hymne National du Mali (Songhay)", Lexique04.a("\uDBFF\uDF88\uDBFF\uDFA1\uDBFF\uDF8E\uDBFF\uDF9E \uDBFF\uDF8E\uDBFF\uDFA1\uDBFF\uDF88\uDBFF\uDF9C \uDBFF\uDF90\uDBFF\uDFA0\uDBFF\uDF86\uDBFF\uDF9F")),
            LigneTexte("maali ni cayɛno ga,", Lexique04.a("\uDBFF\uDF88\uDBFF\uDFA1\uDBFF\uDF8E\uDBFF\uDF9E \uDBFF\uDF8D\uDBFF\uDF9E \uDBFF\uDF93\uDBFF\uDF9C\uDBFF\uDF97\uDBFF\uDFA5\uDBFF\uDF8D\uDBFF\uDF9F \uDBFF\uDF98\uDBFF\uDF9C\uDBFF\uDFDC")),
            LigneTexte("ni annema se,", Lexique04.a("\uDBFF\uDF8D\uDBFF\uDF9E \uDBFF\uDF9C\uDBFF\uDFBB\uDBFF\uDF9D\uDBFF\uDF88\uDBFF\uDF9C \uDBFF\uDF90\uDBFF\uDF9D\uDBFF\uDFDC")),
            LigneTexte("ir yɛdda ni kɔddɔro ga,", Lexique04.a("\uDBFF\uDF9E\uDBFF\uDFC0 \uDBFF\uDF97\uDBFF\uDFA5\uDBFF\uDFB7\uDBFF\uDF9C \uDBFF\uDF8D\uDBFF\uDF9E \uDBFF\uDF99\uDBFF\uDFAA\uDBFF\uDFB7\uDBFF\uDFAA\uDBFF\uDF8F\uDBFF\uDF9F \uDBFF\uDF98\uDBFF\uDF9C\uDBFF\uDFDC")),
            LigneTexte("ir kul ga cɛrɛ di.", Lexique04.a("\uDBFF\uDF9E\uDBFF\uDFC0 \uDBFF\uDF99\uDBFF\uDFA0\uDBFF\uDFBE \uDBFF\uDF98\uDBFF\uDF9C \uDBFF\uDF93\uDBFF\uDFA5\uDBFF\uDF8F\uDBFF\uDFA5 \uDBFF\uDF8B\uDBFF\uDF9E.")),
            LigneTexte("djama fo, anniya fo, addin fo,", Lexique04.a("\uDBFF\uDF95\uDBFF\uDF9C\uDBFF\uDF88\uDBFF\uDF9C \uDBFF\uDF89\uDBFF\uDF9F\uDBFF\uDFDC \uDBFF\uDF9C\uDBFF\uDFBB\uDBFF\uDF9E\uDBFF\uDF97\uDBFF\uDF9C \uDBFF\uDF89\uDBFF\uDF9F\uDBFF\uDFDC \uDBFF\uDF9C\uDBFF\uDFB7\uDBFF\uDF9E\uDBFF\uDFBC \uDBFF\uDF89\uDBFF\uDF9F\uDBFF\uDFDC")),
            LigneTexte("afriki marga sabbu se,", Lexique04.a("\uDBFF\uDF9C\uDBFF\uDFB4\uDBFF\uDF8F\uDBFF\uDF9E\uDBFF\uDF99\uDBFF\uDF9E \uDBFF\uDF88\uDBFF\uDF9C\uDBFF\uDFC0\uDBFF\uDF98\uDBFF\uDF9C \uDBFF\uDF90\uDBFF\uDF9C\uDBFF\uDFAD\uDBFF\uDFA0 \uDBFF\uDF90\uDBFF\uDF9D\uDBFF\uDFDC")),
            LigneTexte("ŋdi iberi farati ka bãgey,", Lexique04.a("\uDBFF\uDFD2\uDBFF\uDF8B\uDBFF\uDF9E \uDBFF\uDF9E\uDBFF\uDF86\uDBFF\uDF9D\uDBFF\uDF8F\uDBFF\uDF9E \uDBFF\uDF89\uDBFF\uDF9C\uDBFF\uDF8F\uDBFF\uDF9C\uDBFF\uDF8C\uDBFF\uDF9E \uDBFF\uDF99\uDBFF\uDF9C \uDBFF\uDF86\uDBFF\uDFA2\uDBFF\uDF98\uDBFF\uDF9D\uDBFF\uDFCC\uDBFF\uDFDC")),
            LigneTexte("kunahɛrɛ wala tarey.", Lexique04.a("\uDBFF\uDF99\uDBFF\uDFA0\uDBFF\uDF8D\uDBFF\uDF9C\uDBFF\uDF9A\uDBFF\uDFA5\uDBFF\uDF8F\uDBFF\uDFA5 \uDBFF\uDF8A\uDBFF\uDF9C\uDBFF\uDF8E\uDBFF\uDF9C \uDBFF\uDF8C\uDBFF\uDF9C\uDBFF\uDF8F\uDBFF\uDF9D\uDBFF\uDFCC.")),
            LigneTexte("ir mo ma kãgey djedjew bõ,", Lexique04.a("\uDBFF\uDF9E\uDBFF\uDFC0 \uDBFF\uDF88\uDBFF\uDF9F \uDBFF\uDF88\uDBFF\uDF9C \uDBFF\uDF99\uDBFF\uDFA2\uDBFF\uDF98\uDBFF\uDF9D\uDBFF\uDFCC \uDBFF\uDF95\uDBFF\uDF9D\uDBFF\uDF95\uDBFF\uDF9D\uDBFF\uDFB6 \uDBFF\uDF86\uDBFF\uDFA9\uDBFF\uDFDC")),
            LigneTexte("ir ba buyã ŋda hawi.", Lexique04.a("\uDBFF\uDF9E\uDBFF\uDFC0 \uDBFF\uDF86\uDBFF\uDF9C \uDBFF\uDF86\uDBFF\uDFA0\uDBFF\uDF97\uDBFF\uDFA2 \uDBFF\uDFD2\uDBFF\uDF8B\uDBFF\uDF9C \uDBFF\uDF9A\uDBFF\uDF9C\uDBFF\uDF8A\uDBFF\uDF9E.")),
            LigneTexte("afriki se ŋda ni se maali,", Lexique04.a("\uDBFF\uDF9C\uDBFF\uDFB4\uDBFF\uDF8F\uDBFF\uDF9E\uDBFF\uDF99\uDBFF\uDF9E \uDBFF\uDF90\uDBFF\uDF9D \uDBFF\uDFD2\uDBFF\uDF8B\uDBFF\uDF9C \uDBFF\uDF8D\uDBFF\uDF9E \uDBFF\uDF90\uDBFF\uDF9D \uDBFF\uDF88\uDBFF\uDFA1\uDBFF\uDF8E\uDBFF\uDF9E\uDBFF\uDFDC")),
            LigneTexte("ir wano ŋga ti ir bɔrcin tara,", Lexique04.a("\uDBFF\uDF9E\uDBFF\uDFC0 \uDBFF\uDF8A\uDBFF\uDF9C\uDBFF\uDF8D\uDBFF\uDF9F \uDBFF\uDFD2\uDBFF\uDF98\uDBFF\uDF9C \uDBFF\uDF8C\uDBFF\uDF9E \uDBFF\uDF9E\uDBFF\uDFC0 \uDBFF\uDF86\uDBFF\uDFAA\uDBFF\uDFC0\uDBFF\uDF93\uDBFF\uDF9E\uDBFF\uDFBC \uDBFF\uDF8C\uDBFF\uDF9C\uDBFF\uDF8F\uDBFF\uDF9C\uDBFF\uDFDC")),
            LigneTexte("afriki se ŋda ni se maali,", Lexique04.a("\uDBFF\uDF9C\uDBFF\uDFB4\uDBFF\uDF8F\uDBFF\uDF9E\uDBFF\uDF99\uDBFF\uDF9E \uDBFF\uDF90\uDBFF\uDF9D \uDBFF\uDFD2\uDBFF\uDF8B\uDBFF\uDF9C \uDBFF\uDF8D\uDBFF\uDF9E \uDBFF\uDF90\uDBFF\uDF9D \uDBFF\uDF88\uDBFF\uDFA1\uDBFF\uDF8E\uDBFF\uDF9E\uDBFF\uDFDC")),
            LigneTexte("ir kul djãga ŋga ti ir ma te affo.", Lexique04.a("\uDBFF\uDF9E\uDBFF\uDFC0 \uDBFF\uDF99\uDBFF\uDFA0\uDBFF\uDFBE \uDBFF\uDF95\uDBFF\uDFA2\uDBFF\uDF98\uDBFF\uDF9C \uDBFF\uDFD2\uDBFF\uDF98\uDBFF\uDF9C \uDBFF\uDF8C\uDBFF\uDF9E \uDBFF\uDF9E\uDBFF\uDFC0 \uDBFF\uDF88\uDBFF\uDF9C \uDBFF\uDF8C\uDBFF\uDF9D \uDBFF\uDF9C\uDBFF\uDFB3\uDBFF\uDF9F.")),
            LigneTexte("yaa hoo... hõ maali,", Lexique04.a("\uDBFF\uDF97\uDBFF\uDFA1 \uDBFF\uDF9A\uDBFF\uDFA8... \uDBFF\uDF9A\uDBFF\uDFA9 \uDBFF\uDF88\uDBFF\uDFA1\uDBFF\uDF8E\uDBFF\uDF9E\uDBFF\uDFDC")),
            LigneTexte("yaa hoo... suba maali,", Lexique04.a("\uDBFF\uDF97\uDBFF\uDFA1 \uDBFF\uDF9A\uDBFF\uDFA8... \uDBFF\uDF90\uDBFF\uDFA0\uDBFF\uDF86\uDBFF\uDF9C \uDBFF\uDF88\uDBFF\uDFA1\uDBFF\uDF8E\uDBFF\uDF9E\uDBFF\uDFDC")),
            LigneTexte("tammaha ga bosu faarey ra,", Lexique04.a("\uDBFF\uDF8C\uDBFF\uDF9C\uDBFF\uDFB1\uDBFF\uDF9C\uDBFF\uDF9A\uDBFF\uDF9C \uDBFF\uDF98\uDBFF\uDF9C \uDBFF\uDF86\uDBFF\uDF9F\uDBFF\uDF90\uDBFF\uDFA0 \uDBFF\uDF89\uDBFF\uDFA1\uDBFF\uDF8F\uDBFF\uDF9D\uDBFF\uDFCC \uDBFF\uDF8F\uDBFF\uDF9C\uDBFF\uDFDC")),
            LigneTexte("biney ga ɲali ŋda naaneyyã.", Lexique04.a("\uDBFF\uDF86\uDBFF\uDF9E\uDBFF\uDF8D\uDBFF\uDF9D\uDBFF\uDFCC \uDBFF\uDF98\uDBFF\uDF9C \uDBFF\uDF96\uDBFF\uDF9C\uDBFF\uDF8E\uDBFF\uDF9E \uDBFF\uDFD2\uDBFF\uDF8B\uDBFF\uDF9C \uDBFF\uDF8D\uDBFF\uDFA1\uDBFF\uDF8D\uDBFF\uDF9D\uDBFF\uDFCB\uDBFF\uDFA2.")),
        ),
    )

    private fun liste(titre: String, mots: List<MotLecture>) = TexteLecture(
        titre = titre,
        valide = mots.all { it.valide },
        lignes = mots.map { LigneTexte(it.latin + "  -  " + it.francais, it.mots) },
    )

    val TEXTES: List<TexteLecture>
        get() = listOf(
            HYMNE,
            liste("Les 7 jours de la semaine", JOURS),
            liste("Les 12 mois de l'année", MOIS),
            liste("La capitale et les régions du Mali", REGIONS),
        )

    /** Ce qui peut être montré : tout en version de test, seulement le validé en version publiée. */
    fun visibles(liste: List<MotLecture>, test: Boolean): List<MotLecture> =
        if (test) liste else liste.filter { it.valide }

    fun textesVisibles(test: Boolean): List<TexteLecture> =
        if (test) TEXTES else TEXTES.filter { it.valide }

    /** Exemples pour la fiche d'une lettre : mots qui contiennent l'une de ses formes. */
    fun exemples(lettre: Lettre, test: Boolean, max: Int = 3): List<MotLecture> {
        val formes = lettre.variantes.values.toSet()
        return visibles(TOUS_LES_MOTS + NOMS, test)
            .filter { m -> m.points.any { it in formes } }
            .sortedBy { m -> m.points.size }
            .take(max)
    }
}
