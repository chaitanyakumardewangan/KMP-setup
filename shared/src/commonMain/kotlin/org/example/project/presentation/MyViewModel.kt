package org.example.project.presentation

import androidx.lifecycle.ViewModel
import kotlinx.serialization.descriptors.PrimitiveKind

class MyViewModel : ViewModel() {

    fun helloWorld() : String  {
        return "hello world"
    }
}