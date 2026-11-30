package com.example.loginapp

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.loginapp.databinding.ActivitySecondBinding
import com.example.loginapp.model.UserAPP

class SecondActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySecondBinding
    private lateinit var userAPP: UserAPP
    private lateinit var adapterUser: ArrayAdapter<UserAPP>
    private lateinit var listUser: ArrayList<UserAPP>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySecondBinding.inflate(layoutInflater)
        setContentView(binding.root)
        // quien me ha arrancado
        userAPP = intent.getSerializableExtra("userLogin") as UserAPP
        binding.textUser.text = "Bienvenido ${userAPP.mail}"
        persoSpinner()
        binding.btnAnadir.setOnClickListener {
            adapterUser.add(UserAPP("nuevo","567"))
            adapterUser.notifyDataSetChanged()
        }
        binding.btnGet.setOnClickListener {
            val user: UserAPP = adapterUser.getItem(binding.spinnerGenero.selectedItemPosition)!!
            // val user: UserAPP = binding.spinnerGenero.selectedItem as UserAPP
            binding.textLogin.text = "Usuario con pass "+user.pass
        }

        binding.spinnerGenero.onItemSelectedListener = object : AdapterView.OnItemSelectedListener{
            override fun onItemSelected(
                p0: AdapterView<*>?,
                p1: View?,
                p2: Int,
                p3: Long
            ) {
                binding.textLogin.text = "Seleccionada pass "+adapterUser.getItem(p2)!!.pass
            }

            override fun onNothingSelected(p0: AdapterView<*>?) {

            }

        }

    }

    fun persoSpinner() {
        listUser = arrayListOf(
            UserAPP("Borja@", "123"),
            UserAPP("Marta@", "234"),
            UserAPP("Celia@", "345"),
            UserAPP("Juan@", "456"),
        )
        adapterUser = ArrayAdapter<UserAPP>(
            this,
            android.R.layout.simple_spinner_item,
            listUser
        )
        adapterUser.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerGenero.adapter = adapterUser
    }

    /*
    override fun onItemSelected(p0: AdapterView<*>?, p1: View?, p2: Int, p3: Long) {
        Log.v("test_spinner",adapterUser.getItem(p2)!!.pass)
        binding.textLogin.text = "Seleccionada pass "+adapterUser.getItem(p2)!!.pass
    }

    override fun onNothingSelected(p0: AdapterView<*>?) {

    }*/


}