package com.example.food_recipe_app

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class SignupActivity : AppCompatActivity() {

    // Deklaracija UI elemenata
    private lateinit var signupName: EditText
    private lateinit var signupUsername: EditText
    private lateinit var signupEmail: EditText
    private lateinit var signupPassword: EditText
    private lateinit var loginRedirectText: TextView
    private lateinit var signupButton: Button
    private lateinit var database: FirebaseDatabase     // Instanca baze podataka Firebase
    private lateinit var reference: DatabaseReference       // Referenca na čvor u bazi podataka

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_signup)

        // Inicijalizacija UI elemenata
        signupName = findViewById(R.id.signup_name)
        signupEmail = findViewById(R.id.signup_email)
        signupUsername = findViewById(R.id.signup_username)
        signupPassword = findViewById(R.id.signup_password)
        loginRedirectText = findViewById(R.id.loginRedirectText)
        signupButton = findViewById(R.id.signup_button)

        // Postavljanje klika za dugme za registraciju
        signupButton.setOnClickListener {
            // Inicijalizacija Firebase baze podataka
            database = FirebaseDatabase.getInstance()
            reference = database.getReference("users")

            // Dohvatanje vrednosti unetih u polja
            val name = signupName.text.toString()
            val email = signupEmail.text.toString()
            val username = signupUsername.text.toString()
            val password = signupPassword.text.toString()

            // Kreiranje objekta za skladištenje korisničkih podataka
            val helperClass = HelperClass(name, email, username, password)
            reference.child(username).setValue(helperClass)

            // Prikaz poruke o uspešnoj registraciji
            Toast.makeText(this@SignupActivity, "You have signed up successfully!", Toast.LENGTH_SHORT).show()

            // Prelazak na aktivnost za prijavu
            val intent = Intent(this@SignupActivity, LoginActivity::class.java)
            startActivity(intent)
        }

        // Postavljanje klika za tekst za preusmeravanje na prijavu
        loginRedirectText.setOnClickListener {
            // Prelazak na aktivnost za prijavu
            val intent = Intent(this@SignupActivity, LoginActivity::class.java)
            startActivity(intent)
        }
    }
}
