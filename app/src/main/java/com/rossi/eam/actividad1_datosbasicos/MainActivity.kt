package com.rossi.eam.actividad1_datosbasicos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.rossi.eam.actividad1_datosbasicos.ui.theme.Actividad1datosBasicosTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Actividad1datosBasicosTheme {

                //llamada a la función principal
                datosBasicosApp()

            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun datosBasicosApp(){
    var nombre by remember { mutableStateOf("") }
    var anioNacimiento by remember {mutableStateOf("")}
    var anioActual by remember {mutableStateOf("")}
    var resultado by remember {mutableStateOf("")}

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    Scaffold(modifier = Modifier.fillMaxSize(),
        // BARRA SUPERIOR ============================================
        topBar = {
            TopAppBar(
                title = { Text("DatosBásicos") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.LightGray
                )
            )
        },

        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState)
        },

        // BOTÓN FLOTANTEE ==================================================
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    val nacimiento = anioNacimiento.toIntOrNull()
                    val actual = anioActual.toIntOrNull()

                    if (nacimiento != null && actual != null) {
                        val edad = actual - nacimiento

                        resultado= """
                            Nombre: $nombre
                            Año de nacimiento: $anioNacimiento
                            Año actual: $anioActual
                            Edad: $edad
                            """.trimIndent()

                        scope.launch {
                            snackbarHostState.showSnackbar (
                                message="Datos calculados correctamente"
                            )
                        }

                    } else {

                        scope.launch {
                            snackbarHostState.showSnackbar (
                                message="Ingrese años válidos"
                            )
                        }
                    }
                }
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Calcular"
                )
            }
        }
    ) { innerPadding ->

        //llamada al formulario
        FormularioDatos(
            nombre,
            anioNacimiento,
            anioActual,
            resultado,
            {nombre = it},
            {anioNacimiento = it},
            {anioActual = it},
            modifier = Modifier.padding(innerPadding)
        )
    }
}

@Composable
fun FormularioDatos(

    //datos que vienen del composable "padre" (datosBasicosApp)
    nombre: String,
    anioNacimiento: String,
    anioActual: String,
    resultado:String,

    //funciones q permiten modificar el estado de las variables anteriores
    onNombreChange: (String) -> Unit,
    onAnioNacimientoChange: (String) -> Unit,
    onAnioActualChange: (String) -> Unit,

    modifier: Modifier = Modifier
) {
    //colum organiza elemntos verticalmente
    Column(
        // usamos el modifier que viene del padre
        modifier= modifier
            .padding(16.dp)
            .fillMaxSize(),

        //espacio entre elementos
        verticalArrangement= Arrangement.spacedBy(12.dp)
    ) {
        //Campo de texto para nombre ------------------------
        OutlinedTextField(
            value=nombre, //valor actual del campo
            onValueChange = onNombreChange, //función que se llama cuando cambia el valor del campo
            label= {Text("Nombre")}, //etiqueta del campo
            modifier = Modifier.fillMaxWidth()
        )
        //Campo de texto para año de nacimiento ----------------
        OutlinedTextField(
            value=anioNacimiento,
            onValueChange = onAnioNacimientoChange, //enviamos el nuevo valor al padre (datosBasicosApp)
            label= {Text("Año de nacimiento")},
            modifier = Modifier.fillMaxWidth()
        )
        //Campo de texto para año actual ---------------------
        OutlinedTextField(
            value=anioActual,
            onValueChange = onAnioActualChange,
            label= {Text("Año actual")},
            modifier = Modifier.fillMaxWidth()
        )

        //espacio entre inputs y resultado
        Spacer(modifier = Modifier.height(16.dp))

        //llamamos a la función que calcula
        ResultadoEdad(resultado)

    }
}

@Composable
fun ResultadoEdad(resultado: String){

    //muestra el texto calculado
    Text(
        text=resultado
    )
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Actividad1datosBasicosTheme {
        Greeting("Android")
    }
}
