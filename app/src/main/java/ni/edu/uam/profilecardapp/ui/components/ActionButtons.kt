package ni.edu.uam.profilecardapp.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun ActionButtons(
    liked: Boolean,
    likes: Int,
    comments: Int,
    shares: Int,
    onLikeClick: () -> Unit
) {

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {

        TextButton(onClick = onLikeClick) {
            Text(if (liked) "❤️ $likes" else "🤍 $likes")
        }

        TextButton(onClick = { }) {
            Text("💬 $comments")
        }

        TextButton(onClick = { }) {
            Text("🔄 $shares")
        }
    }
}