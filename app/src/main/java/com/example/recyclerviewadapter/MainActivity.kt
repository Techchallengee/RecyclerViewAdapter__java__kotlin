package com.example.recyclerviewadapter

import android.content.Context
import android.graphics.Color
import android.os.Bundle
import android.provider.CalendarContract
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {


    lateinit var recyclerView: RecyclerView


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        recyclerView = findViewById<RecyclerView>(R.id.recyclerview)

        /*
        * 1. Layout Ready karana -> custom, android ka layout (android.R.layout.simple_list_item_1)
        * 2. RecyclerView -> LayoutManager batana padata hai jo aapke layout manage karata hai
        * 3. RecyclerView -> Size Fix
        * 4. RecyclerView -> Set karate adapter par
        *
        * */

        recyclerView.layoutManager = LinearLayoutManager(this) // layout -> item , vertically show
//        recyclerView.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, /*reverse mode*/ false)
//        recyclerView.layoutManager = GridLayoutManager(this, 2)

        recyclerView.setHasFixedSize(true)

        /*list*/
        val list = ArrayList<Model>()
        list.add(Model("First", "Second"))
        list.add(Model("Akash", "Bikash"))
        list.add(Model("Sachin", "First"))
        list.add(Model("First", "Second"))
        list.add(Model("Akash", "Bikash"))
        list.add(Model("Sachin", "First"))
        list.add(Model("First", "Second"))
        list.add(Model("Akash", "Bikash"))
        list.add(Model("Sachin", "First"))
        list.add(Model("First", "Second"))
        list.add(Model("Akash", "Bikash"))
        list.add(Model("Sachin", "First"))
        list.add(Model("First", "Second"))
        list.add(Model("Akash", "Bikash"))
        list.add(Model("Sachin", "First"))

        val adapter = MyAdapter(applicationContext, list)
        recyclerView.adapter = adapter
        /*listview.adapter  = arrayAdapter*/

    }
}

class MyAdapter(private val context : Context , private val list: ArrayList<Model>) : RecyclerView.Adapter<MyAdapter.ViewHolder>(){

    /*
    * getView()
    * getItem()
    * getCount()
    *
    * */
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        /*yaha se view return karata hu*/
        val view = LayoutInflater.from(context).inflate(/*android.*/R.layout.items, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {

        /*item nikalte hai */
        val item = list[position] /*aapke items nikalenge 1 1 karake*/


        holder.myText1.setTextColor(Color.WHITE)
        holder.myText1.text = item.text1

        holder.myText2.setTextColor(Color.WHITE)
        holder.myText2.text = item.text1+" "+item.text2
    }

    override fun getItemCount(): Int {
         return list.size
    }


    class ViewHolder(view : View) : RecyclerView.ViewHolder(view){
        val myText1 : TextView = view.findViewById<TextView>(R.id.first)
        val myText2 : TextView = view.findViewById<TextView>(R.id.second)
    }
}

data class Model(
    val text1 : String,
    val text2 : String
)
