package com.example.utils

import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import kotlin.random.Random

object PersianUtils {
    private val persianDigits = charArrayOf('۰', '۱', '۲', '۳', '۴', '۵', '۶', '۷', '۸', '۹')

    fun toPersianDigits(input: String): String {
        val sb = StringBuilder(input.length)
        for (ch in input) {
            if (ch in '0'..'9') {
                sb.append(persianDigits[ch - '0'])
            } else {
                sb.append(ch)
            }
        }
        return sb.toString()
    }

    fun formatNumber(value: Int): String = toPersianDigits(value.toString())

    fun formatPercent(value: Int): String = "${toPersianDigits(value.coerceIn(0, 100).toString())}٪"

    /** Wrap English technical terms in LTR isolate so mixed RTL Persian text orders properly. */
    fun ltr(text: String): String = "\u2066$text\u2069"

    fun biLabel(persian: String, english: String): String = "$persian (${ltr(english)})"

    /** Approximate Gregorian -> Jalali date converter (exact for modern years 1900–2100). */
    fun formatJalaliDate(timestampMs: Long = System.currentTimeMillis()): String {
        val cal = Calendar.getInstance().apply { timeInMillis = timestampMs }
        val gy = cal.get(Calendar.YEAR)
        val gm = cal.get(Calendar.MONTH) + 1
        val gd = cal.get(Calendar.DAY_OF_MONTH)
        val (jy, jm, jd) = gregorianToJalali(gy, gm, gd)
        val months = arrayOf(
            "فروردین", "اردیبهشت", "خرداد", "تیر", "مرداد", "شهریور",
            "مهر", "آبان", "آذر", "دی", "بهمن", "اسفند"
        )
        val monthName = months.getOrElse(jm - 1) { "" }
        return "${toPersianDigits(jd.toString())} $monthName ${toPersianDigits(jy.toString())}"
    }

    fun formatTime(timestampMs: Long): String {
        val sdf = SimpleDateFormat("HH:mm", Locale.US)
        return toPersianDigits(sdf.format(Date(timestampMs)))
    }

    fun generateCertificateCode(profileId: Int): String {
        val cal = Calendar.getInstance()
        val (jy, _, _) = gregorianToJalali(
            cal.get(Calendar.YEAR),
            cal.get(Calendar.MONTH) + 1,
            cal.get(Calendar.DAY_OF_MONTH)
        )
        val rand = Random.nextInt(1000, 9999)
        val suffix = ((profileId * 37 + rand) % 10000).toString().padStart(4, '0')
        return "HL-$jy-$suffix"
    }

    fun levelFromXp(xp: Int): Int = (xp / 250) + 1

    fun xpProgressInLevel(xp: Int): Float = (xp % 250) / 250f

    fun levelTitle(level: Int): String = when {
        level <= 1 -> "کارآموز تازه‌کار"
        level == 2 -> "آشنا با قطعات"
        level == 3 -> "تکنسین سخت‌افزار"
        level == 4 -> "مونتاژکار ماهر"
        level == 5 -> "متخصص عیب‌یابی"
        else -> "استاد آزمایشگاه سخت‌افزار"
    }

    private fun gregorianToJalali(gy: Int, gm: Int, gd: Int): Triple<Int, Int, Int> {
        val gdm = intArrayOf(0, 31, 59, 90, 120, 151, 181, 212, 243, 273, 304, 334)
        val gy2 = if (gm > 2) gy + 1 else gy
        var days = 355666 + (365 * gy) + ((gy2 + 3) / 4) - ((gy2 + 99) / 100) +
            ((gy2 + 399) / 400) + gd + gdm[gm - 1]
        var jy = -1595 + (33 * (days / 12053))
        days %= 12053
        jy += 4 * (days / 1461)
        days %= 1461
        if (days > 365) {
            jy += (days - 1) / 365
            days = (days - 1) % 365
        }
        val jm: Int
        val jd: Int
        if (days < 186) {
            jm = 1 + (days / 31)
            jd = 1 + (days % 31)
        } else {
            jm = 7 + ((days - 186) / 30)
            jd = 1 + ((days - 186) % 30)
        }
        return Triple(jy, jm, jd)
    }
}
