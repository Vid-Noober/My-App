package kh.com.brovid.mediumtopappbar.Component


import androidx.compose.foundation.BorderStroke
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
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kh.com.brovid.mediumtopappbar.R

@OptIn(ExperimentalMaterial3Api::class)
 @Composable
 fun OutlineCard(){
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
             OutlinedCard(
                 colors = CardDefaults.cardColors(
                     contentColor = MaterialTheme.colorScheme.primaryContainer

                 ),
                 border = BorderStroke(1.dp, Color.Black),
                 modifier = Modifier
                     .size(width = 240.dp, height = 100.dp)


             ) {
                 Image(
                     painter = painterResource(R.drawable.img4),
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
fun OutlinePreview(){
    OutlineCard()
}