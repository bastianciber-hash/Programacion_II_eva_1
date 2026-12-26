package com.example.restaurante_eva1.modelo
class CuentaMesa(val mesa: Int) {
    private val _items: MutableList<ItemMesa> = mutableListOf()
    var aceptaPropina: Boolean = true

    fun agregarItem(itemMesa: ItemMesa) {
        _items.add(itemMesa)
    }

    fun calcularTotalSinPropina(): Int = _items.sumOf { item -> item.calcularSubtotal() }

    fun calcularPropina(): Int =
        if (aceptaPropina) calcularTotalSinPropina() * PORCENTAJE_PROPINA / 100 else 0

    fun calcularTotalConPropina(): Int = calcularTotalSinPropina() + calcularPropina()

    companion object {
        private const val PORCENTAJE_PROPINA = 10
    }
}