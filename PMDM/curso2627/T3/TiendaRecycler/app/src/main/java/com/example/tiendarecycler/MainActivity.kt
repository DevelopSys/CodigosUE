package com.example.tiendarecycler

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.tiendarecycler.adapter.ProductAdapter
import com.example.tiendarecycler.databinding.ActivityMainBinding
import com.example.tiendarecycler.model.Product

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var productAdapter: ProductAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        instances()
        initGUI()


    }

    private fun initGUI() {
        setSupportActionBar(binding.toobar)
        supportActionBar?.title = "Mi aplicacion"
        binding.recyclerProductos.adapter = productAdapter
        if (resources.configuration.orientation == 1) {

            binding.recyclerProductos.layoutManager =
                LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)
        } else {
            binding.recyclerProductos.layoutManager =
                GridLayoutManager(this, 2, LinearLayoutManager.VERTICAL, false)
        }
        // LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)
        //  GridLayoutManager(this, 2, LinearLayoutManager.VERTICAL, false)


    }

    private fun instances() {
        val list = arrayListOf(
            Product(
                1,
                "Camiseta",
                10.50,
                "https://minimalismbrand.com/cdn/shop/files/imagen-principal-camiseta-agodon-organico-lisa-color-azul_08d659b8-3652-4d85-b4d4-dae64bbba078_2048x.jpg?v=1735204881"
            ),
            Product(
                2,
                "Pantalones",
                20.50,
                "https://mildot.es/media/catalog/product/cache/5d46ef6326a5b79663c483f700f5154c/p/a/pantalones_hart_terral_t_verdes_1_.jpg"
            ),
            Product(
                3,
                "Vaqueros",
                30.50,
                "https://media.brightyandco.com/product/vaqueros-cintura-vuelta-azul-denim.jpeg?width=1200"
            ),
            Product(
                1,
                "Camiseta",
                10.50,
                "https://minimalismbrand.com/cdn/shop/files/imagen-principal-camiseta-agodon-organico-lisa-color-azul_08d659b8-3652-4d85-b4d4-dae64bbba078_2048x.jpg?v=1735204881"
            ),
            Product(
                4,
                "Pantalones2",
                20.50,
                "https://mildot.es/media/catalog/product/cache/5d46ef6326a5b79663c483f700f5154c/p/a/pantalones_hart_terral_t_verdes_1_.jpg"
            ),
            Product(
                6,
                "Vaqueros2",
                30.50,
                "https://media.brightyandco.com/product/vaqueros-cintura-vuelta-azul-denim.jpeg?width=1200"
            ),
            Product(
                5,
                "Pantalones3",
                20.50,
                "https://mildot.es/media/catalog/product/cache/5d46ef6326a5b79663c483f700f5154c/p/a/pantalones_hart_terral_t_verdes_1_.jpg"
            )

        )
        productAdapter = ProductAdapter(list, this)
    }

    /*
    PROCESO DE CREAR UN RECYCLER

    UI + Adapter

        1. Crea un XML con el aspecto de la fila
        2. Crea una clase adapter
	        2.1 : RecyclerView.Adapter<>
	        2.2 : Crea una clase anidada : ViewHolder
	        2.3 : Sobreescribir metodos
	        2.4 : Por constructor los elementos que necesites
        3. Juntar el adapter + recycler
        4. Como internamente el recycler renderiza los datos

     */
}