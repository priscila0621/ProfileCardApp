package ni.edu.uam.profilecardapp.ui.components


import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.res.painterResource // 👈 AQUÍ
import androidx.compose.animation.animateContentSize
import ni.edu.uam.profilecardapp.data.model.User

@Composable
fun ProfileCard(user: User, isProfile: Boolean = false) {

    var liked by remember { mutableStateOf(false) }
    var likesCount by remember { mutableStateOf(user.likes) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .animateContentSize(),
        shape = MaterialTheme.shapes.large,
        elevation = CardDefaults.cardElevation(6.dp)
    ) {

        Column {

            // 📸 Imagen principal
            Box {

                if (isProfile) {
                    // 👤 Imagen circular (perfil)
                    Image(
                        painter = painterResource(id = user.imageRes),
                        contentDescription = "Foto de ${user.name}",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(120.dp)
                            .clip(CircleShape)
                            .align(Alignment.Center)
                            .padding(12.dp)
                    )
                } else {
                    // 🧱 Imagen normal (post)
                    Image(
                        painter = painterResource(id = user.imageRes),
                        contentDescription = "Post de ${user.name}",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(220.dp)
                    )
                }
            }

            Column(modifier = Modifier.padding(16.dp)) {

                // 👤 Nombre + icono
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.Person, contentDescription = null)

                    Spacer(modifier = Modifier.width(8.dp))

                    Text(
                        text = user.name,
                        style = MaterialTheme.typography.titleLarge
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                // 📝 Descripción
                Text(
                    text = user.description,
                    style = MaterialTheme.typography.bodyMedium
                )

                Spacer(modifier = Modifier.height(16.dp))

                // 🔘 Botones
                ActionButtons(
                    liked = liked,
                    likes = likesCount,
                    comments = user.comments,
                    shares = user.shares,
                    onLikeClick = {
                        liked = !liked
                        likesCount += if (liked) 1 else -1
                    }
                )
            }
        }
    }
}