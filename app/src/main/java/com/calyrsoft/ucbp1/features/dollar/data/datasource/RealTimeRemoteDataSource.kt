package com.calyrsoft.ucbp1.features.dollar.data.datasource

import com.calyrsoft.ucbp1.features.dollar.domain.model.DollarModel
import com.google.firebase.Firebase
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.ValueEventListener
import com.google.firebase.database.database
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow

class RealTimeRemoteDataSource {

    fun getDollarUpdates(): Flow<DollarModel> = callbackFlow {
        val ref = Firebase.database.getReference("dollar")
        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                // Intenta mapear por claves nuevas
                val officialBuy   = snapshot.child("official_buy").getValue(Double::class.java)
                    ?: snapshot.child("officialBuy").getValue(Double::class.java)
                val officialSell  = snapshot.child("official_sell").getValue(Double::class.java)
                    ?: snapshot.child("officialSell").getValue(Double::class.java)
                val parallelBuy   = snapshot.child("parallel_buy").getValue(Double::class.java)
                    ?: snapshot.child("parallelBuy").getValue(Double::class.java)
                val parallelSell  = snapshot.child("parallel_sell").getValue(Double::class.java)
                    ?: snapshot.child("parallelSell").getValue(Double::class.java)
                val timestamp     = snapshot.child("timestamp").getValue(Long::class.java)
                    ?: System.currentTimeMillis()

                trySend(
                    DollarModel(
                        officialBuy = officialBuy,
                        officialSell = officialSell,
                        parallelBuy = parallelBuy,
                        parallelSell = parallelSell,
                        timestamp = timestamp
                    )
                )
            }
            override fun onCancelled(error: DatabaseError) {
                close(error.toException())
            }
        }
        ref.addValueEventListener(listener)
        awaitClose { ref.removeEventListener(listener) }
    }
}