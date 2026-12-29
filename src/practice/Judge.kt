package src.practice

/** 예제 하나를 채점해 출력한다. 배열은 내용으로 비교한다. */
fun judge(
    no: Int,
    actual: Any?,
    expected: Any?,
) {
    val a = show(actual)
    val e = show(expected)
    println(if (a == e) "예제 $no 통과" else "예제 $no 실패\n  기대: $e\n  결과: $a")
}

private fun show(v: Any?): String =
    when (v) {
        is IntArray -> v.contentToString()
        is LongArray -> v.contentToString()
        is Array<*> -> v.contentDeepToString()
        else -> v.toString()
    }
