open class GeometricObject(
    var color: String = "white",
    var filled: Boolean = false
) {
    override fun toString(): String {
        return "GeometricObject: color = $color, filled = $filled"
    }
}

class GeometricTriangle(
    val side1: Double = 1.0,
    val side2: Double = 1.0,
    val side3: Double = 1.0,
    color: String = "white",
    filled: Boolean = false
) : GeometricObject(color, filled) {
    fun getArea(): Double {
        val semiPerimeter = (side1 + side2 + side3) / 2.0
        val insideRoot = semiPerimeter * (semiPerimeter - side1) *
                (semiPerimeter - side2) * (semiPerimeter - side3)
        return if (insideRoot >= 0.0) kotlin.math.sqrt(insideRoot) else 0.0
    }

    fun getPerimeter(): Double = side1 + side2 + side3

    override fun toString(): String =
        "Triangle: side1 = $side1, side2 = $side2, side3 = $side3"
}

class GeometricRectangle(
    val width: Double = 1.0,
    val height: Double = 1.0,
    color: String = "white",
    filled: Boolean = false
) : GeometricObject(color, filled) {
    fun getArea(): Double = width * height

    fun getPerimeter(): Double = 2.0 * (width + height)

    override fun toString(): String = "Rectangle: height = $height, width = $width"
}
