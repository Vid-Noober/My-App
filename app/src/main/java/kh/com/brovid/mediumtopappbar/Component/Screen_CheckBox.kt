package kh.com.brovid.mediumtopappbar.Component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MediumTopAppBar
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CheckBox(){
    data class OptionModel(
        val label : String,
        var isSelected : Boolean,
    )
    var isSelect by remember { mutableStateOf(false) }
    var options =  remember { mutableStateListOf<OptionModel>(
        OptionModel(label = "Option 1", isSelected = false),
        OptionModel(label = "Option 2", isSelected = true),
        OptionModel(label = "Option 3", isSelected = false),
        OptionModel(label = "Option 4", isSelected = false),
        OptionModel(label = "Option 5", isSelected = false),
        OptionModel(label = "Option 6", isSelected = false),
        OptionModel(label = "Option 7", isSelected = false),

    ) }
    Scaffold (
        topBar = {
            MediumTopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary,

                    ),
                title = {
                    Column {
                        Text(
                            text = "Headline",
                            style = MaterialTheme.typography.titleLarge,
                            fontStyle = FontStyle.Italic

                        )
                        Text(
                            text = "Subtitle",
                            style = MaterialTheme.typography.bodyMedium,

                            )

                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = {
                            print("You click")
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "nice ",

                            )
                    }
                },
                actions = {
                    IconButton(
                        onClick = {
                            print("You click")
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = "nice ",
                        )
                    }
                    IconButton(
                        onClick = {
                            print("You click")
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.DateRange,
                            contentDescription = "nice ",

                            )
                    }

                }
            )

        },
    ){ innerPadding ->
        Column (
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(top = 12.dp),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.Start



        ){
            options.forEachIndexed { index, item ->
                Row(
                    verticalAlignment = Alignment.CenterVertically


                ) {
                    Checkbox(
                        modifier = Modifier,
                        checked = options[index].isSelected,
                        onCheckedChange = {
                            print(it)
                            options[index] = item.copy(isSelected = it )
                        },

                        enabled = true,
//                    colors = ,
//                    interactionSource = TODO(),
                    )
                    Text(
                        text = "Option1"
                    )
                }

            }


        }

    }
}
@Preview(showBackground = true)
@Composable
fun Preview(){
    CheckBox()
}