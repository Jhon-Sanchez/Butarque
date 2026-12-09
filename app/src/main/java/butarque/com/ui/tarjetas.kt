
package butarque.com.ui.theme.composables

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import butarque.com.R

/**
 * Crea la tarjeta correspondiente a la sección de Yacimientos
 * arqueológicos y vestigios históricos de Butarque.
 *
 * Muestra una imagen representativa, el nombre de la categoría,
 * una descripción y el número de puntos disponibles en el mapa.
 *
 * La tarjeta forma parte de la pantalla principal de la aplicación
 * Mapa vivo de Butarque y utiliza Jetpack Compose para construir
 * sus diferentes elementos visuales.
 */
@Preview(showBackground = true)
@Composable
fun Seccion1() {

    // Contenedor principal de la tarjeta.
    // Organiza los elementos verticalmente y establece
    // el fondo, los bordes redondeados y el espacio interior.
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFFFFDE7), RoundedCornerShape(16.dp))
            .padding(16.dp)
    ) {

        // Imagen representativa de los yacimientos arqueológicos.
        // Se carga desde la carpeta drawable mediante painterResource.
        // ContentScale.Crop adapta la imagen al espacio disponible.
        Image(
            painter = painterResource(id = R.drawable.img_yacimiento),
            contentDescription = "Ilustración de yacimientos arqueológicos y vestigios históricos en Butarque",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(125.dp)
        )

        // Indica la autoría de la ilustración utilizada
        // en esta sección, identificándola como un dibujo propio.
        Text(
            text = "Imagen: dibujo propio",
            fontSize = 12.sp,
            color = Color.Gray,
            modifier = Modifier.padding(top = 4.dp)
        )

        // Muestra el nombre corto de la categoría.
        // Se utiliza un tamaño de letra mayor y negrita
        // para destacar el título dentro de la tarjeta.
        Text(
            text = "Yacimientos",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = 4.dp)
        )

        // Presenta el nombre completo de la sección,
        // especificando el tema histórico que contiene.
        Text(
            text = "Yacimientos arqueológicos y vestigios históricos",
            fontSize = 14.sp,
            modifier = Modifier.padding(top = 2.dp)
        )

        // Incluye una breve descripción de la categoría.
        // Su objetivo es explicar al usuario el contenido
        // de la sección y presentar su temática.
        Text(
            text = "Descubre la historia oculta y los orígenes antiguos de nuestro barrio.",
            fontSize = 14.sp,
            color = Color.DarkGray,
            modifier = Modifier.padding(top = 4.dp)
        )

        // Indica la cantidad de puntos asociados a esta categoría.
        // Permite al usuario conocer cuántos lugares puede consultar.
        Text(
            text = "5 puntos en el mapa",
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.padding(top = 4.dp, bottom = 8.dp)
        )

        // Botón que representa el acceso a los puntos de la sección.
        // Actualmente no tiene ninguna acción programada,
        // ya que el evento onClick está vacío.
        Button(onClick = { }) {
            Text(text = "Ver puntos")
        }
    }
}
