package org.hyperskill.simplewallpaper

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.core.content.ContextCompat.startActivity
import androidx.navigation.Navigation.findNavController
import androidx.navigation.findNavController

import androidx.recyclerview.widget.RecyclerView
import com.squareup.picasso.Picasso


class RecyclerAdapter(private var transactions: List<String>) : RecyclerView.Adapter<RecyclerAdapter.TransactionViewHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TransactionViewHolder  {
        //TODO("Not yet implemented")
        val holder1=TransactionViewHolder(LayoutInflater.from(parent.context).inflate(R.layout.imageview, parent, false))
        holder1.imageview1.setOnClickListener { // Intent class will help to go to next activity using
            // it's object named intent.
            // SecondActivty is the name of new created EmptyActivity.
            //val intent: Intent = Intent(this@MainActivity, SecondActivity::class.java)
            //startActivity(intent)
            val bundle = Bundle()
            bundle.putString("Key", transactions[holder1.adapterPosition])
            holder1.imageview1.findNavController().navigate(R.id.wallpaperDetails, bundle)

        }
        return holder1
    }

    override fun onBindViewHolder(holder: TransactionViewHolder, position: Int) {
        //TODO("Not yet implemented")
        var transaction1=transactions[position]
        //holder.imageview1.setImageResource(transaction1)
        Picasso.get()
            .load(transaction1)
            .placeholder(R.drawable.placeholder)
            .error(R.drawable.error)
            .into(holder.imageview1)


    }

    override fun getItemCount(): Int {
        //TODO("Not yet implemented")
        val fakeList: List<String> = emptyList()

        return transactions.size
    }
    class TransactionViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        /*val receiver = view.findViewById<TextView>(R.id.receiver_tv)
        val account = view.findViewById<TextView>(R.id.account_tv)
        val amount = view.findViewById<TextView>(R.id.amount_tv)
        val status = view.findViewById<TextView>(R.id.status_tv)*/
        val imageview1=view.findViewById<ImageView>(R.id.imageView)
    }

}