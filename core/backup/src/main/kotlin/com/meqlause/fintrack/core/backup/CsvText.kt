package com.meqlause.fintrack.core.backup

internal object CsvText {
    const val BYTE_ORDER_MARK: String = "\uFEFF"

    private const val SEPARATOR = ","
    private const val LINE_END = "\r\n"
    private const val QUOTE = "\""
    private val specialChars = charArrayOf(',', '"', '\r', '\n')

    fun record(cells: List<String>): String = cells.joinToString(SEPARATOR, postfix = LINE_END) { escape(it) }

    fun escape(cell: String): String =
        if (cell.any { it in specialChars }) {
            QUOTE + cell.replace(QUOTE, QUOTE + QUOTE) + QUOTE
        } else {
            cell
        }
}
