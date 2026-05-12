package org.example

import kotlin.properties.ReadOnlyProperty
import kotlin.reflect.KProperty

fun divideOrZero(a: Int, b: Int): Int {
    return try {
        a / b
    } catch (e: ArithmeticException) {
        0
    }
}

class Supplier<out T>(private val value: T) {
    fun get(): T {
        return value
    }
}

class Consumer<in T> {
    fun consume(value: T) {
        println(value)
    }
}

var initCount = 0
var initCount3 = 0

class DelegateOwner {
    val item by lazy2 {
        initCount++
        10 + 2
    }

    val item2 by lazy2 {
        "2" + "10"
    }

    val item3 by lazy2 {
        initCount3++
        null
    }
}

class lazy2<T>(private val compute: () -> T) : ReadOnlyProperty<Any?, T> {

    private var value: T? = null
    private var isComputed = false

    override fun getValue(thisRef: Any?, property: KProperty<*>): T {
        if (!isComputed) {
            value = compute()
            isComputed = true
        }

        @Suppress("UNCHECKED_CAST")
        return value as T
    }
}

fun main() {
    if (divideOrZero(10, 2) != 5) {
        error("Incorrect division")
    }
    if (divideOrZero(10, 0) != 0) {
        error("Incorrect division for zero")
    }

    val strSupp: Supplier<String> = Supplier<String>("Supplier value")
    val anySupp: Supplier<Any> = strSupp

    val anyConsumer: Consumer<Any> = Consumer<Any>()
    val strConsumer: Consumer<String> = anyConsumer

    val owner = DelegateOwner()
    if (initCount != 0) {
        error("Not lazy init")
    }

    val res = owner.item
    if (res != 12) {
        error("Not correct res")
    }

    val res2 = owner.item
    if (res2 != 12) {
        error("Not correct res2")
    }

    if (initCount > 1) {
        error("Too much inits")
    }

    val res3 = owner.item3
    if (res3 != null) {
        error("Not correct res3")
    }

    val res32 = owner.item3
    if (res32 != null) {
        error("Not correct res32")
    }

    if (initCount3 > 1) {
        error("Too much inits")
    }
}