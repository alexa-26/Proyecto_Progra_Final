package com.edu.uptc.ejerciciosdidacticos.worker.ui

import android.app.AlertDialog
import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.edu.uptc.ejerciciosdidacticos.R
import com.edu.uptc.ejerciciosdidacticos.worker.data.WorkerDTO
import com.edu.uptc.ejerciciosdidacticos.worker.data.WorkerDatabaseHelper
import com.google.android.material.button.MaterialButton

class WorkerAdapter(
    private var workers: List<WorkerDTO>,
    private val context: Context
) : RecyclerView.Adapter<WorkerAdapter.WorkerViewHolder>() {

    private val db = WorkerDatabaseHelper(context)

    class WorkerViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val fullName: TextView = itemView.findViewById(R.id.idWorkerName)
        val cedula: TextView = itemView.findViewById(R.id.idWorkerCedula)
        val cargo: TextView = itemView.findViewById(R.id.idWorkerCargo)
        val salario: TextView = itemView.findViewById(R.id.idWorkerSalario)
        val empresa: TextView = itemView.findViewById(R.id.idWorkerEmpresa)
        val updateBtn: MaterialButton = itemView.findViewById(R.id.buttonUpdate)
        val deleteBtn: MaterialButton = itemView.findViewById(R.id.buttonDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WorkerViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.card_worker, parent, false)
        return WorkerViewHolder(view)
    }

    override fun getItemCount() = workers.size

    override fun onBindViewHolder(holder: WorkerViewHolder, position: Int) {
        val w = workers[position]

        holder.fullName.text = "${w.nombre} ${w.apellido}"
        holder.cedula.text = "CC: ${w.cedula}"
        holder.cargo.text = w.cargo
        holder.salario.text = "$${w.salario}"
        holder.empresa.text = "Empresa ID: ${w.empresaId}"

        // ========= BOTÓN ACTUALIZAR =========
        holder.updateBtn.setOnClickListener {
            val intent = Intent(context, FormWorkerActivity::class.java).apply {
                putExtra("action_type", "UPDATE")
                putExtra("worker_id", w.id)
            }
            context.startActivity(intent)
        }

        // boton eliminar
        holder.deleteBtn.setOnClickListener {
            AlertDialog.Builder(context)
                .setTitle("Eliminar trabajador")
                .setMessage("¿Eliminar a ${w.nombre} ${w.apellido}?")
                .setPositiveButton("Sí") { _, _ ->
                    db.deleteWorker(w.id)
                    refreshData(db.getWorkers())
                    Toast.makeText(context, "Trabajador eliminado", Toast.LENGTH_SHORT).show()
                }
                .setNegativeButton("No", null)
                .show()
        }
    }

    fun refreshData(newList: List<WorkerDTO>) {
        workers = newList
        notifyDataSetChanged()
    }
}