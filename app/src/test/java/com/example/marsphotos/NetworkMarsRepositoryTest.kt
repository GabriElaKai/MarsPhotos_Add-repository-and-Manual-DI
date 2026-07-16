package com.example.marsphotos

import com.example.marsphotos.data.NetworkMarsPhotosRepository
import com.example.marsphotos.fake.FakeDataSource
import com.example.marsphotos.fake.FakeMarsApiService
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class NetworkMarsRepositoryTest {

    @Test
    fun networkMarsPhotosRepository_getMarsPhotos_verifyPhotoList() = runTest {
        // 1. Arrange (Vorbereiten): Wir erstellen das Repository und reichen den "Fake" hinein
        val repository = NetworkMarsPhotosRepository(
            marsApiService = FakeMarsApiService()
        )

        // 2. Act & Assert (Ausführen & Überprüfen):
        // Wir fordern die Fotos an und prüfen direkt, ob sie haargenau den Fake-Daten entsprechen
        assertEquals(FakeDataSource.photosList, repository.getMarsPhotos())
    }
}