package kh.com.brovid.mediumtopappbar.feature.notification

import kh.com.brovid.mediumtopappbar.Model.NotificationResponse
import kh.com.brovid.mediumtopappbar.Model.NotificationType

class NotificationRepository {
    private val notificationList = listOf(
        NotificationResponse(
            notificationId = "notif_001",
            title = "New Message",
            message = "Liam Anderson sent you a voice message.",
            isRead = false,
            createdAt = "2024-01-13T08:00:00Z",
            updatedAt = null,
            type = NotificationType.MESSAGE,
            userId = "user_001",
            imageUrl = "https://avatar.com/liamanderson.jpg",
            actionUrl = "app://messages/001"
        ),
        NotificationResponse(
            notificationId = "notif_002",
            title = "Post Liked",
            message = "Sarah Connor liked your post.",
            isRead = true,
            createdAt = "2024-01-13T09:00:00Z",
            updatedAt = "2024-01-13T09:05:00Z",
            type = NotificationType.POST_LIKED,
            userId = "user_002",
            imageUrl = "https://avatar.com/sarahconnor.jpg",
            actionUrl = "app://posts/002"
        ),
        NotificationResponse(
            notificationId = "notif_003",
            title = "Reminder",
            message = "Your subscription renews in 3 days. Review your plan.",
            isRead = false,
            createdAt = "2024-01-13T10:00:00Z",
            updatedAt = null,
            type = NotificationType.REMINDER,
            userId = "user_003",
            imageUrl = null,
            actionUrl = "app://subscription"
        ),
        NotificationResponse(
            notificationId = "notif_004",
            title = "New Follower",
            message = "John Doe started following you.",
            isRead = true,
            createdAt = "2024-01-13T11:00:00Z",
            updatedAt = "2024-01-13T11:10:00Z",
            type = NotificationType.FOLLOW,
            userId = "user_004",
            imageUrl = "https://avatar.com/johndoe.jpg",
            actionUrl = "app://profile/user_004"
        ),
        NotificationResponse(
            notificationId = "notif_005",
            title = "Comment",
            message = "Emma Watson commented on your photo.",
            isRead = false,
            createdAt = "2024-01-13T12:00:00Z",
            updatedAt = null,
            type = NotificationType.COMMENT,
            userId = "user_005",
            imageUrl = "https://avatar.com/emmawatson.jpg",
            actionUrl = "app://posts/005/comments"
        ),
        NotificationResponse(
            notificationId = "notif_006",
            title = "System Update",
            message = "A new version of the app is available. Update now.",
            isRead = true,
            createdAt = "2024-01-13T13:00:00Z",
            updatedAt = "2024-01-13T13:00:00Z",
            type = NotificationType.SYSTEM,
            userId = "user_006",
            imageUrl = null,
            actionUrl = "app://update"
        ),
        NotificationResponse(
            notificationId = "notif_007",
            title = "New Message",
            message = "Chris Evans sent you a photo.",
            isRead = false,
            createdAt = "2024-01-13T14:00:00Z",
            updatedAt = null,
            type = NotificationType.MESSAGE,
            userId = "user_007",
            imageUrl = "https://avatar.com/chrisevans.jpg",
            actionUrl = "app://messages/007"
        ),
        NotificationResponse(
            notificationId = "notif_008",
            title = "Post Liked",
            message = "Bruce Wayne liked your story.",
            isRead = true,
            createdAt = "2024-01-13T15:00:00Z",
            updatedAt = "2024-01-13T15:05:00Z",
            type = NotificationType.POST_LIKED,
            userId = "user_008",
            imageUrl = "https://avatar.com/brucewayne.jpg",
            actionUrl = "app://posts/008"
        ),
        NotificationResponse(
            notificationId = "notif_009",
            title = "Reminder",
            message = "You have a meeting scheduled in 1 hour.",
            isRead = false,
            createdAt = "2024-01-13T16:00:00Z",
            updatedAt = null,
            type = NotificationType.REMINDER,
            userId = "user_009",
            imageUrl = null,
            actionUrl = "app://calendar/009"
        ),
        NotificationResponse(
            notificationId = "notif_010",
            title = "New Follower",
            message = "Tony Stark started following you.",
            isRead = false,
            createdAt = "2024-01-13T17:00:00Z",
            updatedAt = null,
            type = NotificationType.FOLLOW,
            userId = "user_010",
            imageUrl = "https://avatar.com/tonystark.jpg",
            actionUrl = "app://profile/user_010"
        ),
    )

    fun getNotificationList(): List<NotificationResponse>{
        return notificationList
    }
}