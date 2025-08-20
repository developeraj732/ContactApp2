package com.example.contactapp2.presentation.screen

import android.util.Patterns
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.contactapp2.database.tables.Contact
import com.example.contactapp2.ui.theme.ContactAppViewModel
import kotlinx.coroutines.launch

@Composable
fun EditContactScreenUI(navController: NavHostController, viewModel: ContactAppViewModel, id: Int?) {
    var name by remember {
        mutableStateOf("")
    }
    var email by remember {
        mutableStateOf("")
    }
    var phone by remember {
        mutableStateOf("")
    }
    var context = LocalContext.current
    val customCoroutine = rememberCoroutineScope()
    Column(modifier = Modifier
        .fillMaxSize().background(color = Color(0xffffe6ff))
        .padding(top = 300.dp)
        .padding(horizontal = 100.dp)) {
        Text(text = "Edit Contact", fontSize = 32.sp,
            fontWeight = FontWeight.ExtraBold, color = Color.Magenta, modifier = Modifier.padding(horizontal = 30.dp)
        )
        Spacer(modifier = Modifier.padding(32.dp))
        OutlinedTextField(maxLines = 1, value = name, onValueChange = {
            name = it
        },
            placeholder = {
                Text(text = "Enter Your Name", fontSize = 20.sp)
            })
        Spacer(modifier = Modifier.padding(20.dp))
        OutlinedTextField(maxLines = 1, value = email, onValueChange = {
            email = it
        },
            placeholder = {
                Text(text = "Enter Your Email", fontSize = 20.sp)
            })
        Spacer(modifier = Modifier.padding(20.dp))
        OutlinedTextField(maxLines = 1, value = phone, onValueChange = {
            phone = it
        },
            placeholder = {
                Text(text = "Enter Your Number", fontSize = 20.sp)
            })

        Spacer(modifier = Modifier.padding(20.dp))

        Button(onClick = {
            if (name.isEmpty()) {
                Toast.makeText(context, "Please Enter Name", Toast.LENGTH_SHORT).show()
            } else
                if (email.isEmpty()) {
                    Toast.makeText(context, "Please Enter Email", Toast.LENGTH_SHORT).show()
                } else
                    if (phone.isEmpty()) {
                        Toast.makeText(context, "Please Enter Phone Number", Toast.LENGTH_SHORT).show()
                    } else
                        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()){
                            Toast.makeText(context, "Invalid Email", Toast.LENGTH_SHORT).show()
                        } else if (phone.length != 10) {
                            Toast.makeText(context, "Invalid phone number", Toast.LENGTH_SHORT).show()
                        } else {
                            customCoroutine.launch {
                                val existingContact = viewModel.db.contactDao().isContactAlreadyExists(name)
                                if (existingContact.isNotEmpty()) {

                                    Toast.makeText(context, "Contact Already Exists", Toast.LENGTH_SHORT).show()
                                } else {
                                    val contact = Contact(id = id, name = name, email = email, number = phone)
                                    viewModel.addUpdateContact(contact)
                                }
                            }
                            navController.navigateUp()
                        }},Modifier.padding(horizontal = 35.dp)) {
            Text(text = "Save Contact", fontSize = 20.sp)
        }
    }
}