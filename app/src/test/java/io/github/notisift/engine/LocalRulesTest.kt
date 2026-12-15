package io.github.notisift.engine

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class LocalRulesTest {
    private fun note(title: String) =
        NotificationInput("com.example.app|$title", "com.example.app", "Example", title = title)

    @Test
    fun `a message from a person is a conversation`() {
        val message = note("Alex Rivera").copy(isMessagingStyle = true)

        assertTrue(LocalRules.isConversation(message))
        assertFalse(LocalRules.isEmailLike(message))
    }

    @Test
    fun `a message from a short code is email-like`() {
        val message = note("64519").copy(isMessagingStyle = true)

        assertFalse(LocalRules.isConversation(message))
        assertTrue(LocalRules.isEmailLike(message))
    }

    @Test
    fun `a message from an all-caps brand is email-like`() {
        val message = note("AMZN-ALERTS").copy(isMessagingStyle = true)

        assertFalse(LocalRules.isConversation(message))
        assertTrue(LocalRules.isEmailLike(message))
    }

    @Test
    fun `the email category is enough even for a personal sender`() {
        val email = note("Alex Rivera").copy(androidCategory = "email")

        assertTrue(LocalRules.isEmailLike(email))
        assertFalse(LocalRules.isConversation(email))
    }

    @Test
    fun `a missed call from a person is a conversation`() {
        val call = note("Alex Rivera").copy(androidCategory = "missed_call")

        assertTrue(LocalRules.isConversation(call))
        assertFalse(LocalRules.isEmailLike(call))
    }
}
