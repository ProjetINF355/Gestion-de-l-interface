// Déclaration du package pour l'organisation du code
package com.example.calculatricebasique.presentation

// Import des annotations et bibliothèques Android/Compose
import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Backspace
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.calculatricebasique.Cal_model
import com.example.calculatricebasique.Cal_clicable
import com.example.calculatricebasique.Cal_etat

// Annotation pour utiliser les API Material3 encore expérimentales
@OptIn(ExperimentalMaterial3Api::class)
// Suppression d'avertissement pour la plage (peut-être lié à un code précédent)
@SuppressLint("Range")
// Fonction composable principale de l'écran de calculatrice
@Composable
fun Cal_interface(
    viewModel: Cal_model = viewModel() // Injection du ViewModel
) {
    // Collecte l'état de l'UI du ViewModel en tant qu'état observable
    val uiState by viewModel.uiState.collectAsState()

    // Scaffold fournit une structure de base Material Design
    Scaffold(
        topBar = {
            // Barre d'application en haut
            TopAppBar(
                title = {
                    Text(
                        text = "Calculatrice Basique",
                        style = MaterialTheme.typography.headlineLarge
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.secondary,
                    titleContentColor = MaterialTheme.colorScheme.background
                )
            )
        }
    ) { innerPadding ->
        // Colonne principale qui remplit tout l'écran
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MaterialTheme.colorScheme.background)
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.Bottom
        ) {

            Column(
                modifier = Modifier
                    .fillMaxWidth() // Prend toute la largeur
                    .weight(1f) // Prend tout l'espace vertical disponible
                    .padding(bottom = 16.dp), // Espace en bas
                horizontalAlignment = Alignment.End, // Aligne le texte à droite
                verticalArrangement = Arrangement.Bottom // Aligne en bas
            ) {
                // Affichage de l'expression de calcul
                Text(
                    text = uiState.calculationExpression,
                    fontSize = 30.sp,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f), // Couleur avec transparence
                    textAlign = TextAlign.End, // Alignement à droite
                    modifier = Modifier.fillMaxWidth()
                )
                // Affichage du résultat
                Text(
                    text = uiState.answer,
                    fontSize = 50.sp,
                    fontWeight = FontWeight.Bold, // Texte en gras
                    color = MaterialTheme.colorScheme.onBackground,
                    textAlign = TextAlign.End,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            // Première rangée de boutons: C, Backspace, %, ÷
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp), // Espacement entre les boutons
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Bouton C (Clear All)
                ActionCalculator(
                    modifier = Modifier.weight(1f), // Partage égal de l'espace
                    char = "AC",
                    containerColor = MaterialTheme.colorScheme.scrim,
                    contentColor = MaterialTheme.colorScheme.onTertiary,
                    onClick = { viewModel.onUiEvent(Cal_clicable.onClearAll) }
                )
                // Bouton Backspace (icône)
                ActionCalculator(
                    modifier = Modifier.weight(1f),
                    icon =  Icons.Default.ArrowBack,
                    containerColor = MaterialTheme.colorScheme.error,
                    contentColor = MaterialTheme.colorScheme.onTertiary,
                    onClick = { viewModel.onUiEvent(Cal_clicable.onClear) }
                )
                // Bouton Pourcentage
                ActionCalculator(
                    modifier = Modifier.weight(1f),
                    char = "%",
                    containerColor = MaterialTheme.colorScheme.surfaceTint,
                    contentColor = MaterialTheme.colorScheme.onSecondary,
                    onClick = { viewModel.onUiEvent(Cal_clicable.onModuloClicked) }
                )
                // Bouton Division
                ActionCalculator(
                    modifier = Modifier.weight(1f),
                    char = "/",
                    containerColor = MaterialTheme.colorScheme.surfaceTint,
                    contentColor = MaterialTheme.colorScheme.onSecondary,
                    onClick = { viewModel.onUiEvent(Cal_clicable.onDivisionClicked) }
                )

                
            }

            // Espacement vertical entre les rangées
            Box(modifier = Modifier.padding(vertical = 4.dp))

            // Deuxième rangée: 7, 8, 9, ×
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                ActionCalculator(
                    modifier = Modifier.weight(1f),
                    char = "7",
                    onClick = { viewModel.onUiEvent(Cal_clicable.On7Clicked) }
                )
                ActionCalculator(
                    modifier = Modifier.weight(1f),
                    char = "8",
                    onClick = { viewModel.onUiEvent(Cal_clicable.On8Clicked) }
                )
                ActionCalculator(
                    modifier = Modifier.weight(1f),
                    char = "9",
                    onClick = { viewModel.onUiEvent(Cal_clicable.On9Clicked) }
                )
                ActionCalculator(
                    modifier = Modifier.weight(1f),
                    char = "*",
                    containerColor = MaterialTheme.colorScheme.secondary,
                    contentColor = MaterialTheme.colorScheme.onSecondary,
                    onClick = { viewModel.onUiEvent(Cal_clicable.onTimesClicked) }
                )

            }

            Box(modifier = Modifier.padding(vertical = 4.dp))

            // Troisième rangée: 4, 5, 6, -
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                ActionCalculator(
                    modifier = Modifier.weight(1f),
                    char = "4",
                    onClick = { viewModel.onUiEvent(Cal_clicable.On4Clicked) }
                )
                ActionCalculator(
                    modifier = Modifier.weight(1f),
                    char = "5",
                    onClick = { viewModel.onUiEvent(Cal_clicable.On5Clicked) }
                )
                ActionCalculator(
                    modifier = Modifier.weight(1f),
                    char = "6",
                    onClick = { viewModel.onUiEvent(Cal_clicable.On6Clicked) }
                )
                ActionCalculator(
                    modifier = Modifier.weight(1f),
                    char = "-" ,

                    containerColor = MaterialTheme.colorScheme.secondary,
                    contentColor = MaterialTheme.colorScheme.onSecondary,
                    onClick = { viewModel.onUiEvent(Cal_clicable.onMinusClicked) }
                )

            }

            Box(modifier = Modifier.padding(vertical = 4.dp))

            // Quatrième rangée: 1, 2, 3, +
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                ActionCalculator(
                    modifier = Modifier.weight(1f),
                    char = "1",
                    onClick = { viewModel.onUiEvent(Cal_clicable.On1Clicked) }
                )
                ActionCalculator(
                    modifier = Modifier.weight(1f),
                    char = "2",
                    onClick = { viewModel.onUiEvent(Cal_clicable.On2Clicked) }
                )
                ActionCalculator(
                    modifier = Modifier.weight(1f),
                    char = "3",
                    onClick = { viewModel.onUiEvent(Cal_clicable.On3Clicked) }
                )
                ActionCalculator(
                    modifier = Modifier.weight(1f),
                    char = "+",
                    containerColor = MaterialTheme.colorScheme.secondary,
                    contentColor = MaterialTheme.colorScheme.onSecondary,
                    onClick = { viewModel.onUiEvent(Cal_clicable.onPlusClicked) }
                )

            }

            Box(modifier = Modifier.padding(vertical = 4.dp))

            // Cinquième rangée: 0, ., =
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Bouton 0 plus large (2 parts au lieu de 1)
                ActionCalculator(
                    modifier = Modifier.weight(1f),
                    char = "0",
                    onClick = { viewModel.onUiEvent(Cal_clicable.On0Clicked) }
                )
                ActionCalculator(
                    modifier = Modifier.weight(1f),
                    char = ".",
                    onClick = { viewModel.onUiEvent(Cal_clicable.OnDecimalClicked) }
                )
                // Bouton égal avec style distincts
                ActionCalculator(
                    modifier = Modifier
                        .weight(2f)
                        .width(60.dp),
                    char = "=",
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary,
                    onClick = { viewModel.onUiEvent(Cal_clicable.onEgalClicked) },
                    shape = RoundedCornerShape(16.dp) // Coins plus arrondis
                )
            }
        }
    }
}

