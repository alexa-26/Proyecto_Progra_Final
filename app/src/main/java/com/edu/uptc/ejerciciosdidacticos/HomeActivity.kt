package com.edu.uptc.ejerciciosdidacticos

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.edu.uptc.ejerciciosdidacticos.company.ui.FormCompanyActivity
import com.edu.uptc.ejerciciosdidacticos.company.ui.ShowCompanyActivity
import com.edu.uptc.ejerciciosdidacticos.databinding.ActivityHomeBinding
import com.edu.uptc.ejerciciosdidacticos.login.ui.LoginActivity
import com.edu.uptc.ejerciciosdidacticos.showuser.ui.FormUserActivity
import com.edu.uptc.ejerciciosdidacticos.showuser.ui.ShowUserActivity
import com.edu.uptc.ejerciciosdidacticos.worker.ui.FormWorkerActivity
import com.edu.uptc.ejerciciosdidacticos.worker.ui.ShowWorkerActivity

class HomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)


        //usuarios
        binding.idCardShowUsers.setOnClickListener {
            startActivity(Intent(this, ShowUserActivity::class.java))
        }

        binding.idCardCreateUsers.setOnClickListener {
            val intent = Intent(this, FormUserActivity::class.java)
            intent.putExtra("action_type", "CREATE")
            startActivity(intent)
        }


        //trabajadores
        binding.idCardViewObject1.setOnClickListener {
            startActivity(Intent(this, ShowWorkerActivity::class.java))
        }

        binding.idCardCreateObject1.setOnClickListener {
            val intent = Intent(this, FormWorkerActivity::class.java)
            intent.putExtra("action_type", "CREATE")
            startActivity(intent)
        }


        //empresas
        binding.idCardViewObject2.setOnClickListener {
            startActivity(Intent(this, ShowCompanyActivity::class.java))
        }

        binding.idCardCreateObject2.setOnClickListener {
            val intent = Intent(this, FormCompanyActivity::class.java)
            intent.putExtra("action_type", "CREATE")
            startActivity(intent)
        }


        //info desarrollador
        binding.idCardInfoDev.setOnClickListener {
            startActivity(Intent(this, DeveloperInfoActivity::class.java))
        }


        //cerrar sesion
        binding.idCardLogOut.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }
    }
}