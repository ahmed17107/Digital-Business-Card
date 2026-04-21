package com.example.digitalbusinesscard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.MailOutline
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.digitalbusinesscard.ui.theme.DigitalBusinessCardTheme
import android.content.Intent
import android.net.Uri
import androidx.compose.ui.platform.LocalContext
import androidx.compose.foundation.clickable

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DigitalBusinessCardTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    val context = LocalContext.current
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background( brush = Brush.linearGradient(
                colors = listOf(Color.Cyan ,  Color.LightGray),
                start = Offset(0f, 0f),
                end = Offset(1000f, 1000f)
            ))
    ){
        Column(
            modifier = Modifier
                .padding(start = 70.dp , top = 120.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Image(
                painter = painterResource(R.drawable.img),
                contentDescription = "Profile Picture",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(150.dp)
//                    .padding(start = 20.dp)
                    .clip(CircleShape)
                    .border(2.dp , Color.White , CircleShape)
            )
            Spacer(modifier = Modifier.height(20.dp))
            Text(
                text = "Ahmed Enayet",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = "Mobile Developer",
                fontSize = 16.sp,
                modifier = Modifier
                    .padding(start = 10.dp)
            )
            Spacer(modifier = Modifier.height(50.dp))
            Box(
                modifier = Modifier
                    .shadow(
                        elevation = 1.dp,
                    )
                    .background(color = Color.White.copy(alpha = 0.2f))
                    .padding(20.dp)
                    .height(100.dp)
                    .fillMaxWidth(0.8f)
            ){
                Column() {
                    Row() {
                        Icon(
                            imageVector = Icons.Default.Call,
                            contentDescription = "Telephone Number"

                        )
                        Spacer(modifier = Modifier.width(30.dp))
                        Text(
                            text = "01110952672",
                            fontWeight = FontWeight.Bold
                            )
                    }
                    Spacer(modifier = Modifier.height(20.dp))
                    Divider()
                    Spacer(modifier = Modifier.height(20.dp))
                    Row() {
                        Icon(
                            imageVector = Icons.Default.MailOutline,
                            contentDescription = "Email"
                        )
                        Spacer(modifier = Modifier.width(30.dp))
                        Text(
                            text = "ahmedsabet130@gmail.com",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

            }
            //
            Spacer(modifier = Modifier.height(60.dp))
            Text(
                text = "Connect With me",
                color = Color(0xFF01C1DA),
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(10.dp))
            Row(
                modifier = Modifier
                    .padding(end = 5.dp)
            ) {
                Image(
                    painter = painterResource(R.drawable.face),
                    contentDescription = "Facebook Logo",
                    modifier = Modifier
                        .size(40.dp)
                        .border(1.5.dp , Color.Black , CircleShape)
                        .clickable{
                            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.facebook.com/"))
                            context.startActivity(intent)
                    }
                )
                Spacer(modifier = Modifier.width(30.dp))
                Image(
                    painter = painterResource(R.drawable.linkedin),
                    contentDescription = "LinkedIn Logo",
                    modifier = Modifier
                        .size(40.dp)
                        .border(1.5.dp , Color.Black)
                        .clickable{
                            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.linkedin.com/in/ahmed-enayet-40a42a340?utm_source=share_via&utm_content=profile&utm_medium=member_android"))
                            context.startActivity(intent)
                        }
                )
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun GreetingPreview() {
    DigitalBusinessCardTheme {
        Greeting("Android")
    }
}