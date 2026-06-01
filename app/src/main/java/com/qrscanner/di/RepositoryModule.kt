package com.qrscanner.di

import com.qrscanner.data.repository.BarcodeScannerRepositoryImpl
import com.qrscanner.data.repository.QrRepositoryImpl
import com.qrscanner.domain.repository.BarcodeScannerRepository
import com.qrscanner.domain.repository.QrRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindQrRepository(
        qrRepositoryImpl: QrRepositoryImpl
    ): QrRepository

    @Binds
    @Singleton
    abstract fun bindBarcodeScannerRepository(
        barcodeScannerRepositoryImpl: BarcodeScannerRepositoryImpl
    ): BarcodeScannerRepository
}
