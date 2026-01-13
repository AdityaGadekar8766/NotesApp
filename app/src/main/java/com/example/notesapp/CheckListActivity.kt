package com.example.notesapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.notesapp.adapter.ChecklistAdapter
import com.example.notesapp.model.ChecklistItem

class ChecklistActivity : AppCompatActivity() {

    private lateinit var etNewItem: EditText
    private lateinit var btnAddItem: Button
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: ChecklistAdapter

    private val items = mutableListOf<ChecklistItem>()
    private var noteId = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_checklist)

        // ✅ Get note id safely
        noteId = intent.getIntExtra("note_id", -1)

        if (noteId == -1) {
            Toast.makeText(this, "Invalid note", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        // ✅ Back button (safe)
        findViewById<ImageView?>(R.id.ivBack)?.setOnClickListener {
            finish()
        }

        etNewItem = findViewById(R.id.etNewItem)
        btnAddItem = findViewById(R.id.btnAddItem)
        recyclerView = findViewById(R.id.recyclerChecklist)

        adapter = ChecklistAdapter(items)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        btnAddItem.setOnClickListener {
            addChecklistItem()
        }
    }

    private fun addChecklistItem() {
        val text = etNewItem.text.toString().trim()

        if (text.isEmpty()) {
            Toast.makeText(this, "Enter item", Toast.LENGTH_SHORT).show()
            return
        }

        val item = ChecklistItem(
            noteId = noteId,
            text = text
        )

        items.add(item)
        adapter.notifyItemInserted(items.size - 1)
        etNewItem.text.clear()
    }
}
