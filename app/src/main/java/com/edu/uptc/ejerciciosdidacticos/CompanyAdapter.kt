package com.edu.uptc.ejerciciosdidacticos.company.ui

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.edu.uptc.ejerciciosdidacticos.R
import com.edu.uptc.ejerciciosdidacticos.company.data.CompanyDTO
import com.edu.uptc.ejerciciosdidacticos.company.data.CompanyDatabaseHelper
import com.google.android.material.button.MaterialButton

class CompanyAdapter(private val context: Context, private var companyList: MutableList<CompanyDTO>) : RecyclerView.Adapter<CompanyAdapter.CompanyViewHolder>() {
    private val db = CompanyDatabaseHelper(context)
    inner class CompanyViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val nit: TextView = itemView.findViewById(R.id.idNit)
        val nombre: TextView = itemView.findViewById(R.id.idNombre)
        val sector: TextView = itemView.findViewById(R.id.idSector)
        val buttonUpdate: MaterialButton = itemView.findViewById(R.id.buttonUpdate)
        val buttonDelete: MaterialButton = itemView.findViewById(R.id.buttonDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CompanyViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.card_company, parent, false)
        return CompanyViewHolder(view)
    }

    override fun getItemCount(): Int = companyList.size

    override fun onBindViewHolder(holder: CompanyViewHolder, position: Int) {
        val item = companyList[position]

        holder.nit.text = "NIT: ${item.nit}"
        holder.nombre.text = "Nombre: ${item.nombre}"
        holder.sector.text = "Sector: ${item.sector}"

        // boton editar
        holder.buttonUpdate.setOnClickListener {
            val intent = Intent(context, FormCompanyActivity::class.java)
            intent.putExtra("action_type", "UPDATE")
            intent.putExtra("company_id", item.id)
            context.startActivity(intent)
        }

        // boton eliminar
        holder.buttonDelete.setOnClickListener {
            val deleted = db.deleteCompany(item.id)
            if (deleted) {
                Toast.makeText(context, "Empresa eliminada", Toast.LENGTH_SHORT).show()
                companyList.removeAt(position)
                notifyItemRemoved(position)
            } else {
                Toast.makeText(context, "Error al eliminar empresa", Toast.LENGTH_SHORT).show()
            }
        }
    }

    fun updateList(newList: MutableList<CompanyDTO>) {
        companyList = newList
        notifyDataSetChanged()
    }
}
