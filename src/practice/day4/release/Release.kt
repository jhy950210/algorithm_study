package src.practice.day4.release

import src.practice.judge

// 기능개발 (Lv2)
// https://school.programmers.co.kr/learn/courses/30/lessons/42586?language=kotlin
// 제출할 때는 class Solution 과 import java.util.* 만 붙여넣는다.
class Solution {
    fun solution(
        progresses: IntArray,
        speeds: IntArray,
    ): IntArray {
        val days = progresses.indices.map { (100 - progresses[it] + speeds[it] - 1) / speeds[it] }
        val answer = mutableListOf<Int>()
        var releaseDay = 0

        for (day in days) {
            if (day > releaseDay) {
                // 새 배포 시작
                answer.add(1)
                releaseDay = day
            } else {
                // 지금 배포에 하나 추가
                answer[answer.lastIndex]++
            }
        }

        return answer.toIntArray()
    }
}

fun main() {
    val s = Solution()
    judge(1, s.solution(intArrayOf(93, 30, 55), intArrayOf(1, 30, 5)), intArrayOf(2, 1))
    judge(2, s.solution(intArrayOf(95, 90, 99, 99, 80, 99), intArrayOf(1, 1, 1, 1, 1, 1)), intArrayOf(1, 3, 2))
    judge(3, s.solution(intArrayOf(58), intArrayOf(95)), intArrayOf(1))
}
