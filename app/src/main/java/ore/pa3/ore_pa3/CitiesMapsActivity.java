package ore.pa3.ore_pa3;

import androidx.fragment.app.FragmentActivity;

import android.location.Location;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import ore.pa3.ore_pa3.R;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.Calendar;

public class CitiesMapsActivity extends FragmentActivity implements OnMapReadyCallback {

    private GoogleMap mMap;
    private ListView cityListView;
    private ArrayAdapter<String> adapter;
    private DatabaseReference databaseReference;
    private static final LatLng[] CITIES = {
            new LatLng(-12.046374, -77.042793),
            new LatLng(-16.398889, -71.535000),
            new LatLng(-13.531950, -71.967462),
            new LatLng(-12.065124, -75.204873),
            new LatLng(-3.749280, -73.250000),
            new LatLng(-6.771428, -79.838353),
            new LatLng(-8.115395, -79.026595),
            new LatLng(-9.529065, -77.528739),
            new LatLng(-15.840222, -70.021880),
            new LatLng(-14.832618, -74.943472),
            new LatLng(40.712776, -74.005974),
            new LatLng(51.507351, -0.127758),
            new LatLng(48.856613, 2.352222),
            new LatLng(35.689487, 139.691706),
            new LatLng(37.774929, -122.419418),
            new LatLng(-33.868820, 151.209296),
            new LatLng(-22.906847, -43.172897),
            new LatLng(-34.603722, -58.381592),
            new LatLng(55.755825, 37.617298),
            new LatLng(19.432608, -99.133209)
    };

    private static final String[] CITY_NAMES = {
            "Lima", "Arequipa", "Cusco", "Huancayo", "Iquitos", "Chiclayo", "Trujillo", "Huaraz",
            "Puno", "Nazca", "New York City", "London", "Paris", "Tokyo", "San Francisco",
            "Sydney", "Rio de Janeiro", "Buenos Aires", "Moscow", "Mexico City"
    };

    private static final LatLng WORK_LOCATION = new LatLng(-12.099959511695374, -77.01888354241248);
    private static final LatLng HOME_LOCATION = new LatLng(-12.07527001874545, -77.08735938361193);

    private boolean isWorkingHours() {
        Calendar now = Calendar.getInstance();
        int hour = now.get(Calendar.HOUR_OF_DAY);
        return (hour >= 8 && hour < 19);
    }

    private LatLng getCurrentLocation() {
        if (isWorkingHours()) {
            return WORK_LOCATION;
        } else {
            return HOME_LOCATION;
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cities_maps);
        databaseReference = FirebaseDatabase.getInstance().getReference();

        //databaseReference = FirebaseDatabase.getInstance().getReference();

        cityListView = findViewById(R.id.city_list);
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, CITY_NAMES);
        cityListView.setAdapter(adapter);

        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map);
        mapFragment.getMapAsync(this);
    }

    @Override
    public void onMapReady(GoogleMap googleMap) {
        mMap = googleMap;
        mMap.setMapType(GoogleMap.MAP_TYPE_SATELLITE);

        mMap.setOnMapClickListener(new GoogleMap.OnMapClickListener() {
            @Override
            public void onMapClick(LatLng latLng) {
                mMap.clear();
                MarkerOptions markerOptions = new MarkerOptions().position(latLng)
                        .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_BLUE));
                mMap.addMarker(markerOptions);

                LatLng currentLocation = getCurrentLocation();
                float[] results = new float[1];
                Location.distanceBetween(currentLocation.latitude, currentLocation.longitude,
                        latLng.latitude, latLng.longitude, results);
                float distanceInMeters = results[0];

                String message = "Ricardo ha calculado que la distancia es: " + distanceInMeters + " metros";
                Toast.makeText(getApplicationContext(), message, Toast.LENGTH_LONG).show();
                saveDistanceToFirebase(distanceInMeters);
            }
        });

        cityListView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                LatLng selectedCity = CITIES[position];
                mMap.clear();
                mMap.addMarker(new MarkerOptions().position(selectedCity));
                mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(selectedCity, 17));
            }
        });
    }
    private void saveDistanceToFirebase(float distance) {
        DatabaseReference distancesRef = databaseReference.child("Distancias");
        distancesRef.push().setValue(distance);
    }



}