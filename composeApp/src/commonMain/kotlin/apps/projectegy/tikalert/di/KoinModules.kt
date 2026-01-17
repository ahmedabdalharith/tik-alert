package apps.projectegy.tikalert.di

import apps.projectegy.tikalert.data.remote.KtorApiClient
import apps.projectegy.tikalert.data.remote.KtorApiService
import apps.projectegy.tikalert.data.settings.SettingsManager
import apps.projectegy.tikalert.data.settings.createSettings
import apps.projectegy.tikalert.repository.TikAlertRepository
import apps.projectegy.tikalert.repository.AdvertiserRepository
import apps.projectegy.tikalert.repository.StoreRepository
import apps.projectegy.tikalert.repository.PromotionRepository
import apps.projectegy.tikalert.repository.StorageRepository
import apps.projectegy.tikalert.repository.PublicRepository
// Existing ViewModels
import apps.projectegy.tikalert.ui.viewmodels.AlertEventViewModel
import apps.projectegy.tikalert.ui.viewmodels.AlertSignalRViewModel
import apps.projectegy.tikalert.ui.viewmodels.GoalConfigViewModel
import apps.projectegy.tikalert.ui.viewmodels.GoalViewModel
import apps.projectegy.tikalert.ui.viewmodels.LeaderboardViewModel
import apps.projectegy.tikalert.ui.viewmodels.SettingsViewModel
import apps.projectegy.tikalert.ui.viewmodels.StreamerAlertViewModel
import apps.projectegy.tikalert.ui.viewmodels.StreamerAuthViewModel
import apps.projectegy.tikalert.ui.viewmodels.StreamerDashboardViewModel
import apps.projectegy.tikalert.ui.viewmodels.StreamerNotificationViewModel
import apps.projectegy.tikalert.ui.viewmodels.StreamerProfileViewModel
import apps.projectegy.tikalert.ui.viewmodels.StreamerVideoViewModel
import apps.projectegy.tikalert.ui.viewmodels.StreamerWalletViewModel
import apps.projectegy.tikalert.ui.viewmodels.StreamerWithdrawalViewModel
import apps.projectegy.tikalert.ui.viewmodels.SupporterAuthViewModel
import apps.projectegy.tikalert.ui.viewmodels.SupporterProfileViewModel
import apps.projectegy.tikalert.ui.viewmodels.SupporterStatsViewModel
import apps.projectegy.tikalert.ui.viewmodels.SupporterSupportViewModel
import apps.projectegy.tikalert.ui.viewmodels.SupporterWalletViewModel

// New ViewModels
import apps.projectegy.tikalert.ui.viewmodels.*
import org.koin.dsl.module


val commonModule = module {

    // Core Services
    single { createSettings() }
    single { SettingsManager(get()) }
    single { KtorApiClient(get()) }
    single { KtorApiService(get()) }
    
    // Repositories
    single { TikAlertRepository(get()) }
    single { AdvertiserRepository(get()) }
    single { StoreRepository(get()) }
    single { PromotionRepository(get()) }
    single { StorageRepository(get()) }
    single { PublicRepository(get()) }
}

val viewModelModule = module {
    // Existing Streamer ViewModels
    factory { StreamerAuthViewModel(get(), get()) }
    factory { SupporterAuthViewModel(get(), get()) }
    factory { StreamerProfileViewModel(get()) }
    factory { StreamerDashboardViewModel(get()) }
    factory { StreamerWalletViewModel(get()) }
    factory { StreamerWithdrawalViewModel(get()) }
    factory { StreamerNotificationViewModel(get()) }
    factory { SupporterProfileViewModel(get()) }
    factory { SupporterWalletViewModel(get()) }
    factory { SupporterSupportViewModel(get()) }
    factory { SupporterStatsViewModel(get()) }
    factory { StreamerVideoViewModel(get()) }
    factory { StreamerAlertViewModel(get()) }
    factory { AlertEventViewModel(get()) }
    factory { GoalViewModel(get()) }
    factory { GoalConfigViewModel(get()) }
    factory { LeaderboardViewModel(get()) }
    factory { SettingsViewModel(get()) }
    factory { AlertSignalRViewModel(get()) }
    
    // Advertiser ViewModels
    factory { AdvertiserAuthViewModel(get(), get()) }
    factory { AdvertiserDashboardViewModel(get()) }
    factory { AdvertiserProfileViewModel(get()) }
    factory { AdvertiserVideoViewModel(get()) }
    factory { AdvertiserWalletViewModel(get()) }
    
    // Store ViewModels
    factory { StoreCatalogViewModel(get()) }
    factory { StoreCartViewModel(get()) }
    factory { StoreOrderViewModel(get()) }
    factory { OwnedVideosViewModel(get()) }
    
    // Promotion ViewModels
    factory { GuestPromotionViewModel(get()) }
    factory { PromotionPaymentViewModel(get()) }
    factory { StreamerPromotionViewModel(get()) }
    
    // Storage ViewModels
    factory { StoragePlansViewModel(get()) }
    factory { StorageOrderViewModel(get()) }
    
    // Public ViewModels
    factory { PublicHomeViewModel(get()) }
    factory { StreamerSearchViewModel(get()) }
    factory { AppInfoViewModel(get()) }

}

val appModules = listOf(
    commonModule,
    viewModelModule,
)