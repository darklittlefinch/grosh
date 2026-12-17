package dev.emoritz.grosh.data.mappers.account

import dev.emoritz.grosh.data.local.entities.account.AccountEntity
import dev.emoritz.grosh.entities.account.Account

fun AccountEntity.toAccount(): Account = Account(
    id = id,
    name = name,
    updatedAt = updatedAt,
    isDeleted = isDeleted,
)

fun Account.toAccountEntity(): AccountEntity = AccountEntity(
    id = id,
    name = name,
    updatedAt = updatedAt,
    isDeleted = isDeleted,
)
