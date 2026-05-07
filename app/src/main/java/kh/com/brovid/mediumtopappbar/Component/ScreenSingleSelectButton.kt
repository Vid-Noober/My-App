package kh.com.brovid.mediumtopappbar.Component


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {

                SegmentedButtonExample()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SegmentedButtonExample() {
    val options = listOf("Music", "Playlists", "Random")
    var selectedIndex by remember { mutableStateOf(0) }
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
            horizontalAlignment = Alignment.CenterHorizontally



        ){


            Column {

                SingleChoiceSegmentedButtonRow {

                    options.forEachIndexed { index, option ->

                        SegmentedButton(
                            selected = selectedIndex == index,
                            onClick = { selectedIndex = index },
                            shape = SegmentedButtonDefaults.itemShape(
                                index = index,
                                count = options.size
                            )
                        ) {
                            Text(text = option)
                        }
                    }
                }

                Text(
                    text = "Selected: ${options[selectedIndex]}",
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }

    }

}

@Preview(showBackground = true)
@Composable
fun PreviewSegmentedButton() {
        SegmentedButtonExample()

}
