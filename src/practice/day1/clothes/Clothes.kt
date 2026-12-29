package src.practice.day1.clothes

import src.practice.judge
import java.util.*

// 의상 (Lv2)
// https://school.programmers.co.kr/learn/courses/30/lessons/42578?language=kotlin
// 제출할 때는 class Solution 과 import java.util.* 만 붙여넣는다.
class Solution {
    fun solution(clothes: Array<Array<String>>): Int {
        var answer = 1
        val map = mutableMapOf<String, Int>()
        for (cloth in clothes) {
            val (_, clothType) = cloth
            map[clothType] = map.getOrDefault(clothType, 0) + 1
        }
        map.forEach { (_, value) -> answer *= value + 1 }

        return answer - 1
    }
}

fun main() {
    val s = Solution()
    judge(
        1,
        s.solution(arrayOf(arrayOf("yellow_hat", "headgear"), arrayOf("blue_sunglasses", "eyewear"), arrayOf("green_turban", "headgear"))),
        5,
    )
    judge(2, s.solution(arrayOf(arrayOf("crow_mask", "face"), arrayOf("blue_sunglasses", "face"), arrayOf("smoky_makeup", "face"))), 3)
}
