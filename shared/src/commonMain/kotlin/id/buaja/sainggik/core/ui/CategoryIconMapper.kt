package id.buaja.sainggik.core.ui

import androidx.compose.ui.graphics.vector.ImageVector
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.CardGiftcard
import id.buaja.sainggik.core.designsystem.icon.collection.Category
import id.buaja.sainggik.core.designsystem.icon.collection.DirectionsCar
import id.buaja.sainggik.core.designsystem.icon.collection.FitnessCenter
import id.buaja.sainggik.core.designsystem.icon.collection.LocalCafe
import id.buaja.sainggik.core.designsystem.icon.collection.MedicalServices
import id.buaja.sainggik.core.designsystem.icon.collection.Movie
import id.buaja.sainggik.core.designsystem.icon.collection.Payments
import id.buaja.sainggik.core.designsystem.icon.collection.ReceiptLong
import id.buaja.sainggik.core.designsystem.icon.collection.Restaurant
import id.buaja.sainggik.core.designsystem.icon.collection.School
import id.buaja.sainggik.core.designsystem.icon.collection.ShoppingBag
import id.buaja.sainggik.core.designsystem.icon.collection.Subscriptions
import id.buaja.sainggik.core.designsystem.icon.collection.TrendingUp
import id.buaja.sainggik.core.designsystem.icon.collection.VolunteerActivism

data class CategoryIconOption(
    val resourceName: String,
    val icon: ImageVector,
)

val categoryIconOptions: List<CategoryIconOption> = listOf(
    CategoryIconOption(resourceName = "ic_food", icon = SainggikIcon.Restaurant),
    CategoryIconOption(resourceName = "ic_cafe", icon = SainggikIcon.LocalCafe),
    CategoryIconOption(resourceName = "ic_transport", icon = SainggikIcon.DirectionsCar),
    CategoryIconOption(resourceName = "ic_shopping", icon = SainggikIcon.ShoppingBag),
    CategoryIconOption(resourceName = "ic_bills", icon = SainggikIcon.ReceiptLong),
    CategoryIconOption(resourceName = "ic_entertainment", icon = SainggikIcon.Movie),
    CategoryIconOption(resourceName = "ic_health", icon = SainggikIcon.MedicalServices),
    CategoryIconOption(resourceName = "ic_education", icon = SainggikIcon.School),
    CategoryIconOption(resourceName = "ic_fitness", icon = SainggikIcon.FitnessCenter),
    CategoryIconOption(resourceName = "ic_subscription", icon = SainggikIcon.Subscriptions),
    CategoryIconOption(resourceName = "ic_charity", icon = SainggikIcon.VolunteerActivism),
    CategoryIconOption(resourceName = "ic_salary", icon = SainggikIcon.Payments),
)

fun resolveCategoryIcon(
    iconResourceName: String?,
    categoryName: String,
): ImageVector {
    return when (iconResourceName) {
        "ic_food" -> SainggikIcon.Restaurant
        "ic_cafe" -> SainggikIcon.LocalCafe
        "ic_transport" -> SainggikIcon.DirectionsCar
        "ic_shopping" -> SainggikIcon.ShoppingBag
        "ic_bills" -> SainggikIcon.ReceiptLong
        "ic_entertainment" -> SainggikIcon.Movie
        "ic_health" -> SainggikIcon.MedicalServices
        "ic_education" -> SainggikIcon.School
        "ic_fitness" -> SainggikIcon.FitnessCenter
        "ic_subscription" -> SainggikIcon.Subscriptions
        "ic_charity" -> SainggikIcon.VolunteerActivism
        "ic_salary" -> SainggikIcon.Payments
        "ic_bonus", "ic_gift" -> SainggikIcon.CardGiftcard
        "ic_investment" -> SainggikIcon.TrendingUp
        else -> {
            val normalized = categoryName.lowercase()
            when {
                normalized.contains("makan") || normalized.contains("minum") -> SainggikIcon.Restaurant
                normalized.contains("kopi") || normalized.contains("kafe") || normalized.contains("jajan") -> SainggikIcon.LocalCafe
                normalized.contains("transport") -> SainggikIcon.DirectionsCar
                normalized.contains("belanja") -> SainggikIcon.ShoppingBag
                normalized.contains("tagihan") -> SainggikIcon.ReceiptLong
                normalized.contains("hiburan") -> SainggikIcon.Movie
                normalized.contains("sehat") || normalized.contains("obat") -> SainggikIcon.MedicalServices
                normalized.contains("sekolah") || normalized.contains("didik") || normalized.contains("kursus") -> SainggikIcon.School
                normalized.contains("olahraga") || normalized.contains("gym") -> SainggikIcon.FitnessCenter
                normalized.contains("langganan") -> SainggikIcon.Subscriptions
                normalized.contains("donasi") || normalized.contains("amal") || normalized.contains("zakat") -> SainggikIcon.VolunteerActivism
                normalized.contains("gaji") -> SainggikIcon.Payments
                normalized.contains("bonus") || normalized.contains("hadiah") -> SainggikIcon.CardGiftcard
                normalized.contains("invest") -> SainggikIcon.TrendingUp
                else -> SainggikIcon.Category
            }
        }
    }
}
