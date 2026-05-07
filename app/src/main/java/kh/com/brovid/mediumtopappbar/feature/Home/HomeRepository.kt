package kh.com.brovid.mediumtopappbar.feature.Home

class HomeRepository {
    private val messageList = List(100){index -> "This is message ${index+1}"}
    fun getMessage (): List<String>{
        return messageList
    }
}