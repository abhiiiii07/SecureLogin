package com.example.myapplication;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity2 extends AppCompatActivity {
    EditText e1,e2;
    Button b1,b2;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);
        e1=(EditText) findViewById(R.id.editTextText3);
        e2=(EditText) findViewById(R.id.editTextText4);
        b1=(Button) findViewById(R.id.button3);
        b2=(Button) findViewById(R.id.button4);
        b2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i=new Intent(MainActivity2.this,MainActivity.class);
                startActivity(i);
                finish();
            }
        });
        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String s1=e1.getText().toString().trim();
                String s2=e2.getText().toString();
                if(s1.equals("")||s2.equals(""))
                {
                    Toast.makeText(MainActivity2.this, "plz fill all", Toast.LENGTH_SHORT).show();
                }
                else
                {
                    SQLiteDatabase database=openOrCreateDatabase("college",MODE_PRIVATE,null);
                    database.execSQL("create table if not exists student (email varchar,password varchar)");
                    String s3="select * from student where email='"+s1+"'";
                    Cursor c1=database.rawQuery(s3,null);
                    if(c1.getCount()>0)
                    {
                        Toast.makeText(MainActivity2.this, "users exists", Toast.LENGTH_SHORT).show();
                    }
                    else
                    {
                        database.execSQL("insert into student values ('"+s1+"','"+s2+"')");
                        Toast.makeText(MainActivity2.this, "database updated", Toast.LENGTH_SHORT).show();
                        Intent j=new Intent(MainActivity2.this,MainActivity.class);
                        startActivity(j);
                        finish();

                    }

                }
            }
        });


    }
}