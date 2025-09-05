package com.example.codigoagente001;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.codigoagente001.db.DatabaseHelper;
import com.example.codigoagente001.db.ShoppingItem;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

public class ReportActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private DatabaseHelper dbHelper;
    private ShoppingListAdapter adapter;
    private AutoCompleteTextView spinnerStatus;
    private Button btnSelectDate;
    private Calendar calendar;
    private SimpleDateFormat dateFormat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report);

        // Inicializar vistas
        recyclerView = findViewById(R.id.recyclerViewReport);
        spinnerStatus = findViewById(R.id.spinnerStatusFilter);
        btnSelectDate = findViewById(R.id.btnSelectDateFilter);

        // Inicializar base de datos
        dbHelper = new DatabaseHelper(this);

        // Configurar RecyclerView
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ShoppingListAdapter(this, dbHelper.getAllItems());
        recyclerView.setAdapter(adapter);

        // Configurar calendario
        calendar = Calendar.getInstance();
        dateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        updateDateButton();

        // Configurar spinner de estado
        String[] estados = new String[]{"Todos", ShoppingItem.STATUS_PENDING, ShoppingItem.STATUS_BOUGHT};
        ArrayAdapter<String> statusAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_dropdown_item_1line, estados);
        spinnerStatus.setAdapter(statusAdapter);
        spinnerStatus.setText(estados[0], false);

        // Configurar listeners
        btnSelectDate.setOnClickListener(v -> showDatePicker());
        spinnerStatus.setOnItemClickListener((parent, view, position, id) -> applyFilters());
    }

    private void showDatePicker() {
        new DatePickerDialog(this, (view, year, month, day) -> {
            calendar.set(Calendar.YEAR, year);
            calendar.set(Calendar.MONTH, month);
            calendar.set(Calendar.DAY_OF_MONTH, day);
            updateDateButton();
            applyFilters();
        }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH),
           calendar.get(Calendar.DAY_OF_MONTH)).show();
    }

    private void updateDateButton() {
        btnSelectDate.setText(dateFormat.format(calendar.getTime()));
    }

    private void applyFilters() {
        String selectedStatus = spinnerStatus.getText().toString();
        String selectedDate = dateFormat.format(calendar.getTime());
        List<ShoppingItem> filteredItems;

        if ("Todos".equals(selectedStatus)) {
            filteredItems = dbHelper.getItemsByDate(selectedDate);
        } else {
            filteredItems = dbHelper.getItemsByStatusAndDate(selectedStatus, selectedDate);
        }

        adapter.updateItems(filteredItems);
    }
}
