package paulo20lima.github.com.fundamentos_jetpack_compose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.core.view.WindowCompat
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.ui.res.painterResource
import paulo20lima.github.com.fundamentos_jetpack_compose.ui.theme.Fundamentos_JetPack_ComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Configuração para permitir conteúdo imersivo (sem a interferência da barra de status)
        WindowCompat.setDecorFitsSystemWindows(window, false)

        setContent {
            Fundamentos_JetPack_ComposeTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CardMensagem(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

// Função para exibir o card de mensagem
@Composable
fun CardMensagem(modifier: Modifier = Modifier) {
    Row(modifier = modifier.padding(16.dp)) {
        Image(
            painter = painterResource(id = R.drawable.avatar),
            contentDescription = "Foto do contato",
            modifier = Modifier
                .size(52.dp)
                .clip(CircleShape)
        )

        Spacer(modifier = Modifier.width(8.dp))

        Column {
            Text(text = "Autor da mensagem")
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = "Conteúdo da mensagem")
        }
    }
}

// Função para exibir o conteúdo inicial (simples)
@Composable
fun Inicial(modifier: Modifier = Modifier) {
    Column(modifier = modifier.background(color = Color.Blue)) {
        TextoCustomizado("Primeira função composable.")
        Row {
            TextoCustomizado("Seja bem vindo!")
            TextoCustomizado("Olá usuário.")
        }
    }
}

// Função para exibir o badge de notificação
@Composable
fun NotificationBage(modifier: Modifier = Modifier) {
    Box(modifier = modifier.padding(16.dp), contentAlignment = Alignment.Center) {
        Box(
            modifier = Modifier
                .size(24.dp)
                .clip(CircleShape)
                .background(color = Color.Green)
        )
        Box(
            modifier = Modifier
                .size(8.dp)
                .clip(CircleShape)
                .background(color = Color.Red)
                .align(Alignment.TopEnd)
        )
    }
}

// Função personalizada para exibir texto branco
@Composable
fun TextoCustomizado(texto: String, modifier: Modifier = Modifier) {
    Text(
        text = texto,
        color = Color.White,
        modifier = modifier
    )
}

// Função Preview da tela inicial
@Preview(showBackground = true)
@Composable
fun PreviewFuncaoInicial() {
    Fundamentos_JetPack_ComposeTheme {
        Inicial(modifier = Modifier.fillMaxSize())
    }
}

// Função Preview do Badge de notificação
@Preview(showBackground = true)
@Composable
fun PreviewNotificationBage() {
    Fundamentos_JetPack_ComposeTheme {
        NotificationBage(modifier = Modifier.fillMaxSize())
    }
}

// Função Preview do Card de mensagem
@Preview(showBackground = true)
@Composable
fun PreviewCardMensagem() {
    Fundamentos_JetPack_ComposeTheme {
        CardMensagem(modifier = Modifier.fillMaxSize())
    }
}
