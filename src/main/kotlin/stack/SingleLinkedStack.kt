package org.example.stack

import org.example.list.SingleLinkedList


class SingleLinkedStack : SingleLinkedList(), Stack {

    override fun push(element: Int) {
        addFirst(element)
    }

    override fun pop(): Int{
        if (size == 0) {
            throw NoSuchElementException("Stack is empty")
        }

        return removeFirst()
    }

    override fun peek(): Int {
        if (size == 0) {
            throw NoSuchElementException()
        }
        return get(0)
    }

    override val isEmpty: Boolean
        get() = size == 0
}