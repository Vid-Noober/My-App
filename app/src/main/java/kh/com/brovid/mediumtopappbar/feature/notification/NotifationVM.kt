package kh.com.brovid.mediumtopappbar.feature.notification

import androidx.lifecycle.ViewModel
import kh.com.brovid.mediumtopappbar.Model.NotificationResponse
import kotlinx.coroutines.flow.MutableStateFlow

class NotificationVM(
    private val notificationRepository : NotificationRepository  = NotificationRepository()

): ViewModel() {
    var notificationList : MutableStateFlow<List<NotificationResponse>> = MutableStateFlow(emptyList())
    var notifications = notificationList

    fun getNotificationList (){
        notifications.value = notificationRepository.getNotificationList()

    }


}