package id.buaja.sainggik.core.ui

import androidx.compose.ui.graphics.vector.ImageVector
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.CardGiftcard
import id.buaja.sainggik.core.designsystem.icon.collection.Category
import id.buaja.sainggik.core.designsystem.icon.collection.DirectionsCar
import id.buaja.sainggik.core.designsystem.icon.collection.Movie
import id.buaja.sainggik.core.designsystem.icon.collection.Payments
import id.buaja.sainggik.core.designsystem.icon.collection.ReceiptLong
import id.buaja.sainggik.core.designsystem.icon.collection.Restaurant
import id.buaja.sainggik.core.designsystem.icon.collection.ShoppingBag
import id.buaja.sainggik.core.designsystem.icon.collection.TrendingUp

fun resolveCategoryIcon(
    iconResourceName: String?,
    categoryName: String,
): ImageVector {
    return when (iconResourceName) {
        "ic_food" -> SainggikIcon.Restaurant
        "ic_transport" -> SainggikIcon.DirectionsCar
        "ic_shopping" -> SainggikIcon.ShoppingBag
        "ic_bills" -> SainggikIcon.ReceiptLong
        "ic_entertainment" -> SainggikIcon.Movie
        "ic_salary" -> SainggikIcon.Payments
        "ic_bonus", "ic_gift" -> SainggikIcon.CardGiftcard
        "ic_investment" -> SainggikIcon.TrendingUp
        else -> {
            val normalized = categoryName.lowercase()
            when {
                normalized.contains("makan") || normalized.contains("minum") -> SainggikIcon.Restaurant
                normalized.contains("transport") -> SainggikIcon.DirectionsCar
                normalized.contains("belanja") -> SainggikIcon.ShoppingBag
                normalized.contains("tagihan") -> SainggikIcon.ReceiptLong
                normalized.contains("hiburan") -> SainggikIcon.Movie
                normalized.contains("gaji") -> SainggikIcon.Payments
                normalized.contains("bonus") || normalized.contains("hadiah") -> SainggikIcon.CardGiftcard
                normalized.contains("invest") -> SainggikIcon.TrendingUp
                else -> SainggikIcon.Category
            }
        }
    }
}
