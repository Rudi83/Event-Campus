package com.example.eventkampus.ui.adapter

import android.content.res.ColorStateList
import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.eventkampus.data.model.Ticket
import com.example.eventkampus.databinding.ItemTicketCardBinding

class TicketAdapter(
    private val onTicketClick: (Ticket) -> Unit
) : ListAdapter<Ticket, TicketAdapter.TicketViewHolder>(TicketDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TicketViewHolder {
        val binding = ItemTicketCardBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return TicketViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TicketViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class TicketViewHolder(
        private val binding: ItemTicketCardBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(ticket: Ticket) {
            binding.tvTicketId.text = "TIKET #${ticket.ticketId}"
            binding.tvTicketEventTitle.text = ticket.eventTitle
            binding.tvTicketParticipant.text =
                "${ticket.participantName} • ${ticket.participantNim}"
            binding.tvTicketDateTime.text = ticket.eventDateTime
            binding.tvTicketLocation.text = ticket.eventLocation

            // Strip + badge warna berdasarkan status
            val (strip, badgeBg, badgeText, label) = when (ticket.status) {
                "Disetujui" -> StatusStyle("#059669", "#ECFDF5", "#059669", "Disetujui ✓")
                "Ditolak"   -> StatusStyle("#DC2626", "#FEF2F2", "#DC2626", "Ditolak ✗")
                "Hadir"     -> StatusStyle("#1A56DB", "#EFF6FF", "#1A56DB", "Hadir")
                "Batal"     -> StatusStyle("#9CA3AF", "#F3F4F6", "#6B7280", "Batal")
                else        -> StatusStyle("#F59E0B", "#FFFBEB", "#D97706", "Menunggu")
            }
            binding.viewStatusStrip.setBackgroundColor(Color.parseColor(strip))
            binding.tvTicketStatus.backgroundTintList =
                ColorStateList.valueOf(Color.parseColor(badgeBg))
            binding.tvTicketStatus.setTextColor(Color.parseColor(badgeText))
            binding.tvTicketStatus.text = label

            binding.btnViewQr.setOnClickListener { onTicketClick(ticket) }
            binding.root.setOnClickListener { onTicketClick(ticket) }
        }
    }

    // Harus di luar inner class agar tidak melanggar aturan Kotlin
    private data class StatusStyle(
        val strip: String,
        val badgeBg: String,
        val badgeText: String,
        val label: String
    )

    class TicketDiffCallback : DiffUtil.ItemCallback<Ticket>() {
        override fun areItemsTheSame(oldItem: Ticket, newItem: Ticket) =
            oldItem.ticketId == newItem.ticketId
        override fun areContentsTheSame(oldItem: Ticket, newItem: Ticket) =
            oldItem == newItem
    }
}
