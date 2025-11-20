package com.insa.gamelist.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.insa.gamelist.R
import com.insa.gamelist.extensions.load

class ConsoleAdapter(private val consoles: List<String?>) : RecyclerView.Adapter<ConsoleAdapter.ConsoleViewHolder>() {

    inner class ConsoleViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val consoleImage: ImageView = itemView.findViewById(R.id.consoleImage)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ConsoleViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val view = inflater.inflate(R.layout.console_layout, parent, false)
        return ConsoleViewHolder(view)
    }

    override fun getItemCount(): Int {
        return consoles.size
    }

    override fun onBindViewHolder(holder: ConsoleViewHolder, position: Int) {
        val console = consoles[position]
        holder.consoleImage.load(console.toString())
    }
}