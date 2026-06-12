package com.example.uppdate.Perfil

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.uppdate.BaseActivity
import com.example.uppdate.R
import com.example.uppdate.data.RetrofitClient
import okhttp3.ResponseBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class CuentaActivity : BaseActivity() {

    private lateinit var etName: EditText
    private lateinit var etEmail: EditText
    private lateinit var etPhone: EditText
    private lateinit var etBirthdate: EditText
    private lateinit var etMunicipio: EditText
    private lateinit var etLenguaIndigena: EditText
    private lateinit var cbDiscapacidadVisual: CheckBox
    private lateinit var cbDiscapacidadAuditiva: CheckBox
    private lateinit var cbDiscapacidadMotriz: CheckBox
    private lateinit var cbDiscapacidadOtra: CheckBox
    private lateinit var etDiscapacidadOtraTexto: EditText
    private lateinit var btnSave: Button
    private lateinit var btnEdit: Button // Botón de Editar

    private var isEditable = false // Variable para saber si está en modo edición

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cuenta)

        // Inicializar los campos
        etName = findViewById(R.id.et_name)
        etEmail = findViewById(R.id.et_email)
        etPhone = findViewById(R.id.et_phone)
        etBirthdate = findViewById(R.id.et_birthdate)
        etMunicipio = findViewById(R.id.et_municipio)
        etLenguaIndigena = findViewById(R.id.et_lengua_indigena)
        cbDiscapacidadVisual = findViewById(R.id.cb_discapacidad_visual)
        cbDiscapacidadAuditiva = findViewById(R.id.cb_discapacidad_auditiva)
        cbDiscapacidadMotriz = findViewById(R.id.cb_discapacidad_motriz)
        cbDiscapacidadOtra = findViewById(R.id.cb_discapacidad_otra)
        etDiscapacidadOtraTexto = findViewById(R.id.et_discapacidad_otra_texto)
        btnSave = findViewById(R.id.btn_save)
        btnEdit = findViewById(R.id.btn_edit) // Inicializar el botón de editar

        // Cargar los datos del usuario
        loadUserData()

        // Habilitar/deshabilitar campos al presionar el botón de editar
        btnEdit.setOnClickListener {
            toggleEditableFields()
        }

        // Guardar los cambios cuando se presiona el botón de guardar
        btnSave.setOnClickListener {
            saveUserData()
        }
    }

    private fun loadUserData() {
        // Obtener el ID del usuario desde SharedPreferences
        val userId = getSharedPreferences("UserData", MODE_PRIVATE).getString("userId", "")?.toIntOrNull()

        if (userId != null) {
            RetrofitClient.instance.getUserData(userId).enqueue(object : Callback<UserApiResponse> {
                override fun onResponse(call: Call<UserApiResponse>, response: Response<UserApiResponse>) {
                    if (response.isSuccessful) {
                        val user = response.body()?.aspirante // Aquí es donde accedes a `aspirante`
                        if (user != null) {
                            Log.d("CuentaActivity", "Usuario cargado: $user")

                            // Conversión de Int a Boolean


                            // Mostrar los datos del aspirante en los campos correspondientes
                            etName.setText(user.nombreCompleto ?: "")
                            etEmail.setText(user.correo ?: "")
                            etPhone.setText(user.telefono?: "")
                            etBirthdate.setText(user.fechaNacimiento ?: "")
                            etMunicipio.setText(user.municipio ?: "")
                            etLenguaIndigena.setText(user.lengua_indigena ?: "")

                            // Asegurarse de comparar correctamente los valores booleanos
                            cbDiscapacidadVisual.isChecked = user.discapacidad_visual
                            cbDiscapacidadAuditiva.isChecked = user.discapacidad_auditiva
                            cbDiscapacidadMotriz.isChecked = user.discapacidad_motriz
                            cbDiscapacidadOtra.isChecked = user.discapacidad_otra


                            etDiscapacidadOtraTexto.setText(user.discapacidad_otra_texto ?: "")
                        }
                    } else {
                        Log.e("CuentaActivity", "Error al cargar los datos: ${response.message()}")
                        Toast.makeText(this@CuentaActivity, "Error al cargar los datos", Toast.LENGTH_SHORT).show()
                    }
                }

                override fun onFailure(call: Call<UserApiResponse>, t: Throwable) {
                    Log.e("CuentaActivity", "Error de conexión: ${t.message}")
                    Toast.makeText(this@CuentaActivity, "Error de conexión: ${t.message}", Toast.LENGTH_SHORT).show()
                }
            })
        } else {
            Toast.makeText(this, "ID de usuario no encontrado", Toast.LENGTH_SHORT).show()
        }
    }

    private fun toggleEditableFields() {
        isEditable = !isEditable

        // Hacer los campos editables o no, según el estado
        etName.isEnabled = isEditable
        etEmail.isEnabled = isEditable
        etPhone.isEnabled = isEditable
        etBirthdate.isEnabled = isEditable
        etMunicipio.isEnabled = isEditable
        etLenguaIndigena.isEnabled = isEditable
        cbDiscapacidadVisual.isEnabled = isEditable
        cbDiscapacidadAuditiva.isEnabled = isEditable
        cbDiscapacidadMotriz.isEnabled = isEditable
        cbDiscapacidadOtra.isEnabled = isEditable
        etDiscapacidadOtraTexto.isEnabled = isEditable

        // Cambiar el texto del botón de editar
        if (isEditable) {
            btnEdit.text = "Cancelar Edición"
            btnSave.visibility = View.VISIBLE
        } else {
            btnEdit.text = "Editar"
            btnSave.visibility = View.GONE
        }
    }

    private fun saveUserData() {
        // Recoger los datos de los campos
        val nombre = etName.text.toString()
        val correo = etEmail.text.toString()
        val telefono = etPhone.text.toString()
        val fechaNacimiento = etBirthdate.text.toString()
        val municipio = etMunicipio.text.toString()
        val lenguaIndigena = etLenguaIndigena.text.toString()
        val discapacidadVisual = cbDiscapacidadVisual.isChecked
        val discapacidadAuditiva = cbDiscapacidadAuditiva.isChecked
        val discapacidadMotriz = cbDiscapacidadMotriz.isChecked
        val discapacidadOtra = cbDiscapacidadOtra.isChecked
        val discapacidadOtraTexto = etDiscapacidadOtraTexto.text.toString()

        // Llamada a la API para actualizar los datos del usuario
        updateUserData(
            nombre,
            correo,
            telefono,
            fechaNacimiento,
            municipio,
            lenguaIndigena,
            discapacidadVisual,
            discapacidadAuditiva,
            discapacidadMotriz,
            discapacidadOtra,
            discapacidadOtraTexto
        )
    }

    private fun updateUserData(
        nombre: String, correo: String, telefono: String, fechaNacimiento: String,
        municipio: String, lenguaIndigena: String, discapacidadVisual: Boolean,
        discapacidadAuditiva: Boolean, discapacidadMotriz: Boolean, discapacidadOtra: Boolean,
        discapacidadOtraTexto: String
    ) {
        val updatedUser = UpdateUserRequest(
            nombre_completo = nombre,
            correo = correo,
            telefono = telefono,
            fecha_nacimiento = fechaNacimiento,
            municipio = municipio,
            lengua_indigena = lenguaIndigena,
            discapacidad_visual = if (discapacidadVisual) 1 else 0,
            discapacidad_auditiva = if (discapacidadAuditiva) 1 else 0,
            discapacidad_motriz = if (discapacidadMotriz) 1 else 0,
            discapacidad_otra = if (discapacidadOtra) 1 else 0,
            discapacidad_otra_texto = discapacidadOtraTexto
        )

        // Obtener el ID del usuario desde SharedPreferences
        val userId = getSharedPreferences("UserData", MODE_PRIVATE).getString("userId", "") ?: ""
        val userIdInt = userId.toIntOrNull()

        if (userIdInt != null) {
            RetrofitClient.instance.updateUser(userIdInt, updatedUser)
                .enqueue(object : Callback<ResponseBody> {
                    override fun onResponse(
                        call: Call<ResponseBody>,
                        response: Response<ResponseBody>
                    ) {
                        if (response.isSuccessful) {
                            Toast.makeText(this@CuentaActivity, "Datos actualizados correctamente", Toast.LENGTH_SHORT).show()
                        } else {
                            Log.e("CuentaActivity", "Error al actualizar los datos: ${response.message()}")
                            Toast.makeText(this@CuentaActivity, "Error al actualizar los datos", Toast.LENGTH_SHORT).show()
                        }
                    }

                    override fun onFailure(call: Call<ResponseBody>, t: Throwable) {
                        Log.e("CuentaActivity", "Error de conexión: ${t.message}")
                        Toast.makeText(this@CuentaActivity, "Error de conexión: ${t.message}", Toast.LENGTH_SHORT).show()
                    }
                })
        } else {
            Toast.makeText(this, "ID de usuario no válido", Toast.LENGTH_SHORT).show()
        }
    }
}
