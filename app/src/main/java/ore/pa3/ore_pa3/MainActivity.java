package ore.pa3.ore_pa3;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import ore.pa3.ore_pa3.R;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Button btnMiUbicacion = findViewById(R.id.btnUbicacion);
        Button btnCiudades = findViewById(R.id.btnCiudades);
        btnMiUbicacion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, MapsActivity.class));
            }
        });
        btnCiudades.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, CitiesMapsActivity.class));
            }
        });
    }
    public void onLocateButtonClick(View view) {
        startActivity(new Intent(this, MapsActivity.class));
    }
}