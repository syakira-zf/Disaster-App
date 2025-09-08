package com.example.disasterapp

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.disasterapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        //set binding
        binding = ActivityMainBinding.inflate(layoutInflater)

        //gunakan binding root
        setContentView(binding.root)

        //panggil fungsi data list of disaster dari dummy
        var disaster = generateDummy()

        //int adapter
        val adapterDisaster = DisasterAdapter (generateDummy()) { disaster -> Toast.makeText(this@MainActivity, "You Click on ${disaster.nameDisaster}",
            Toast.LENGTH_SHORT).show()
        }

        //jika binding sudah ter assign
        with(binding) {
            rvDisaster.apply {
                adapter = adapterDisaster
                layoutManager = LinearLayoutManager (this@MainActivity)
            }
        }
    }

    fun generateDummy(): List<Disaster> {
        return listOf(
            Disaster(nameDisaster="Tsunami", disasterType="Natural", location="Indonesia"),
            Disaster(nameDisaster="Volcanic Eruption", disasterType="Natural", location="Japan"),
            Disaster(nameDisaster="Earthquake", disasterType="Natural", location="California"),
            Disaster(nameDisaster="Flood", disasterType="Natural", location="Bangladesh"),
            Disaster(nameDisaster="Fire", disasterType="Natural", location="Australia"),
            Disaster(nameDisaster="Nuclear Accident", disasterType="Man-made", location="Chernobyl"),
            Disaster(nameDisaster="Terrorist Attack", disasterType="Man-made", location="New York"),
            Disaster(nameDisaster="War", disasterType="Man-made", location="Syria"),


            )
    }
}