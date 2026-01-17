package apps.projectegy.tikalert.repository

import apps.projectegy.tikalert.data.models.*
import apps.projectegy.tikalert.data.remote.*

/**
 * Repository for Public/Home content and general public APIs
 */
class PublicRepository(private val apiService: KtorApiService) {
    
    // Hero Section
    suspend fun getHero() =
        apiService.getHero()
    
    // Featured Content
    suspend fun getTopSupporters(limit: Int = 10) =
        apiService.getPublicTopSupporters(limit)
    
    suspend fun getLatestSupporters(limit: Int = 10) =
        apiService.getPublicLatestSupporters(limit)
    
    suspend fun getFeaturedStreamers(limit: Int = 10) =
        apiService.getPublicFeaturedStreamers(limit)
    
    // Videos
    suspend fun getVideosByLocation(location: String) =
        apiService.getPublicVideosByLocation(location)
    
    // Search
    suspend fun searchStreamers(query: String, limit: Int = 10) =
        apiService.searchPublicStreamers(query, limit)
    
    // Widgets
    suspend fun getGoalWidget(streamerId: String) =
        apiService.getPublicGoalWidget(streamerId)
    
    // App Info
    suspend fun getAppLinks() =
        apiService.getAppLinks()
    
    suspend fun getContactInfo() =
        apiService.getContactInfo()
    
    // Announcements
    suspend fun getActiveAnnouncements() =
        apiService.getActiveAnnouncements()
    
    // Home Videos
    suspend fun getHomeVideos() =
        apiService.getPublicHomeVideos()
    
    suspend fun getActiveHomeVideo() =
        apiService.getPublicActiveHomeVideo()
    
    // Last Supporter Widget
    suspend fun getLastSupporterSettingsByStreamerId(streamerId: String) =
        apiService.getLastSupporterSettingsByStreamerId(streamerId)
    
    suspend fun getLastSupporterWidget(username: String) =
        apiService.getLastSupporterSettingsWidget(username)
    
    suspend fun getAvailableVideosForLastSupporter() =
        apiService.getAvailableVideosForLastSupporter()
}
