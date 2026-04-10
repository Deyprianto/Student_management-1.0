package com.example.studentmanagemen;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import java.util.HashMap;
import java.util.Map;

public class EditData extends AppCompatActivity {
    EditText upName, upID, upAge, upCGPA;
    TextView upBtn, btnCancle, deleteBtn;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_edit_data);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        upName = findViewById(R.id.upName);
        upID = findViewById(R.id.upID);
        upAge = findViewById(R.id.upAge);
        upCGPA = findViewById(R.id.upCGPA);
        upBtn = findViewById(R.id.upBtn);
        btnCancle = findViewById(R.id.btnCancle);
        deleteBtn = findViewById(R.id.deleteBtn);


        Intent intent = getIntent();
        String name = intent.getStringExtra("name");
        String s_id = intent.getStringExtra("s_id");
        String cgpa = intent.getStringExtra("cgpa");
        String age = intent.getStringExtra("age");
        String id = intent.getStringExtra("id");

        Log.d("DATA_CHECK", "ID = " + id);
        Log.d("DATA_CHECK", "NAME = " + name);
        Log.d("DATA_CHECK", "SID = " + s_id);


        upAge.setText(age != null ? age : "");
        upCGPA.setText(cgpa != null ? cgpa : "");
        upName.setText(name != null ? name : "");
        upID.setText(s_id != null ? s_id : "");

        upBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String name = upName.getText().toString();
                String s_id = upID.getText().toString();
                String cgpa = upCGPA.getText().toString();
                String age = upAge.getText().toString();


                updateData(name, s_id, cgpa, age, id);
                Toast.makeText(EditData.this, "Updated", Toast.LENGTH_SHORT).show();

            }
        });
        btnCancle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent myIntent = new Intent(EditData.this, MainActivity.class);
                startActivity(myIntent);
            }
        });

        deleteBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                deleteData(id);
                Toast.makeText(EditData.this, "Data Deleted for "+name, Toast.LENGTH_SHORT).show();
                Intent myIntent = new Intent(EditData.this, MainActivity.class);
                startActivity(myIntent);
            }
        });

    }

    private void updateData(String name, String s_id, String cgpa, String age, String id) {
        String url = "https://appdevprianto.xyz/update_data.php";
        RequestQueue requestQueue = Volley.newRequestQueue(EditData.this);

        StringRequest stringRequest = new StringRequest(Request.Method.POST, url, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                Log.d("janina", response);
                Intent intent = new Intent(EditData.this, MainActivity.class);
                startActivity(intent);
            }


        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Log.d("mg", error.toString());
            }
        }) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<String, String>();
                params.put("name", name);
                params.put("s_id", s_id);
                params.put("cgpa", cgpa);
                params.put("age", age);
                params.put("id", id);


                return params;

            }

        };
        requestQueue.add(stringRequest);

    }

    public void deleteData(String id) {
        RequestQueue requestQueue = Volley.newRequestQueue(EditData.this);
        String url = "https://appdevprianto.xyz/delete_api.php";

        StringRequest stringRequest = new StringRequest(Request.Method.POST, url, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {


            }

        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {

            }
        }){
            @Override
            protected Map<String, String> getParams() {
                Map<String,String> params = new HashMap<>();
                params.put("id",id);
                return params;
            }
        };

        requestQueue.add(stringRequest);
    }
}

