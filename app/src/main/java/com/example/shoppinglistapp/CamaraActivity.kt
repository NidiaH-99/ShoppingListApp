package com.example.shoppinglistapp

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.provider.MediaStore
import android.widget.Button
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class CamaraActivity : AppCompatActivity() {

    private lateinit var btnOpenCamera: Button
    private lateinit var btnBackToMenu: Button

    private val cameraLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == Activity.RESULT_OK) {

            Toast.makeText(this, "Foto tomada exitosamente", Toast.LENGTH_SHORT).show()
        }
    }


    private val galleryLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val imageUri = result.data?.data

            Toast.makeText(this, "Imagen seleccionada: $imageUri", Toast.LENGTH_SHORT).show()
        }
    }



    private val requestCameraPermissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted: Boolean ->
            if (isGranted) {
                // Permiso concedido, abrimos la cámara.
                openCamera()
            } else {
                Toast.makeText(this, "Permiso de cámara denegado.", Toast.LENGTH_LONG).show()
            }
        }


    private val requestGalleryPermissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted: Boolean ->
            if (isGranted) {

                openGallery()
            } else {
                Toast.makeText(this, "Permiso de galería denegado.", Toast.LENGTH_LONG).show()
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_camara)

        btnOpenCamera = findViewById(R.id.btnOpenCamera)
        btnBackToMenu = findViewById(R.id.btnBackToMenu)


        btnOpenCamera.setOnClickListener {
            showImagePickerDialog()
        }

        btnBackToMenu.setOnClickListener {
            val intent = Intent(this, MenuActivity::class.java)
            startActivity(intent)
            finish()
        }
    }


    private fun showImagePickerDialog() {
        val options = arrayOf<CharSequence>("Tomar Foto", "Elegir de la Galería", "Cancelar")
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Elige una foto del recibo")
        builder.setItems(options) { dialog, item ->
            when {
                options[item] == "Tomar Foto" -> {
                    checkCameraPermissionAndOpenCamera()
                }
                options[item] == "Elegir de la Galería" -> {
                    checkGalleryPermissionAndOpenGallery()
                }
                options[item] == "Cancelar" -> {
                    dialog.dismiss()
                }
            }
        }
        builder.show()
    }

    /**
     * Verifica el permiso de la cámara y la abre si está concedido. Si no, lo solicita.
     */
    private fun checkCameraPermissionAndOpenCamera() {
        when {
            ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.CAMERA
            ) == PackageManager.PERMISSION_GRANTED -> {
                openCamera()
            }
            else -> {
                requestCameraPermissionLauncher.launch(Manifest.permission.CAMERA)
            }
        }
    }

    private fun checkGalleryPermissionAndOpenGallery() {

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            when {
                ContextCompat.checkSelfPermission(
                    this,
                    Manifest.permission.READ_MEDIA_IMAGES
                ) == PackageManager.PERMISSION_GRANTED -> {
                    openGallery()
                }
                else -> {
                    requestGalleryPermissionLauncher.launch(Manifest.permission.READ_MEDIA_IMAGES)
                }
            }
        } else {

            openGallery()
        }
    }


    private fun openCamera() {
        val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
        cameraLauncher.launch(intent)
    }


    private fun openGallery() {
        val intent = Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
        galleryLauncher.launch(intent)
    }
}
