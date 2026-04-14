package com.example.shared_preferences

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.shared_preferences.databinding.ItemNoteBinding

class NoteAdapter(private  val noteList: List<Note>): RecyclerView.Adapter<NoteAdapter.NoteViewHolder>() {
    inner class NoteViewHolder(val binding: ItemNoteBinding): RecyclerView. ViewHolder(binding.root){

    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): NoteAdapter.NoteViewHolder {
        val binding = ItemNoteBinding.inflate(LayoutInflater.from(parent.context) ,parent,
            false)

        return NoteViewHolder(binding)
    }

    override fun onBindViewHolder(holder: NoteAdapter.NoteViewHolder, position: Int) {
        holder.binding.textItemNote.text = noteList[position].text

    }

    override fun getItemCount(): Int = noteList.size
}