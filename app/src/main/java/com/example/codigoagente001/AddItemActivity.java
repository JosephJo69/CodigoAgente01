package com.example.codigoagente001;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.codigoagente001.db.DatabaseHelper;
import com.example.codigoagente001.db.ShoppingItem;
import com.google.android.material.textfield.TextInputEditText;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class AddItemActivity extends AppCompatActivity {
    private TextInputEditText etProductName;
    private AutoCompleteTextView spinnerStatus;
    private Button btnSelectDate, btnSave;
    private DatabaseHelper dbHelper;
    private Calendar calendar;
    private SimpleDateFormat dateFormat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_item);

        // Inicializar vistas
        etProductName = findViewById(R.id.etProductName);
        spinnerStatus = findViewById(R.id.spinnerStatus);
        btnSelectDate = findViewById(R.id.btnSelectDate);
        btnSave = findViewById(R.id.btnSave);

        // Inicializar base de datos
        dbHelper = new DatabaseHelper(this);

        // Configurar calendario
        calendar = Calendar.getInstance();
        dateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        updateDateButton();

        // Configurar spinner de estado
        String[] estados = new String[]{ShoppingItem.STATUS_PENDING, ShoppingItem.STATUS_BOUGHT};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_dropdown_item_1line, estados);
        spinnerStatus.setAdapter(adapter);
        spinnerStatus.setText(estados[0], false);

        // Configurar selector de fecha
        btnSelectDate.setOnClickListener(v -> showDatePicker());

        // Configurar botón guardar
        btnSave.setOnClickListener(v -> saveItem());

        // Configurar la barra superior para volver atrás
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Agregar Producto");
        }
    }

    private void showDatePicker() {
        new DatePickerDialog(this, (view, year, month, day) -> {
            calendar.set(Calendar.YEAR, year);
            calendar.set(Calendar.MONTH, month);
            calendar.set(Calendar.DAY_OF_MONTH, day);
            updateDateButton();
        }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH),
           calendar.get(Calendar.DAY_OF_MONTH)).show();
    }

    private void updateDateButton() {
        btnSelectDate.setText(dateFormat.format(calendar.getTime()));
    }

    private void saveItem() {
        String productName = etProductName.getText().toString().trim();
        String status = spinnerStatus.getText().toString();
        String date = dateFormat.format(calendar.getTime());

        if (productName.isEmpty()) {
            etProductName.setError("Por favor ingrese el nombre del producto");
            return;
        }

        ShoppingItem item = new ShoppingItem(productName, status, date);
        long result = dbHelper.insertItem(item);

        if (result != -1) {
            Toast.makeText(this, "Item guardado correctamente", Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, "Error al guardar el item", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}
