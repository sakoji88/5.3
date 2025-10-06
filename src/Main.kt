fun main() {
    println("Минимальное и максимальное расстояние между точками")

    print("Введите количество точек: ")
    val n = readLine()!!.toInt()

    val points = mutableListOf<Point>()

    for (i in 1..n) {
        print("Введите координаты точки $i (x y): ")
        val input = readLine()!!.split(" ")
        val x = input[0].toDouble()
        val y = input[1].toDouble()
        points.add(Point(x, y))
    }

    var minDist = Double.MAX_VALUE
    var maxDist = 0.0

    for (i in 0 until points.size) {
        for (j in i + 1 until points.size) {
            val d = points[i].distance(points[j])
            if (d < minDist) {
                minDist = d
            }
            if (d > maxDist) {
                maxDist = d
            }
        }
    }

    println("Минимальное расстояние = $minDist")
    println("Максимальное расстояние = $maxDist")
}