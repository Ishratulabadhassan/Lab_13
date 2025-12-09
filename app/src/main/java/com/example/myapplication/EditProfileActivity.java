package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class EditProfileActivity extends AppCompatActivity {

    EditText tvName, tvEmail, tvPhone, tvWebsite, tvFollowers, tvPhotos,tvFollowing;
    Button save;
    FirebaseFirestore frdb;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_edit_profile);


        frdb = FirebaseFirestore.getInstance();

        // Initialize TextViews
        tvName      = findViewById(R.id.tv_name);
        tvEmail     = findViewById(R.id.email);
        tvPhone     = findViewById(R.id.phone);
        tvWebsite   = findViewById(R.id.website);
        tvFollowers = findViewById(R.id.followers);
        tvFollowing=findViewById(R.id.following);
        tvPhotos    = findViewById(R.id.photos);
        save=findViewById(R.id.saveProfile);


        save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


                //object
                Map<String, Object> user = new HashMap<>();
                user.put("name", tvName.getText().toString());
                user.put("email", tvEmail.getText().toString());
                user.put("phone", tvPhone.getText().toString());
                user.put("website", tvWebsite.getText().toString());
                user.put("followers", tvFollowers.getText().toString());
                user.put("following", tvFollowing.getText().toString());
                user.put("photos", tvPhotos.getText().toString());

                // Add a new document with a generated ID
                frdb.collection("profile")
                        .add(user)
                        .addOnSuccessListener(new OnSuccessListener<DocumentReference>() {
                            @Override
                            public void onSuccess(DocumentReference documentReference) {
                                Toast.makeText(EditProfileActivity.this,"Data Saved",Toast.LENGTH_LONG).show();
                            }
                        })
                        .addOnFailureListener(new OnFailureListener() {
                            @Override
                            public void onFailure(@NonNull Exception e) {
                                Toast.makeText(EditProfileActivity.this, "Data Not Saved", Toast.LENGTH_SHORT).show();
                            }
                        });



            }
        });

    }
}