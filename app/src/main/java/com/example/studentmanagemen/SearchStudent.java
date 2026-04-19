package com.example.studentmanagemen;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.EditText;
import android.widget.ListView;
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

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;

public class SearchStudent extends AppCompatActivity {

    EditText edName;
    TextView btnSearch;
    ListView listBySearch;

    ArrayList<HashMap<String,String>> arrayList = new ArrayList<>();
    HashMap<String,String> hashMap;

    MyAdapter myAdapter; // keep adapter reference

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_search_student);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        edName = findViewById(R.id.edName);
        btnSearch = findViewById(R.id.btnSearch);
        listBySearch = findViewById(R.id.listBySearch);

        myAdapter = new MyAdapter();
        listBySearch.setAdapter(myAdapter);

        btnSearch.setOnClickListener(view -> {
            String name = edName.getText().toString().trim();
            loadData(name);
        });
    }

    // ================= Adapter =================
    class MyAdapter extends BaseAdapter {

        @Override
        public int getCount() {
            return arrayList.size();
        }

        @Override
        public Object getItem(int i) {
            return arrayList.get(i);
        }

        @Override
        public long getItemId(int i) {
            return i;
        }

        @Override
        public View getView(int i, View view, ViewGroup viewGroup) {
            LayoutInflater inflater = getLayoutInflater();
            view = inflater.inflate(R.layout.item, viewGroup, false);

            TextView tvName = view.findViewById(R.id.tvName);
            TextView tvId = view.findViewById(R.id.tvId);
            TextView btnEdit = view.findViewById(R.id.btnEdit);
            TextView tvCG = view.findViewById(R.id.tvCG);

            HashMap<String,String> map = arrayList.get(i);

            String name = map.get("name");
            String s_id = map.get("s_id");
            String cgpa = map.get("cgpa");
            String age = map.get("age");

            // 🔥 Important: set values
            tvName.setText(name);
            tvId.setText(s_id);
            tvCG.setText(cgpa);

            btnEdit.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Intent intent = new Intent(SearchStudent.this, EditData.class);
                    intent.putExtra("name",name);
                    intent.putExtra("s_id",s_id);
                    intent.putExtra("cgpa",cgpa);
                    intent.putExtra("age",age);
                  //  intent.putExtra("id",id);

                    startActivity(intent);
                }
            });


            return view;
        }
    }

    // ================= API Call =================
    public void loadData(String name) {

        arrayList.clear(); // clear old data

        String url = "https://appdevprianto.xyz/search_data_api.php?name=" + name;

        RequestQueue requestQueue = Volley.newRequestQueue(SearchStudent.this);

        StringRequest stringRequest = new StringRequest(Request.Method.GET, url,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {

                        Log.d("API_RESPONSE", response);

                        try {
                            JSONArray jsonArray = new JSONArray(response);

                            for(int i = 0; i < jsonArray.length(); i++) {

                                JSONObject obj = jsonArray.getJSONObject(i);

                                hashMap = new HashMap<>();
                                hashMap.put("name", obj.getString("name"));
                                hashMap.put("s_id", obj.getString("s_id"));
                                hashMap.put("cgpa", obj.getString("cgpa"));
                                hashMap.put("age", obj.getString("age"));

                                arrayList.add(hashMap);
                            }

                            // refresh list
                            myAdapter.notifyDataSetChanged();

                        } catch (Exception e) {
                            Toast.makeText(SearchStudent.this, e.toString(), Toast.LENGTH_SHORT).show();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.d("API_ERROR", error.toString());
                    }
                });

        requestQueue.add(stringRequest);
    }
}