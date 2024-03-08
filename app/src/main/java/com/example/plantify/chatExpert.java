package com.example.plantify;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;


import com.example.plantify.Fragments.Profilefragment;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.Query;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;
import com.squareup.picasso.Picasso;

import java.util.HashMap;

public class chatExpert extends AppCompatActivity {
    ActionBar actionBar;

    FirebaseAuth firebaseAuth;
    private String fullname;
    DatabaseReference userDbRef;
    EditText titleEt,descEt;
    ImageView imgIv;
    private StorageReference storageRefrence;
    private FirebaseUser user;
    private Uri uriImage=null;
    String email,fullName;
    Button uploadBtn;
    private static int CAMERA_REQ_CODE=101;
    private static int GALLERY_REQ_CODE=201;
    FloatingActionButton flaotbtn;
    ProgressDialog pd;
    TextView sendername2;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat_expert);
        actionBar = getSupportActionBar();
        actionBar.setTitle("Expert Connect");
        actionBar.setDisplayShowHomeEnabled(true);
        actionBar.setDisplayShowHomeEnabled(true);


        firebaseAuth = FirebaseAuth.getInstance();
        user=firebaseAuth.getCurrentUser();
        checkUserStatus();
        actionBar.setSubtitle(email);

        sendername2=findViewById(R.id.sendername2);
        if(firebaseAuth!=null){
            showUserProfile(firebaseAuth);
        }

        //init views
        titleEt=findViewById(R.id.pTitleEt);
        descEt=findViewById(R.id.pDescriptionEt);
        imgIv = findViewById(R.id.pImageIv);
        uploadBtn=findViewById(R.id.pUploadBtn);
        flaotbtn=findViewById(R.id.floatBtn);

        pd = new ProgressDialog(this);

        String UserId = user.getUid();
        userDbRef= FirebaseDatabase.getInstance().getReference("Posts");

        Query query=userDbRef.orderByChild("email").equalTo(email);
        query.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                for(DataSnapshot ds:snapshot.getChildren()){
                    fullName = ""+ds.child("fullName").getValue();
                    email=""+ds.child("email").getValue();
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });




        flaotbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
//Intent i = new Intent(Intent.ACTION_PICK);
//i.setData(MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
//startActivityForResult(i,GALLERY_REQ_CODE);
                openFileManager();
            }
        });

        uploadBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //get data from edittrext
                Toast.makeText(chatExpert.this, "Requests have been raised", Toast.LENGTH_SHORT).show();

            }
        });

    }


    //edited by yash
    private void showUserProfile(FirebaseAuth firebaseAuth) {
        String UserId = firebaseAuth.getUid();
        //Extracting uer refrence from database  for registered users
        DatabaseReference referenceProfile = FirebaseDatabase.getInstance().getReference("Registered Users");
        referenceProfile.child(UserId).addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                ReadwriteUserDetails readUserDetails = snapshot.getValue(ReadwriteUserDetails.class);
                if (readUserDetails != null) {

                    fullname = user.getDisplayName();


                    sendername2.setText(fullname);
                }
                else{
                    sendername2.setText("Unkonwn");
                }

            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(chatExpert.this, "Something went wrong!", Toast.LENGTH_SHORT).show();

            }
        });
    }


    //edited by yash



    private void openFileManager() {
        Intent intent=new Intent();
        intent.setType("image/*");
        intent.setAction(Intent.ACTION_GET_CONTENT);
        startActivityForResult(intent,GALLERY_REQ_CODE);
    }


    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
//        if ( resultCode ==RESULT_OK) {
//if(requestCode==GALLERY_REQ_CODE){
////for gallery
//
//    imgIv.setImageURI(data.getData());
//}
//        }
        if(requestCode==GALLERY_REQ_CODE && resultCode==RESULT_OK && data!= null && data.getData()!=null ){
            uriImage=data.getData();
            imgIv.setImageURI(uriImage);
        }
    }



    @Override
    protected void onStart() {
        super.onStart();
        checkUserStatus();
    }

    @Override
    protected void onResume() {
        super.onResume();
        checkUserStatus();
    }

    private void checkUserStatus(){
        user =firebaseAuth.getCurrentUser();
        if(user!=null){
            email=user.getEmail();

        }else{
            startActivity(new Intent(this, Profilefragment.class));
            finish();
        }
    }
    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return super.onSupportNavigateUp();
    }


}