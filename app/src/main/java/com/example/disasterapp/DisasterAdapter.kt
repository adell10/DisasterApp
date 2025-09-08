package com.example.disasterapp

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.disasterapp.databinding.ItemDisasterBinding


typealias onClickDisaster = (Disaster) -> Unit

//class untuk mengatur tampilan data dari activity ke UI
//ubah DisasterAdapter untuk menerima parameter listDisaster
class DisasterAdapter(private val listDisaster: List<Disaster>, private val onClickDisaster: onClickDisaster): RecyclerView.Adapter<DisasterAdapter.ItemDisasterViewHolder>() {

    inner class ItemDisasterViewHolder(private val binding: ItemDisasterBinding):
        RecyclerView.ViewHolder(binding.root){

            //create function to handle
            //how to bind data //datanya mau ditampilkan bagaimana
            fun bind(data: Disaster) {
                with(binding){
                    txtDisasterName.setText(data.name)
                    txtDisasterType.setText(data.type)
                    txtDisasterLocation.setText(data.location)
                    itemView.setOnClickListener {
                        onClickDisaster(data)
                    }
                }
            }
        }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ItemDisasterViewHolder {
        //bikin biding dari context parent
        val binding = ItemDisasterBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false)

        //return viewholder untuk setiap item
        return ItemDisasterViewHolder(binding)
    }

    //panggil bind
    override fun onBindViewHolder(holder: ItemDisasterViewHolder, position: Int) {
        holder.bind(listDisaster[position])
    }

    //kembalikan jumlah item
    override fun getItemCount(): Int {
        return  listDisaster.count()
    }
}