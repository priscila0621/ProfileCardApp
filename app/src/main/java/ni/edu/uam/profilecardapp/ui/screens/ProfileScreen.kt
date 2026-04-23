package ni.edu.uam.profilecardapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import ni.edu.uam.profilecardapp.data.model.User
import ni.edu.uam.profilecardapp.ui.components.ProfileCard
import ni.edu.uam.profilecardapp.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen() {

    val baseUser = User(
        name = "Priscila López",
        description = "Ingeniera en Sistemas 💻 | Amante del café ☕ | Desarrollo móvil",
        imageRes = R.drawable.profile_user,
        likes = 120,
        comments = 45,
        shares = 10
    )

    // 📸 Lista de posts
    val posts = listOf(
        baseUser.copy(imageRes = R.drawable.post_coffee),
        baseUser.copy(imageRes = R.drawable.post_workspace),
        baseUser.copy(imageRes = R.drawable.post_city),
        baseUser.copy(imageRes = R.drawable.post_creative)
    )

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Social Profile") }
            )
        }
    ) { padding ->

        LazyColumn(
            contentPadding = padding,
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            // 👤 Perfil principal
            item {
                ProfileCard(baseUser, isProfile = true)
            }

            // 🧱 Posts
            items(posts) { post ->
                ProfileCard(post)
            }
        }
    }
}