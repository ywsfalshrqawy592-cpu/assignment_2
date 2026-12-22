abstract class Shape(var color: String) {
    abstract fun getArea(): Double

    override fun toString(): String = "Shape: color = $color, area = ${getArea()}"
}

class ShapeRectangle(val length: Int, val width: Int, color: String) : Shape(color) {
    override fun getArea(): Double = (length * width).toDouble()

    override fun toString(): String = "Rectangle: area = ${getArea()}"
}

class ShapeTriangle(val base: Int, val height: Int, color: String) : Shape(color) {
    override fun getArea(): Double = 0.5 * base * height

    override fun toString(): String = "Triangle: area = ${getArea()}"
}
