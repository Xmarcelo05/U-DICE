package com.example.udice

import com.example.udice.data.model.*
import com.example.udice.data.remote.supabase.rankedFeedPage
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Test

class RankedFeedPageTest {
    @Test
    fun preferredPostsComeFirstAcrossPages() = runBlocking {
        // Hay más de una página de avisos nuevos de otras facultades.
        val all = (1..150).map { n ->
            Post(n.toString(), "autor", titulo = "Aviso", descripcion = "", categoria = Categoria.AVISO,
                facultad = if (n <= 60) Facultad.CIENCIAS_SALUD else Facultad.INSTITUTO_IDIOMAS,
                alcance = Alcance.GENERAL, fecha = n.toLong())
        }.reversed()
        for (selected in listOf(emptySet(), setOf(Facultad.CIENCIAS_SALUD), Facultad.entries.toSet())) {
            val actual = mutableListOf<Post>()
            var cursor: FeedCursor? = null
            do {
                val page = rankedFeedPage(cursor, selected.isNotEmpty()) { preferred, after, limit ->
                    val rows = all.filter { (it.facultad in selected) == preferred && (after == null || it.fecha < after.date.toLong()) }.take(limit)
                    PostPage(rows, rows.lastOrNull()?.takeIf { rows.size == limit }?.let {
                        FeedCursor(it.fecha.toString(), it.id, preferred)
                    })
                }
                actual += page.posts
                cursor = page.next
            } while (cursor != null)
            assertEquals(all.filter { it.facultad in selected } + all.filter { it.facultad !in selected }, actual)
        }
    }
}
