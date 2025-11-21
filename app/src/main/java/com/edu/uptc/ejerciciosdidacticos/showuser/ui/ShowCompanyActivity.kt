package com.edu.uptc.ejerciciosdidacticos.company.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.edu.uptc.ejerciciosdidacticos.HomeActivity
import com.edu.uptc.ejerciciosdidacticos.company.data.CompanyDatabaseHelper
import com.edu.uptc.ejerciciosdidacticos.databinding.ActivityShowCompanyBinding

class ShowCompanyActivity : AppCompatActivity() {

    private lateinit var binding: ActivityShowCompanyBinding
    private lateinit var db: CompanyDatabaseHelper
    private lateinit var adapter: CompanyAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityShowCompanyBinding.inflate(layoutInflater)
        setContentView(binding.root)

        db = CompanyDatabaseHelper(this)

        val companyList = db.getCompanies().toMutableList()

        adapter = CompanyAdapter(this, companyList)
        binding.idRecyclerViewCompany.layoutManager = LinearLayoutManager(this)
        binding.idRecyclerViewCompany.adapter = adapter

        binding.buttonBack.setOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java))
            finish()
        }
    }

    override fun onResume() {
        super.onResume()
        // Refresca lista cada vez que se devuelve
        val newList = db.getCompanies().toMutableList()
        adapter.updateList(newList)
    }
}
