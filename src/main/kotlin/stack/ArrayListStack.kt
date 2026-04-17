package org.example.stack

import org.example.list.CustomArrayList
import org.example.list.CustomList

class ArrayListStack(
    private val list: CustomArrayList = CustomArrayList(8)
) : Stack, CustomList by list {

    override val isEmpty: Boolean
        get() = list.size == 0

    override fun push(element: Int) {
        list.add(element)
    }

    override fun pop(): Int {
        if (list.size == 0) {
            throw NoSuchElementException("Stack is empty")
        }

        return list.removeAt(list.size - 1)
    }

    override fun peek(): Int {
        if (list.size == 0) {
            throw NoSuchElementException("Stack is empty")
        }

        return list[list.size - 1]
    }
}