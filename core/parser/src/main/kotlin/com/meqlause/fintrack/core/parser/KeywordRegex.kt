package com.meqlause.fintrack.core.parser

internal fun keywordRegex(keywords: List<String>): Regex {
    val alternatives = keywords.joinToString("|") { Regex.escape(it) }
    return Regex("(?<!\\p{L})(?:$alternatives)(?!\\p{L})", RegexOption.IGNORE_CASE)
}
