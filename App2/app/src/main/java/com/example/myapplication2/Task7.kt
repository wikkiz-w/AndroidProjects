package com.example.myapplication2

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun ContactInfo(
    name: String,
    patronymic: String,
    surname: String,
    phone: String,
    address: String,
    modifier: Modifier = Modifier,
    alignment: Alignment.Horizontal = Alignment.Start
){
    Column(
        modifier = modifier,
        horizontalAlignment = alignment
    ) {
        Text("Имя: $name", fontSize = 14.sp)
        Text("Отчество: $patronymic", fontSize = 14.sp)
        Text("Фамилия: $surname", fontSize = 14.sp)
        Text("Мобильный телефон: $phone", fontSize = 14.sp)
        Text("Адрес: $address", fontSize = 14.sp)
    }

}

@Composable
fun SimpleContact() {
    ContactInfo(
        name = "Евгений",
        patronymic = "Андреевич",
        surname = "Лукичев",
        phone = "+7 900 000-00-01",
        address = "г. Москва, ул. Строителей, д. 23",
        modifier = Modifier.padding(8.dp)
    )
}


@Composable
fun ContactsColumn(){
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        val cardModifier = Modifier
            .fillMaxWidth()
            .background(Color.LightGray)
            .padding(8.dp)

        ContactInfo(
            name = "Евгений",
            patronymic = "Андреевич",
            surname = "Лукичев",
            phone = "+7 900 000-00-01",
            address = "г. Москва, ул. Строителей, д. 23",
            modifier = cardModifier,
            alignment = Alignment.CenterHorizontally
        )

        ContactInfo(
            name = "Анна",
            patronymic = "Ивановна",
            surname = "Смирнова",
            phone = "+7 900 000-00-02",
            address = "г. Москва, ул. Лесная, д. 10",
            modifier = cardModifier,
            alignment = Alignment.CenterHorizontally
        )

        ContactInfo(
            name = "Иван",
            patronymic = "Петрович",
            surname = "Соколов",
            phone = "+7 900 000-00-03",
            address = "г. Москва, ул. Центральная, д. 5",
            modifier = cardModifier,
            alignment = Alignment.CenterHorizontally
        )

    }
}

@Composable
fun ContactRow() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .background(Color.LightGray)
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        ContactInfo(
            name = "Евгений",
            patronymic = "Андреевич",
            surname = "Лукашин",
            phone = "+7 495 495 95 95",
            address = "г. Москва, 3-я улица Строителей, д. 25, кв. 12",
            alignment = Alignment.CenterHorizontally
        )


        Image(
            painter = painterResource(R.drawable.circle),
            contentDescription = "Изображение",
            modifier = Modifier
                .padding(start = 8.dp)
                .size(30.dp)
        )
    }
}


@Preview(showBackground = true)
@Composable
fun Task7Preview1() {
    Box(modifier = Modifier.fillMaxSize()) {
        SimpleContact();
    }
}

@Preview(showBackground = true)
@Composable
fun Task7Preview2() {
    ContactsColumn();
}

@Preview(showBackground = true)
@Composable
fun Task7Preview3() {
    Box(modifier = Modifier.fillMaxSize()) {
        ContactRow()
    }
}