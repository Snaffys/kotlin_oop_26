package org.example.list

class CustomArrayList(startSize: Int): CustomList {
    private var inner = IntArray(startSize)
    private var _size = 0

    override val size: Int
        get() = _size

    override fun get(index: Int): Int {
        if ((index < 0) || (index >= _size)) {
            throw IndexOutOfBoundsException()
        }
        return inner[index]
    }

    override fun set(index: Int, value: Int) {
        if ((index < 0) || (index >= _size)) {
            throw IndexOutOfBoundsException()
        }
        inner[index] = value
    }

    override fun add(element: Int) {
        if(_size == inner.size) {
            val newSize = if (inner.size == 0) 1 else inner.size * 2
            resize(newSize)
        }

        inner[_size] = element
        ++_size
    }

    override fun addFirst(element: Int) {
        if(_size == inner.size) {
            val newSize = if (inner.size == 0) 1 else inner.size * 2
            resize(newSize)
        }

        for (i in _size downTo 1) {
            inner[i] = inner[i - 1]
        }

        inner[0] = element
        ++_size
    }

    private fun resize(newSize: Int) {
        val newArray = IntArray(newSize)

        for (i in 0 until _size) {
            newArray[i] = inner[i]
        }

        inner = newArray
    }

    override fun remove(element: Int): Boolean {
        val index = indexOf(element)
        if (index == -1) {
            return false
        }

        for (i in index until _size - 1) {
            inner[i] = inner[i + 1]
        }

        --_size
        return true
    }

    fun removeAt(index: Int): Int {
        if (index < 0 || index >= _size) {
            throw IndexOutOfBoundsException()
        }

        val removed = inner[index]

        for (i in index until _size - 1) {
            inner[i] = inner[i + 1]
        }

        --_size
        return removed
    }

    override fun indexOf(element: Int): Int {
        for (i in 0 until _size) {
            if (inner[i] == element) {
                return i
            }
        }
        return -1
    }

    override fun iterator(): Iterator<Int> {
        return object : Iterator<Int> {
            private var index = 0

            override fun hasNext(): Boolean {
                return index < _size
            }

            override fun next(): Int {
                if (!hasNext()) {
                    throw NoSuchElementException()
                }
                return inner[index++]
            }
        }
    }

    companion object {
        fun customArrayListOf(vararg items: Int) =
            items.fold(CustomArrayList(items.size)) { list, item ->
                list.also { it.add(item) }
            }
    }
}