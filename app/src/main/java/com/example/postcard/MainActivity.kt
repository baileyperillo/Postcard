package com.example.postcard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.postcard.ui.theme.PostcardTheme

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.ui.Alignment

//private val Unit.Blue: Any

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PostcardTheme {
                Surface (
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                    //color = Color.Black

                )
                {

//                    Box(
//                        modifier = Modifier
//                            .fillMaxSize()
//                            .background(Color.Black) // ensures black background
//                    ) {
                        BackgroundColor()
                        GreetingImage(
                            //                        message = "Hello from CSI",
                            //                        from = "From Prof. Tooker",
                            name = "Bailey Perillo",
                            role = "Software Engineer",
                            email = "Bailey.perillo@cix.csi.cuny.edu",
                            phone = "123-456-7890",
                            address = "..."

                        )
//                     }

                }
            }
        }
    }
}

@Composable
fun GreetingText(name: String, role: String, email: String, phone: String, address: String, modifier: Modifier = Modifier) { //message: String, from: String
    Column (
      //verticalArrangement = Arrangement.Center,
        modifier = modifier.padding(8.dp)
    ) {

        Text(
            text = name,
            fontSize = 60.sp,
            lineHeight = 100.sp,
            //color = Color.Blue,
            textAlign = TextAlign.Center,
            color = Color.White
        )
        Text(
            text = role,
            fontSize = 30.sp,
            lineHeight = 50.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
                .padding(8.dp, bottom = 10.dp), // must fill width to actually center
            color = Color.White,


            )

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp) // line thickness
                .background(Color.Gray)

        )
        Text(
            text = email,
            fontSize = 22.sp,
            lineHeight = 45.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
                .padding(8.dp), // must fill width to actually center
            color = Color.White,


        )
        Text(
            text = phone,
            fontSize = 20.sp,
            lineHeight = 45.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
                .padding(8.dp), // must fill width to actually center
            color = Color.White,


            )
        Text(
            text = address,
            fontSize = 20.sp,
            lineHeight = 45.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
                .padding(8.dp), // must fill width to actually center
            color = Color.White,


            )
    }
}

@Composable
fun GreetingImage(name: String, role: String, email: String, phone: String, address: String, modifier: Modifier = Modifier) { //message: String, from: String
    val image = painterResource(R.drawable.figma_logo_1280x720)
    Box(modifier){
        Column (
            verticalArrangement = Arrangement.Center,
            //modifier = modifier.padding(8.dp)
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black)
                .padding(top = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ){
            Image(
                painter = image,
                contentDescription = null,
                contentScale = ContentScale.Fit,
                //alpha = 0.5F
                modifier = Modifier.padding(top=10.dp)
                    .size(250.dp),
                //modifier = Modifier.size(200.dp),

            )
            GreetingText(
    //            message = message,
    //            from = from,
                name = name,
                role = role,
                email = email,
                phone = phone,
                address = address,
                modifier = Modifier.fillMaxSize().padding(8.dp, top = 0.dp)

            )
        }
    }
}
@Composable
fun BackgroundColor (){
    Box(
        modifier = Modifier.fillMaxSize().background(Color.Black) // Set the background of this Box to black
    ) {
        // Your other Composables go here
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    PostcardTheme {
        //GreetingImage("Hello from the college of Staten Island", from = "Prof. Tooker")
        GreetingImage("Bailey Perillo",
            role = "Product Manager",
            email = "Bailey.perillo@cix.csi.cuny.edu",
            phone = "123-456-7890",
            address = "..."
        )
    }
}