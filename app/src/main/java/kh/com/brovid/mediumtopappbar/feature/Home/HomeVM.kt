package kh.com.brovid.mediumtopappbar.feature.Home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class HomeVM(
    private val homeRepository : HomeRepository = HomeRepository()
) : ViewModel() {
    private var message : MutableStateFlow<List<String>> = MutableStateFlow(emptyList())
    val messageS = message.asStateFlow()

     fun getMessage (){
         viewModelScope.launch {
             message.emit(homeRepository.getMessage())

         }



//        message.emit("This is my message ")
    }
}