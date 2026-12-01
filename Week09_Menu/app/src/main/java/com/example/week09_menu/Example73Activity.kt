package com.example.week09_menu

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.PopupMenu
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

// 예제 7-3 팝업 메뉴를 적용하여 동물 크기 정렬하기
class Example73Activity : AppCompatActivity() {

    // 작은 동물부터 큰 동물 순서: 무당벌레 < 쥐 < 고양이 < 돼지 < 타조 < 야크
    private val animalsSmallToBig = intArrayOf(
        R.drawable.image1, R.drawable.image2, R.drawable.image3,
        R.drawable.image4, R.drawable.image5, R.drawable.image6
    )

    private lateinit var ivAnimals: Array<ImageView>
    private lateinit var ivArrow: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_example73)

        ivAnimals = arrayOf(
            findViewById(R.id.imageViewAnimal1), findViewById(R.id.imageViewAnimal2),
            findViewById(R.id.imageViewAnimal3), findViewById(R.id.imageViewAnimal4),
            findViewById(R.id.imageViewAnimal5), findViewById(R.id.imageViewAnimal6)
        )
        ivArrow = findViewById(R.id.imageViewArrow)

        // 처음에는 섞인 순서로 표시
        showAnimals(animalsSmallToBig.toList().shuffled())

        val btnSort = findViewById<Button>(R.id.buttonSort)
        btnSort.setOnClickListener { view ->
            // 팝업 메뉴: 누른 버튼 아래에 메뉴 표시
            val popup = PopupMenu(this, view)
            popup.menuInflater.inflate(R.menu.sort_menu, popup.menu)
            popup.setOnMenuItemClickListener { item ->
                when (item.itemId) {
                    R.id.itemAsc -> {
                        showAnimals(animalsSmallToBig.toList())
                        showArrow(R.drawable.bg_small2big)
                        Toast.makeText(this, "오름차순 정렬입니다", Toast.LENGTH_SHORT).show()
                    }
                    R.id.itemDesc -> {
                        showAnimals(animalsSmallToBig.reversed())
                        showArrow(R.drawable.bg_big2small)
                        Toast.makeText(this, "내림차순 정렬입니다", Toast.LENGTH_SHORT).show()
                    }
                }
                true
            }
            popup.show()
        }
    }

    private fun showAnimals(order: List<Int>) {
        order.forEachIndexed { i, res -> ivAnimals[i].setImageResource(res) }
    }

    private fun showArrow(res: Int) {
        ivArrow.setImageResource(res)
        ivArrow.visibility = View.VISIBLE
    }
}
