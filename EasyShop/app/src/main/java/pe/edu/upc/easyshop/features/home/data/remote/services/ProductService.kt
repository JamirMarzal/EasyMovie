package pe.edu.upc.easyshop.features.home.data.remote.services

interface ProductService {

    @GET("products")
    suspend fun getAllProducts(): Response<List<Product>>

    @GET("products/{id}")
    suspend fun getProductById(@Path("id") id: Int): Response<Product>
}