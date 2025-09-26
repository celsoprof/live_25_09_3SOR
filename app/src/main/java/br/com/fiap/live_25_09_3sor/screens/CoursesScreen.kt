package br.com.fiap.live_25_09_3sor.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DividerDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.com.fiap.live_25_09_3sor.R
import br.com.fiap.live_25_09_3sor.ui.theme.Live_25_09_3sorTheme

@Composable
fun CoursesScreen(modifier: Modifier = Modifier) {
    Box(
      modifier = Modifier
          .fillMaxSize()
    ){
        Column(
            modifier = Modifier
                .padding(32.dp)
                .fillMaxSize()
        ) {
            Row(
                modifier = Modifier
                    .padding(bottom = 8.dp)
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(R.drawable.logo_image),
                    contentDescription = "Logo da escola",
                    modifier = Modifier
                        .padding(end = 16.dp)
                        .size(width = 45.dp, height = 56.dp)
                )
                Text(
                    text = "Lion \nSchool",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF3347B0),
                    lineHeight = 16.sp
                )
            }
            HorizontalDivider(
                color = Color(0xffFFC23D)
            )
            OutlinedTextField(
                value = "",
                onValueChange = {},
                modifier = Modifier
                    .padding(top = 32.dp)
                    .fillMaxWidth(),
                colors = OutlinedTextFieldDefaults
                    .colors(
                        focusedBorderColor = Color(0xffFFC23D),
                        unfocusedBorderColor = Color(0xffFFC23D)
                    ),
                trailingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Ícone de busca",
                        tint = Color(0xFFaaaaaa)
                    )
                },
                label = {
                    Text(text = "Search your course")
                }
            )
            Row(
                modifier = Modifier
                    .padding(top = 16.dp, bottom = 16.dp)
                    .fillMaxWidth()
            ) {
                Image(
                    painter = painterResource(R.drawable.list),
                    contentDescription = "Lista",
                    modifier = Modifier
                        .padding(end = 8.dp)
                        .size(24.dp)
                )
                Text(
                    text = "Courses List",
                    fontSize = 16.sp,
                    color = Color(0xff3347B0),
                    fontWeight = FontWeight.Bold
                )
            }
            Card(
                modifier = Modifier
                    .padding(bottom = 8.dp)
                    .fillMaxWidth()
                    .height(200.dp)
            ) {
                Box(
                    modifier = Modifier
                        .background(
                            brush = Brush
                                .horizontalGradient(
                                listOf(
                                    Color(0xff3347B0),
                                    Color(0xffCFD4E)
                                )
                            )
                        )
                ){
                    Column(
                        modifier = Modifier
                            .padding(8.dp)
                            .fillMaxSize()
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Image(
                                painter = painterResource(R.drawable.elearning),
                                contentDescription = "Imagem do card",
                                modifier = Modifier
                                    .size(100.dp)
                            )
                            Text(
                                text = "DS",
                                fontSize = 64.sp,
                                color = Color(0xffFFC23D),
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Text(
                            text = "Desenvolvimento de Sistemas",
                            fontSize = 16.sp,
                            color = Color(0xffFFFFFF),
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Learn to develop web and mobile applications.",
                            fontSize = 12.sp,
                            color = Color(0xffFFFFFF),
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
            Card(
                modifier = Modifier
                    .padding(bottom = 8.dp)
                    .fillMaxWidth()
                    .height(200.dp)
            ) {
                Box(
                    modifier = Modifier
                        .background(
                            brush = Brush
                                .horizontalGradient(
                                    listOf(
                                        Color(0xff3347B0),
                                        Color(0xffCFD4E)
                                    )
                                )
                        )
                ){
                    Column(
                        modifier = Modifier
                            .padding(8.dp)
                            .fillMaxSize()
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Image(
                                painter = painterResource(R.drawable.elearning),
                                contentDescription = "Imagem do card",
                                modifier = Modifier
                                    .size(100.dp)
                            )
                            Text(
                                text = "DS",
                                fontSize = 64.sp,
                                color = Color(0xffFFC23D),
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Text(
                            text = "Desenvolvimento de Sistemas",
                            fontSize = 16.sp,
                            color = Color(0xffFFFFFF),
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Learn to develop web and mobile applications.",
                            fontSize = 12.sp,
                            color = Color(0xffFFFFFF),
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
            Card(
                modifier = Modifier
                    .padding(bottom = 8.dp)
                    .fillMaxWidth()
                    .height(200.dp)
            ) {
                Box(
                    modifier = Modifier
                        .background(
                            brush = Brush
                                .horizontalGradient(
                                    listOf(
                                        Color(0xff3347B0),
                                        Color(0xffCFD4E)
                                    )
                                )
                        )
                ){
                    Column(
                        modifier = Modifier
                            .padding(8.dp)
                            .fillMaxSize()
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Image(
                                painter = painterResource(R.drawable.elearning),
                                contentDescription = "Imagem do card",
                                modifier = Modifier
                                    .size(100.dp)
                            )
                            Text(
                                text = "DS",
                                fontSize = 64.sp,
                                color = Color(0xffFFC23D),
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Text(
                            text = "Desenvolvimento de Sistemas",
                            fontSize = 16.sp,
                            color = Color(0xffFFFFFF),
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Learn to develop web and mobile applications.",
                            fontSize = 12.sp,
                            color = Color(0xffFFFFFF),
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun CoursesScreenPreview() {
    Live_25_09_3sorTheme {
        CoursesScreen()
    }
}