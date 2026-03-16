package com.tubeboost.ai.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.tubeboost.ai.data.repository.SeoRepository

class HomeViewModel(application: Application) : AndroidViewModel(application) {
    val repository = SeoRepository(application)
}
