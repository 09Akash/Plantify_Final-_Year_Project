package com.example.plantify;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.EmailAuthCredential;
import com.google.firebase.auth.EmailAuthProvider;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class updateEmail extends AppCompatActivity {
    private FirebaseAuth authProfile;
    private FirebaseUser firebaseUser;
    private ProgressBar progressBar;
    private TextView textViewAuthenticated;
    private String userOldEmail, userNewEmail,userPwd;
    private Button buttonUpdateEMail;
    private EditText editTextNewEmail,editTextPwd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update_email);
        getSupportActionBar().setTitle("Update Email");
        progressBar = findViewById(R.id.progressBar);
        editTextNewEmail = findViewById(R.id.editText_update_email_new);
        editTextPwd = findViewById(R.id.editText_update_email_verify_password);
        textViewAuthenticated = findViewById(R.id.textView_update_email_authenticated);
        buttonUpdateEMail = findViewById(R.id.button_update_email);
        buttonUpdateEMail.setEnabled(false);//make btn disable in the beginning until the user is authenticated
        editTextNewEmail.setEnabled(false);

        authProfile  = FirebaseAuth.getInstance();
        firebaseUser= authProfile.getCurrentUser();

        //Set old emailId on txtView
        userOldEmail  = firebaseUser.getEmail();
        TextView txtViewOldEmail = findViewById(R.id.textView_update_email);
        txtViewOldEmail.setText(userOldEmail);
        if(firebaseUser.equals("")){
            Toast.makeText(this, "Something went wrong! User details not available..", Toast.LENGTH_LONG).show();

        }else{
            reAuthenticate(firebaseUser);
        }
    }

    //verify user before upadting email
    private void reAuthenticate(FirebaseUser firebaseUser) {
        Button btnVerifyUser = findViewById(R.id.button_authenticate_user);
        btnVerifyUser.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //obtain password for authetication
                userPwd=editTextPwd.getText().toString();
                if(TextUtils.isEmpty(userPwd)){
                    Toast.makeText(updateEmail.this, "Password is needed to continue.", Toast.LENGTH_SHORT).show();
                    editTextPwd.setError("Please enter Your Password for authentication");
                    editTextPwd.requestFocus();
                }else{
                    progressBar.setVisibility(View.VISIBLE);
                    AuthCredential credential = EmailAuthProvider.getCredential(userOldEmail,userPwd);
                    firebaseUser.reauthenticate(credential).addOnCompleteListener(new OnCompleteListener<Void>() {
                        @Override
                        public void onComplete(@NonNull Task<Void> task) {
                            if(task.isSuccessful()){
                                progressBar.setVisibility(View.GONE);
                                Toast.makeText(updateEmail.this, "password has been verified."+"You can update your email now", Toast.LENGTH_SHORT).show();
                                //set txtView to show that user is authenticated
                                textViewAuthenticated.setText("You are authenticated.You can update your email now.");

                                //disable edittext for password,btn to verify user and enable edittext for new email and update email btn
                                editTextNewEmail.setEnabled(true);
                                editTextPwd.setEnabled(false);
                                btnVerifyUser.setEnabled(false);
                                buttonUpdateEMail.setEnabled(true);
                                buttonUpdateEMail.setBackgroundTintList(ContextCompat.getColorStateList(updateEmail.this,R.color.verygreen));
                                buttonUpdateEMail.setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public void onClick(View view) {
                                        userNewEmail = editTextNewEmail.getText().toString();
                                        if(TextUtils.isEmpty(userNewEmail)){
                                            Toast.makeText(updateEmail.this, "New email is required", Toast.LENGTH_SHORT).show();
                                            editTextNewEmail.setError("Please enter new Email");
                                            editTextNewEmail.requestFocus();

                                        }else if(!Patterns.EMAIL_ADDRESS.matcher(userNewEmail).matches()){
                                            Toast.makeText(updateEmail.this, "Please enter valid email", Toast.LENGTH_SHORT).show();
                                            editTextNewEmail.setError("Please provide valid Email");
                                            editTextNewEmail.requestFocus();
                                        }else if(userOldEmail.matches(userNewEmail)){
                                            Toast.makeText(updateEmail.this, "New email can not be same as old", Toast.LENGTH_SHORT).show();
                                            editTextNewEmail.setError("Please enter new Email");
                                            editTextNewEmail.requestFocus();
                                        }else{
                                            progressBar.setVisibility(View.VISIBLE);
                                            UpdateEmail(firebaseUser);
                                        }
                                    }
                                });
                            }else{
                                try{
                                    throw task.getException();
                                }catch(Exception e){
                                    Toast.makeText(updateEmail.this, e.getMessage(), Toast.LENGTH_SHORT).show();
                                }
                            }
                        }
                    });
                }
            }
        });
    }

    private void UpdateEmail(FirebaseUser firebaseUser) {
        firebaseUser.updateEmail(userNewEmail).addOnCompleteListener(new OnCompleteListener<Void>() {
            @Override
            public void onComplete(@NonNull Task<Void> task) {
                if(task.isComplete()){
                    //verify email
                    firebaseUser.sendEmailVerification();
                    Toast.makeText(updateEmail.this, "Email has been updated,Please verify your new email", Toast.LENGTH_SHORT).show();
                    Intent i = new Intent(updateEmail.this,MainActivity.class);
                    startActivity(i);
                    finish();
                }else{
                    try{
                        throw task.getException();
                    }catch(Exception e){
                        Toast.makeText(updateEmail.this, e.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                }
                progressBar.setVisibility(View.GONE);
            }
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        //inflat emnu options
        getMenuInflater().inflate(R.menu.profile_menu, menu);//menu is var of this "oncreate option ment"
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
            Intent intent=new Intent(updateEmail.this,UpdateProfileActivity.class);
            startActivity(intent);
            finish();
        }
        else if (id==R.id.menu_update_email) {
            Intent intent=new Intent(updateEmail.this,updateEmail.class);
            startActivity(intent);
            finish();
        }
        else if (id==R.id.menu_settings) {
            Toast.makeText(updateEmail.this, "Clicked on Settings", Toast.LENGTH_SHORT).show();
        }
        else if (id==R.id.menu_change_password) {
            Intent intent=new Intent(updateEmail.this,updatePassword.class);
            startActivity(intent);
            finish();
        }
        else if (id==R.id.menu_delete_profile) {
            Intent intent=new Intent(updateEmail.this,deleteProile.class);
            startActivity(intent);
            finish();

        }
        else if (id==R.id.menu_logout) {
            authProfile.signOut();
            Toast.makeText(updateEmail.this, "Logged Out", Toast.LENGTH_SHORT).show();
            Intent intent=new Intent(updateEmail.this,MainActivity.class);

            //clear stack to prevent coming back tosame page
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();//close user profile activity

        }
        else{
            Toast.makeText(updateEmail.this, "something went wrong!", Toast.LENGTH_SHORT).show();
        }
        return super.onOptionsItemSelected(item);
    }
}