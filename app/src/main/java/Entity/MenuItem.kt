package Entity // <--- Esta línea es crucial

import androidx.annotation.DrawableRes

data class MenuItem(
    val title: String,
    @DrawableRes val iconResId: Int,
    val action: () -> Unit
)
    