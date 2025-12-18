package com.example.smartshop.data

import com.google.firebase.firestore.DocumentChange
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ListenerRegistration
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.tasks.await

class ProductRepository(private val dao: ProductDao) {

    private val firestore: FirebaseFirestore = FirebaseFirestore.getInstance()
    private val col = firestore.collection("products")
    private var listener: ListenerRegistration? = null

    val products: Flow<List<Product>> = dao.getAll()

    suspend fun count(): Int = dao.count()

    // ---------- LOCAL + CLOUD CRUD ----------

    suspend fun addAndSync(product: Product) {
        val local = product.copy(updatedAt = System.currentTimeMillis())
        dao.insert(local)

        col.document(local.remoteId).set(
            mapOf(
                "name" to local.name,
                "quantity" to local.quantity,
                "price" to local.price,
                "updatedAt" to local.updatedAt
            )
        ).await()
    }

    suspend fun updateAndSync(product: Product) {
        val updated = product.copy(updatedAt = System.currentTimeMillis())
        dao.update(updated)

        col.document(updated.remoteId).set(
            mapOf(
                "name" to updated.name,
                "quantity" to updated.quantity,
                "price" to updated.price,
                "updatedAt" to updated.updatedAt
            )
        ).await()
    }

    suspend fun deleteAndSync(product: Product) {
        dao.delete(product)
        col.document(product.remoteId).delete().await()
    }

    // ---------- CLOUD → LOCAL realtime sync ----------

    fun startRealtimeSync() {
        if (listener != null) return

        listener = col.addSnapshotListener { snap, err ->
            if (err != null || snap == null) return@addSnapshotListener

            for (change in snap.documentChanges) {
                val doc = change.document
                val remoteId = doc.id

                val name = doc.getString("name") ?: continue
                val quantity = (doc.getLong("quantity") ?: 0L).toInt()
                val price = doc.getDouble("price") ?: 0.0
                val updatedAt = doc.getLong("updatedAt") ?: 0L

                SyncDispatcher.run {
                    when (change.type) {
                        DocumentChange.Type.ADDED,
                        DocumentChange.Type.MODIFIED -> {
                            val local = dao.getByRemoteId(remoteId)
                            if (local != null && local.updatedAt >= updatedAt) return@run

                            val toSave = if (local == null) {
                                Product(
                                    id = 0,
                                    name = name,
                                    quantity = quantity,
                                    price = price,
                                    imageResId = null,
                                    remoteId = remoteId,
                                    updatedAt = updatedAt
                                )
                            } else {
                                local.copy(
                                    name = name,
                                    quantity = quantity,
                                    price = price,
                                    updatedAt = updatedAt
                                )
                            }

                            if (local == null) dao.insert(toSave) else dao.update(toSave)
                        }

                        DocumentChange.Type.REMOVED -> {
                            dao.deleteByRemoteId(remoteId)
                        }
                    }
                }
            }
        }
    }

    fun stopRealtimeSync() {
        listener?.remove()
        listener = null
    }
}
