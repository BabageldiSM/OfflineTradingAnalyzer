
package com.offlinetrading.analyzer

import android.graphics.Bitmap

object TradingAnalyzer {

    fun inspectImage(
        bitmap: Bitmap,
        market: String,
        timeframe: String
    ): String {

        val width = bitmap.width
        val height = bitmap.height

        if (width <= 0 || height <= 0) {
            return "Suratyň ölçegleri nädogry."
        }

        val ratio = width.toFloat() / height.toFloat()

        return buildString {
            appendLine("SURAT ÜSTÜNLIKLI OKALDY")
            appendLine()
            appendLine("Bazar: $market")
            appendLine("Timeframe: $timeframe")
            appendLine("Suratyň ölçegi: ${width} × ${height}")
            appendLine("Proporsiýasy: ${"%.2f".format(ratio)}")
            appendLine()
            appendLine("Häzirki ýagdaý: surat kabul edildi.")
            appendLine()
            appendLine("CALL / PUT signaly berilmeýär.")
            append("Hakyky AI seljermesi indiki tapgyrlarda goşular.")
        }
    }
}
