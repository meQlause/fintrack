package com.meqlause.fintrack.core.designsystem.component

// DOC-08: the centrepiece of an empty-state illustration; [body] is filled and outlined, [detail] is drawn as lines
enum class EmptyArt(
    val body: String,
    val detail: String,
) {
    RECEIPT(body = "M42 20h36v54l-6-4-6 4-6-4-6 4-6-4-6 4z", detail = "M50 32h20M50 40h13M50 48h17M50 56h9"),
    CHART(body = "M34 64h10v12H34zM48 52h10v24H48zM62 38h10v38H62z", detail = "M30 80h44"),
    WALLET(body = "M36 36h40a4 4 0 0 1 4 4v32a4 4 0 0 1-4 4H36a4 4 0 0 1-4-4V40a4 4 0 0 1 4-4z", detail = "M40 46h22"),
    TRAY(body = "M34 50h12l4 8h16l4-8h12v22a4 4 0 0 1-4 4H38a4 4 0 0 1-4-4z", detail = "M46 30h26M52 40h14"),
    TAG(body = "M38 32h26l18 18-24 24-20-20z", detail = "M48 42h4"),
    GAUGE(body = "M58 28a24 24 0 1 1 0 48a24 24 0 1 1 0-48z", detail = "M58 52l10-10M58 36v4"),
}
