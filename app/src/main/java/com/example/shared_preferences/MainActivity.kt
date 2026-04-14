package com.example.shared_preferences

import android.content.SharedPreferences
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.shared_preferences.databinding.ActivityMainBinding
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var sharedPref: SharedPreferences

    private val noteList = mutableListOf<Note>()
    private lateinit var adapter: NoteAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        sharedPref = getSharedPreferences("note", MODE_PRIVATE)
        adapter = NoteAdapter(noteList)
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter
        loadNotes()

        binding.saveBtn.setOnClickListener {
            val note = binding.editTv.text.toString()
            if (note.isNotEmpty()) {
                noteList.add(Note(note))
                saveNote()
                adapter.notifyDataSetChanged()
                binding.editTv.text.clear()

            }

        }

//        sharedPref = getSharedPreferences("note", MODE_PRIVATE)
//        val savenote =  sharedPref.getString("note" , "")
//        binding.saveBtn.setOnClickListener {
//            val note =binding.editTv.text.toString()
//           sharedPref.edit().putString("note", note)
//                .apply()
//            binding.noteTv.text = note
//
//        }


    }
    //Save Data
    private fun saveNote() {
        val gson = Gson()
        val json = gson.toJson(noteList)
      sharedPref.edit()
          .putString("notes", json )
          .apply()
    }

//LOAD Data
    private fun loadNotes() {
      val gson = Gson()
        val json = sharedPref.getString("notes", null)

    // AI CODE MONE RAKHTE HOBENA
    val type =  object : TypeToken<MutableList<Note>>(){}.type
    val savedList : MutableList<Note>
    ? =gson.fromJson(json, type)
    if(savedList!= null){
        noteList.addAll(savedList)
    }
    }
}

