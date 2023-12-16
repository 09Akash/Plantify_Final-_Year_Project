package com.example.plantify;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.EmailAuthProvider;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageException;
import com.google.firebase.storage.StorageReference;

import org.checkerframework.checker.fenum.qual.AwtAlphaCompositingRule;

public class deleteProile extends AppCompatActivity {
    private FirebaseAuth authProfile;
    private FirebaseUser firebaseUser;
    private EditText editTextUserPwd;
    private TextView txtViewAuthenticated;
    private ProgressBar progressBar;
    private String userPwd;
    private Button btnReAuthenticated,btnDeleteUser;
    private  static final String TAG="deleteProile";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_delete_proile);
        getSupportActionBar().setTitle("Delete Your Profile");

        progressBar=findViewById(R.id.progressBar);
        editTextUserPwd=findViewById(R.id.editText_delete_user_pwd);
        txtViewAuthenticated=findViewById(R.id.textView_delete_user_authenticated);
        btnDeleteUser=findViewById(R.id.button_delete_user);
        btnReAuthenticated=findViewById(R.id.button_delete_user_authenticate);

        //Disable delete user btn until user is authenticated
        btnDeleteUser.setEnabled(false);

        authProfile=FirebaseAuth.getInstance();
        firebaseUser=authProfile.getCurrentUser();

        if(firebaseUser.equals("")){
            Toast.makeText(this, "Something went wrong!"+"User details are not available at the moment...", Toast.LENGTH_SHORT).show();
            Intent i=new Intent(this,UserProfileActivity.class);
            startActivity(i);
            finish();
        }else{
            reAuthenticateUser(firebaseUser);
        }
    }

    //reAuthenticating btn before changing newpassword
    private void reAuthenticateUser(FirebaseUser firebaseUser) {
        btnReAuthenticated.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                userPwd= editTextUserPwd.getText().toString();
                if(TextUtils.isEmpty(userPwd)){
                    Toast.makeText(deleteProile.this, "password is needed", Toast.LENGTH_SHORT).show();
                    editTextUserPwd.setError("Please enter your current password to authenticate");
                    editTextUserPwd.requestFocus();
                }else{
                    progressBar.setVisibility(View.VISIBLE);

                    //Reauthenticate user now
                    AuthCredential credential = EmailAuthProvider.getCredential(firebaseUser.getEmail(),userPwd);
                    firebaseUser.reauthenticate(credential).addOnCompleteListener(new OnCompleteListener<Void>() {
                        @Override
                        public void onComplete(@NonNull Task<Void> task) {
                            if(task.isSuccessful()){
                                progressBar.setVisibility(View.GONE);
                                editTextUserPwd.setEnabled(false);


                                btnReAuthenticated.setEnabled(false);
                                btnDeleteUser.setEnabled(true);

                                txtViewAuthenticated.setText("You are verified."+
                                        "You can delete your account and related data now!");
                                Toast.makeText(deleteProile.this, "Password has been verified."+"You can delete your profile now. Be " +
                                        "careful, this action is irreversible.", Toast.LENGTH_SHORT).show();
                                btnDeleteUser.setBackgroundTintList(ContextCompat.getColorStateList(deleteProile.this,R.color.verygreen));
                                btnDeleteUser.setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public void onClick(View view) {

                                        showAlertDialog();
                                    }
                                });
                            }else{
                                try{
                                    throw task.getException();
                                }catch(Exception e){
                                    Toast.makeText(deleteProile.this, e.getMessage(), Toast.LENGTH_SHORT).show();
                                }
                            }
                            progressBar.setVisibility(View.GONE);
                        }
                    });
                }
            }
        });
    }

    private void showAlertDialog() {
        //setup alert builer
        AlertDialog.Builder builder=new AlertDialog.Builder(deleteProile.this);
        builder.setTitle("Delete User and Related Data");
        builder.setMessage("Do you really want to delete your profile and related data? " +
                "This action is irreversible.");

        //open email if user taps continue
        builder.setPositiveButton("Continue", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                deleteUser(firebaseUser);
            }

        });
        //Return to user profile activity if user presses cancel btn
        builder.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
                Intent intent =new Intent(deleteProile.this,UserProfileActivity.class);
                startActivity(intent);
                finish();
            }
        });
        //create the alert dialog
        AlertDialog alertDialog =builder.create();

        //change btn color of continue
        alertDialog.setOnShowListener(new DialogInterface.OnShowListener() {
            @Override
            public void onShow(DialogInterface dialogInterface) {
                alertDialog.getButton(AlertDialog.BUTTON_POSITIVE).setTextColor(getResources().getColor(R.color.red));
                progressBar.setVisibility(View.VISIBLE);
            }
        });

        //show the alert dialog
        alertDialog.show();
    }

    private void deleteUser(FirebaseUser firebaseUser) {
        firebaseUser.delete().addOnCompleteListener(new OnCompleteListener<Void>() {
            @Override
            public void onComplete(@NonNull Task<Void> task) {
                if(task.isSuccessful()){
                    deleteUserData();
                    authProfile.signOut();
                    Toast.makeText(deleteProile.this, "User has been deleted!", Toast.LENGTH_SHORT).show();
                    Intent intent= new Intent(deleteProile.this,MainActivity.class);
                    startActivity(intent);
                    finish();
                }else{
                    try {
                        throw task.getException();
                    }catch (Exception e){
                        Toast.makeText(deleteProile.this, e.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                }
                progressBar.setVisibility(View.GONE);
            }
        });
    }

    private void deleteUserData() {
        //delete display pic
        FirebaseStorage firebaseStorage = FirebaseStorage.getInstance();
        StorageReference storageReference = firebaseStorage.getReferenceFromUrl(firebaseUser.getPhotoUrl().toString());
        storageReference.delete().addOnSuccessListener(new OnSuccessListener<Void>() {
            @Override
            public void onSuccess(Void unused) {
                Log.d(TAG,"OnSuccess Deletd");
            }
        }).addOnFailureListener(new OnFailureListener() {
            @Override
            public void onFailure(@NonNull Exception e) {
                Log.d(TAG,e.getMessage());
                Toast.makeText(deleteProile.this, e.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });

        //delete data from realtime database
        DatabaseReference databaseReference = FirebaseDatabase.getInstance().getReference("Registered Users");
        databaseReference.child(firebaseUser.getUid()).removeValue().addOnSuccessListener(new OnSuccessListener<Void>() {
            @Override
            public void onSuccess(Void unused) {
                Log.d(TAG,"OnSuccess User data deleted");

            }
        }).addOnFailureListener(new OnFailureListener() {
            @Override
            public void onFailure(@NonNull Exception e) {
                Log.d(TAG,e.getMessage());
                Toast.makeText(deleteProile.this, e.getMessage(), Toast.LENGTH_SHORT).show();

            }
        });
    }


    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        //inflat emnu options
        getMenuInflater().inflate(R.menu.profile_menu,menu);//menu is var of this "oncreate option ment"
        return super.onCreateOptionsMenu(menu);
    }

    //when any item selected

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id=item.getItemId();
        if(id==R.id.menu_refresh){
            startActivity(getIntent());
            finish();
            overridePendingTransition(0,0);
        }

        else if (id==R.id.menu_update_profile) {
            Intent intent=new Intent(deleteProile.this,UpdateProfileActivity.class);
            startActivity(intent);
            finish();
        }
        else if (id==R.id.menu_update_email) {
            Intent intent=new Intent(deleteProile.this,updateEmail.class);
            startActivity(intent);
            finish();
        }
        else if (id==R.id.menu_settings) {
            Toast.makeText(deleteProile.this, "Clicked on Settings", Toast.LENGTH_SHORT).show();
        }
        else if (id==R.id.menu_change_password) {
            Intent intent=new Intent(deleteProile.this,updatePassword.class);
            startActivity(intent);
            finish();

        }
        else if (id==R.id.menu_delete_profile) {
            Intent intent=new Intent(deleteProile.this,deleteProile.class);
            startActivity(intent);
            finish();

        }
        else if (id==R.id.menu_logout) {
            authProfile.signOut();
            Toast.makeText(deleteProile.this, "Logged Out", Toast.LENGTH_SHORT).show();
            Intent intent=new Intent(deleteProile.this,MainActivity.class);

            //clear stack to prevent coming back tosame page
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();//close user profile activity

        }
        else{
            Toast.makeText(deleteProile.this, "something went wrong!", Toast.LENGTH_SHORT).show();
        }
        return super.onOptionsItemSelected(item);
    }
}