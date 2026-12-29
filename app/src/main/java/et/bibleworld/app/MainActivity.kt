package et.bibleworld.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import et.bibleworld.app.ui.BibleWorldApp
import et.bibleworld.app.ui.theme.BibleWorldTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BibleWorldTheme {
                BibleWorldApp()
            }
        }
    }
}
