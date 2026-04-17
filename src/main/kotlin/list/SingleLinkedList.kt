package org.example.list

open class SingleLinkedList : CustomList {

    private class Node(var value: Int) {
        var next: Node? = null
    }

    private var head: Node? = null
    private var _size = 0

    override val size: Int
        get() = _size

    override operator fun get(index: Int): Int {
        var current = head
        var i = 0

        while (current != null) {
            if (i == index) {
                return current.value
            }
            current = current.next
            ++i
        }

        throw IndexOutOfBoundsException()
    }

    override operator fun set(index: Int, value: Int) {
        var current = head
        var i = 0

        while (current != null) {
            if (i == index) {
                current.value = value
                return
            }
            current = current.next
            ++i
        }

        throw IndexOutOfBoundsException()
    }

    override fun add(element: Int) {
        val newNode = Node(element)

        if (head == null) {
            head = newNode
        } else {
            var current = head
            while (current?.next != null) {
                current = current.next
            }
            current?.next = newNode
        }

        ++_size
    }

    override fun addFirst(element: Int) {
        val newNode = Node(element)
        newNode.next = head
        head = newNode
        ++_size
    }

    override fun remove(element: Int): Boolean {
        var current = head
        var previous: Node? = null

        while (current != null) {
            if (current.value == element) {
                if (previous == null) {
                    head = current.next
                } else {
                    previous.next = current.next
                }

                --_size
                return true
            }

            previous = current
            current = current.next
        }

        return false
    }

    fun removeFirst(): Int {
        val currentHead = head ?: throw NoSuchElementException()

        val value = currentHead.value
        head = currentHead.next
        --_size

        return value
    }

    override fun indexOf(element: Int): Int {
        var current = head
        var i = 0

        while (current != null) {
            if (current.value == element) {
                return i
            }
            current = current.next
            ++i
        }

        return -1
    }

    override fun iterator(): Iterator<Int> {
        return object : Iterator<Int> {
            var current = head

            override fun hasNext(): Boolean {
                return current != null
            }

            override fun next(): Int {
                val node = current ?: throw NoSuchElementException()

                val value = node.value
                current = node.next

                return value
            }
        }
    }

    companion object {
        fun singleLinkedListOf(vararg items: Int) =
            items.fold(SingleLinkedList()) { list, item ->
                list.also { it.add(item) }
            }
    }
}