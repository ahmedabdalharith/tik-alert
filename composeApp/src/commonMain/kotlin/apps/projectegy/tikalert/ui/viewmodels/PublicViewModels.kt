package apps.projectegy.tikalert.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import apps.projectegy.tikalert.data.models.*
import apps.projectegy.tikalert.repository.PublicRepository
import apps.projectegy.tikalert.ui.state.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * ViewModel for Public Home Screen
 */
class PublicHomeViewModel(
    private val repository: PublicRepository
) : ViewModel() {

    private val _heroState = MutableStateFlow<UiState<HeroDto>>(UiState.Idle)
    val heroState: StateFlow<UiState<HeroDto>> = _heroState.asStateFlow()

    private val _featuredStreamersState = MutableStateFlow<UiState<List<FeaturedStreamerDto>>>(UiState.Idle)
    val featuredStreamersState: StateFlow<UiState<List<FeaturedStreamerDto>>> = _featuredStreamersState.asStateFlow()

    private val _homeVideosState = MutableStateFlow<UiState<List<HomeVideoDto>>>(UiState.Idle)
    val homeVideosState: StateFlow<UiState<List<HomeVideoDto>>> = _homeVideosState.asStateFlow()

    private val _announcementsState = MutableStateFlow<UiState<List<AnnouncementDto>>>(UiState.Idle)
    val announcementsState: StateFlow<UiState<List<AnnouncementDto>>> = _announcementsState.asStateFlow()

    init {
        loadHomeContent()
    }

    fun loadHomeContent() {
        loadHero()
        loadFeaturedStreamers()
        loadHomeVideos()
        loadAnnouncements()
    }

    private fun loadHero() {
        viewModelScope.launch {
            _heroState.value = UiState.Loading

            repository.getHero().fold(
                onSuccess = { response ->
                    if (response.isSuccess && response.data != null) {
                        _heroState.value = UiState.Success(response.data)
                    } else {
                        _heroState.value = UiState.Error(
                            response.errorMessages?.firstOrNull() ?: "Failed to load hero"
                        )
                    }
                },
                onFailure = { error ->
                    _heroState.value = UiState.Error(error.message ?: "Unknown error")
                }
            )
        }
    }

    private fun loadFeaturedStreamers(limit: Int = 10) {
        viewModelScope.launch {
            _featuredStreamersState.value = UiState.Loading

            repository.getFeaturedStreamers(limit).fold(
                onSuccess = { response ->
                    if (response.isSuccess && response.data != null) {
                        _featuredStreamersState.value = UiState.Success(response.data)
                    } else {
                        _featuredStreamersState.value = UiState.Error(
                            response.errorMessages?.firstOrNull() ?: "Failed to load streamers"
                        )
                    }
                },
                onFailure = { error ->
                    _featuredStreamersState.value = UiState.Error(error.message ?: "Unknown error")
                }
            )
        }
    }

    private fun loadHomeVideos() {
        viewModelScope.launch {
            _homeVideosState.value = UiState.Loading

            repository.getHomeVideos().fold(
                onSuccess = { response ->
                    if (response.isSuccess && response.data != null) {
                        _homeVideosState.value = UiState.Success(response.data)
                    } else {
                        _homeVideosState.value = UiState.Error(
                            response.errorMessages?.firstOrNull() ?: "Failed to load videos"
                        )
                    }
                },
                onFailure = { error ->
                    _homeVideosState.value = UiState.Error(error.message ?: "Unknown error")
                }
            )
        }
    }

    private fun loadAnnouncements() {
        viewModelScope.launch {
            _announcementsState.value = UiState.Loading

            repository.getActiveAnnouncements().fold(
                onSuccess = { response ->
                    if (response.isSuccess && response.data != null) {
                        _announcementsState.value = UiState.Success(response.data)
                    } else {
                        _announcementsState.value = UiState.Error(
                            response.errorMessages?.firstOrNull() ?: "Failed to load announcements"
                        )
                    }
                },
                onFailure = { error ->
                    _announcementsState.value = UiState.Error(error.message ?: "Unknown error")
                }
            )
        }
    }
}

/**
 * ViewModel for Streamer Search
 */
class StreamerSearchViewModel(
    private val repository: PublicRepository
) : ViewModel() {

    private val _searchState = MutableStateFlow<UiState<List<SearchStreamerDto>>>(UiState.Idle)
    val searchState: StateFlow<UiState<List<SearchStreamerDto>>> = _searchState.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    fun search(query: String, limit: Int = 20) {
        _searchQuery.value = query

        if (query.isEmpty()) {
            _searchState.value = UiState.Idle
            return
        }

        viewModelScope.launch {
            _searchState.value = UiState.Loading

            repository.searchStreamers(query, limit).fold(
                onSuccess = { response ->
                    if (response.isSuccess && response.data != null) {
                        _searchState.value = UiState.Success(response.data)
                    } else {
                        _searchState.value = UiState.Error(
                            response.errorMessages?.firstOrNull() ?: "Search failed"
                        )
                    }
                },
                onFailure = { error ->
                    _searchState.value = UiState.Error(error.message ?: "Unknown error")
                }
            )
        }
    }

    fun clearSearch() {
        _searchQuery.value = ""
        _searchState.value = UiState.Idle
    }
}

/**
 * ViewModel for App Info
 */
class AppInfoViewModel(
    private val repository: PublicRepository
) : ViewModel() {

    private val _appLinksState = MutableStateFlow<UiState<AppLinksDto>>(UiState.Idle)
    val appLinksState: StateFlow<UiState<AppLinksDto>> = _appLinksState.asStateFlow()

    private val _contactInfoState = MutableStateFlow<UiState<ContactInfoDto>>(UiState.Idle)
    val contactInfoState: StateFlow<UiState<ContactInfoDto>> = _contactInfoState.asStateFlow()

    init {
        loadAppInfo()
    }

    private fun loadAppInfo() {
        loadAppLinks()
        loadContactInfo()
    }

    private fun loadAppLinks() {
        viewModelScope.launch {
            _appLinksState.value = UiState.Loading

            repository.getAppLinks().fold(
                onSuccess = { response ->
                    if (response.isSuccess && response.data != null) {
                        _appLinksState.value = UiState.Success(response.data)
                    } else {
                        _appLinksState.value = UiState.Error(
                            response.errorMessages?.firstOrNull() ?: "Failed to load app links"
                        )
                    }
                },
                onFailure = { error ->
                    _appLinksState.value = UiState.Error(error.message ?: "Unknown error")
                }
            )
        }
    }

    private fun loadContactInfo() {
        viewModelScope.launch {
            _contactInfoState.value = UiState.Loading

            repository.getContactInfo().fold(
                onSuccess = { response ->
                    if (response.isSuccess && response.data != null) {
                        _contactInfoState.value = UiState.Success(response.data)
                    } else {
                        _contactInfoState.value = UiState.Error(
                            response.errorMessages?.firstOrNull() ?: "Failed to load contact info"
                        )
                    }
                },
                onFailure = { error ->
                    _contactInfoState.value = UiState.Error(error.message ?: "Unknown error")
                }
            )
        }
    }
}
