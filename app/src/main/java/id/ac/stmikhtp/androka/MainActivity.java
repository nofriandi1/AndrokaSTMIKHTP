package id.ac.stmikhtp.androka;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Menu 1 -> Profil Pegawai (Sallary Apps)
        findViewById(R.id.menu1).setOnClickListener(v ->
                startActivity(new Intent(this, ProfilPegawaiActivity.class)));

        int[] others = {R.id.menu2, R.id.menu3, R.id.menu4, R.id.menu5, R.id.menu6};
        String[] names = {"Jadwal", "Transkrip", "Pengaduan", "Ganti Password", "Keluar"};
        for (int i = 0; i < others.length; i++) {
            final String n = names[i];
            View v = findViewById(others[i]);
            v.setOnClickListener(x -> Toast.makeText(this, n, Toast.LENGTH_SHORT).show());
        }
    }
}
