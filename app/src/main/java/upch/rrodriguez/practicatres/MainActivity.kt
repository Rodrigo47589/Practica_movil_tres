package upch.rrodriguez.practicatres

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import upch.rrodriguez.practicatres.ui.theme.PracticaTresTheme
import upch.rrodriguez.practicatres.ui.theme.Screen
import upch.rrodriguez.practicatres.ui.theme.ViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PracticaTresTheme {

                val viewModel: ViewModel = viewModel()
                val books = viewModel.books.value

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Screen(
                        books = books,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}