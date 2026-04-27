package com.example.marketpriceappfinal.data

import io.github.jan.supabase.postgrest.postgrest
import io.github.jan.supabase.storage.storage
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.util.UUID

class ProductRepository {

    private val postgrest = SupabaseClient.client.postgrest
    private val storage = SupabaseClient.client.storage

    suspend fun getProductPrices(): List<ProductPrice> {
        return withContext(Dispatchers.IO) {
            postgrest["comparatif_prix"]
                .select()
                .decodeList<ProductPrice>()
        }
    }

    suspend fun addProductPrice(productPrice: ProductPrice) {
        withContext(Dispatchers.IO) {
            postgrest["comparatif_prix"].insert(productPrice)
        }
    }

    suspend fun updateProductPrice(id: String, productPrice: ProductPrice) {
        withContext(Dispatchers.IO) {
            postgrest["comparatif_prix"].update(productPrice) {
                filter {
                    ProductPrice::id eq id
                }
            }
        }
    }

    suspend fun deleteProductPrice(id: String) {
        withContext(Dispatchers.IO) {
            postgrest["comparatif_prix"].delete {
                filter {
                    ProductPrice::id eq id
                }
            }
        }
    }

    suspend fun uploadImage(bytes: ByteArray, extension: String = "jpg"): String {
        return withContext(Dispatchers.IO) {
            val fileName = "${UUID.randomUUID()}.$extension"
            val bucket = storage["product-images"]
            bucket.upload(fileName, bytes)
            bucket.publicUrl(fileName)
        }
    }
}
