package com.bykenyodarz.sistemasventasweb.venta.port.out

import com.bykenyodarz.sistemasventasweb.venta.domain.DetalleVenta
import com.bykenyodarz.sistemasventasweb.shared.domain.GenericServiceAPI

interface DetalleVentaRepository : GenericServiceAPI<DetalleVenta, Int>
