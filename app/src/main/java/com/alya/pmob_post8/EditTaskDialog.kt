package com.alya.pmob_post8

import android.app.Activity
import android.app.DatePickerDialog
import android.app.Dialog
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import java.util.Calendar

class EditTaskDialog(
    private val activity: Activity,
    val task: TaskModel,
    val onUpdate: (TaskModel) -> Unit
) {
    fun show() {
        val dialog = Dialog(activity)
        dialog.setContentView(R.layout.dialog_edit_task)

        val title = dialog.findViewById<EditText>(R.id.etTitle)
        val desc = dialog.findViewById<EditText>(R.id.etDesc)
        val date = dialog.findViewById<TextView>(R.id.btnDate)
        val save = dialog.findViewById<Button>(R.id.btnUpdate)

        title.setText(task.title)
        desc.setText(task.description)
        date.text = task.dueDate

        date.setOnClickListener {
            val now = Calendar.getInstance()
            DatePickerDialog(
                activity,
                { _, y, m, d -> date.text = "$d/${m + 1}/$y" },
                now.get(Calendar.YEAR),
                now.get(Calendar.MONTH),
                now.get(Calendar.DAY_OF_MONTH)
            ).show()
        }

        save.setOnClickListener {
            task.title = title.text.toString()
            task.description = desc.text.toString()
            task.dueDate = date.text.toString()

            onUpdate(task)
            dialog.dismiss()
        }

        dialog.show()
    }
}
