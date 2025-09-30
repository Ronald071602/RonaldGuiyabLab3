package ph.edu.comteq.ronaldguiyablab3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class TicketingActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TicketingPage()
        }
    }
}

@Composable
fun TicketingPage() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Ticketing Service",
            fontSize = 24.sp,
            color = Color.Black
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(text = "Event: Renaissance Exhibition", fontSize = 18.sp)
        Text(text = "Date: Oct 10, 2025", fontSize = 16.sp)
        Text(text = "Time: 9:00 AM - 6:00 PM", fontSize = 16.sp)

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = { /* TODO: add buy action */ },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Blue
            )
        ) {
            Text(text = "Buy Ticket")
        }
    }
}
