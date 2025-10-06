package com.example.szamkitalalo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role.Companion.Button
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import com.example.szamkitalalo.ui.theme.SzamkitalaloTheme
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SzamkitalaloTheme {
                Szamkitalalo()




            }
        }
    }
}

@Composable
fun Szamkitalalo(){
    var gepszam by remember { mutableIntStateOf(value =  0  )}
    var talalat by remember { mutableStateOf(value = "" ) }
    var elet by remember { mutableIntStateOf(value =   5)}
    var eredmeny by remember { mutableStateOf(value = "") }
    var eertek by remember { mutableStateOf(value = "") }

    gepszam = Random.nextInt(1, 100)

    Column(modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
                ) {


        when(elet){
            5 -> eertek = "❤️❤️❤️❤️❤️"
            4 -> eertek = "❤️❤️❤️❤️"
            3 -> eertek = "❤️❤️❤️"
            2 -> eertek = "❤️❤️"
            1 -> eertek = "❤️"
            else -> eertek =""
        }
        Text(text=" Számkitalálós Játék")
        Text(text= eertek)
        Text(text= "Életed: ${elet}")
        TextField(
            value = talalat,
            onValueChange = {talalat = it},
            label = {Text(text="Adjon meg egy számot 1-100 között")},
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)


        )
        Text(text = eredmeny)
        Button(
            enabled = elet != 0 || eredmeny == "Nyertél",
            onClick={
                    val tip = talalat.toInt()
                    if(tip>100 || tip <0 ){
                        eredmeny = "1-100 között adj meg számot"
                    }else {
                        if (gepszam == tip) {
                            eredmeny = "Nyertél"
                            elet--
                        } else if (gepszam > tip) {
                            eredmeny = "Nagyobb"
                            elet--
                        } else if (gepszam < tip) {
                            eredmeny = "Kisebb"
                            elet--
                        }
                    }



            }
        ){ Text(text = "tipp")}

        Button(
            onClick = {
                gepszam = Random.nextInt(1, 100)
                elet = 5
                talalat = ""

            }
        ){Text(text="Újra Kezd")}






    }




}

