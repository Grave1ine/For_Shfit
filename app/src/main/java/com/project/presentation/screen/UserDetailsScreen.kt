package com.project.presentation.screen

import android.content.Intent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.project.domain.model.User
import androidx.core.net.toUri

@Composable
fun UserDetailsScreen(user: User) {
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = user.name,
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
                .clickable {
                    val intent = Intent(Intent.ACTION_SENDTO, "mailto:${user.email}".toUri())
                    context.startActivity(intent)
                }
        ) {
            ListItem(
                headlineContent = { Text(user.email) },
                leadingContent = { Icon(Icons.Default.Email, contentDescription = null) }
            )
        }

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
                .clickable {
                    val intent = Intent(Intent.ACTION_DIAL, "tel:${user.phone}".toUri())
                    context.startActivity(intent)
                }
        ) {
            ListItem(
                headlineContent = { Text(user.phone) },
                leadingContent = { Icon(Icons.Default.Phone, contentDescription = null) }
            )
        }

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
                .clickable {
                    val intent = Intent(Intent.ACTION_VIEW, "geo:0,0?q=${user.address}".toUri())
                    context.startActivity(intent)
                }
        ) {
            ListItem(
                headlineContent = { Text(user.address) },
                leadingContent = { Icon(Icons.Default.Place, contentDescription = null) }
            )
        }
    }
}



@Composable
@Preview
private fun UserDetailsScreenPreview(){
    UserDetailsScreen(User(
        name = "name",
        email = "email",
        phone = "phone",
        address = "address",
        photoUrl = "photoUrl",
    ))
}