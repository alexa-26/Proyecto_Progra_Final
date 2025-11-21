package com.edu.uptc.ejerciciosdidacticos.showuser.ui

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.edu.uptc.ejerciciosdidacticos.UserAdapter
import com.edu.uptc.ejerciciosdidacticos.databinding.ActivityShowUserBinding
import com.edu.uptc.ejerciciosdidacticos.login.data.UserDatabaseHelper

class ShowUserActivity : AppCompatActivity() {


    private lateinit var binding: ActivityShowUserBinding
    private lateinit var bd: UserDatabaseHelper
    private lateinit var adapter: UserAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityShowUserBinding.inflate(layoutInflater)
        setContentView(binding.root)

        bd = UserDatabaseHelper(this)
        adapter = UserAdapter(bd.getUsers(), this)

        binding.idRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.idRecyclerView.adapter = adapter

        binding.idButtonBack.setOnClickListener {
            finish()  // Simplemente cierra esta actividad y vuelve a HomeActivity
        }
    }

    override fun onResume() {
        super.onResume()
        adapter.refreshData(bd.getUsers())
    }
}