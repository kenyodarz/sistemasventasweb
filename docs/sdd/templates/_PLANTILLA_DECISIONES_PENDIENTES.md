# PLANTILLA OBLIGATORIA: DECISIONES PENDIENTES (POLÍTICA DE NO-ASUNCIÓN)

> Copia este archivo para generar cada `DECISIONES_PENDIENTES.md`.  
> **Propósito:** Registrar formalmente las disyuntivas arquitectónicas, dependencias y dudas de negocio.  
> **Regla Inquebrantable:** Si una decisión está en `🔴 ABIERTA`, el agente **DEBE DETENERSE** y preguntar al usuario. Queda prohibido asumir silenciosamente.

---

```markdown
# Registro de Decisiones de Diseño y Política de No-Asunción

> **Semáforo:**  
> `🔴 ABIERTA`: Bloquea la fase actual o siguiente. Requiere decisión explícita del usuario antes de continuar.  
> `🟢 RESUELTA`: Decisión tomada y documentada con fecha y rationale.  
> `⚪ INFORMATIVA`: Nota arquitectónica o deuda técnica no bloqueante.

---

## Decisiones del Plan

| ID | Fecha | Pregunta / Disyuntiva Técnica | Opciones Evaluadas | Estado | Decisión / Rationale |
| :---: | :---: | :--- | :--- | :---: | :--- |
| **DP-01** | AAAA-MM-DD | <¿Cómo estructuramos X componente o contrato?> | **A:** Opción 1<br>**B:** Opción 2 | 🟢 RESUELTA | Se selecciona la opción A por simplicidad y alineación con la arquitectura. |
| **DP-02** | AAAA-MM-DD | <¿Manejo de errores o endpoint específico?> | **A:** Opción 1<br>**B:** Opción 2 | 🔴 ABIERTA | Requiere definición del usuario antes de ejecutar la Fase XX. |
```
