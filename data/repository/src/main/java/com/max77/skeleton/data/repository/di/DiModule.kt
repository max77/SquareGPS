package com.max77.skeleton.data.repository.di

import com.max77.skeleton.data.repository.AuthRepositoryImpl
import com.max77.skeleton.data.repository.TrackerRepositoryImpl
import com.max77.skeleton.data.repository.TrackerStatesRepositoryImpl
import com.max77.skeleton.domain.repository.AuthRepository
import com.max77.skeleton.domain.repository.TrackerRepository
import com.max77.skeleton.domain.repository.TrackerStatesRepository
import org.koin.dsl.module

private const val POLLING_INTERVAL_MS = 1000L
val repositoryModule = module {
    single<AuthRepository> { AuthRepositoryImpl(get()) }
    single<TrackerRepository> { TrackerRepositoryImpl(get()) }
    single<TrackerStatesRepository> { TrackerStatesRepositoryImpl(get(), POLLING_INTERVAL_MS) }
}