package dev.emoritz.grosh.data.mappers.account

import dev.emoritz.grosh.data.local.entities.account.AccountCurrencyPeriodEntity
import dev.emoritz.grosh.entities.account.AccountCurrencyPeriod

fun AccountCurrencyPeriodEntity.toAccountCurrencyPeriod(): AccountCurrencyPeriod =
    AccountCurrencyPeriod(
        id = id,
        accountId = accountId,
        currencyCode = currencyCode,
        startsAt = startsAt,
        endsAt = endsAt,
        openingBalanceMinor = openingBalanceMinor,
        currentBalanceMinor = currentBalanceMinor,
        updatedAt = updatedAt,
        isDeleted = isDeleted,
    )

fun AccountCurrencyPeriod.toAccountCurrencyPeriodEntity(): AccountCurrencyPeriodEntity =
    AccountCurrencyPeriodEntity(
        id = id,
        accountId = accountId,
        currencyCode = currencyCode,
        startsAt = startsAt,
        endsAt = endsAt,
        openingBalanceMinor = openingBalanceMinor,
        currentBalanceMinor = currentBalanceMinor,
        updatedAt = updatedAt,
        isDeleted = isDeleted,
    )
