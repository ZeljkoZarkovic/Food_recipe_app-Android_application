package com.example.food_recipe_app

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.intent.Intents.intended
import androidx.test.espresso.intent.matcher.IntentMatchers.hasComponent
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import androidx.test.espresso.intent.Intents



@RunWith(AndroidJUnit4::class)
class LoginInstrumentedTest {

    @get:Rule
    val activityRule = ActivityScenarioRule(LoginActivity::class.java)

    @Before
    fun setup() {
        // Inicijalizacija Espresso Intents
        Intents.init()
    }

    @After
    fun teardown() {
        // Oslobađanje Espresso Intents
        Intents.release()
    }

    @Test
    fun testSignupRedirect() {
        // Klikni na tekst za preusmeravanje na registraciju
        onView(withId(R.id.signupRedirectText)).perform(click())

        // Proveri da li se otvorila SignupActivity
        intended(hasComponent(SignupActivity::class.java.name))
    }
}