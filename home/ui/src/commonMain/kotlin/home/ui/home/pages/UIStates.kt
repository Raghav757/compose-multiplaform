package home.ui.home.pages

sealed interface UiState<out T> {
    object Idle : UiState<Nothing>
    object Loading : UiState<Nothing>
    data class Success<T>(val data: T) : UiState<T>
    data class Error(val message: String) : UiState<Nothing>
}

data class HomeUiState(
    val banners: List<String> = emptyList(),
    val categories: List<String> = listOf("Men", "Women", "Kids", "Beauty"),
    val dealOfDay: List<Product> = emptyList(),
    val recommended: List<Product> = emptyList()
)