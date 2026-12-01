package com.example.week06_layout

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

// 예제 4-3 프레임 레이아웃을 적용하여 캐릭터 꾸미기
class Example43Activity : AppCompatActivity() {

    // 캐릭터 위에 겹쳐서 보여줄 아이템 이미지 뷰
    private lateinit var ivObjDress: ImageView
    private lateinit var ivObjNecklace: ImageView
    private lateinit var ivObjCrown: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_example43)

        ivObjDress = findViewById(R.id.imageViewObjDress)
        ivObjNecklace = findViewById(R.id.imageViewObjNecklace)
        ivObjCrown = findViewById(R.id.imageViewObjCrown)
    }

    // 아이템을 선택했을 때 호출되는 메서드
    fun onClickChoice(view: View) {
        when (view.id) {
            // 드레스를 선택한 경우
            R.id.imageViewDress1 -> wear(ivObjDress, R.drawable.dress1)
            R.id.imageViewDress2 -> wear(ivObjDress, R.drawable.dress2)
            R.id.imageViewDress3 -> wear(ivObjDress, R.drawable.dress3)

            // 왕관을 선택한 경우
            R.id.imageViewCrown1 -> wear(ivObjCrown, R.drawable.crown1)
            R.id.imageViewCrown2 -> wear(ivObjCrown, R.drawable.crown2)

            // 목걸이를 선택한 경우
            R.id.imageViewNecklace1 -> wear(ivObjNecklace, R.drawable.necklace1)
            R.id.imageViewNecklace2 -> wear(ivObjNecklace, R.drawable.necklace2)
        }
    }

    // 선택한 아이템 이미지를 캐릭터 위에 보이게 함
    private fun wear(target: ImageView, resId: Int) {
        target.visibility = View.VISIBLE
        target.setImageResource(resId)
    }

    // <다시하기> 버튼 클릭 시 캐릭터 초기화
    fun onClickReset(view: View) {
        ivObjCrown.visibility = View.INVISIBLE
        ivObjNecklace.visibility = View.INVISIBLE
        ivObjDress.visibility = View.INVISIBLE
    }
}
