package com.mokekinho.financeapp.di

import android.content.Context
import androidx.compose.ui.tooling.data.SourceContext
import com.mokekinho.financeapp.data.FinanceApi
import com.mokekinho.financeapp.data.FinanceRepository
import com.mokekinho.financeapp.interceptor.AuthInterceptor
import com.mokekinho.financeapp.manager.AuthManager
import com.mokekinho.financeapp.manager.TokenManager
import com.mokekinho.financeapp.util.Constants.BASE_URL
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.create
import javax.inject.Singleton

@Module // aqui seria como se fosse um @Configuration???
@InstallIn(SingletonComponent::class)
object AppModule {

    @Singleton
    @Provides  // é como se fosse o @Bean
    fun financeRepository(
        api : FinanceApi,
        authManager: AuthManager
    ) = FinanceRepository(api, authManager)

    @Singleton
    @Provides
    fun financeApi(
        okHttpClient: OkHttpClient
    ): FinanceApi{
        return Retrofit
            .Builder()
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .baseUrl(BASE_URL)
            .build()
            .create(FinanceApi::class.java)
    }

    @Singleton
    @Provides
    fun tokenManager(
        @ApplicationContext context: Context // equivalente a autowired, basicamente ele vai epgar o contexto pra mim
    ) = TokenManager(context)

    @Singleton
    @Provides
    fun authInterceptor(
        tokenManager: TokenManager,
        authManager: AuthManager
    ) = AuthInterceptor(tokenManager, authManager)

    @Singleton
    @Provides
    fun okHttpClient(
        authInterceptor: AuthInterceptor
    ): OkHttpClient{
        return OkHttpClient.Builder()
            .addInterceptor(authInterceptor)
            .build()
    }
}