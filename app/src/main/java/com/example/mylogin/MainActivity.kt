
package com.example.mylogin

import android.os.Bundle
import android.util.Patterns

import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardOptions

import androidx.compose.material3.*

import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview


// 1. ACTIVITE PRINCIPALE
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            FormulaireScreen()
        }
    }
}


// 2. ECRAN DU FORMULAIRE
@Composable
fun FormulaireScreen() {

    // Couleurs de l'application
    val bleu = Color(0xFF1769D2)
    val bleuClair = Color(0xFFEAF3FF)

    // Variables pour stocker les informations
    var nom by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    // Gestion de la soumission du formulaire
    var formulaireSoumis by remember { mutableStateOf(false) }

    // 3. VALIDATION DES CHAMPS

    // Vérification du nom
    val erreurNom = nom.trim().length < 3

    // Vérification de l'adresse e-mail
    val erreurEmail = !Patterns.EMAIL_ADDRESS
        .matcher(email.trim())
        .matches()

    // Vérification du mot de passe
    val erreurPassword = password.length < 8

    // Vérification générale du formulaire
    val formulaireValide =
        !erreurNom && !erreurEmail && !erreurPassword

    // 4. INTERFACE UTILISATEUR
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = bleuClair
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(24.dp),

            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            // Carte blanche du formulaire
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        color = Color.White,
                        shape = RoundedCornerShape(24.dp)
                    )
                    .padding(24.dp),

                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                // Titre
                Text(
                    text = "Créer un compte",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = bleu
                )

                Spacer(modifier = Modifier.height(10.dp))

                // Sous-titre
                Text(
                    text = "Veuillez remplir les informations suivantes",
                    fontSize = 14.sp,
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(30.dp))


                // 5. CHAMP NOM
                OutlinedTextField(
                    value = nom,

                    onValueChange = { nom = it },

                    label = {
                        Text("Nom")
                    },

                    modifier = Modifier.fillMaxWidth(),

                    singleLine = true,

                    isError = formulaireSoumis && erreurNom
                )

                if (formulaireSoumis && erreurNom) {
                    Text(
                        text = "Le nom doit contenir au moins 3 caractères",
                        color = MaterialTheme.colorScheme.error,
                        fontSize = 12.sp
                    )
                }

                Spacer(modifier = Modifier.height(15.dp))


                // 6. CHAMP EMAIL
                OutlinedTextField(
                    value = email,

                    onValueChange = { email = it },

                    label = {
                        Text("Adresse e-mail")
                    },

                    modifier = Modifier.fillMaxWidth(),

                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Email
                    ),

                    singleLine = true,

                    isError = formulaireSoumis && erreurEmail
                )

                if (formulaireSoumis && erreurEmail) {
                    Text(
                        text = "Veuillez saisir une adresse e-mail valide",
                        color = MaterialTheme.colorScheme.error,
                        fontSize = 12.sp
                    )
                }

                Spacer(modifier = Modifier.height(15.dp))


                // 7. CHAMP MOT DE PASSE
                OutlinedTextField(
                    value = password,

                    onValueChange = { password = it },

                    label = {
                        Text("Mot de passe")
                    },

                    modifier = Modifier.fillMaxWidth(),

                    visualTransformation =
                        PasswordVisualTransformation(),

                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Password
                    ),

                    singleLine = true,

                    isError = formulaireSoumis && erreurPassword
                )

                if (formulaireSoumis && erreurPassword) {
                    Text(
                        text = "Le mot de passe doit contenir au moins 8 caractères",
                        color = MaterialTheme.colorScheme.error,
                        fontSize = 12.sp
                    )
                }

                Spacer(modifier = Modifier.height(25.dp))


                // 8. BOUTON INSCRIPTION
                Button(
                    onClick = {

                        // Le formulaire vient d'être soumis
                        formulaireSoumis = true

                        if (formulaireValide) {
                            // Formulaire valide.
                            // Connexion à une base de données à ajouter.
                        }
                    },

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),

                    shape = RoundedCornerShape(12.dp),

                    colors = ButtonDefaults.buttonColors(
                        containerColor = bleu
                    )
                ) {

                    Text(
                        text = "S'inscrire",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }


                // 9. MESSAGE DE CONFIRMATION
                if (formulaireSoumis && formulaireValide) {

                    Spacer(modifier = Modifier.height(15.dp))

                    Text(
                        text = "Formulaire valide !",
                        color = Color(0xFF16833B),
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}


// 10. APERÇU DU FORMULAIRE
@Preview(showBackground = true)
@Composable
fun FormulairePreview() {

    FormulaireScreen()
}
