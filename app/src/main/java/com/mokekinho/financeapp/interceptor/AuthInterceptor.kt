package com.mokekinho.financeapp.interceptor

import com.mokekinho.financeapp.manager.AuthManager
import com.mokekinho.financeapp.manager.TokenManager
import jakarta.inject.Inject
import okhttp3.Interceptor
import okhttp3.Response

class AuthInterceptor @Inject constructor(
    private val tokenManager: TokenManager,
    private val authManager: AuthManager
): Interceptor { // esse Interceptor ele é que nem o filter, ele pega e vai interceptar e adicionar coisas na requicição, nesse caso quero adicionar o token

    override fun intercept(chain: Interceptor.Chain): Response {

        // toda requisição ele vai tentar fazer isso
        val token = tokenManager.getToken() // vamos pegar o token pra adicioanar

        val request = chain.request().newBuilder() // vou pegar a requisição a adicioanr coisas nela

        if(token != null){
            request.addHeader("Authorization", "Bearer $token") // vou adicionar o token no cabeçalho
        }

        val response = chain.proceed(request.build()) // vou contrinuar com a cadeia de requicições/ aqui tu caso ele vai fazer a requisição e voltar com a resposta

        if(response.code == 403){
            authManager.logOut() // vou deslogar o usuario se o token expirar
        }

        return response
    }
}