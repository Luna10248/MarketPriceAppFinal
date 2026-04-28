package com.example.marketpriceappfinal.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.marketpriceappfinal.data.ProductPrice
import com.example.marketpriceappfinal.data.ProductRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

enum class SortOrder {
    CHEAPEST_FIRST, MOST_EXPENSIVE_FIRST, A_TO_Z
}

class MainViewModel : ViewModel() {
    private val repository = ProductRepository()

    private val _allPrices = MutableStateFlow<List<ProductPrice>>(emptyList())
    
    private val _sortOrder = MutableStateFlow(SortOrder.CHEAPEST_FIRST)
    val sortOrder: StateFlow<SortOrder> = _sortOrder
    
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery
    
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading
    
    private val _selectedProduct = MutableStateFlow<ProductPrice?>(null)
    val selectedProduct: StateFlow<ProductPrice?> = _selectedProduct

    val uiState: StateFlow<List<ProductPrice>> = combine(
        _allPrices, _sortOrder, _searchQuery
    ) { prices, order, query ->
        var result = prices
        if (query.isNotBlank()) {
            result = result.filter { it.productName.contains(query, ignoreCase = true) }
        }
        
        when (order) {
            SortOrder.CHEAPEST_FIRST -> result.sortedBy { it.price }
            SortOrder.MOST_EXPENSIVE_FIRST -> result.sortedByDescending { it.price }
            SortOrder.A_TO_Z -> result.sortedBy { it.productName }
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    init {
        loadPrices()
    }

    fun loadPrices() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val prices = repository.getProductPrices()
                _allPrices.value = prices
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun setSortOrder(order: SortOrder) {
        _sortOrder.value = order
    }
    
    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun selectProduct(product: ProductPrice?) {
        _selectedProduct.value = product
    }

    fun addPrice(productPrice: ProductPrice, imageBytes: ByteArray?, imageExt: String = "jpg", onSuccess: () -> Unit) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                var finalUrl: String? = null
                if (imageBytes != null) {
                    finalUrl = repository.uploadImage(imageBytes, imageExt)
                }
                
                val priceWithImage = productPrice.copy(imageUrl = finalUrl)
                repository.addProductPrice(priceWithImage)
                loadPrices()
                onSuccess()
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun updatePrice(id: String, productPrice: ProductPrice, onSuccess: () -> Unit) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                repository.updateProductPrice(id, productPrice)
                loadPrices()
                onSuccess()
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun deletePrice(id: String) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                repository.deleteProductPrice(id)
                loadPrices()
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                _isLoading.value = false
            }
        }
    }
}
