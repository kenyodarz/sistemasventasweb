package com.bykenyodarz.sistemasventasweb.venta.port.`in`

import com.bykenyodarz.sistemasventasweb.venta.domain.Venta
import com.bykenyodarz.sistemasventasweb.shared.domain.GenericServiceAPI

interface VentaServiceAPI : GenericServiceAPI<Venta, Int> {
    fun findMAxNumeroSerie(): Int
}
