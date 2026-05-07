package kh.com.brovid.mediumtopappbar.Test

import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview


@Composable
fun ScreenCountt(){
    var  count by remember { mutableStateOf(0) }
    val recomposition = remember { mutableStateOf(0) }
    Scaffold() {

    }

}

@Preview(showBackground = true)
@Composable
fun CountPreview(){
    ScreenCountt()
}