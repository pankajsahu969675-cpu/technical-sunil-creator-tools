package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.AppDatabase
import com.example.data.local.AppLanguage
import com.example.data.local.ConfiguredLinks
import com.example.data.local.PlannerItemEntity
import com.example.data.local.PlannerRepository
import com.example.data.local.PreferencesRepository
import com.example.domain.bi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MainViewModel(application: Application) : AndroidViewModel(application) {

  private val prefsRepo = PreferencesRepository(application.applicationContext)
  private val plannerRepo =
    PlannerRepository(AppDatabase.getInstance(application.applicationContext).plannerDao())

  val language: StateFlow<AppLanguage> =
    prefsRepo.language.stateIn(
      scope = viewModelScope,
      started = SharingStarted.WhileSubscribed(5_000),
      initialValue = AppLanguage.EN,
    )

  val configuredLinks: StateFlow<ConfiguredLinks> =
    prefsRepo.configuredLinks.stateIn(
      scope = viewModelScope,
      started = SharingStarted.WhileSubscribed(5_000),
      initialValue = ConfiguredLinks(),
    )

  val plannerItems: StateFlow<List<PlannerItemEntity>> =
    plannerRepo.allItems.stateIn(
      scope = viewModelScope,
      started = SharingStarted.WhileSubscribed(5_000),
      initialValue = emptyList(),
    )

  private val _snackMessage = MutableStateFlow<String?>(null)
  val snackMessage: StateFlow<String?> = _snackMessage.asStateFlow()

  fun toggleLanguage() {
    val next = if (language.value == AppLanguage.EN) AppLanguage.HI else AppLanguage.EN
    viewModelScope.launch { prefsRepo.setLanguage(next) }
  }

  fun setLanguage(lang: AppLanguage) {
    viewModelScope.launch { prefsRepo.setLanguage(lang) }
  }

  fun showMessage(message: String) {
    _snackMessage.value = message
  }

  fun clearMessage() {
    _snackMessage.value = null
  }

  fun savePlannerItem(item: PlannerItemEntity) {
    viewModelScope.launch {
      if (item.id == 0) {
        plannerRepo.insert(item)
        showMessage(bi(language.value, "Added to Content Planner", "कंटेंट प्लानर में जोड़ा गया"))
      } else {
        plannerRepo.update(item.copy(updatedAt = System.currentTimeMillis()))
        showMessage(bi(language.value, "Planner item updated", "प्लानर आइटम अपडेट किया गया"))
      }
    }
  }

  fun deletePlannerItem(id: Int) {
    viewModelScope.launch {
      plannerRepo.deleteById(id)
      showMessage(bi(language.value, "Removed from Content Planner", "कंटेंट प्लानर से हटाया गया"))
    }
  }

  fun saveConfiguredLinks(links: ConfiguredLinks) {
    viewModelScope.launch {
      prefsRepo.saveConfiguredLinks(links)
      showMessage(bi(language.value, "Link settings saved", "लिंक सेटिंग्स सहेजी गईं"))
    }
  }
}
