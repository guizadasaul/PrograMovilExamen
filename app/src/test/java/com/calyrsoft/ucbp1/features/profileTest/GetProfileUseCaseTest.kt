package com.calyrsoft.ucbp1.features.profileTest

import com.calyrsoft.ucbp1.features.profile.domain.model.ProfileModel
import com.calyrsoft.ucbp1.features.profile.domain.model.value.Email
import com.calyrsoft.ucbp1.features.profile.domain.model.value.PersonName
import com.calyrsoft.ucbp1.features.profile.domain.model.value.PhoneNumber
import com.calyrsoft.ucbp1.features.profile.domain.model.value.PhotoUrl
import com.calyrsoft.ucbp1.features.profile.domain.model.value.Summary
import com.calyrsoft.ucbp1.features.profile.domain.repository.IProfileRepository
import com.calyrsoft.ucbp1.features.profile.domain.usecase.GetProfileUseCase
import junit.framework.TestCase.assertTrue
import kotlinx.coroutines.async
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.runTest
import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse

private class FakeRepoSuccess : IProfileRepository {
    override fun fetchData(): Result<ProfileModel> = Result.success(
        ProfileModel(
            pathUrl = PhotoUrl.of("https://example.com/homer.jpg"),
            name = PersonName.of("Homero J. Simpson"),
            email = Email.of("homero.simpson@springfieldmail.com"),
            cellphone = PhoneNumber.of("+1 (939) 555-7422"),
            summary = Summary.of("Inspector de seguridad nuclear.")
        )
    )
}

private class FakeRepoError : IProfileRepository {
    override fun fetchData(): Result<ProfileModel> =
        Result.failure(IllegalStateException("No disponible"))
}

@OptIn(ExperimentalCoroutinesApi::class)
class GetProfileUseCaseTest {

    @Test
    fun `retorna success y respeta delay`() = runTest {
        val useCase = GetProfileUseCase(FakeRepoSuccess())

        val deferred = async { useCase.invoke() }

        // Aún no avanzamos el tiempo → operación en delay
        assertFalse(deferred.isCompleted)

        // Avanzamos los 3s del delay del use case
        advanceTimeBy(3000)

        val result = deferred.await()
        assertTrue(result.isSuccess)
        assertEquals("Homero J. Simpson", result.getOrThrow().name.value)
    }

    @Test
    fun `retorna failure cuando repo falla`() = runTest {
        val useCase = GetProfileUseCase(FakeRepoError())
        val result = useCase.invoke()
        assertTrue(result.isFailure)
        assertTrue(result.exceptionOrNull() is IllegalStateException)
    }
}