// Composant réutilisable pour les boutons de la calculatrice
@Composable
fun ActionCalculator(
    modifier: Modifier = Modifier,
    char: String? = null, // Texte du bouton (optionnel)
    icon: ImageVector? = null, // Icône du bouton (optionnel)
    containerColor: Color = MaterialTheme.colorScheme.surfaceVariant, // Couleur par défaut
    contentColor: Color = MaterialTheme.colorScheme.onSurfaceVariant, // Couleur du contenu par défaut
    shape: RoundedCornerShape = RoundedCornerShape(16.dp), // Forme par défaut
    onClick: () -> Unit // Callback au clic
) {
    // Container du bouton
     Box(
        modifier = modifier
            .size(72.dp) // Taille fixe
            .clip(shape) // Applique la forme arrondie
            .background(containerColor) // Couleur de fond
            .clickable { onClick() }, // Rend cliquable
        contentAlignment = Alignment.Center // Centre le contenu
    ) {
        // Affiche soit du texte, soit une icône
        when {
            char != null -> {
                Text(
                    text = char,
                    fontSize = 24.sp,
                    color = contentColor,
                    fontWeight = FontWeight.SemiBold
                )
            }
            icon != null -> {
                Icon(
                    imageVector = icon,
                    contentDescription = null, // À définir pour l'accessibilité
                    tint = contentColor,
                    modifier = Modifier.size(28.dp)
                )
            }
        }
    }
}

// Prévisualisation dans Android Studio
@Preview(showBackground = true)
@Composable
fun CalculatorScreenPreview() {
    MaterialTheme {
        Cal_interface()
    }
}