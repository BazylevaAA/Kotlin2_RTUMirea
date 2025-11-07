package com.example.myapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class Task7Activity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                ContactsListColumn(sampleContacts())
            }
        }
    }
}

data class Contact(
    val name: String,
    val patronymic: String,
    val surname: String,
    val phone: String,
    val address: String
)

//одна карточка
@Composable
fun ContactCardColumn(contact: Contact, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Имя: ${contact.name}", fontSize = 14.sp, textAlign = TextAlign.Center)
        Text("Отчество: ${contact.patronymic}", fontSize = 14.sp, textAlign = TextAlign.Center)
        Text("Фамилия: ${contact.surname}", fontSize = 14.sp, textAlign = TextAlign.Center)
        Text("Мобильный телефон: ${contact.phone}", fontSize = 14.sp, textAlign = TextAlign.Center)
        Text("Адрес: ${contact.address}", fontSize = 14.sp, textAlign = TextAlign.Center)
    }
}

// список
@Composable
fun ContactsListColumn(contacts: List<Contact>) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        contacts.forEach { c ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE0E0E0))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Имя: ${c.name}", fontSize = 14.sp, textAlign = TextAlign.Center)
                    Text("Отчество: ${c.patronymic}", fontSize = 14.sp, textAlign = TextAlign.Center)
                    Text("Фамилия: ${c.surname}", fontSize = 14.sp, textAlign = TextAlign.Center)
                    Text("Мобильный телефон: ${c.phone}", fontSize = 14.sp, textAlign = TextAlign.Center)
                    Text("Адрес: ${c.address}", fontSize = 14.sp, textAlign = TextAlign.Center)
                }
            }
        }
    }
}

// иконка
@Composable
fun ContactRowWithIcon(contact: Contact) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFE0E0E0))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Имя: ${contact.name}", fontSize = 14.sp, textAlign = TextAlign.Center)
                Text("Отчество: ${contact.patronymic}", fontSize = 14.sp, textAlign = TextAlign.Center)
                Text("Фамилия: ${contact.surname}", fontSize = 14.sp, textAlign = TextAlign.Center)
                Text("Мобильный телефон: ${contact.phone}", fontSize = 14.sp, textAlign = TextAlign.Center)
                Text("Адрес: ${contact.address}", fontSize = 14.sp, textAlign = TextAlign.Center)
            }

            Icon(
                imageVector = Icons.Filled.Star,
                contentDescription = null,
                tint = Color(0xFFFF9800),
                modifier = Modifier.size(24.dp)
            )
        }
    }
}

//данные
private fun sampleContacts() = listOf(
    Contact("Евгений", "Андреевич", "Лукашин", "+7 495 495 95 95", "г. Москва, 3-я улица Строителей, д. 25, кв. 12"),
    Contact("Василий", "Егорович", "Кузьмин", "—", "Ивановская область, дер. Крутово, д. 4"),
    Contact("Людмила", "Прокофьевна", "Калугина", "+7 495 788 78 78", "Москва, Большая Никитская, д. 43, кв. 290")
)


@Preview(showSystemUi = true, showBackground = true, name = "Single Contact (Centered)")
@Composable
fun ContactColumnPreview() {
    MaterialTheme {
        ContactCardColumn(sampleContacts().first())
    }
}

@Preview(showSystemUi = true, showBackground = true, name = "List of Contacts (Centered)")
@Composable
fun ListPreview() {
    MaterialTheme {
        ContactsListColumn(sampleContacts())
    }
}

@Preview(showSystemUi = true, showBackground = true, name = "Row with Icon (Centered)")
@Composable
fun RowPreview() {
    MaterialTheme {
        ContactRowWithIcon(sampleContacts().first())
    }
}
