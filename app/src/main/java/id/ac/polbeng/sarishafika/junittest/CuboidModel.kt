package id.ac.polbeng.sarishafika.junittest

open class CuboidModel {
    private var width = 0.0
    private var length = 0.0
    private var height = 0.0

    open fun getVolume(): Double = width * length * height

    open fun getSurfaceArea(): Double {
        val wl = width * length
        val wh = width * height
        val lh = length * height
        return 2 * (wl + wh + lh)
    }

    open fun getCircumference(): Double = 4 * (width + length + height)

    open fun save(width: Double, length: Double, height: Double) {
        this.width = width
        this.length = length
        this.height = height
    }
}
