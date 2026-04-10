package com.example.studentmanagemen;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;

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

public class UploadData extends AppCompatActivity {
    EditText edName, edSId, edCGPA, edAge;
    TextView btnAdd,btnCancel;
    ProgressBar progressBar;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_upload_data);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        edName = findViewById(R.id.edName);
        edSId = findViewById(R.id.edSId);
        edCGPA = findViewById(R.id.edCGPA);
        edAge = findViewById(R.id.edAge);
        btnAdd = findViewById(R.id.btnAdd);
        btnCancel  = findViewById(R.id.btnCancel);
        progressBar = findViewById(R.id.progressBar);




        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                progressBar.setVisibility(View.VISIBLE);
                String name = edName.getText().toString();
                String sid = edSId.getText().toString();
                String cgpa = edCGPA.getText().toString();
                String age = edAge.getText().toString();
                if (name.isEmpty()) {
                    edName.setError("Enter name");
                }
                if (sid.isEmpty()) {
                    edSId.setError("Enter student id");
                }
                if (cgpa.isEmpty()) {
                    edCGPA.setError("Enter cgpa");
                }
                if (age.isEmpty()) {
                    edAge.setError("Enter age");
                } else {
                    postDataUSingVolley(edName.getText().toString(), edSId.getText().toString(), edCGPA.getText().toString(), edAge.getText().toString());

                }
            }
        });

        btnCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                edName.setText("");
                edSId.setText("");
                edCGPA.setText("");
                edAge.setText("");
            }
        });

    }

    public void postDataUSingVolley(String name, String sid, String cgpa, String age) {
        String url = "https://appdevprianto.xyz/student.php";
        RequestQueue requestQueue = Volley.newRequestQueue(this);

        StringRequest stringRequest = new StringRequest(Request.Method.POST, url, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                progressBar.setVisibility(View.GONE);
                Log.d("ki",response);
                edName.setText("");
                edSId.setText("");
                edCGPA.setText("");
                edAge.setText("");
               // MainActivity main = new MainActivity();
               // main.change();
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                progressBar.setVisibility(View.GONE);
                Log.d("bal",error.toString());
        }


    }) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<String, String>();
                params.put("name", name);
                params.put("s_id", sid);
                params.put("cgpa", cgpa);
                params.put("age", age);

                return params;

            }
        };
        requestQueue.add(stringRequest);
    }
}
