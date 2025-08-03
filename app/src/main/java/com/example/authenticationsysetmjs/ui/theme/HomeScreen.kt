package com.example.authenticationsysetmjs.ui.theme

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment // Added for centering content
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
// import com.google.firebase.auth.FirebaseAuth // No longer directly needed here for preview

@Composable
fun HomeScreen(
    email: String, // Pass the email as a parameter
    onLogout: () -> Unit
) {
    Column(
        Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally // Good for centering
    ) {
        Text("Welcome!", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(12.dp))
        Text("Logged in as: $email")

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            // FirebaseAuth.getInstance().signOut() // This logic should ideally be in a ViewModel or passed in
            onLogout()
        }) {
            Text("Logout")
        }
    }
}

@Preview(showBackground = true) // Added showBackground for better visibility
@Composable
fun HomeScreenPreview() {
    AuthenticationSysetmJSTheme {
        // Provide sample data for the preview
        HomeScreen(email = "user@example.com", onLogout = {})
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreviewNoUser() {
    AuthenticationSysetmJSTheme {
        HomeScreen(email = "No user", onLogout = {})
    }
}
