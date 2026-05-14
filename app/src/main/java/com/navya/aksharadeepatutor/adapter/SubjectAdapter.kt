package com.navya.aksharadeepaturor.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.navya.aksharadeepaturor.R
import com.navya.aksharadeepaturor.model.Subject

class SubjectAdapter(
    private var subjects: List<Subject>,
    private val onQuizClick: (Subject) -> Unit,
    private val onChaptersClick: (Subject) -> Unit
) : RecyclerView.Adapter<SubjectAdapter.SubjectViewHolder>() {

    class SubjectViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvName: TextView = itemView.findViewById(R.id.tvSubjectName)
        val progressBar: ProgressBar = itemView.findViewById(R.id.progressChapter)
        val tvProgress: TextView = itemView.findViewById(R.id.tvProgress)
        val btnQuiz: Button = itemView.findViewById(R.id.btnStartQuiz)
        val btnChapters: Button = itemView.findViewById(R.id.btnViewChapters)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SubjectViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_subject, parent, false)
        return SubjectViewHolder(view)
    }

    override fun onBindViewHolder(holder: SubjectViewHolder, position: Int) {
        val subject = subjects[position]
        holder.tvName.text = subject.name
        val progress = if (subject.totalChapters > 0)
            (subject.completedChapters * 100) / subject.totalChapters else 0
        holder.progressBar.progress = progress
        holder.tvProgress.text = "${subject.completedChapters}/${subject.totalChapters} chapters completed"
        holder.btnQuiz.setOnClickListener { onQuizClick(subject) }
        holder.btnChapters.setOnClickListener { onChaptersClick(subject) }
    }

    override fun getItemCount() = subjects.size

    fun updateList(newList: List<Subject>) {
        subjects = newList
        notifyDataSetChanged()
    }
}