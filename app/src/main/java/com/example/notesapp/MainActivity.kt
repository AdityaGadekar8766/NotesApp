package com.example.notesapp

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.notesapp.adapter.NoteAdapter
import com.example.notesapp.database.NoteDatabase
import com.example.notesapp.databinding.ActivityMainBinding


import com.example.notesapp.repository.NoteRepository
import com.example.notesapp.viewmodel.NoteViewModel
import com.example.notesapp.viewmodel.NoteViewModelFactory

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var noteAdapter: NoteAdapter

    private lateinit var noteViewModel: NoteViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 1️⃣ Adapter setup
        noteAdapter = NoteAdapter()
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = noteAdapter

        // 👉 ADD THIS BLOCK RIGHT HERE ⬇️

        noteAdapter.setOnItemClickListener { note ->
            Toast.makeText(this, "Clicked ID: ${note.id}", Toast.LENGTH_SHORT).show()

            val intent = Intent(this, AddEditNoteActivity::class.java)
            intent.putExtra("note_id", note.id)
            intent.putExtra("note_title", note.title)
            intent.putExtra("note_desc", note.description)
            startActivity(intent)
        }

        // 2️⃣ ViewModel setup
        val dao = NoteDatabase.getDatabase(application).noteDao()
        val repository = NoteRepository(dao)
        val factory = NoteViewModelFactory(repository)

        noteViewModel = ViewModelProvider(this, factory)
            .get(NoteViewModel::class.java)

        // 3️⃣ Observe notes
        noteViewModel.allNotes.observe(this) { notes ->
            noteAdapter.submitList(notes)
        }



        ItemTouchHelper(object :
            ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.LEFT or ItemTouchHelper.RIGHT) {

            override fun onMove(
                recyclerView: RecyclerView,
                viewHolder: RecyclerView.ViewHolder,
                target: RecyclerView.ViewHolder
            ) = false

            override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {
                val note = noteAdapter.currentList[viewHolder.adapterPosition]
                noteViewModel.delete(note)
                Toast.makeText(
                    this@MainActivity,
                    "Note deleted",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }).attachToRecyclerView(binding.recyclerView)

        // 4️⃣ FAB click
        binding.fabAdd.setOnClickListener {
            startActivity(Intent(this, AddEditNoteActivity::class.java))

        }

    }
}
