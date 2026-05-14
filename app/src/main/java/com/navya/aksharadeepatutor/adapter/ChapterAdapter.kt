package com.navya.aksharadeepaturor.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.navya.aksharadeepaturor.R
import com.navya.aksharadeepaturor.model.Chapter

class ChapterAdapter(
    private var chapters: List<Chapter>,
    private val onChapterChecked: (Chapter, Boolean) -> Unit
) : RecyclerView.Adapter<ChapterAdapter.ChapterViewHolder>() {

    class ChapterViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val cbChapter: CheckBox = itemView.findViewById(R.id.cbChapter)
        val tvName: TextView = itemView.findViewById(R.id.tvChapterName)
        val tvStatus: TextView = itemView.findViewById(R.id.tvChapterStatus)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ChapterViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_chapter, parent, false)
        return ChapterViewHolder(view)
    }

    override fun onBindViewHolder(holder: ChapterViewHolder, position: Int) {
        val chapter = chapters[position]
        holder.tvName.text = chapter.name
        holder.cbChapter.isChecked = chapter.isCompleted
        holder.tvStatus.text = if (chapter.isCompleted) "✅" else "⬜"

        holder.cbChapter.setOnCheckedChangeListener { _, isChecked ->
            holder.tvStatus.text = if (isChecked) "✅" else "⬜"
            onChapterChecked(chapter, isChecked)
        }
    }

    override fun getItemCount() = chapters.size

    fun updateList(newList: List<Chapter>) {
        chapters = newList
        notifyDataSetChanged()
    }
}