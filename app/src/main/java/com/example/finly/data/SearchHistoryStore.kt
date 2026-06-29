package com.example.finly.data

object SearchHistoryStore {
    private val _history = mutableListOf<String>()

    val history: List<String> get() = _history.toList()

    fun add(query: String) {
        _history.removeAll { it == query }
        _history.add(0, query)
    }

    fun remove(query: String) {
        _history.remove(query)
    }

    fun clear() {
        _history.clear()
    }
}
