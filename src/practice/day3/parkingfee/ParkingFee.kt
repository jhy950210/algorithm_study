package src.practice.day3.parkingfee

import src.practice.judge
import java.util.*

// 주차 요금 계산 (Lv2)
// https://school.programmers.co.kr/learn/courses/30/lessons/92341?language=kotlin
// 제출할 때는 class Solution 과 import java.util.* 만 붙여넣는다.
class Solution {
    fun solution(
        fees: IntArray,
        records: Array<String>,
    ): IntArray {
        val (baseTime, baseFee, unitTime, unitFee) = fees
        val inTimes = mutableMapOf<String, Int>()
        val totalTimes = mutableMapOf<String, Int>()

        // 1. 차마다 주차 시간만 모은다
        for (record in records) {
            val (time, car, command) = record.split(" ")

            if (command == "IN") {
                inTimes[car] = toMinutes(time)
            } else {
                val inTime = inTimes.remove(car)!!
                totalTimes[car] = totalTimes.getOrDefault(car, 0) + toMinutes(time) - inTime
            }
        }

        // 2. 출차 기록이 없는 차는 23:59 에 나간 것으로 본다
        for ((car, inTime) in inTimes) {
            totalTimes[car] = totalTimes.getOrDefault(car, 0) + toMinutes("23:59") - inTime
        }

        // 3. 차번호 순으로, 누적 시간으로 요금을 한 번만 계산한다
        return totalTimes
            .toSortedMap()
            .map { (_, total) ->
                if (total <= baseTime) {
                    baseFee
                } else {
                    // (n + k - 1) / k : 정수 올림
                    baseFee + (total - baseTime + unitTime - 1) / unitTime * unitFee
                }
            }.toIntArray()
    }

    private fun toMinutes(time: String): Int {
        val (hour, minute) = time.split(":").map { it.toInt() }
        return hour * 60 + minute
    }
}

fun main() {
    val s = Solution()
    judge(
        1,
        s.solution(
            intArrayOf(180, 5000, 10, 600),
            arrayOf(
                "05:34 5961 IN",
                "06:00 0000 IN",
                "06:34 0000 OUT",
                "07:59 5961 OUT",
                "07:59 0148 IN",
                "18:59 0000 IN",
                "19:09 0148 OUT",
                "22:59 5961 IN",
                "23:00 5961 OUT",
            ),
        ),
        intArrayOf(14600, 34400, 5000),
    )
    judge(
        2,
        s.solution(
            intArrayOf(120, 0, 60, 591),
            arrayOf("16:00 3961 IN", "16:00 0202 IN", "18:00 3961 OUT", "18:00 0202 OUT", "23:58 3961 IN"),
        ),
        intArrayOf(0, 591),
    )
    judge(3, s.solution(intArrayOf(1, 461, 1, 10), arrayOf("00:00 1234 IN")), intArrayOf(14841))
}
