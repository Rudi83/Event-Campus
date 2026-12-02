package com.example.eventkampus.ui.adapter

import android.content.res.ColorStateList
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.eventkampus.R
import com.example.eventkampus.data.model.Event
import com.example.eventkampus.databinding.ItemEventCardBinding

class EventAdapter(
    private val onEventClick: (Event) -> Unit
) : ListAdapter<Event, EventAdapter.EventViewHolder>(EventDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EventViewHolder {
        val binding = ItemEventCardBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return EventViewHolder(binding)
    }

    override fun onBindViewHolder(holder: EventViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class EventViewHolder(
        private val binding: ItemEventCardBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(event: Event) {
            val context = binding.root.context

            binding.tvEventTitle.text = event.title
            binding.tvOrganizer.text = event.organizer
            binding.tvBannerSpeaker.text = context.getString(R.string.item_speaker_prefix, event.speaker)
            binding.tvCategoryBadge.text = event.category
            binding.tvEventDate.text = event.dateTime
            binding.tvEventLocation.text = if (event.isOnline) {
                context.getString(R.string.label_online_prefix, event.location)
            } else {
                event.location
            }

            // ── Banner gambar jika ada ────────────────────────────────────
            if (event.bannerUri.isNotBlank()) {
                try {
                    val uri = android.net.Uri.parse(event.bannerUri)
                    binding.ivEventBanner.setImageURI(null)
                    binding.ivEventBanner.setImageURI(uri)
                    if (binding.ivEventBanner.drawable != null) {
                        binding.ivEventBanner.visibility = android.view.View.VISIBLE
                    } else {
                        binding.ivEventBanner.visibility = android.view.View.GONE
                    }
                } catch (e: Exception) {
                    binding.ivEventBanner.visibility = android.view.View.GONE
                }
            } else {
                binding.ivEventBanner.visibility = android.view.View.GONE
            }

            // ── Color strip kiri berdasarkan kategori ──────────────────────
            val (stripColor, badgeBg, badgeText) = when (event.category.lowercase()) {
                "seminar"      -> Triple("#0D47A1", "#EEF4FF", "#0D47A1")
                "workshop"     -> Triple("#FF8F00", "#FFF3E0", "#E65100")
                "lomba"        -> Triple("#7C3AED", "#F5F3FF", "#6D28D9")
                "kepanitiaan"  -> Triple("#059669", "#ECFDF5", "#065F46")
                "webinar"      -> Triple("#0891B2", "#ECFEFF", "#155E75")
                "kuliah umum"  -> Triple("#DC2626", "#FEF2F2", "#991B1B")
                "pelatihan"    -> Triple("#D97706", "#FFFBEB", "#92400E")
                else           -> Triple("#64748B", "#F1F5F9", "#334155")
            }
            binding.viewCategoryStrip.setBackgroundColor(
                android.graphics.Color.parseColor(stripColor)
            )
            binding.tvCategoryBadge.backgroundTintList = ColorStateList.valueOf(
                android.graphics.Color.parseColor(badgeBg)
            )
            binding.tvCategoryBadge.setTextColor(android.graphics.Color.parseColor(badgeText))

            // ── Price badge ────────────────────────────────────────────────
            if (event.isFree) {
                binding.tvPriceBadge.text = "Gratis"
                binding.tvPriceBadge.backgroundTintList = ColorStateList.valueOf(
                    ContextCompat.getColor(context, R.color.badge_free_container)
                )
                binding.tvPriceBadge.setTextColor(
                    ContextCompat.getColor(context, R.color.badge_free)
                )
            } else {
                binding.tvPriceBadge.text = event.formattedPrice
                binding.tvPriceBadge.backgroundTintList = ColorStateList.valueOf(
                    ContextCompat.getColor(context, R.color.secondary_container)
                )
                binding.tvPriceBadge.setTextColor(
                    ContextCompat.getColor(context, R.color.secondary)
                )
            }

            // ── Quota bar ──────────────────────────────────────────────────
            val percentage = if (event.quota > 0) {
                ((event.registeredCount.toFloat() / event.quota) * 100).toInt()
            } else 0
            binding.pbQuota.progress = percentage
            // Warna bar kuota: merah jika hampir habis (< 20%), kuning jika < 50%
            val trackColor = when {
                event.remainingQuota == 0  -> "#DC2626"
                percentage >= 80           -> "#F59E0B"
                else                       -> stripColor
            }
            binding.pbQuota.progressTintList = ColorStateList.valueOf(
                android.graphics.Color.parseColor(trackColor)
            )
            binding.tvQuotaInfo.text = context.getString(R.string.item_quota_remaining, event.remainingQuota)

            binding.root.setOnClickListener { onEventClick(event) }
        }
    }

    class EventDiffCallback : DiffUtil.ItemCallback<Event>() {
        override fun areItemsTheSame(oldItem: Event, newItem: Event): Boolean = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Event, newItem: Event): Boolean = oldItem == newItem
    }
}