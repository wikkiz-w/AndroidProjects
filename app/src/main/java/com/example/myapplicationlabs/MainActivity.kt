package com.example.myapplicationlabs


import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.ui.unit.dp
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextIndent
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.example.myapplicationlabs.ui.theme.MyApplicationLabsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationLabsTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Hello(
                        name = "Wiskas",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}


@Composable
fun Hello(name: String?, modifier: Modifier = Modifier){
    val str = if (name != null) "Привет, $name!" else "Имя не задано"
    Text(
        text = str,
        modifier = modifier
    )
}

@Preview(
    name = "portrait",
    showSystemUi = true,
    device = "spec:parent=pixel_5,orientation=portrait"
)
@Preview(
    name = "landscape",
    showSystemUi = true,
    device = "spec:parent=pixel_5,orientation=landscape"
)
@Preview(
    name = "round",
    showSystemUi = true,
    showBackground = true,
    backgroundColor = 0xfffffa6b,
    device = "spec:width=200dp,height=200dp,isRound=true"
)
@Composable
fun HelloPreview() {
    MyApplicationLabsTheme {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ){
            Hello("Wiskas")
        }
    }
}



@Preview(name="Variant1", showBackground = true)
@Composable
fun TextVar1Preview(){
    MyApplicationLabsTheme() {
        Text(
            text = stringResource(R.string.compose_info),
            color = Color(0xff598c4c),
            fontSize = 16.sp,
            fontStyle = FontStyle.Italic,
            textAlign = TextAlign.Center
        )
    }
}

@Preview(name = "Variant 2", showBackground = true)
@Composable
fun TextVariant2Preview() {
    MyApplicationLabsTheme {
        Text(
            text = stringResource(R.string.compose_info),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Preview(name = "Variant 3", showBackground = true)
@Composable
fun TextVariant3Preview() {
    MyApplicationLabsTheme {
        Text(
            text = stringResource(R.string.compose_info),
            modifier = Modifier.background(Color(0xff8dff70)),
            color = Color.Black,
            fontSize = 24.sp,
            textDecoration = TextDecoration.Underline,
            style = TextStyle(
                textIndent = TextIndent(firstLine = 48.sp)
            )
        )
    }
}



@Preview(name = "task4", showSystemUi = true)
@Composable
fun ButtonPreview() {
    MyApplicationLabsTheme {
        Button(
            onClick = { },
            modifier = Modifier
                .statusBarsPadding()
                .fillMaxWidth()
                .padding(8.dp),
            shape = RoundedCornerShape(16.dp),
            border = BorderStroke(2.dp, Color.Gray),
            elevation = ButtonDefaults.buttonElevation(
                defaultElevation = 4.dp
            ),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.LightGray,
                contentColor = Color.Black
            )
        ) {
            Text(text = "Нажми на меня")
        }
    }
}
