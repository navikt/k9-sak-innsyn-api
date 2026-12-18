package no.nav.sifinnsynapi.common

import assertk.assertThat
import assertk.assertions.isEqualTo
import assertk.assertions.isNull
import org.junit.jupiter.api.Test

class OrgnrMaskeringTest {

    @Test
    fun `viser bare fire siste sifre`() {
        assertThat(maskerOrgnr("896929119")).isEqualTo("*****9119")
    }

    @Test
    fun `tåler korte og manglende verdier`() {
        assertThat(maskerOrgnr("123")).isEqualTo("***")
        assertThat(maskerOrgnr(null)).isNull()
    }
}
