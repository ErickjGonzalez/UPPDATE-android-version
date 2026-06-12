package com.example.uppdate.Convocatorias

import android.content.Intent
import android.graphics.Bitmap
import android.graphics.Matrix
import android.graphics.pdf.PdfRenderer
import android.os.Bundle
import android.os.ParcelFileDescriptor
import android.view.GestureDetector
import android.view.MotionEvent
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import android.net.Uri
import android.view.ScaleGestureDetector
import android.view.View
import android.widget.ImageButton
import android.widget.ProgressBar
import androidx.appcompat.app.AppCompatActivity
import com.example.uppdate.BaseActivity
import com.example.uppdate.Carreras.CarrerasActivity
import com.example.uppdate.MainActivity
import com.example.uppdate.Perfil.ProfileActivity
import com.example.uppdate.R
import java.io.File
import java.io.FileNotFoundException
import java.io.IOException
import java.io.InputStream
import java.io.FileOutputStream

class PDFActivity : BaseActivity() {

    private lateinit var pdfImageView: ImageView
    private lateinit var btnShowPDF1: Button
    private lateinit var btnShowPDF2: Button
    private lateinit var btnOpenWeb: Button
    private lateinit var progressBar: ProgressBar

    private lateinit var scaleGestureDetector: ScaleGestureDetector
    private var scaleFactor = 1f
    private var currentPdfFile: File? = null
    private var pdfRenderer: PdfRenderer? = null



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_convok)

        pdfImageView = findViewById(R.id.pdfImageView)
        btnShowPDF1 = findViewById(R.id.btnShowPDF1)
        btnShowPDF2 = findViewById(R.id.btnShowPDF2)
        btnOpenWeb = findViewById(R.id.btnOpenWeb)
        progressBar = findViewById(R.id.progressBar)

        // Inicializamos el detector de gestos de escala
        scaleGestureDetector = ScaleGestureDetector(this, ScaleListener())

        // Botón para mostrar el PDF 1
        btnShowPDF1.setOnClickListener {
            loadPdf("licenciatura.pdf")
        }

        // Botón para mostrar el PDF 2
        btnShowPDF2.setOnClickListener {
            loadPdf("medico.pdf")
        }

        // Botón para abrir la página web
        btnOpenWeb.setOnClickListener {
            val browserIntent = Intent(Intent.ACTION_VIEW, Uri.parse("https://sii.upp.edu.mx/vista/aspirantes/vPreRegistro.php"))
            startActivity(browserIntent)
        }
        val navHome = findViewById<ImageButton>(R.id.nav_home)
        val navBook = findViewById<ImageButton>(R.id.nav_book)
        val navCalendar = findViewById<ImageButton>(R.id.nav_calendar)
        val btnChat = findViewById<ImageButton>(R.id.btn_chat)
        val btnNotif = findViewById<ImageButton>(R.id.btn_notif)
        val btnProfile = findViewById<ImageButton>(R.id.btn_profile)

        navHome.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }

        navBook.setOnClickListener {
            startActivity(Intent(this, CarrerasActivity::class.java))
        }

        navCalendar.setOnClickListener {
            Toast.makeText(this, "Ya estás en calendario", Toast.LENGTH_SHORT).show()
        }

        btnChat.setOnClickListener {
            val groupInviteLink = "https://chat.whatsapp.com/DUI18aSNSJBCA5U5GHNjwa?mode=ac_t"
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(groupInviteLink))
            startActivity(intent)        }

        btnNotif.setOnClickListener {
            Toast.makeText(this, "Ver notificaciones (aún no implementado)", Toast.LENGTH_SHORT).show()
        }

        btnProfile.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }


    }

    private fun loadPdf(pdfFileName: String) {
        progressBar.visibility = View.VISIBLE
        btnOpenWeb.visibility = View.GONE

        try {
            val assetManager = assets
            val inputStream: InputStream = assetManager.open(pdfFileName)
            val tempFile = File(cacheDir, pdfFileName)

            // Copiar el archivo PDF desde assets a cache
            val outputStream = FileOutputStream(tempFile)
            val buffer = ByteArray(1024)
            var length: Int
            while (inputStream.read(buffer).also { length = it } > 0) {
                outputStream.write(buffer, 0, length)
            }

            outputStream.flush()
            outputStream.close()
            inputStream.close()

            currentPdfFile = tempFile
            pdfRenderer = PdfRenderer(ParcelFileDescriptor.open(tempFile, ParcelFileDescriptor.MODE_READ_ONLY))

            showPdf()  // Mostrar la primera página

            btnOpenWeb.visibility = View.VISIBLE
        } catch (e: IOException) {
            Toast.makeText(this, "Error al cargar el PDF", Toast.LENGTH_SHORT).show()
        } finally {
            progressBar.visibility = View.GONE
        }
    }

    private fun showPdf() {
        // Asegúrate de que pdfRenderer no sea nulo
        pdfRenderer?.let {
            if (it.pageCount > 0) {
                val page = it.openPage(0)

                val screenWidth = resources.displayMetrics.widthPixels
                val screenHeight = resources.displayMetrics.heightPixels
                val bitmap = Bitmap.createBitmap(screenWidth, screenHeight, Bitmap.Config.ARGB_8888)

                // Renderizar la página en el bitmap
                page.render(bitmap, null, null, PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY)

                // Aplicar el zoom en la imagen renderizada
                val matrix = Matrix()
                matrix.postScale(scaleFactor, scaleFactor)

                // Escalar la imagen según el factor de zoom
                val scaledBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.width, bitmap.height, matrix, true)

                // Mostrar la imagen escalada
                pdfImageView.setImageBitmap(scaledBitmap)

                page.close()
            }
        }
    }

    // Escucha los gestos de zoom
    private inner class ScaleListener : ScaleGestureDetector.SimpleOnScaleGestureListener() {
        override fun onScale(detector: ScaleGestureDetector): Boolean {
            // Actualizamos el factor de escala con el valor detectado
            scaleFactor *= detector.scaleFactor

            // Limitar el zoom entre 1x y 5x
            scaleFactor = Math.max(1f, Math.min(scaleFactor, 5f))

            // Mostrar la página PDF con el nuevo factor de escala
            showPdf()

            return true
        }
    }

    override fun onTouchEvent(event: MotionEvent?): Boolean {
        event?.let {
            scaleGestureDetector.onTouchEvent(it)  // Asegura que el evento no es nulo
        }
        return super.onTouchEvent(event)
    }
}


