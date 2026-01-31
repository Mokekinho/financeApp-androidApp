package com.mokekinho.financeapp.manager

import android.content.Context

class TokenManager(context: Context) {

    private val pref = context.getSharedPreferences("auth", Context.MODE_PRIVATE) // o sahredProferences funciona como um apr chave valor, ele so aceita tipos primitivos e é pra guardar dados basicos de forma facil, o MODE_PRIVATE significa que so o meu app pode ver isso, // aui é como se eu tivesse abrindo o documento

    private val TOKEN_KEY = "jwt_token"


    fun  saveToken(token: String){
        pref.edit().putString(TOKEN_KEY, token).apply() // to adicionando um novo par de chave valor
    }

    fun getToken(): String?{
        return pref.getString(TOKEN_KEY, null) // se na econtrar a chave que eupedi ele retorna null, se encontrar ele retorna o meu token

    }

    fun clearToken(){
        pref.edit().remove(TOKEN_KEY).apply() // to removendo o token

    }

}