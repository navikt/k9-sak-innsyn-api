package no.nav.sifinnsynapi.common

fun maskerOrgnr(orgnr: String?): String? = when {
    orgnr == null -> null
    orgnr.length <= 4 -> "*".repeat(orgnr.length)
    else -> "*".repeat(orgnr.length - 4) + orgnr.takeLast(4)
}
