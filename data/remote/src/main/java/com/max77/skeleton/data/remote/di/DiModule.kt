package com.max77.skeleton.data.remote.di

import com.max77.skeleton.data.remote.auth.credentials_provider.AuthCredentialsProvider
import com.max77.skeleton.data.remote.auth.credentials_provider.AuthCredentialsProviderImpl
import com.max77.skeleton.data.remote.auth.hash_storage.HashStorage
import com.max77.skeleton.data.remote.auth.hash_storage.HashStorageImpl
import com.max77.skeleton.data.remote.serialization.LocalDateTimeSerializer
import com.max77.skeleton.data.remote.service.BaseAuthApiService
import com.max77.skeleton.data.remote.service.TrackerApiService
import com.max77.skeleton.data.remote.service.TrackerAuthApiServiceImpl
import io.ktor.client.HttpClient
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.ANDROID
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.http.ContentType
import io.ktor.http.URLProtocol
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.contextual
import org.koin.dsl.module

val remoteDataModule = module {
    single<HttpClient> {
        HttpClient(OkHttp) {
            expectSuccess = true

            defaultRequest {
                host = "api.eu.navixy.com/v2/"
                url {
                    protocol = URLProtocol.HTTPS
                }
                contentType(ContentType.Application.Json)
            }

            install(ContentNegotiation) {
                json(
                    Json {
                        prettyPrint = true
                        isLenient = true
                        ignoreUnknownKeys = true
                        serializersModule = SerializersModule {
                            contextual(LocalDateTimeSerializer)
                        }
                    }
                )
            }

            install(Logging) {
                logger = Logger.ANDROID
                level = LogLevel.ALL
            }
        }
    }

    single<HashStorage> { HashStorageImpl(get()) }
    single<AuthCredentialsProvider> { AuthCredentialsProviderImpl() }
    single<BaseAuthApiService> {
        BaseAuthApiService(get(), get(), get())
    }
    single<TrackerApiService> {
        TrackerAuthApiServiceImpl(get())
    }
}