package com.route.data.model.cart

import com.google.gson.JsonDeserializationContext
import com.google.gson.JsonDeserializer
import com.google.gson.JsonElement
import com.google.gson.annotations.SerializedName
import com.route.data.model.products.ProductDM
import java.lang.reflect.Type

data class CartResponseDM(
    @SerializedName("status") val status: String? = null,
    @SerializedName("message") val message: String? = null,
    @SerializedName("numOfCartItems") val numOfCartItems: Int? = null,
    @SerializedName("cartId") val cartId: String? = null,
    @SerializedName("data") val data: CartDataDM? = null
)

data class CartDataDM(
    @SerializedName("_id") val id: String? = null,
    @SerializedName("cartOwner") val cartOwner: String? = null,
    @SerializedName("products") val products: List<CartProductItemDM>? = null,
    @SerializedName("totalCartPrice") val totalCartPrice: Int? = null
)

data class CartProductItemDM(
    @SerializedName("count") val count: Int? = null,
    @SerializedName("_id") val id: String? = null,
    @SerializedName("product") val product: ProductDM? = null,
    @SerializedName("price") val price: Int? = null
)

class CartProductItemDeserializer : JsonDeserializer<CartProductItemDM> {
    override fun deserialize(
        json: JsonElement,
        typeOfT: Type,
        context: JsonDeserializationContext
    ): CartProductItemDM {
        val obj = json.asJsonObject
        val count = obj.get("count")?.asInt
        val id = obj.get("_id")?.asString
        val price = obj.get("price")?.asInt

        val productElement = obj.get("product")
        val product = if (productElement != null && productElement.isJsonObject) {
            context.deserialize<ProductDM>(productElement, ProductDM::class.java)
        } else {
            val productId = productElement?.asString
            ProductDM(id = productId)
        }

        return CartProductItemDM(count = count, id = id, product = product, price = price)
    }
}