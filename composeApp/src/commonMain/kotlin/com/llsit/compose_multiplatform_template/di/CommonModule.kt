package com.llsit.compose_multiplatform_template.di

import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json
import org.koin.dsl.module

val commonModule = module {
    // ประกาศ Singleton หรือ Factory ไว้ที่นี่
    // single { MyRepository(get()) }
    // factory { MyViewModel(get()) }

    single {
        HttpClient {
            install(ContentNegotiation) {
                json()
            }
        }
    }
}