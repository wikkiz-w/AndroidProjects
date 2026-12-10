package com.example.lab10

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import kotlin.random.Random


data class Cart(
    val products: List<Product>
)

data class Product(
    val id: Int,
    val name: String,
    val price: Int
)

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            ShoppingCartScreen()
        }
    }

    @Composable
    fun ShoppingCartScreen() {
        var products by remember {
            mutableStateOf(
                listOf(
                    Product(0, "Товар #1", 100),
                    Product(1, "Товар #2", 150),
                    Product(2, "Товар #3", 56)
                )
            )
        }

        var totalSum by remember {
            mutableIntStateOf(products.sumOf { it.price })
        }


        Column {
            for (product in products) {
                Text(text = product.name + " - " + product.price + " рублей")
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(text = "Товаров на сумму: $totalSum рублей")

            AddProductSection {
                products = products + Product(
                    id = products.size,
                    name = "Товар #${products.size + 1}",
                    price = Random.nextInt(0, 100)
                )
                totalSum += products.last().price

                totalSum
            }

            RemoveProductSection(products.size) {
                totalSum -= products.last().price
                products = products.dropLast(1)
            }
        }
    }

    @Composable
    fun AddProductSection(
        onAdd: () -> Int
    ) {
        // Если сумма заказа больше 500,
        // показываем сообщение о бесплатной доставке

        val context = LocalContext.current

        Button(onClick = {
            val totalSum = onAdd()
            if (totalSum > 500) {
                Toast.makeText(
                    context,
                    "Доставка бесплатная!",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }) {
            Text(text = "Добавить товар")
        }
    }

    @Composable
    fun RemoveProductSection(
        productSize: Int,
        onRemove: () -> Unit
    ) {
        if (productSize > 0) {
            Button(onClick = onRemove) {
                Text(text = "Удалить товар")
            }
        }
    }
}