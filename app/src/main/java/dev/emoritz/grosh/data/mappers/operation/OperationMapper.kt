package dev.emoritz.grosh.data.mappers.operation

import dev.emoritz.grosh.data.local.entities.operation.OperationEntity
import dev.emoritz.grosh.entities.operation.Operation

fun OperationEntity.toOperation(): Operation = Operation(
    id = id,
    currencyPeriodId = currencyPeriodId,
    type = type,
    amountMinor = amountMinor,
    targetBalanceMinor = targetBalanceMinor,
    categoryId = categoryId,
    subcategoryId = subcategoryId,
    comment = comment,
    occurredAt = occurredAt,
    createdAt = createdAt,
    updatedAt = updatedAt,
    isDeleted = isDeleted,
)

fun Operation.toOperationEntity(): OperationEntity = OperationEntity(
    id = id,
    currencyPeriodId = currencyPeriodId,
    type = type,
    amountMinor = amountMinor,
    occurredAt = occurredAt,
    createdAt = createdAt,
    updatedAt = updatedAt,
    categoryId = categoryId,
    subcategoryId = subcategoryId,
    comment = comment,
    targetBalanceMinor = targetBalanceMinor,
    isDeleted = isDeleted,
)
