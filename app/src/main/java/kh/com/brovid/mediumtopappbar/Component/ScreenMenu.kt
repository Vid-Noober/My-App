package kh.com.brovid.mediumtopappbar.Component
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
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
fun ScreenMenu(){
    var expanded by remember { mutableStateOf(false) }
    val manulist = listOf<String>("Setting" , "Notification" , "Profile ")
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
                           expanded = !expanded
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Menu,
                            contentDescription = "nice ",
                        )
                        DropdownMenu(
                            expanded = expanded,
                            onDismissRequest = {
                                expanded = false
                            }


                            ) {
                            for ( menu in manulist){
                                DropdownMenuItem(
                                    leadingIcon = {
                                        Icon(
                                            imageVector = Icons.Default.Settings,
                                            contentDescription = "nice ",
                                        )

                                    },
                                    text = {
                                        Text(menu)
                                    },
                                    onClick = {
                                        println("You clicked setting $menu")
                                    }
                                )

                            }



                        }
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
            horizontalAlignment = Alignment.CenterHorizontally


        ){
            Button(
                onClick = {
                    print("heheh")
                }
            ) {
                Text("Filled")
            }
        }

    }


}
@Preview(showBackground = true)
@Composable
fun MenuPreview(){
    ScreenMenu()
}