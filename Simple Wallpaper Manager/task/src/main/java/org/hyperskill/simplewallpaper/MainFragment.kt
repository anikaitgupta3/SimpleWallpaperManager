package org.hyperskill.simplewallpaper

import android.content.Intent
import android.os.Build
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.view.isVisible
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import java.io.Serializable

/*// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [MainFragment.newInstance] factory method to
 * create an instance of this fragment.
 */*/

class MainFragment : Fragment() {
    // TODO: Rename and change types of parameters
    /*private var param1: String? = null
    private var param2: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }*/

    lateinit var rview: RecyclerView
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view: View = inflater.inflate(R.layout.fragment_main, container, false)
        rview = view.findViewById(R.id.recyclerView)
        var tview = view.findViewById<TextView>(R.id.emptyListTv)
        //val bundle = arguments
        // else {
        //var message = bundle?.getSerializable("key") as List<String>?
        //var message = bundle?.getSerializable("key") as List<Int>?
        /*val defaultImageIdList = listOf(
            R.drawable.image1,
            R.drawable.image2,
            R.drawable.image3,
            R.drawable.image4,
            R.drawable.image5
        )*/
        val defaultUrlList = listOf(
            "https://ucarecdn.com/26d28a62-ced1-437c-82b2-faae9cb65920/",
            "https://ucarecdn.com/ce2e77eb-553b-4e4a-82b7-cbd2f6ce0ac4/",
            "https://ucarecdn.com/f4dce147-bf2a-4852-8064-a4bdb766ca4e/",
            "https://ucarecdn.com/8b1c0fbf-3c07-425a-943e-d81219d12440/",
            "https://ucarecdn.com/b8d0e783-afaa-46b5-973d-cd433edf59ef/",
        )
        val message1: List<String>
        //if (message == null) {
            message1 = defaultUrlList
        /*} else {
              message1=bundle?.getSerializable("key") as List<String>
        }*/
        //val fakeList: List<String> = emptyList()
        //if (message1 == other) {
            //rview.adapter?.itemCount?.also { size ->
                // if adapter is null then recycler must be empty
                //assertEquals(messageErrorNotEmpty, 0, size)
                //if(size!=0){
                    //if(message1!=fakeList) {

                        rview.layoutManager = GridLayoutManager(context, 2)
                        rview.adapter = RecyclerAdapter(message1)
                        //if(message1.size==0){
                        // rview.visibility = View.GONE
                        //tview.visibility = View.VISIBLE
                        // }
                        // else {
                        rview.visibility = View.VISIBLE
                        tview.visibility = View.GONE

                /*}
                //else{

              //  }
           // }
        //else{
                        //rview.layoutManager = GridLayoutManager(context, 2)
                        //rview.adapter = RecyclerAdapter(message1)
                        //rview.adapter.notifyDataSetChanged()
                        /*rview.layoutManager = GridLayoutManager(context, 2)
                        rview.adapter = RecyclerAdapter(message1)

                        rview.visibility = View.GONE
                        tview.visibility = View.VISIBLE*/

        //}
         else {
                        rview.visibility = View.GONE
                        tview.visibility = View.VISIBLE
            /*rview.layoutManager = GridLayoutManager(context, 2)
            rview.adapter = RecyclerAdapter(message1)
            //if(message1.size==0){
            // rview.visibility = View.GONE
            //tview.visibility = View.VISIBLE
            // }
            // else {
            rview.visibility = View.VISIBLE
            tview.visibility = View.GONE
            // }
            //}
            /*else{
            rview.visibility = View.GONE
            tview.visibility = View.VISIBLE*/
        }*/
        }*/

        return view
    }

    /*override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


    }*/
    /*
    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment MainFragment.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            MainFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }*/
}