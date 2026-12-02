package com.example.eventkampus.ui.manage

import android.app.Activity
import android.content.Intent
import android.graphics.Bitmap
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.FileProvider
import com.example.eventkampus.databinding.ActivityCropImageBinding
import java.io.File
import java.io.FileOutputStream

class CropImageActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCropImageBinding

    companion object {
        const val EXTRA_SOURCE_URI = "extra_source_uri"
        const val RESULT_CROPPED_URI = "result_cropped_uri"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCropImageBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val uriString = intent.getStringExtra(EXTRA_SOURCE_URI)
        if (uriString == null) {
            setResult(Activity.RESULT_CANCELED)
            finish()
            return
        }

        loadImage(Uri.parse(uriString))
        setupButtons()
    }

    private fun loadImage(uri: Uri) {
        try {
            @Suppress("DEPRECATION")
            val bitmap = MediaStore.Images.Media.getBitmap(contentResolver, uri)
            binding.cropView.setBitmap(bitmap)
        } catch (e: Exception) {
            Toast.makeText(this, "Gagal memuat gambar.", Toast.LENGTH_SHORT).show()
            setResult(Activity.RESULT_CANCELED)
            finish()
        }
    }

    private fun setupButtons() {
        binding.toolbarCrop.setNavigationOnClickListener {
            setResult(Activity.RESULT_CANCELED)
            finish()
        }

        binding.btnCropCancel.setOnClickListener {
            setResult(Activity.RESULT_CANCELED)
            finish()
        }

        binding.btnCropDone.setOnClickListener {
            performCrop()
        }
    }

    private fun performCrop() {
        binding.btnCropDone.isEnabled = false
        binding.btnCropDone.text = "Memproses…"

        val cropped = binding.cropView.getCroppedBitmap()
        if (cropped == null) {
            Toast.makeText(this, "Gagal memotong gambar.", Toast.LENGTH_SHORT).show()
            binding.btnCropDone.isEnabled = true
            binding.btnCropDone.text = "Gunakan"
            return
        }

        try {
            // Simpan ke file cache
            val cropDir = File(cacheDir, "banner_crops").apply { mkdirs() }
            val cropFile = File(cropDir, "banner_${System.currentTimeMillis()}.jpg")
            FileOutputStream(cropFile).use { out ->
                cropped.compress(Bitmap.CompressFormat.JPEG, 90, out)
            }
            cropped.recycle()

            val resultUri = FileProvider.getUriForFile(
                this, "${packageName}.fileprovider", cropFile
            )
            // Beri read permission ke pemanggil
            grantUriPermission(packageName, resultUri, Intent.FLAG_GRANT_READ_URI_PERMISSION)

            val resultIntent = Intent().apply {
                putExtra(RESULT_CROPPED_URI, resultUri.toString())
            }
            setResult(Activity.RESULT_OK, resultIntent)
            finish()
        } catch (e: Exception) {
            Toast.makeText(this, "Gagal menyimpan hasil crop.", Toast.LENGTH_SHORT).show()
            binding.btnCropDone.isEnabled = true
            binding.btnCropDone.text = "Gunakan"
        }
    }
}
