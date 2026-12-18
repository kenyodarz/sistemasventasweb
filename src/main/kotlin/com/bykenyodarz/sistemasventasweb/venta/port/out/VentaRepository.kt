package com.bykenyodarz.sistemasventasweb.venta.port.out

import com.bykenyodarz.sistemasventasweb.venta.domain.Venta
import com.bykenyodarz.sistemasventasweb.shared.domain.GenericServiceAPI

interface VentaRepository : GenericServiceAPI<Venta, Int> {
    fun findMAxNumeroSerie(): Int
}
