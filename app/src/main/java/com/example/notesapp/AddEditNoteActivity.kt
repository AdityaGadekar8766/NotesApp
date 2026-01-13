package com.example.notesapp

import android.os.Bundle
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.notesapp.database.NoteDatabase
import com.example.notesapp.databinding.ActivityAddEditNoteBinding
import com.example.notesapp.model.Note
import com.example.notesapp.R
import com.example.notesapp.repository.NoteRepository
import com.example.notesapp.viewmodel.NoteViewModel
import com.example.notesapp.viewmodel.NoteViewModelFactory


class AddEditNoteActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddEditNoteBinding
    private lateinit var noteViewModel: NoteViewModel

    private var note_id = -1 // 👈 IMPORTANT



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddEditNoteBinding.inflate(layoutInflater)
        setContentView(binding.root)



        val backButton : ImageView = findViewById(R.id.ivBack)

        backButton.setOnClickListener {
            finish() // closes this activity and goes back
        }


        // ViewModel
        val dao = NoteDatabase.getDatabase(application).noteDao()
        val repository = NoteRepository(dao)
        val factory = NoteViewModelFactory(repository)
        noteViewModel = ViewModelProvider(this, factory)[NoteViewModel::class.java]

        // 🔹 Get data from intent (EDIT MODE)
        note_id = intent.getIntExtra("note_id", -1)

        if (note_id != -1) {
            binding.etTitle.setText(intent.getStringExtra("note_title"))
            binding.etDescription.setText(intent.getStringExtra("note_desc"))
          /* binding.etCategory.setText(intent.getStringExtra("note_category"))*/
            binding.btnSave.text = "Update Note"
        }

        binding.btnSave.setOnClickListener {

            val title = binding.etTitle.text.toString().trim()
            val description = binding.etDescription.text.toString().trim()



            if (title.isEmpty() || description.isEmpty()) {
                Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (note_id == -1) {
                // INSERT
                noteViewModel.insert(
                    Note(title = title, description = description )
                )
                Toast.makeText(this, "Inserted", Toast.LENGTH_SHORT).show()
            } else {
                // UPDATE
                noteViewModel.update(
                    Note(id = note_id, title = title, description = description)
                )
                Toast.makeText(this, "Updated ID: $note_id", Toast.LENGTH_SHORT).show()
            }

            finish()
        }
    }
}
