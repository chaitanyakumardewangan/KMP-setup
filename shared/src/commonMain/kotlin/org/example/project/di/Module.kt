package org.example.project.di

import org.example.project.presentation.MyViewModel
import org.koin.compose.viewmodel.dsl.viewModelOf
import org.koin.dsl.module

val sharedModule = module{
    viewModelOf(::MyViewModel)
}