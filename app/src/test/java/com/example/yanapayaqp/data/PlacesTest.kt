package com.example.yanapayaqp.data

import java.time.LocalDate
import org.hamcrest.MatcherAssert.assertThat
import org.hamcrest.Matchers.contains
import org.hamcrest.Matchers.everyItem
import org.hamcrest.Matchers.greaterThan
import org.hamcrest.Matchers.hasItem
import org.hamcrest.Matchers.hasSize
import org.hamcrest.Matchers.`is`
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class PlacesTest {

    @Test
    fun catalog_hasFourteenPlaces() {
        assertThat(Places.all, hasSize(14))
    }

    @Test
    fun catalog_idsAreUnique() {
        val ids = Places.all.map { it.id }
        assertEquals(ids.size, ids.distinct().size)
    }

    @Test
    fun catalog_allTranslationsAreFilled() {
        Places.all.forEach { place ->
            listOf(place.name, place.tagline, place.description, place.history, place.tip).forEach { text ->
                text.all().forEach { value ->
                    assertTrue("Empty text in ${place.id}", value.isNotBlank())
                }
            }
            assertTrue("Empty price in ${place.id}", place.price.all().all { it.isNotBlank() })
            assertTrue("Empty bestTime in ${place.id}", place.bestTime.all().all { it.isNotBlank() })
        }
    }

    @Test
    fun catalog_durationsAndCoordinatesAreSane() {
        val places = Places.all
        assertThat(places.map { it.durationMin }, everyItem(greaterThan(0)))
        places.forEach { place ->
            assertTrue("lat out of range in ${place.id}", place.lat in -90.0..90.0)
            assertTrue("lon out of range in ${place.id}", place.lon in -180.0..180.0)
        }
    }

    @Test
    fun everyCategoryHasAtLeastOnePlace() {
        Category.entries.forEach { category ->
            assertThat(
                "Category $category has no places",
                Places.ofCategory(category).isEmpty(),
                `is`(false)
            )
        }
    }

    @Test
    fun find_returnsPlaceById() {
        assertEquals("Plaza de Armas", Places.find("plaza_armas")?.name?.es)
        assertEquals(null, Places.find("no_existe"))
        assertEquals(null, Places.find(null))
    }

    @Test
    fun ofCategory_filtersAndNullReturnsAll() {
        val museums = Places.ofCategory(Category.MUSEOS)
        assertThat(museums, hasSize(1))
        assertThat(museums, everyItem(PlaceMatcher(Category.MUSEOS, Places.all)))
        assertEquals(Places.all.size, Places.ofCategory(null).size)
    }

    @Test
    fun ofIDs_keepsOrderAndSkipsUnknown() {
        val ids = listOf("catedral", "desconocido", "misti", "plaza_armas")
        assertThat(
            Places.ofIDs(ids).map { it.id },
            contains("catedral", "misti", "plaza_armas")
        )
    }

    @Test
    fun placeOfDay_isDeterministicForDate() {
        val date = LocalDate.of(2026, 11, 27)
        assertEquals(Places.placeOfDay(date), Places.placeOfDay(date))
    }

    @Test
    fun placeOfDay_cyclesThroughWholeCatalog() {
        val start = LocalDate.of(2026, 1, 1)
        val picked = (0 until Places.all.size).map { Places.placeOfDay(start.plusDays(it.toLong())) }
        assertThat(picked.distinct(), hasSize(Places.all.size))
    }

    @Test
    fun search_isCaseAndAccentInsensitive() {
        val byPlain = Places.search("misti", Lang.ES)
        assertThat(byPlain.map { it.id }, hasItem("misti"))

        val byUpperAccent = Places.search("VOLCÁN", Lang.ES)
        assertThat(byUpperAccent.map { it.id }, hasItem("misti"))
    }

    @Test
    fun search_matchesAnyLanguageTagline() {
        // "condor" appears in the English tagline of Colca ("condor's flight")
        val results = Places.search("condor", Lang.EN)
        assertThat(results.map { it.id }, hasItem("colca"))
    }

    @Test
    fun search_emptyOrBlankReturnsNothing() {
        assertThat(Places.search("", Lang.ES), hasSize(0))
        assertThat(Places.search("   ", Lang.ES), hasSize(0))
    }

    @Test
    fun search_unrelatedWordReturnsNothing() {
        assertThat(Places.search("astronauta", Lang.ES).isEmpty(), `is`(true))
    }

    @Test
    fun totalMinutes_sumsSelectedPlaces() {
        val route = Places.ofIDs(listOf("plaza_armas", "catedral", "santa_catalina"))
        assertEquals(165, Places.totalMinutes(route))
        assertEquals(0, Places.totalMinutes(emptyList()))
    }

    @Test
    fun placeOfDay_isAlwaysInCatalog() {
        // Place-of-day widget must never fail to find its place
        assertThat(Places.all, hasItem(Places.placeOfDay(LocalDate.of(2026, 3, 1))))
    }
}

/** Asserts that a place belongs to [category] within [catalog]. */
private class PlaceMatcher(
    private val category: Category,
    private val catalog: List<Place>
) : org.hamcrest.BaseMatcher<Place>() {
    override fun matches(item: Any?): Boolean = item is Place && item in catalog && item.category == category
    override fun describeTo(description: org.hamcrest.Description) {
        description.appendText("place of category $category")
    }
}
