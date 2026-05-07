package kh.com.brovid.mediumtopappbar.Component

import androidx.compose.runtime.Composable


import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kh.com.brovid.mediumtopappbar.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FilledCard(){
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
                Card (
                    colors = CardDefaults.cardColors(
                        contentColor = MaterialTheme.colorScheme.primary
                    ),
                    modifier = Modifier
                        .size(width = 140.dp, height = 100.dp)
                ){
                    Text(
                        text = "Filled Card ",
                        modifier = Modifier
                            .padding(16.dp),
                        textAlign = TextAlign.Center,

                    )
                    Image(
                        painter = painterResource(R.drawable.img1),
                        contentDescription = "Sample Image",
                        modifier = Modifier
                            .fillMaxSize()
                            .height(180.dp),
                        contentScale = ContentScale.Crop


                    )
                }
            }
        }

    }

@Preview(showBackground = true)
@Composable
fun Filled(){
    FilledCard()
}