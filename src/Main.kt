//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    val num1 = arrayOf(1, 2, 3, 2, 0)
    val num2 = arrayOf(5, 1, 2, 7, 3, 2, 2)
    val result1 = num1.groupingBy { it }.eachCount()
    val result2 = num2.groupingBy { it }.eachCount()

    val intersection = mutableListOf<Int>()

    for ((number, count1) in result1) {
        val count2 = result2[number]
        if (count2 != null) {
            val minCount = minOf(count1, count2)
            repeat(minCount) {
                intersection.add(number)
            }

        }
    }
}
