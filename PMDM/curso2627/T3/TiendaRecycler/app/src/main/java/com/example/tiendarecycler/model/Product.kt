package com.example.tiendarecycler.model

import java.io.Serializable

class Product(
    var id: Int, var title: String, var price: Double, var thumbnail: String
) : Serializable