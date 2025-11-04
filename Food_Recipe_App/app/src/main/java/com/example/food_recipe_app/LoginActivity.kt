package com.example.food_recipe_app

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.*

class LoginActivity : AppCompatActivity() {

    //Deklaracija UI elemenata
    private lateinit var loginUsername: EditText
    private lateinit var loginPassword: EditText
    private lateinit var loginButton: Button
    private lateinit var signupRedirectText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login) // Postavljanje izgleda aktivnosti

        // Inicijalizacija UI elemenata
        loginUsername = findViewById(R.id.login_username)
        loginPassword = findViewById(R.id.login_password)
        loginButton = findViewById(R.id.login_button)
        signupRedirectText = findViewById(R.id.signupRedirectText)

        // Postavljanje onClickListener-a za dugme za prijavu
        loginButton.setOnClickListener {
            if (!validateUsername() || !validatePassword()) {
                // Ne radi ništa ako validacija nije uspešna
            } else {
                checkUser()     // Provera korisnika u bazi podataka
            }
        }

        // Preusmeravanje na ekran za registraciju
        signupRedirectText.setOnClickListener {
            val intent = Intent(this@LoginActivity, SignupActivity::class.java)
            startActivity(intent)
        }
    }

    // Validacija korisničkog imena
    private fun validateUsername(): Boolean {
        val valUsername = loginUsername.text.toString()
        return if (valUsername.isEmpty()) {
            loginUsername.error = "Username cannot be empty"    // Prikaz greške ako je prazno
            false
        } else {
            loginUsername.error = null      // Uklanjanje greške
            true
        }
    }

    // Validacija lozinke
    private fun validatePassword(): Boolean {
        val valPassword = loginPassword.text.toString()
        return if (valPassword.isEmpty()) {
            loginPassword.error = "Password cannot be empty"    // Prikaz greške ako je prazno
            loginPassword.requestFocus()
            false
        } else {
            loginPassword.error = null      // Uklanjanje greške
            true
        }
    }

    // Provera korisnika u Firebase bazi podataka
    private fun checkUser() {
        val userUsername = loginUsername.text.toString().trim()     // Dobijanje unetog korisničkog imena
        val userPassword = loginPassword.text.toString().trim()     // Dobijanje unete lozinke

        // Referenca na čvor korisnika u Firebase bazi podataka
        val reference = FirebaseDatabase.getInstance().getReference("users")
        val checkUserDatabase = reference.orderByChild("username").equalTo(userUsername)

        // Provera postojanja korisnika
        checkUserDatabase.addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                if (snapshot.exists()) {
                    loginUsername.error = null
                    val passwordFromDB = snapshot.child(userUsername).child("password").getValue(String::class.java)

                    // Provera da li lozinka odgovara
                    if (passwordFromDB == userPassword) {
                        loginUsername.error = null
                        val nameFromDB = snapshot.child(userUsername).child("name").getValue(String::class.java)
                        val emailFromDB = snapshot.child(userUsername).child("email").getValue(String::class.java)
                        val usernameFromDB = snapshot.child(userUsername).child("username").getValue(String::class.java)

                        // Pokretanje glavne aktivnosti i prosleđivanje podataka
                        val intent = Intent(this@LoginActivity, MainActivity::class.java)
                        intent.putExtra("name", nameFromDB)
                        intent.putExtra("email", emailFromDB)
                        intent.putExtra("username", usernameFromDB)
                        intent.putExtra("password", passwordFromDB)
                        startActivity(intent)
                    } else {
                        // Prikaz greške za neispravne kredencijale
                        loginPassword.error = "Invalid Credentials"
                        loginPassword.requestFocus()
                    }
                } else {
                    // Prikaz greške ako korisnik ne postoji
                    loginUsername.error = "User does not exist"
                    loginUsername.requestFocus()
                }
            }

            override fun onCancelled(error: DatabaseError) {
                // Obrada otkazivanja (ako je potrebno)
            }
        })
    }
}
