package util.number

fun Int.toOct(): Int {
    var dec = this; var oct = 0; var count = 1

    while (dec != 0) {
        oct += dec % 8 * count
        count *= 10
        dec /= 8
    }

    return oct;
}