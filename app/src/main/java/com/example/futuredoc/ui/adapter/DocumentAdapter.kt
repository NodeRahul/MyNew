package com.example.futuredoc.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.futuredoc.data.model.Document
import com.example.futuredoc.databinding.ItemDocumentBinding

class DocumentAdapter(
    private val onClick: (Document) -> Unit
) : RecyclerView.Adapter<DocumentAdapter.DocumentViewHolder>() {

    private val items = mutableListOf<Document>()

    fun submitList(newItems: List<Document>) {
        items.clear()
        items.addAll(newItems)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DocumentViewHolder {
        val binding = ItemDocumentBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return DocumentViewHolder(binding)
    }

    override fun onBindViewHolder(holder: DocumentViewHolder, position: Int) = holder.bind(items[position])
    override fun getItemCount(): Int = items.size

    inner class DocumentViewHolder(private val binding: ItemDocumentBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: Document) {
            binding.title.text = item.title
            binding.subtitle.text = item.sizeAndDate
            binding.summaryPreview.text = item.preview
            binding.root.setOnClickListener { onClick(item) }
        }
    }
}
