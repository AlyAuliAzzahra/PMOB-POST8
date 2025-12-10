package com.alya.pmob_post8

data class TaskModel(
    var id: String = "",
    var title: String = "",
    var description: String = "",
    var dueDate: String = "",
    var isDone: Boolean = false
)
