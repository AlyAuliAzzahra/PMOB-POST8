package com.alya.pmob_post8

import android.app.Activity
import android.app.DatePickerDialog
import android.app.Dialog
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import java.util.Calendar

class AddTaskDialog(
    private val activity: Activity,
    val onSave: (TaskModel) -> Unit
) {
    fun show() {
        val dialog = Dialog(activity)
        dialog.setContentView(R.layout.dialog_add_task)

        // Sesuaikan ukuran dialog agar muncul dengan benar
        dialog.window?.setLayout(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        )

        val title = dialog.findViewById<EditText>(R.id.etTitle)
        val desc = dialog.findViewById<EditText>(R.id.etDesc)
        val date = dialog.findViewById<Button>(R.id.btnDate)
        val save = dialog.findViewById<Button>(R.id.btnSave)

        // === Pick Date ===
        date.setOnClickListener {
            val now = Calendar.getInstance()
            DatePickerDialog(
                activity,
                { _, y, m, d ->
                    date.text = "$d/${m + 1}/$y"
                },
                now.get(Calendar.YEAR),
                now.get(Calendar.MONTH),
                now.get(Calendar.DAY_OF_MONTH)
            ).show()
        }

        // === Save Task ===
        save.setOnClickListener {
            val task = TaskModel(
                id = "",
                title = title.text.toString(),
                description = desc.text.toString(),
                dueDate = date.text.toString(),
                isDone = false
            )
            onSave(task)
            dialog.dismiss()
        }

        dialog.show()
    }
}
