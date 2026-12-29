package src.practice.day1.videoplayer

import src.practice.judge
import java.util.*

// 동영상 재생기 (Lv1)
// https://school.programmers.co.kr/learn/courses/30/lessons/340213?language=kotlin
// 제출할 때는 class Solution 과 import java.util.* 만 붙여넣는다.
class Solution {
    fun solution(
        video_len: String,
        pos: String,
        op_start: String,
        op_end: String,
        commands: Array<String>,
    ): String {
        val videoLen = toSeconds(video_len)
        val opStart = toSeconds(op_start)
        val opEnd = toSeconds(op_end)

        // 오프닝 구간이면 오프닝 끝으로 건너뛴다
        fun skipOpening(time: Int) = if (time in opStart..opEnd) opEnd else time

        var current = skipOpening(toSeconds(pos))
        for (command in commands) {
            val moved =
                when (command) {
                    "next" -> minOf(current + 10, videoLen)
                    else -> maxOf(current - 10, 0)
                }
            current = skipOpening(moved)
        }

        return toTime(current)
    }

    private fun toSeconds(time: String): Int {
        val (minute, second) = time.split(":").map { it.toInt() }
        return minute * 60 + second
    }

    private fun toTime(seconds: Int): String = String.format("%02d:%02d", seconds / 60, seconds % 60)
}

fun main() {
    val s = Solution()
    judge(1, s.solution("34:33", "13:00", "00:55", "02:55", arrayOf("next", "prev")), "13:00")
    judge(2, s.solution("10:55", "00:05", "00:15", "06:55", arrayOf("prev", "next", "next")), "06:55")
    judge(3, s.solution("07:22", "04:05", "00:15", "04:07", arrayOf("next")), "04:17")
}
