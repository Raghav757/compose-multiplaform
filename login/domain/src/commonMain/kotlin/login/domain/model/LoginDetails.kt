package login.domain.model

data class GameDetails(
    val name: String,
    val id: Int,
    val description: String,
    val backgroundImage: String,
    val additionalImage: String?,
    val platforms: List<Platform>,
    val stores: List<Store>,
    val developers: List<Developer>,
    val tags: List<Tag>
)

data class LoginResponse(
    val accessToken: String,
    val email: String,
    val firstName: String,
    val gender: String,
    val id: Int,
    val image: String,
    val lastName: String,
    val refreshToken: String,
    val username: String
)

data class Platform(
    val name: String,
    val image: String
)

data class Store(
    val name: String,
    val image: String,
    val gameCount: Int,
    val domain: String
)


data class Developer(
    val name: String,
    val image: String,
    val gameCount: Int
)


data class Tag(
    val name: String,
    val image: String
)

