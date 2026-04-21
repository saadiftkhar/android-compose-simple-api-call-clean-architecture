package com.android.test.home.di

import com.android.test.home.data.remote.HomeApiInterface
import com.android.test.home.data.repository.HomeRepositoryImpl
import com.android.test.home.domain.repository.HomeRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent
import dagger.hilt.android.scopes.ViewModelScoped
import retrofit2.Retrofit

@Module
@InstallIn(ViewModelComponent::class)
class ProductsModule {
    @Provides
    @ViewModelScoped
    fun provideHomeApi(retrofit: Retrofit): HomeApiInterface {
        return retrofit.create(HomeApiInterface::class.java)
    }

    @Provides
    @ViewModelScoped
    fun provideHomeRepo(homeApiInterface: HomeApiInterface): HomeRepository {
        return HomeRepositoryImpl(homeApiInterface)
    }
}
