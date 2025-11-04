package com.example.food_recipe_app

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.ext.junit.rules.ActivityScenarioRule
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import androidx.test.espresso.intent.Intents
import androidx.test.espresso.intent.Intents.intended
import androidx.test.espresso.intent.matcher.IntentMatchers.hasComponent

class SignUpInstrumentedTest {

    @get:Rule
    val activityRule = ActivityScenarioRule(SignupActivity::class.java)

    @Before
    fun setup() {
        Intents.init()
    }

    @After
    fun teardown() {
        Intents.release()
    }

    @Test
    fun testUIElementsAreDisplayed() {
        // Provera da li su svi elementi vidljivi
        onView(withId(R.id.signup_name)).check(matches(isDisplayed()))
        onView(withId(R.id.signup_email)).check(matches(isDisplayed()))
        onView(withId(R.id.signup_username)).check(matches(isDisplayed()))
        onView(withId(R.id.signup_password)).check(matches(isDisplayed()))
        onView(withId(R.id.signup_button)).check(matches(isDisplayed()))
        onView(withId(R.id.loginRedirectText)).check(matches(isDisplayed()))
    }

    @Test
    fun testLoginRedirect() {
        // Klik na tekst za preusmeravanje
        onView(withId(R.id.loginRedirectText)).perform(click())

        intended(hasComponent(LoginActivity::class.java.name))
    }

}
