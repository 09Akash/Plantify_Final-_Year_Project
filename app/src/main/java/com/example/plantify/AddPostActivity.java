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

public class AddPostActivity extends AppCompatActivity {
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
        setContentView(R.layout.activity_add_post);
        actionBar = getSupportActionBar();
        actionBar.setTitle("Add Post");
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
                String title = titleEt.getText().toString().trim();
                String description = descEt.getText().toString().trim();

                //edited by yash
                String fullusername=sendername2.getText().toString().trim();

                if(TextUtils.isEmpty(title)){
                    Toast.makeText(AddPostActivity.this, "Enter title", Toast.LENGTH_SHORT).show();
                    return;
                }
                //edited by yash

                if(TextUtils.isEmpty(fullusername)){
                    Toast.makeText(AddPostActivity.this, "Wait few seconds, username loading", Toast.LENGTH_SHORT).show();
                    return;
                }
                if(TextUtils.isEmpty(description)){
                    Toast.makeText(AddPostActivity.this, "Enter description..", Toast.LENGTH_SHORT).show();
                    return;
                }
                if(uriImage==null){
                    uploadData(title,description,fullusername,"noImage");
                }
                else{
                    uploadData(title,description,fullusername,String.valueOf(uriImage));

                }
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
                Toast.makeText(AddPostActivity.this, "Something went wrong!", Toast.LENGTH_SHORT).show();

            }
        });
    }


    //edited by yash

    private void uploadData(String title, String description,String fullusername, String uri) {
        pd.setMessage("Publishing post");
        pd.show();

        String timeStamp= String.valueOf(System.currentTimeMillis());
        String filePathAndName="DisplayPics/"+"displaypics_"+timeStamp;
        if (!uri.equals("noImage")) {
            //post with img
            StorageReference ref=FirebaseStorage.getInstance().getReference().child(filePathAndName);
            ref.putFile(Uri.parse(uri)).addOnSuccessListener(new OnSuccessListener<UploadTask.TaskSnapshot>() {
                        @Override
                        public void onSuccess(UploadTask.TaskSnapshot taskSnapshot) {
                            //img is uploaded to firebase storage , now get its url
                            Task<Uri> uriTask = taskSnapshot.getStorage().getDownloadUrl();
                            while(!uriTask.isSuccessful());
                            String downloadUri=uriTask.getResult().toString();
                            if(uriTask.isSuccessful()){
                                //uri is received uploaded post to firebase database

                                HashMap<Object,String> hashMap = new HashMap<>();
                                //put postinfo
                                hashMap.put("uName",fullusername);
                                hashMap.put("uEmail",email);
                                hashMap.put("pId",timeStamp);
                                hashMap.put("pTitle",title);
                                hashMap.put("pDesc",description);
                                hashMap.put("pImage",downloadUri);
                                hashMap.put("pTime",timeStamp);
                                hashMap.put("pLikes","0");
                                hashMap.put("pComments","0");

                                //edited by yash
                                //hashMap.put("fullusername",fullusername);

                                //path to store post data
                                DatabaseReference ref = FirebaseDatabase.getInstance().getReference("Posts");

                                //put data in this ref
                                ref.child(timeStamp).setValue(hashMap).addOnSuccessListener(new OnSuccessListener<Void>() {
                                            @Override
                                            public void onSuccess(Void unused) {
                                                //addedin db
                                                pd.dismiss();
                                                Toast.makeText(AddPostActivity.this, "Post published", Toast.LENGTH_SHORT).show();
                                                //reset views
                                                titleEt.setText("");

                                                descEt.setText("");
                                                imgIv.setImageURI(null);
                                                uriImage=null;
                                Intent  i = new Intent(AddPostActivity.this,MainActivity.class);
                                startActivity(i);
                                            }
                                        })
                                        .addOnFailureListener(new OnFailureListener() {
                                            @Override
                                            public void onFailure(@NonNull Exception e) {
                                                //failed adding post in dtabase
                                                pd.dismiss();
                                                Toast.makeText(AddPostActivity.this, ""+e.getMessage(), Toast.LENGTH_SHORT).show();
                                                //edited  yt
                                                Intent  i = new Intent(AddPostActivity.this,MainActivity.class);
                                                startActivity(i);
                                            }
                                        });
                            }
                        }
                    })
                    .addOnFailureListener(new OnFailureListener() {
                        @Override
                        public void onFailure(@NonNull Exception e) {
                            //failed uploading img
                            pd.dismiss();
                            Toast.makeText(AddPostActivity.this, ""+e.getMessage(), Toast.LENGTH_SHORT).show();

                            //edit yt
                            Intent  i = new Intent(AddPostActivity.this,MainActivity.class);
                            startActivity(i);
                        }
                    });
        }else{
            //post without img
            HashMap<Object,String> hashMap = new HashMap<>();
            //put postinfo
            hashMap.put("uName",fullusername);
            hashMap.put("uEmail",email);
            hashMap.put("pId",timeStamp);
            hashMap.put("pTitle",title);
            hashMap.put("pDesc",description);
            hashMap.put("pImage","noImage");
            hashMap.put("pTime",timeStamp);
            hashMap.put("pLikes","0");
            hashMap.put("pComments","0");


            //edited by yash
           // hashMap.put("fullusername",fullusername);


            //path to store post data
            DatabaseReference ref = FirebaseDatabase.getInstance().getReference("Posts");

            //put data in this ref
            ref.child(timeStamp).setValue(hashMap).addOnSuccessListener(new OnSuccessListener<Void>() {
                        @Override
                        public void onSuccess(Void unused) {
                            //addedin db
                            pd.dismiss();
                            Toast.makeText(AddPostActivity.this, "Post published", Toast.LENGTH_SHORT).show();

                            titleEt.setText("");
                            descEt.setText("");
                            imgIv.setImageURI(null);
                            uriImage=null;
                            Intent  i = new Intent(AddPostActivity.this,MainActivity.class);
                            startActivity(i);
                        }
                    })
                    .addOnFailureListener(new OnFailureListener() {
                        @Override
                        public void onFailure(@NonNull Exception e) {
                            //failed adding post in dtabase
                            pd.dismiss();
                            Toast.makeText(AddPostActivity.this, ""+e.getMessage(), Toast.LENGTH_SHORT).show();
                            Intent  i = new Intent(AddPostActivity.this,MainActivity.class);
                            startActivity(i);
                        }
                    });
        }
    }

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
/**
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.profile_menu,menu);
        menu.findItem(R.id.menu_add_post).setVisible(false);
        return super.onCreateOptionsMenu(menu);
    }*/

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id=item.getItemId();
        if(id==R.id.menu_refresh){
            startActivity(getIntent());
            finish();
            overridePendingTransition(0,0);
        }
        else if (id==R.id.menu_update_profile) {
            Intent intent=new Intent(AddPostActivity.this,UpdateProfileActivity.class);
            startActivity(intent);
            //finish();
        }
        else if (id==R.id.menu_update_email) {
            Intent intent=new Intent(AddPostActivity.this,updateEmail.class);
            startActivity(intent);
            // finish();
        }
        else if (id==R.id.menu_settings) {
            Toast.makeText(AddPostActivity.this, "Clicked on Settings", Toast.LENGTH_SHORT).show();
        }
        else if (id==R.id.menu_change_password) {
            Intent intent=new Intent(AddPostActivity.this,updatePassword.class);
            startActivity(intent);
            //finish();
        }
        else if (id==R.id.menu_delete_profile) {
            Intent intent=new Intent(AddPostActivity.this,deleteProile.class);
            startActivity(intent);
            // finish();
        }
        else if (id==R.id.menu_logout) {
            firebaseAuth.signOut();
            Toast.makeText(AddPostActivity.this, "Logged Out", Toast.LENGTH_SHORT).show();
            Intent intent=new Intent(AddPostActivity.this,MainActivity.class);

            //clear stack to prevent coming back tosame page
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();//close user profile activity

        }
        return super.onOptionsItemSelected(item);
    }
}