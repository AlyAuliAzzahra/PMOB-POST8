package com.alya.pmob_post8

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.android.material.snackbar.Snackbar
import com.google.firebase.FirebaseApp
import com.google.firebase.firestore.FirebaseFirestore

class MainActivity : AppCompatActivity() {

    private val db = FirebaseFirestore.getInstance()
    private val taskList = ArrayList<TaskModel>()
    private lateinit var adapter: TaskAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        FirebaseApp.initializeApp(this)

        adapter = TaskAdapter(
            taskList,
            onDelete = { deleteTask(it) },
            onCheck = { t, v -> updateDone(t, v) },
            onEdit = { showEdit(it) }
        )

        // ==== FIX RecyclerView ====
        findViewById<RecyclerView>(R.id.rvTasks).apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = this@MainActivity.adapter
        }

        // FAB
        findViewById<FloatingActionButton>(R.id.fabAdd).setOnClickListener {
            AddTaskDialog(this) { saveTask(it) }.show()
        }

        loadTasksRealtime()
    }

    private fun loadTasksRealtime() {
        db.collection("tasks").addSnapshotListener { value, _ ->
            taskList.clear()
            for (doc in value!!) {
                val task = doc.toObject(TaskModel::class.java)
                task.id = doc.id
                taskList.add(task)
            }
            adapter.notifyDataSetChanged()
        }
    }

    private fun saveTask(task: TaskModel) {
        db.collection("tasks").add(task)
        Snackbar.make(findViewById(android.R.id.content),
            "Tugas ditambahkan", Snackbar.LENGTH_SHORT).show()
    }

    private fun deleteTask(task: TaskModel) {
        db.collection("tasks").document(task.id).delete()
        Snackbar.make(findViewById(android.R.id.content),
            "Tugas dihapus", Snackbar.LENGTH_SHORT).show()
    }

    private fun updateDone(task: TaskModel, checked: Boolean) {
        db.collection("tasks").document(task.id)
            .update("isDone", checked)
    }

    private fun showEdit(task: TaskModel) {
        EditTaskDialog(this, task) { updated ->
            db.collection("tasks").document(updated.id).update(
                mapOf(
                    "title" to updated.title,
                    "description" to updated.description,
                    "dueDate" to updated.dueDate
                )
            )
            Snackbar.make(findViewById(android.R.id.content),
                "Tugas diperbarui", Snackbar.LENGTH_SHORT).show()
        }.show()
    }
}
