package src.practice.day2.discount

import src.practice.judge
import java.util.*

// 할인 행사 (Lv2, 추가)
// https://school.programmers.co.kr/learn/courses/30/lessons/131127?language=kotlin
// 제출할 때는 class Solution 과 import java.util.* 만 붙여넣는다.
class Solution {
    fun solution(
        want: Array<String>,
        number: IntArray,
        discount: Array<String>,
    ): Int {
        var answer: Int = 0
        return answer
    }
}

fun main() {
    val s = Solution()
    judge(
        1,
        s.solution(
            arrayOf("banana", "apple", "rice", "pork", "pot"),
            intArrayOf(3, 2, 2, 2, 1),
            arrayOf(
                "chicken",
                "apple",
                "apple",
                "banana",
                "rice",
                "apple",
                "pork",
                "banana",
                "pork",
                "rice",
                "pot",
                "banana",
                "apple",
                "banana",
            ),
        ),
        3,
    )
    judge(2, s.solution(arrayOf("apple"), intArrayOf(10), Array(10) { "banana" }), 0)
}
