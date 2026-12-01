package com.example.week11_advancedwidget

// 예제 9-4 리사이클러 뷰 - 과일 개수와 합계

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class Example94OrderAdapter(val context: Context, val fruit: ArrayList<Example94Fruit>) :
    RecyclerView.Adapter<Example94OrderAdapter.MyViewHolder>() {
    private lateinit  var selectChangedListener: Example94OrderAdapter.OnSelectChangedListener
    //ViewHolder 클래스 정의
    inner class MyViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val currentFruitImage : ImageView = itemView.findViewById(R.id.image)
        val fruitPrice : TextView = itemView.findViewById(R.id.price)
        var totaltCost: TextView = itemView.findViewById(R.id.cost)
        var subtractFruit: TextView = itemView.findViewById(R.id.minus)
        var quantityText: TextView = itemView.findViewById(R.id.quantity)
        var addFruit: TextView = itemView.findViewById(R.id.plus)
        var removeFruit: TextView= itemView.findViewById(R.id.delete_item)
    }
    //ViewHolder 생성
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int):MyViewHolder {
        val  layoutInflater  =
            LayoutInflater.from(parent.context).inflate(R.layout.recyclerview_item, parent, false)
        return MyViewHolder(layoutInflater)
    }
    //ViewHolder에 데이터 바인딩
    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        val item : Example94Fruit = fruit.get(position)
        holder.currentFruitImage.setImageResource(item.mImage)
        holder.fruitPrice.text = item.mPrice.toString()
        holder.totaltCost.text = " " + item.mPrice * item.mQuantity
        holder.quantityText.text = "x " + item.mQuantity
        //수량 증가 버튼 클릭 이벤트
        holder.addFruit.setOnClickListener {
            item.mQuantity +=1
            holder.quantityText.text = "x " + item.mQuantity
            holder.totaltCost.text = " " +item.mPrice * item.mQuantity
            selectChangedListener.onSelectChanged(fruit)
            notifyDataSetChanged()
        }
        //수량 감소 버튼 클릭 이벤트
        holder.subtractFruit.setOnClickListener{
            //item.removeFromQuantity()
            item.mQuantity -=1
            if( item.mQuantity <0 )  item.mQuantity = 0
            holder.quantityText.text = "x " + item.mQuantity
            holder.totaltCost.text = " " + item.mPrice * item.mQuantity
            selectChangedListener.onSelectChanged(fruit)
            notifyDataSetChanged()
        }
        //항목 삭제 버튼 클릭 이벤트
        holder.removeFruit.setOnClickListener {
            fruit.removeAt(position)
            selectChangedListener.onSelectChanged(fruit)
            notifyDataSetChanged()
        }
    }
    //항목 개수 반환
    override fun getItemCount(): Int {
        return fruit.size;
    }
    //선택 변경 리스너 인터페이스 정의
    interface OnSelectChangedListener {
        fun onSelectChanged(item : ArrayList<Example94Fruit>)
    }
    //선택 변경 리스너 설정
    fun setOnSelectChangedListener(listener: OnSelectChangedListener) {
        selectChangedListener = listener
    }
}