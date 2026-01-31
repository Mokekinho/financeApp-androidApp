package com.mokekinho.financeapp

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp // no Spring ele gerencia o escopo de onde vai criar os objetos, mas aqui no Hilt ele rpecisa herdar de Application pra poder começar a criar os objetos
class FinanceApplication : Application() {
}