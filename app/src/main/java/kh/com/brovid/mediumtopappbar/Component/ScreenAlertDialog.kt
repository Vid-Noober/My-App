package kh.com.brovid.mediumtopappbar.Component

import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MediumTopAppBar
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScreenAlertDialog(){
    var isShow by remember { mutableStateOf(false) }
    var context = LocalContext.current

    Scaffold (
        modifier = Modifier
            .navigationBarsPadding(),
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
        bottomBar = {
            FilledTonalButton(
                onClick = {
                    isShow = true
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight(),
                enabled = true,

            ) {
                Text(
                    "Show Dialog"
                )
            }
        }
    ){ innerPadding ->
        Column (
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(top = 12.dp),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally

        ){
           if (isShow){
               AlertDialog(
                   icon = {
                       Icon(
                           imageVector = Icons.Filled.Info,
                           "info icon "
                       )
                   },
                   title = {
                       Text(
                           text = "Confirmation"
                       )
                   },
                   onDismissRequest = {
                       isShow = false
                   },
                   confirmButton = {
                       TextButton(
                           onClick = {
                               isShow = false

                           }
                       ) {
                           Text(
                               "Confirm "
                           )
                       }

                   },
                   dismissButton = {
                       TextButton(
                           onClick = {
                               isShow = false
                               val makeText = Toast.makeText(context, "user delete succcesfully ",
                                   Toast.LENGTH_SHORT)
                               makeText.show()

                           }
                       ) {
                           Text(
                               "Dismiss"
                           )
                       }
                   }
               )
           }
        }

    }
}
@Preview(showBackground = true)
@Composable
fun DialogPreview(){
    ScreenAlertDialog()
}