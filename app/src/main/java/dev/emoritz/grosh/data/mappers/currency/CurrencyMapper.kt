package dev.emoritz.grosh.data.mappers.currency

import dev.emoritz.grosh.data.local.entities.currency.CurrencyEntity
import dev.emoritz.grosh.data.remote.entities.currency.CurrencyDto
import dev.emoritz.grosh.entities.currency.Currency

fun CurrencyEntity.toCurrency(): Currency = Currency(
    code = code,
    isSelectable = isSelectable,
)

fun Currency.toCurrencyEntity(updatedAt: Long): CurrencyEntity = CurrencyEntity(
    code = code,
    isSelectable = isSelectable,
    updatedAt = updatedAt,
)

fun List<CurrencyDto>.toCurrencies(): List<Currency>? {
    return map { it.toCurrency() ?: return null }
}

fun CurrencyDto.toCurrency(): Currency? {
    val validCode = code?.takeIf { it.isNotBlank() } ?: return null
    val selectable = isSelectable ?: return null

    return Currency(code = validCode, isSelectable = selectable)
}

fun Currency.toCurrencyDto(): CurrencyDto = CurrencyDto(
    code = code,
    isSelectable = isSelectable,
)
