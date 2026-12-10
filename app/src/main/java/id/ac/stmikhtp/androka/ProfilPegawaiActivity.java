package id.ac.stmikhtp.androka;

import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class ProfilPegawaiActivity extends AppCompatActivity {
    private EditText etNama, etAlamat, etUmur;
    private RadioGroup rgJk;
    private Spinner spAgama;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profil_pegawai);
        if (getSupportActionBar() != null) getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        etNama = findViewById(R.id.etNama);
        etAlamat = findViewById(R.id.etAlamat);
        etUmur = findViewById(R.id.etUmur);
        rgJk = findViewById(R.id.rgJk);
        spAgama = findViewById(R.id.spAgama);

        String[] agama = {"Islam", "Kristen", "Katolik", "Hindu", "Buddha", "Konghucu"};
        spAgama.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, agama));

        findViewById(R.id.btnSimpan).setOnClickListener(v -> simpan());
    }

    private void simpan() {
        String nama = etNama.getText().toString().trim();
        String alamat = etAlamat.getText().toString().trim();
        String umurStr = etUmur.getText().toString().trim();
        int jkId = rgJk.getCheckedRadioButtonId();

        if (nama.isEmpty() || alamat.isEmpty() || umurStr.isEmpty() || jkId == -1) {
            Toast.makeText(this, "Lengkapi semua data", Toast.LENGTH_SHORT).show();
            return;
        }
        double umur = Double.parseDouble(umurStr);
        String jk = ((RadioButton) findViewById(jkId)).getText().toString();

        Intent i = new Intent(this, HasilActivity.class);
        i.putExtra("nama", nama);
        i.putExtra("alamat", alamat);
        i.putExtra("jk", jk);
        i.putExtra("agama", spAgama.getSelectedItem().toString());
        i.putExtra("umur", umur);
        startActivity(i);
    }

    @Override
    public boolean onSupportNavigateUp() { finish(); return true; }
}
