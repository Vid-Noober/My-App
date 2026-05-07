package kh.com.brovid.mediumtopappbar.Component

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Button
            (onClick: () -> Unit, enabled: Any) {

    // content area button states
    val scope = rememberCoroutineScope()
    var loadingLike by remember { mutableStateOf(false) }
    var loadingSearch by remember { mutableStateOf(false) }

    Scaffold(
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
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = { println("Back Clicked") }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = null)
                    }
                },
                actions = {
                    IconButton(onClick = { println("Search Clicked") }) {
                        Icon(Icons.Default.Search, contentDescription = null)
                    }
                    IconButton(onClick = { println("Date Clicked") }) {
                        Icon(Icons.Default.DateRange, contentDescription = null)
                    }
                }
            )
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(top = 20.dp),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // -------------------------------
            //   Elevated Icon Buttons IN BODY
            // -------------------------------

            ElevatedStatefulIconButton(
                loading = loadingLike,
                icon = { Icon(Icons.Default.Favorite, contentDescription = "Like") },
                onClick = {
                    scope.launch {
                        loadingLike = true
                        delay(1500)
                        loadingLike = false
                        println("Like pressed")
                    }
                }
            )

            Spacer(modifier = Modifier.height(16.dp))

            ElevatedStatefulIconButton(
                loading = loadingSearch,
                icon = { Icon(Icons.Default.Menu, contentDescription = "Search") },
                onClick = {
                    scope.launch {
                        loadingSearch = true
                        delay(1500)
                        loadingSearch = false
                        println("Search pressed")
                    }
                }
            )
        }
    }
}

@Composable
fun ElevatedStatefulIconButton(
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    loading: Boolean = false,
    icon: @Composable () -> Unit,
    onClick: () -> Unit
) {
    ElevatedButton(
        onClick = onClick,
        enabled = enabled && !loading,
        modifier = modifier.size(48.dp),
        elevation = ButtonDefaults.elevatedButtonElevation()

    ) {
        if (loading) {
            CircularProgressIndicator(
                strokeWidth = 2.dp,
                modifier = Modifier.size(18.dp)
            )
        } else {
            icon()
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewMain() {
Button(
    onClick = {
        println("Hello ")
    },
    enabled = true
)
}
