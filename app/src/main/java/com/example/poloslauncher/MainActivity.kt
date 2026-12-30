package com.example.poloslauncher
import android.app.Activity
import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Path
import android.os.Bundle
import android.view.MotionEvent
import android.view.View
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.sin
class MainActivity : Activity() {
override fun onCreate(b: Bundle?) {
super.onCreate(b)
setContentView(NataliaView(this))
}
}
class NataliaView(c: Context) : View(c) {
val p = Paint()
var rotY = 0f
var lastX = 0f
var t = 0f
override fun onDraw(canvas: Canvas) {
t = t.plus(0.03f)
rotY = rotY.plus(0.01f)
canvas.drawColor(Color.rgb(12, 10, 26))
val cx = width.div(2f)
val cy = height.div(2f).plus(sin(t).times(14f))
val s = width.div(420f)
val putar = cos(rotY)
val lebar = abs(putar).times(0.75f).plus(0.25f)
val depan = putar > 0f
p.color = Color.argb(100, 0, 0, 0)
canvas.drawOval(cx.minus(120f.times(s)), cy.plus(235f.times(s)), cx.plus(120f.times(s)), cy.plus(275f.times(s)), p)
fun X(v: Float): Float { return cx.plus(v.times(s).times(lebar)) }
fun Y(v: Float): Float { return cy.plus(v.times(s)) }
val jubah = Path()
jubah.moveTo(X(-95f), Y(-120f))
jubah.lineTo(X(95f), Y(-120f))
jubah.lineTo(X(135f), Y(225f))
jubah.lineTo(X(45f), Y(185f))
jubah.lineTo(X(0f), Y(235f))
jubah.lineTo(X(-50f), Y(185f))
jubah.lineTo(X(-135f), Y(225f))
jubah.close()
p.color = Color.rgb(38, 24, 68)
canvas.drawPath(jubah, p)
p.color = Color.rgb(22, 18, 34)
canvas.drawRect(X(-52f), Y(95f), X(-14f), Y(225f), p)
canvas.drawRect(X(14f), Y(95f), X(52f), Y(225f), p)
p.color = Color.rgb(72, 42, 110)
canvas.drawOval(X(-72f), Y(-55f), X(72f), Y(125f), p)
p.color = Color.rgb(150, 90, 200)
canvas.drawOval(X(-72f), Y(-55f), X(72f), Y(35f), p)
p.color = Color.rgb(230, 180, 70)
canvas.drawRect(X(-58f), Y(72f), X(58f), Y(92f), p)
canvas.drawCircle(X(0f), Y(82f), 13f.times(s), p)
p.color = Color.rgb(240, 195, 165)
canvas.drawOval(X(-88f), Y(-35f), X(-58f), Y(95f), p)
canvas.drawOval(X(58f), Y(-35f), X(88f), Y(95f), p)
val pisauKiri = Path()
pisauKiri.moveTo(X(-82f), Y(88f))
pisauKiri.lineTo(X(-165f), Y(150f))
pisauKiri.lineTo(X(-70f), Y(122f))
pisauKiri.close()
val pisauKanan = Path()
pisauKanan.moveTo(X(82f), Y(88f))
pisauKanan.lineTo(X(165f), Y(150f))
pisauKanan.lineTo(X(70f), Y(122f))
pisauKanan.close()
p.color = Color.rgb(205, 220, 235)
canvas.drawPath(pisauKiri, p)
canvas.drawPath(pisauKanan, p)
p.color = Color.rgb(120, 70, 180)
canvas.drawCircle(X(-78f), Y(92f), 15f.times(s), p)
canvas.drawCircle(X(78f), Y(92f), 15f.times(s), p)
p.color = Color.rgb(52, 34, 86)
canvas.drawOval(X(-92f), Y(-235f), X(92f), Y(-45f), p)
if (depan) {
p.color = Color.rgb(245, 205, 180)
canvas.drawOval(X(-58f), Y(-205f), X(58f), Y(-82f), p)
p.color = Color.rgb(35, 22, 60)
val rambut = Path()
rambut.moveTo(X(-62f), Y(-205f))
rambut.lineTo(X(62f), Y(-205f))
rambut.lineTo(X(42f), Y(-150f))
rambut.lineTo(X(12f), Y(-185f))
rambut.lineTo(X(-18f), Y(-145f))
rambut.lineTo(X(-45f), Y(-180f))
rambut.close()
canvas.drawPath(rambut, p)
canvas.drawRect(X(-78f), Y(-195f), X(-50f), Y(-55f), p)
canvas.drawRect(X(50f), Y(-195f), X(78f), Y(-55f), p)
p.color = Color.rgb(180, 60, 220)
canvas.drawCircle(X(-28f), Y(-142f), 8f.times(s), p)
canvas.drawCircle(X(28f), Y(-142f), 8f.times(s), p)
p.color = Color.BLACK
canvas.drawCircle(X(-28f), Y(-142f), 3.5f.times(s), p)
canvas.drawCircle(X(28f), Y(-142f), 3.5f.times(s), p)
p.color = Color.rgb(30, 20, 45)
canvas.drawRect(X(-42f), Y(-118f), X(42f), Y(-82f), p)
p.color = Color.rgb(230, 180, 70)
canvas.drawCircle(X(0f), Y(-100f), 7f.times(s), p)
} else {
p.color = Color.rgb(35, 22, 60)
canvas.drawOval(X(-70f), Y(-220f), X(70f), Y(-55f), p)
p.color = Color.rgb(150, 90, 200)
canvas.drawCircle(X(0f), Y(-150f), 12f.times(s), p)
}
p.color = Color.WHITE
p.textSize = 42f
canvas.drawText("Natalia 3D", 28f, 62f, p)
p.textSize = 34f
canvas.drawText("Geser buat muter", 28f, 112f, p)
invalidate()
}
override fun onTouchEvent(ev: MotionEvent): Boolean {
if (ev.action == MotionEvent.ACTION_MOVE) {
rotY = rotY.plus(ev.x.minus(lastX).div(140f))
}
lastX = ev.x
return true
}
}
