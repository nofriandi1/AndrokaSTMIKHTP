package id.ac.stmikhtp.androka;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class HasilActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hasil);
        if (getSupportActionBar() != null) getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        ((TextView) findViewById(R.id.tvNama)).setText(getIntent().getStringExtra("nama"));
        ((TextView) findViewById(R.id.tvAlamat)).setText(getIntent().getStringExtra("alamat"));
        ((TextView) findViewById(R.id.tvJk)).setText(getIntent().getStringExtra("jk"));
        ((TextView) findViewById(R.id.tvAgama)).setText(getIntent().getStringExtra("agama"));
        ((TextView) findViewById(R.id.tvUmur)).setText(String.valueOf(getIntent().getDoubleExtra("umur", 0)));
    }

    @Override
    public boolean onSupportNavigateUp() { finish(); return true; }
}
