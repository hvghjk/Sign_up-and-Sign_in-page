package com.example.signup

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.recycler.adapterClass
import com.example.recycler.itemDETAILS
import com.example.signup.databinding.RecyclerViewBinding

class Recycler : AppCompatActivity() {
    private lateinit var binding: RecyclerViewBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = RecyclerViewBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        val items = listOf(
            itemDETAILS("Akash","Developer",R.drawable.profile),
            itemDETAILS("Akash", "Developer",R.drawable.ic_abdominal_crunch),
            itemDETAILS("Akash", "Developer",R.drawable.ic_plank),
            itemDETAILS("Akash", "Developer",R.drawable.ic_push_up),
            itemDETAILS("Akash", "Developer",R.drawable.ic_side_plank),
            itemDETAILS("Akash", "Developer",R.drawable.ic_squat),
            itemDETAILS("Akash", "Developer",R.drawable.ic_step_up_onto_chair),
            itemDETAILS("Akash", "Developer",R.drawable.ic_triceps_dip_on_chair),
            itemDETAILS("Akash", "Developer",R.drawable.ic_wall_sit),
            itemDETAILS("Akash", "Developer",R.drawable.ic_abdominal_crunch),
            itemDETAILS("Akash", "Developer",R.drawable.ic_plank),
            itemDETAILS("Akash", "Developer",R.drawable.ic_push_up),
            itemDETAILS("Akash", "Developer",R.drawable.ic_side_plank),
            itemDETAILS("Akash", "Developer",R.drawable.ic_squat),
            itemDETAILS("Akash", "Developer",R.drawable.ic_step_up_onto_chair),
            itemDETAILS("Akash", "Developer",R.drawable.ic_triceps_dip_on_chair),
            itemDETAILS("Akash", "Developer",R.drawable.ic_wall_sit),
            itemDETAILS("Akash", "Developer",R.drawable.ic_abdominal_crunch),
            itemDETAILS("Akash", "Developer",R.drawable.ic_plank),
            itemDETAILS("Akash", "Developer",R.drawable.ic_push_up),
            itemDETAILS("Akash", "Developer",R.drawable.ic_side_plank),
            itemDETAILS("Akash", "Developer",R.drawable.ic_squat),
            itemDETAILS("Akash", "Developer",R.drawable.ic_step_up_onto_chair),
            itemDETAILS("Akash", "Developer",R.drawable.ic_triceps_dip_on_chair),
            itemDETAILS("Akash", "Developer",R.drawable.ic_wall_sit),
            itemDETAILS("Akash", "Developer",R.drawable.ic_abdominal_crunch),

        )

        val adapter = adapterClass(items)
        binding.recyclerView.adapter = adapter
        binding.recyclerView.layoutManager = LinearLayoutManager(this)


    }
}