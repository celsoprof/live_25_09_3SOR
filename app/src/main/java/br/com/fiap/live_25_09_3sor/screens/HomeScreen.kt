package br.com.fiap.live_25_09_3sor.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.com.fiap.live_25_09_3sor.R
import br.com.fiap.live_25_09_3sor.ui.theme.Live_25_09_3sorTheme

@Composable
fun HomeScreen(modifier: Modifier = Modifier) {
    Box(
        modifier = Modifier
            .fillMaxSize()
    ){
        Column(
            modifier = Modifier
                .safeContentPadding()
                .padding(horizontal = 48.dp, vertical = 32.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(R.drawable.logo_image),
                    contentDescription = "Logo da escola",
                    modifier = Modifier
                        .padding(end = 16.dp)
                        .size(width = 133.dp, height = 166.dp)
                )
                Text(
                    text = "Lion \nSchool",
                    fontSize = 40.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF3347B0),
                    lineHeight = 40.sp
                )
            }
            Column(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Find your favorite course",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF3347B0)
                )
                Card(
                    modifier = Modifier
                        .padding(bottom = 32.dp)
                        .width(60.dp)
                        .height(10.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFFFFC23D)
                    )
                ) {  }
                Text(
                    text = "Get to your destination faster, study at the best vocational school in Brazil. Be the best version of yourself.",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Normal,
                    color = Color(0xFF9E9FA4),
                    textAlign = TextAlign.Center
                )
            }
            Button(
                onClick = {},
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                shape = RoundedCornerShape(8.dp),
                border = BorderStroke(width = 1.dp, color = Color(0xFF3347B0)),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFFFC23D)
                )
            ) {
                Text(
                    text = "Get started",
                    fontSize = 16.sp,
                    color = Color(0xff3347B0)
                )
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Image(
                    painter = painterResource(R.drawable.youtube),
                    contentDescription = "Logo da escola",
                    modifier = Modifier
                        .size(width = 32.dp, height = 32.dp)
                )
                Image(
                    painter = painterResource(R.drawable.twitter),
                    contentDescription = "Logo da escola",
                    modifier = Modifier
                        .size(width = 32.dp, height = 32.dp)
                )
                Image(
                    painter = painterResource(R.drawable.instagram),
                    contentDescription = "Logo da escola",
                    modifier = Modifier
                        .size(width = 32.dp, height = 32.dp)
                )
                Image(
                    painter = painterResource(R.drawable.facebook),
                    contentDescription = "Logo da escola",
                    modifier = Modifier
                        .size(width = 32.dp, height = 32.dp)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun HomeScreenPreview() {
    Live_25_09_3sorTheme {
        HomeScreen()
    }
}