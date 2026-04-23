package ni.edu.uam.profilecardapp.data.model

data class User(
    val name: String,
    val description: String,
    val imageRes: Int,
    val likes: Int,
    val comments: Int,
    val shares: Int
)