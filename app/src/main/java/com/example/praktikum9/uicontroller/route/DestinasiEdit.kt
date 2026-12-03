package com.example.praktikum9.uicontroller.route

import com.example.praktikum9.R

object DestinasiEdit: DestinasiNavigasi {
    override val route = "detail_siswa"

    override val titleRes = R.string.edit_siswa

    const val itemIdArg = "idSiswa"

    val routeWithArgs = "$route/{$itemIdArg}"
}