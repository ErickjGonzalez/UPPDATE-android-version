package com.example.uppdate.Principal

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager.widget.ViewPager
import com.example.uppdate.Carreras.Carrera
import com.example.uppdate.Carreras.CarreraAdapter
import com.example.uppdate.Carreras.CarreraResponse
import com.example.uppdate.Conocenos.ConocenosActivity
import com.example.uppdate.OfertaEdu.OfertaEduActivity
import com.example.uppdate.R
import com.example.uppdate.data.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import androidx.viewpager.widget.PagerAdapter
import android.widget.ImageView

class MainScreen : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: CarreraAdapter
    private val carreras = mutableListOf<Carrera>()
    private lateinit var sliderInstalaciones: ViewPager
    private lateinit var imageResources: List<Int>  // Lista de imágenes locales

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflamos el layout de contenido principal (no el layout base)
        return inflater.inflate(R.layout.activity_main, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)





        // Configuración del ViewPager para el carrusel de imágenes
        sliderInstalaciones = view.findViewById(R.id.sliderInstalaciones)

        // Lista de recursos de imágenes locales
        imageResources = listOf(
            R.drawable.instalacion1,
            R.drawable.instalacion2,
            R.drawable.instalacion3
        )

        // Establecer el adaptador para el ViewPager
        sliderInstalaciones.adapter = ImageSliderAdapter(imageResources)

        // Configuración del botón "Conócenos"
        val btnConocenos = view.findViewById<Button>(R.id.btnConocenos)
        btnConocenos.setOnClickListener {
            // Redirigir a la actividad ConocenosActivity
            val intent = Intent(requireContext(), ConocenosActivity::class.java)
            startActivity(intent)
        }

        // Configuración del botón "Oferta Educativa"
        val btnOfertaEducativa = view.findViewById<Button>(R.id.btnOfertaEducativa)
        btnOfertaEducativa.setOnClickListener {
            // Redirigir a la actividad OfertaEduActivity
            val intent = Intent(requireContext(), OfertaEduActivity::class.java)
            startActivity(intent)
        }

        // Configuración del botón "Becas"
        val btnBecas = view.findViewById<Button>(R.id.btnBecas)
        btnBecas.setOnClickListener {
            // Redirigir al navegador para abrir la URL
            val url = "https://www.upp.edu.mx/becas"
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            startActivity(intent)
        }

        // Configuración del botón "Test Vocacional"
        val btnTestVocacional = view.findViewById<Button>(R.id.btnTestVocacional)
        btnTestVocacional.setOnClickListener {
            // Redirigir al navegador para abrir la URL
            val url = "http://adistancia.upp.edu.mx/test/"
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            startActivity(intent)
        }
    }

    // Adaptador para el carrusel de imágenes locales
    inner class ImageSliderAdapter(private val images: List<Int>) : PagerAdapter() {

        override fun getCount(): Int {
            return images.size
        }

        override fun isViewFromObject(view: View, `object`: Any): Boolean {
            return view == `object` as ImageView
        }

        override fun instantiateItem(container: ViewGroup, position: Int): Any {
            val imageView = ImageView(requireContext())
            imageView.layoutParams = ViewPager.LayoutParams()
            imageView.scaleType = ImageView.ScaleType.CENTER_CROP

            // Cargar la imagen local usando setImageResource
            imageView.setImageResource(images[position])

            container.addView(imageView)
            return imageView
        }

        override fun destroyItem(container: ViewGroup, position: Int, `object`: Any) {
            container.removeView(`object` as ImageView)
        }
    }

    private fun cargarCarreras() {
        RetrofitClient.instance.getCarreras().enqueue(object : Callback<CarreraResponse> {
            override fun onResponse(call: Call<CarreraResponse>, response: Response<CarreraResponse>) {
                if (response.isSuccessful && response.body() != null) {
                    val lista = response.body()!!.carreras
                    carreras.clear()
                    carreras.addAll(lista.take(3)) // Solo las primeras 3 carreras
                    adapter.notifyDataSetChanged()
                } else {
                    Toast.makeText(requireContext(), "Error al obtener carreras", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<CarreraResponse>, t: Throwable) {
                Log.e("Retrofit", "Error: ${t.localizedMessage}", t)
                Toast.makeText(requireContext(), "Error de conexión: ${t.message}", Toast.LENGTH_LONG).show()
            }
        })
    }
}
