package com.yudev.recyclerview
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    private lateinit var rvMenu: RecyclerView
    private val list = ArrayList<Menu>()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        rvMenu = findViewById(R.id.tv_item_menu)
        rvMenu.setHasFixedSize(true)

        list.addAll(getListMenu())
        showRecyclerList()
    }
    private fun getListMenu(): ArrayList<Menu> {
        val dataName = resources.getStringArray(R.array.menu_name)
        val dataDescription = resources.getStringArray(R.array.menu_description)
        val dataPhoto = resources.obtainTypedArray(R.array.data_photo)
        val listMenu = ArrayList<Menu>()
        val count = minOf(dataName.size, dataDescription.size, dataPhoto.length())
        for (i in 0 until count) {
            val menu = Menu(dataName[i], dataDescription[i], dataPhoto.getResourceId(i, -1))
            listMenu.add(menu)
        }
        dataPhoto.recycle()
        return listMenu
    }
    private fun showRecyclerList() {
        rvMenu.layoutManager = LinearLayoutManager(this)
        val listMenuAdapter = ListMenuAdapter(list)
        rvMenu.adapter = listMenuAdapter
    }
}