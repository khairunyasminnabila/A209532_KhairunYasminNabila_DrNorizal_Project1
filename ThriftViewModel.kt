package com.example.a209532_khairunyasminnabila_drnorizal_project1

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

data class ThriftItem(
    val id: Int,
    val imageRes: Int, // Tukar dari emoji ke Int
    val name: String,
    val price: String,
    val category: String,
    val condition: String,
    val size: String
)

class ThriftViewModel : ViewModel() {
    var thriftItems by mutableStateOf(
        listOf(
            // Ganti R.drawable.img_tee dengan nama fail gambar awak
            ThriftItem(1, R.drawable.img_tee, "Vintage Tee", "RM25", "Tops", "Like New", "M"),
            ThriftItem(2, R.drawable.img_jeans, "Levi's Jeans", "RM40", "Pants", "Good", "L"),
            ThriftItem(3, R.drawable.img_dress, "Summer Dress", "RM35", "Dress", "Brand New", "S"),
            ThriftItem(4, R.drawable.img_shoes, "Nike Air", "RM50", "Shoes", "Used", "42")
        )
    )
        private set

    var savedItemIds by mutableStateOf(setOf<Int>())
        private set

    fun addItem(imageRes: Int, name: String, price: String, category: String, condition: String, size: String) {
        val newId = (thriftItems.maxOfOrNull { it.id } ?: 0) + 1
        val newItem = ThriftItem(newId, imageRes, name, price, category, condition, size)
        thriftItems = thriftItems + newItem
    }

    fun toggleSave(id: Int) {
        savedItemIds = if (id in savedItemIds) savedItemIds - id else savedItemIds + id
    }

    fun getItemById(id: Int): ThriftItem? {
        return thriftItems.find { it.id == id }
    }
}