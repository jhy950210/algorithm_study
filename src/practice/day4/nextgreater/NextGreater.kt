package src.practice.day4.nextgreater

import src.practice.judge
import java.util.*

// 뒤에 있는 큰 수 찾기 (Lv2)
// https://school.programmers.co.kr/learn/courses/30/lessons/154539?language=kotlin
// 제출할 때는 class Solution 과 import java.util.* 만 붙여넣는다.
class Solution {
    fun solution(numbers: IntArray): IntArray {
        val answer = IntArray(numbers.size) { -1 }

        val remainStack = Stack<Int>()

        numbers.forEachIndexed { index, number ->
            while (!remainStack.isEmpty() && numbers[remainStack.peek()] < number) {
                answer[remainStack.pop()] = number
            }
            remainStack.push(index)
        }

        return answer
    }
}

fun main() {
    val s = Solution()
    judge(1, s.solution(intArrayOf(2, 3, 3, 5)), intArrayOf(3, 5, 5, -1))
    judge(2, s.solution(intArrayOf(9, 1, 5, 3, 6, 2)), intArrayOf(-1, 5, 6, 6, -1, -1))
}
