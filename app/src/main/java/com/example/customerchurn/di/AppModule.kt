package com.example.customerchurn.di


import com.example.customerchurn.network.api.ApiService
import com.example.customerchurn.network.repository.CustomerChurnNetworkRepository
import com.example.customerchurn.repository.CustomerChurnRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideCustomerChurnNetworkRepository(api: ApiService): CustomerChurnNetworkRepository =
        CustomerChurnNetworkRepository(api)


    @Provides
    @Singleton
    fun provideCustomerChurnRepository(customerChurnNetworkRepository: CustomerChurnNetworkRepository): CustomerChurnRepository =
        CustomerChurnRepository(customerChurnNetworkRepository)
}
