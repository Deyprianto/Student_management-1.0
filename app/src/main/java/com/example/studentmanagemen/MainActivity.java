package com.example.studentmanagemen;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.ProgressBar;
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
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;

import java.util.ArrayList;
import java.util.HashMap;

public class MainActivity extends AppCompatActivity {
    TextView btnAdd,studentNumber;
    ListView listView;
    HashMap<String,String> hashMap;
    ArrayList<HashMap<String,String>> arrayList = new ArrayList<>();
    MyAdapter myAdapter;
    ProgressBar progressBar;
   // EditText edSearch;
    public int size = 0;
    TextView btnSearch;




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        btnAdd = findViewById(R.id.btnAdd);
        listView = findViewById(R.id.listView);
        progressBar = findViewById(R.id.progressBar);
        studentNumber = findViewById(R.id.studentNumber);
        btnSearch = findViewById(R.id.btnSearch);

         myAdapter = new MyAdapter();
        listView.setAdapter(myAdapter);



        readData();

       // studentNumber.setText(String.valueOf(size));
        btnSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent myIntent = new Intent(MainActivity.this, SearchStudent.class);
                startActivity(myIntent);
            }
        });


        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this, UploadData.class);
                startActivity(intent);
            }
        });
            }
    class MyAdapter extends BaseAdapter {


        @Override
        public int getCount() {
            return arrayList.size();
        }

        @Override
        public Object getItem(int i) {
            return null;
        }

        @Override
        public long getItemId(int i) {
            return 0;
        }

        @Override
        public View getView(int i, View view, ViewGroup viewGroup) {

            if(view == null ) {
                LayoutInflater inflater = getLayoutInflater();
                view = inflater.inflate(R.layout.item, viewGroup,false);
            }

            TextView tvName = view.findViewById(R.id.tvName);
            TextView tvId = view.findViewById(R.id.tvId);
            TextView btnEdit = view.findViewById(R.id.btnEdit);
            TextView tvCG = view.findViewById(R.id.tvCG);





            HashMap<String,String> map = arrayList.get(i);

            String name = map.get("name");
            String s_id = map.get("s_id");
            String cgpa = map.get("cgpa");
            String age = map.get("age");
            String id = map.get("id");
           // double cgpa = Double.parseDouble(cg);


            // ✅ FIXED

            tvName.setText(name);
            tvId.setText(s_id);
            tvCG.setText(cgpa);
          //  tvCG.setText(String.valueOf(cgpa));
          //  tvCG.setText(String.format("%.2f", cgpa));
            btnEdit.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Intent intent = new Intent(MainActivity.this, EditData.class);
                    intent.putExtra("name",name);
                    intent.putExtra("s_id",s_id);
                    intent.putExtra("cgpa",cgpa);
                    intent.putExtra("age",age);
                    intent.putExtra("id",id);

                    startActivity(intent);
                }
            });


            return view;
        }
    }


    public void readData() {
        String url = "https://appdevprianto.xyz/read_data.php";
        RequestQueue requestQueue = Volley.newRequestQueue(MainActivity.this);

        JsonArrayRequest arrayRequest = new JsonArrayRequest(Request.Method.GET, url, null, new Response.Listener<JSONArray>() {
            @Override
            public void onResponse(JSONArray response) {
                progressBar.setVisibility(View.GONE);
                Log.d("shala",response.toString());
                for(int i=0;i<response.length();i++) {
                    hashMap = new HashMap<>();
                    try {
                       String name = response.getJSONObject(i).getString("name");
                       String s_id = response.getJSONObject(i).getString("s_id");
                       String cgpa = response.getJSONObject(i).getString("cgpa");
                       String age = response.getJSONObject(i).getString("age");
                       String id = response.getJSONObject(i).getString("id");
                       hashMap.put("name",name);
                       hashMap.put("s_id",s_id);
                       hashMap.put("cgpa",cgpa);
                       hashMap.put("age",age);
                       hashMap.put("id",id);
                       arrayList.add(hashMap);

                    } catch (JSONException e) {
                        throw new RuntimeException(e);
                    }

                }
                size = arrayList.size();
                studentNumber.setText(String.valueOf(size));
                change();
            }

        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                progressBar.setVisibility(View.GONE);
                Toast.makeText(MainActivity.this, error.toString(), Toast.LENGTH_SHORT).show();
                Log.d("matha",error.toString());
            }

        });
        requestQueue.add(arrayRequest);
    }
    public void change() {
        myAdapter.notifyDataSetChanged();
    }
    }
