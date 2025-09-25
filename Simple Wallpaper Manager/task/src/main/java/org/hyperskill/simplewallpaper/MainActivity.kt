package org.hyperskill.simplewallpaper

import android.os.Build
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.annotation.RequiresApi
import java.io.Serializable
import java.sql.Types.NULL

class MainActivity : AppCompatActivity() {
    @RequiresApi(Build.VERSION_CODES.TIRAMISU)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        /*val defaultImageIdList = listOf(
            R.drawable.image1,
            R.drawable.image2,
            R.drawable.image3,
            R.drawable.image4,
            R.drawable.image5
        )*/
        //val bundle: Bundle? = intent
        //var list1 =intent.getSerializableExtra("imageIdList",List<Int>?)
         //var list1=intent.getSerializableExtra("imageIdList") as List<Int>?
        /*var list1=intent.getSerializableExtra("imageUrlList") as List<String>?
       /* var listnew:List<Int>
        if(list1==null){
            listnew=defaultImageIdList
        }
        else{
            listnew=list1
        }*/
        //var listnew=list1
        //val other: List<Int> = emptyList()
        //if(list1!= other) {
            val mFragmentManager = supportFragmentManager
            val mFragmentTransaction = mFragmentManager.beginTransaction()
            val mFragment = MainFragment()
            val bundle1 = Bundle()
            bundle1?.putSerializable("key", list1 as Serializable?)
            mFragment.arguments = bundle1
            mFragmentTransaction.add(R.id.fragmentContainerView, mFragment).commit()*/
        //}



    }
}
