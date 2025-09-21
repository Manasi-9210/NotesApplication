package com.example.notes;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity {
    EditText editText1,editText2;
    Button b1;
    NotesHelper notesHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        editText1=findViewById(R.id.edittext1);
        editText2=findViewById(R.id.edittext2);
        b1=findViewById(R.id.button);
        notesHelper=new NotesHelper(MainActivity2.this);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,WindowManager.LayoutParams.FLAG_FULLSCREEN);


        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(editText1.length()>0&&editText2.length()>0)
                {
                    notesHelper.insertData(editText1.getText().toString(),editText2.getText().toString());
                    Toast.makeText(MainActivity2.this, "Data Successfully Added...!", Toast.LENGTH_SHORT).show();
                    editText1.setText("");
                    editText2.setText("");
                    startActivity(new Intent(MainActivity2.this,MainActivity.class));
                }
                else {
                    Toast.makeText(MainActivity2.this, "The Edit Box is Empty...!", Toast.LENGTH_SHORT).show();
                }
            }
        });


    }
}