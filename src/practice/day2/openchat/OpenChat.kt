package src.practice.day2.openchat

import src.practice.judge
import java.util.*

// 오픈채팅방 (Lv2)
// https://school.programmers.co.kr/learn/courses/30/lessons/42888?language=kotlin
// 제출할 때는 class Solution 과 import java.util.* 만 붙여넣는다.
class Solution {
    fun solution(record: Array<String>): Array<String> {
        var answer = arrayOf<String>()
        return answer
    }
}

fun main() {
    val s = Solution()
    judge(
        1,
        s.solution(arrayOf("Enter uid1234 Muzi", "Enter uid4567 Prodo", "Leave uid1234", "Enter uid1234 Prodo", "Change uid4567 Ryan")),
        arrayOf("Prodo님이 들어왔습니다.", "Ryan님이 들어왔습니다.", "Prodo님이 나갔습니다.", "Prodo님이 들어왔습니다."),
    )
}
