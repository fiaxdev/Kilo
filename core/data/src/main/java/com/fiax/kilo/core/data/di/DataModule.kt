package com.fiax.kilo.core.data.di

import com.fiax.kilo.core.data.repository.KiloRepositoryImpl
import com.fiax.kilo.core.domain.repository.KiloRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class DataModule {

    @Binds
    @Singleton
    abstract fun bindKiloRepository(
        kiloRepositoryImpl: KiloRepositoryImpl
    ): KiloRepository
}
