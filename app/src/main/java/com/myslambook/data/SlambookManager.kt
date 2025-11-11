package com.myslambook.data

object SlambookManager {
    private val slambooks = mutableListOf<Slambook>()

    // Slambook CRUD operations
    fun getAllSlambooks(): List<Slambook> = slambooks.toList()

    fun addSlambook(slambook: Slambook) {
        slambooks.add(slambook)
    }

    fun getSlambookById(id: String): Slambook? {
        return slambooks.find { it.id == id }
    }

    fun updateSlambook(slambook: Slambook) {
        val index = slambooks.indexOfFirst { it.id == slambook.id }
        if (index != -1) {
            slambooks[index] = slambook
        }
    }

    fun deleteSlambook(id: String) {
        slambooks.removeAll { it.id == id }
    }

    // Entry operations
    fun addEntryToSlambook(slambookId: String, entry: SlambookEntry) {
        val slambook = getSlambookById(slambookId)
        slambook?.entries?.add(entry)
    }

    fun getAllEntriesFromSlambook(slambookId: String): List<SlambookEntry> {
        return getSlambookById(slambookId)?.entries ?: emptyList()
    }

    fun updateEntry(slambookId: String, entry: SlambookEntry) {
        val slambook = getSlambookById(slambookId)
        val index = slambook?.entries?.indexOfFirst { it.id == entry.id }
        if (slambook != null && index != null && index != -1) {
            slambook.entries[index] = entry
        }
    }

    fun deleteEntryFromSlambook(slambookId: String, entryId: String) {
        val slambook = getSlambookById(slambookId)
        slambook?.entries?.removeAll { it.id == entryId }
    }

    // Utility functions
    fun generateId(): String {
        return System.currentTimeMillis().toString()
    }

    // Search functionality
    fun searchEntries(query: String): List<Pair<Slambook, SlambookEntry>> {
        val results = mutableListOf<Pair<Slambook, SlambookEntry>>()
        slambooks.forEach { slambook ->
            slambook.entries.forEach { entry ->
                if (entry.firstName.contains(query, ignoreCase = true) ||
                    entry.lastName.contains(query, ignoreCase = true) ||
                    entry.nickname.contains(query, ignoreCase = true)) {
                    results.add(Pair(slambook, entry))
                }
            }
        }
        return results
    }

    // Get total entry count across all slambooks
    fun getTotalEntryCount(): Int {
        return slambooks.sumOf { it.entries.size }
    }

    // Get recently added entries (across all slambooks)
    fun getRecentEntries(limit: Int = 10): List<Pair<Slambook, SlambookEntry>> {
        val allEntries = mutableListOf<Pair<Slambook, SlambookEntry>>()
        slambooks.forEach { slambook ->
            slambook.entries.forEach { entry ->
                allEntries.add(Pair(slambook, entry))
            }
        }
        return allEntries.sortedByDescending { it.second.timestamp }.take(limit)
    }
}