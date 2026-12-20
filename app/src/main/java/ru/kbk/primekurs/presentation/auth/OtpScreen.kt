package ru.kbk.primekurs.presentation.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.kbk.primekurs.presentation.components.PrimaryButton
import ru.kbk.primekurs.ui.theme.*

private const val OTP_LENGTH = 5

@Composable
fun OtpScreen(onBack: () -> Unit, onSend: () -> Unit) {
    var code by remember { mutableStateOf("") }
    val focusRequester = remember { FocusRequester() }
    LaunchedEffect(Unit) { focusRequester.requestFocus() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AuthBackground)
            .navigationBarsPadding()
            .imePadding()
    ) {
        AuthBackButtonBar(title = "Verify Your Phone Number", onBack = onBack)
        Column(
            modifier = Modifier.padding(horizontal = 40.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(80.dp))
            Text(
                "Enter your OTP code here.",
                color = Color.White,
                fontFamily = Poppins,
                fontWeight = FontWeight.Medium,
                fontSize = 20.sp
            )
            Spacer(Modifier.height(26.dp))
            BasicTextField(
                value = code,
                onValueChange = { new -> if (new.length <= OTP_LENGTH && new.all { it.isDigit() }) code = new },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                cursorBrush = SolidColor(Color.Transparent),
                textStyle = TextStyle(color = Color.Transparent),
                modifier = Modifier.focusRequester(focusRequester),
                decorationBox = {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        repeat(OTP_LENGTH) { index ->
                            val char = code.getOrNull(index)?.toString() ?: ""
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .height(64.dp)
                                    .background(
                                        if (char.isEmpty()) Color.White else Peach,
                                        RoundedCornerShape(4.dp)
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(char, color = Ink, fontFamily = Inter, fontSize = 24.sp)
                            }
                        }
                    }
                }
            )
            Spacer(Modifier.height(18.dp))
            PrimaryButton(text = "Send", onClick = onSend, enabled = code.length == OTP_LENGTH)
            Spacer(Modifier.height(18.dp))
            Text(
                text = buildAnnotatedString {
                    append("Didn’t receive the OTP? ")
                    withStyle(SpanStyle(color = Orange)) { append("Resend.") }
                },
                color = Color.White,
                fontFamily = Poppins,
                fontSize = 12.sp
            )
        }
    }
}
