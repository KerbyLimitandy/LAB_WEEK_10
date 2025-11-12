package com.example.lab_week_10

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.room.Room
import com.example.lab_week_10.database.Total
import com.example.lab_week_10.database.TotalDatabase
import com.example.lab_week_10.database.TotalObject
import com.example.lab_week_10.viewmodels.TotalViewModel
import kotlinx.coroutines.launch
import java.util.Date
import kotlin.getValue

class MainActivity : AppCompatActivity() {
    private val db by lazy { prepareDatabase() }
    private val viewModel by lazy {
        ViewModelProvider(this)[TotalViewModel::class.java]
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        initializeValueFromDatabase()
        prepareViewModel()
    }

    override fun onStart() {
        super.onStart()

        val lastDate = viewModel.totalDate.value
        if(!lastDate.isNullOrEmpty()) {
            Toast.makeText(this, "Date: $lastDate", Toast.LENGTH_SHORT).show()
        } else {
            Toast.makeText(this, "No Date", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onPause() {
        super.onPause()

        val newDate = Date().toString()
        val currentValue = viewModel.totalValue.value?: 0
        val updateTotalObject = TotalObject(value = currentValue, date = newDate)

        lifecycleScope.launch {
            db.totalDao().update(Total(1, total = updateTotalObject))
        }
    }

    private fun updateText(total: Int) {
        findViewById<TextView>(R.id.text_total).text =
            getString(R.string.text_total, total)
    }

    private fun prepareViewModel() {
        viewModel.totalValue.observe(this, {
            updateText(it)
        })

        findViewById<Button>(R.id.increment_btn).setOnClickListener { viewModel.incrementTotal() }
    }

    private fun prepareDatabase(): TotalDatabase {
        return Room.databaseBuilder(
            applicationContext,
            TotalDatabase::class.java, "total-database"
        ).allowMainThreadQueries().fallbackToDestructiveMigration().build()
    }

    private fun initializeValueFromDatabase() {
        val totalList = db.totalDao().getTotal(ID)

        if(totalList.isEmpty()) {
            val currentDate = Date().toString()
            val newTotal = Total(
                id = 1,
                total = TotalObject(value = 0, date = currentDate)
            )

            Thread {
                db.totalDao().insert(newTotal)
            }.start()

            viewModel.setTotalValue(0)
            viewModel.setTotalDate(currentDate)
        } else {
            val totalObjectExisted = totalList.first().total

            viewModel.setTotalValue(totalObjectExisted.value)
            viewModel.setTotalDate(totalObjectExisted.date)
        }
    }

    companion object {
        const val ID: Long = 1
    }
}