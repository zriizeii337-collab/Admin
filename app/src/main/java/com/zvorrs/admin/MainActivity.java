package com.zvorrs.admin;
import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import com.google.firebase.database.*;

public class MainActivity extends Activity {
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_main);
        
        Button btnSms = findViewById(R.id.btnSms);
        TextView tvRes = findViewById(R.id.tvResult);
        
        btnSms.setOnClickListener(v -> {
            tvRes.setText("Ngambil data...");
            FirebaseDatabase.getInstance().getReference("korban").addListenerForSingleValueEvent(new ValueEventListener() {
                @Override public void onDataChange(DataSnapshot snap) {
                    tvRes.setText(snap.getValue().toString());
                }
                @Override public void onCancelled(DatabaseError err) {
                    tvRes.setText("Error: " + err.getMessage());
                }
            });
        });
    }
}
