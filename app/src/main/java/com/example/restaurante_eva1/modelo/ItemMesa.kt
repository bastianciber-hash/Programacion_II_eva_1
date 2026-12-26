package com.example.restaurante_eva1.modelo
class ItemMesa(val itemMenu: ItemMenu, var cantidad: Int) {
    fun calcularSubtotal(): Int = cantidad * itemMenu.precio
}
