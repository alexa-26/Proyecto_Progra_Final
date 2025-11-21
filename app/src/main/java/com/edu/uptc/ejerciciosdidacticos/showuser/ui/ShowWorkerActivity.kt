package com.edu.uptc.ejerciciosdidacticos.worker.ui

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.edu.uptc.ejerciciosdidacticos.HomeActivity
import com.edu.uptc.ejerciciosdidacticos.databinding.ActivityShowWorkerBinding
import com.edu.uptc.ejerciciosdidacticos.worker.data.WorkerDatabaseHelper

class ShowWorkerActivity : AppCompatActivity() {

    private lateinit var binding: ActivityShowWorkerBinding
    private lateinit var workerDb: WorkerDatabaseHelper
    private lateinit var adapter: WorkerAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        this.binding = ActivityShowWorkerBinding.inflate(layoutInflater)
        this.workerDb = WorkerDatabaseHelper(this)
        this.adapter = WorkerAdapter(this.workerDb.getWorkers(), this)
        setContentView(binding.root)

        binding.idRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.idRecyclerView.adapter = this.adapter

        binding.idButtonBack.setOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java))
            finish()
        }
    }

    override fun onResume() {
        super.onResume()
        adapter.refreshData(workerDb.getWorkers())
    }
}