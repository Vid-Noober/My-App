package kh.com.brovid.mediumtopappbar.Model

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.MailOutline
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Settings
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

data class NotificationResponse(
    val notificationId: String,
    val title: String,
    val message: String,
    val isRead: Boolean,
    val createdAt: String,
    val updatedAt: String?,
    val type: NotificationType,
    val userId: String,
    val imageUrl: String?,
    val actionUrl: String
)

enum class NotificationType {
    MESSAGE,
    POST_LIKED,
    REMINDER,
    FOLLOW,
    COMMENT,
    SYSTEM
}

fun NotificationType.icon(): ImageVector = when (this) {
    NotificationType.MESSAGE   -> Icons.Default.MailOutline
    NotificationType.POST_LIKED -> Icons.Default.Favorite
    NotificationType.REMINDER  -> Icons.Default.Notifications
    NotificationType.FOLLOW    -> Icons.Default.AccountCircle
    NotificationType.COMMENT   -> Icons.Default.Info
    NotificationType.SYSTEM    -> Icons.Default.Settings
}

fun NotificationType.color(): Color = when (this) {
    NotificationType.MESSAGE    -> Color(0xFF2196F3)
    NotificationType.POST_LIKED -> Color(0xFFE91E63)
    NotificationType.REMINDER   -> Color(0xFFFF9800)
    NotificationType.FOLLOW     -> Color(0xFF4CAF50)
    NotificationType.COMMENT    -> Color(0xFF9C27B0)
    NotificationType.SYSTEM     -> Color(0xFF607D8B)
}