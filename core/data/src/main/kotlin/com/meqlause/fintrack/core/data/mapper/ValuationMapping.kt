package com.meqlause.fintrack.core.data.mapper

import com.meqlause.fintrack.core.database.entity.ValuationEntryEntity
import com.meqlause.fintrack.core.model.Money
import com.meqlause.fintrack.core.model.ValuationEntry
import com.meqlause.fintrack.core.model.ValuationEntryId
import com.meqlause.fintrack.core.model.WalletId

internal fun ValuationEntryEntity.toValuationEntry(): ValuationEntry =
    ValuationEntry(
        valuationId = ValuationEntryId(valuationId),
        walletId = WalletId(walletId),
        value = Money(value),
        valuedAt = valuedAt.toInstant(),
        createdAt = createdAt.toInstant(),
    )

internal fun ValuationEntry.toEntity(): ValuationEntryEntity =
    ValuationEntryEntity(
        valuationId = valuationId.value,
        walletId = walletId.value,
        value = value.rupiah,
        valuedAt = valuedAt.toEpochMilli(),
        createdAt = createdAt.toEpochMilli(),
    )
