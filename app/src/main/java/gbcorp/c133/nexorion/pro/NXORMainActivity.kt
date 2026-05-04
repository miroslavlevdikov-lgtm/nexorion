package gbcorp.c133.nexorion.pro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import gbcorp.c133.nexorion.pro.ui.composable.approot.AppRoot
import gbcorp.c133.nexorion.pro.ui.theme.ServiceNXORTheme

class NXORMainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ServiceNXORTheme {
                AppRoot()
            }
        }
    }
}