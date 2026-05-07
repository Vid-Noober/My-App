package kh.com.brovid.mediumtopappbar.Component

import android.R
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MediumTopAppBar
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MediumTopAppBar(){
    var countDown by remember { mutableStateOf(10) }
    var selectedIndex by remember { mutableStateOf(0) }

    val list = listOf("Computer","Phone", "Laptop")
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
            IconButton(
                enabled = false,
                modifier = Modifier
                    .size(64.dp)
                    .background(
                        color = colorResource(R.color.darker_gray),
                        shape = RoundedCornerShape(12.dp)

                    ),
                onClick = {
                    print("You touching heart ")
                }
            ) {
                Icon(
                    painter = painterResource(kh.com.brovid.mediumtopappbar.R.drawable.icon_heart),
                    contentDescription = "Click this icon go to search screen ",
                )
            }
            Spacer(modifier = Modifier.fillMaxWidth().height(12.dp))
            Button(
                modifier = Modifier.background(
                    color = MaterialTheme.colorScheme.primaryContainer,
                    shape = CircleShape
                )
                    .fillMaxWidth()
                    .padding(8.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Transparent
                ),

                onClick = {
                    print("Filled button u clicked")
                }
            ) {
                Text(
                    text = stringResource(kh.com.brovid.mediumtopappbar.R.string.label_content),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,

                    fontFamily = FontFamily(
                        Font(kh.com.brovid.mediumtopappbar.R.font.playwriteno_variablefont_wght)
                    )

                )

            }
            SingleChoiceSegmentedButtonRow(
                modifier = Modifier.fillMaxWidth(),
                space = SegmentedButtonDefaults.BorderWidth,

            ){
                list.forEachIndexed { index , label  ->
                    val isSelect = selectedIndex == index
                    SegmentedButton(
                        selected = isSelect,
                        onClick = {
                            selectedIndex = index

                        },
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier,
                        enabled = true,
                        colors = SegmentedButtonDefaults.colors(
                            activeBorderColor = MaterialTheme.colorScheme.primaryContainer
                        ),

                        icon = {
                            SegmentedButtonDefaults.Icon(
                                active = isSelect,

                            )
                        },
                        label = {
                            Text(
                                text = label
                            )

                        }
                    )
                }

            }

        }


    }

}
@Preview(showBackground = true)
@Composable
fun showPreview(){
    MediumTopAppBar()
}