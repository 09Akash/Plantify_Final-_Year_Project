package com.example.plantify;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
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
import com.google.firebase.auth.EmailAuthProvider;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class updatePassword extends AppCompatActivity {
    private FirebaseAuth authProfile;
    private EditText editTextPwscurr,editTextPwdNew,editTextPwdConfirmNew;
    private TextView textViewAunthenticated;
    private Button btnChangePwd,btnReAuthenticated;
    private ProgressBar progressbar;
    private String userPwdCurr;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update_password);
        getSupportActionBar().setTitle("Change Password");
        editTextPwdNew=findViewById(R.id.editText_change_pwd_new);
        editTextPwdConfirmNew=findViewById(R.id.editText_change_pwd_newConfirm);
        editTextPwscurr=findViewById(R.id.editText_change_pwd_current);
        textViewAunthenticated =findViewById(R.id.textView_change_pwd_authenticated);
        progressbar=findViewById(R.id.progressBar);
        btnReAuthenticated=findViewById(R.id.button_change_pwd_authenticate);
        btnChangePwd=findViewById(R.id.button_change_pwd);

        //Diable edittext for confirm new password,new password, change new password button
        editTextPwdNew.setEnabled(false);
        editTextPwdConfirmNew.setEnabled(false);
        btnChangePwd.setEnabled(false);

        authProfile=FirebaseAuth.getInstance();
        FirebaseUser firebaseUser = authProfile.getCurrentUser();
        if(firebaseUser.equals("")){
            Toast.makeText(this, "Something went wrong! user details not available..", Toast.LENGTH_SHORT).show();
            Intent i = new Intent(updatePassword.this,UserProfileActivity.class);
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
                userPwdCurr = editTextPwscurr.getText().toString();
                if(TextUtils.isEmpty(userPwdCurr)){
                    Toast.makeText(updatePassword.this, "password is needed", Toast.LENGTH_SHORT).show();
                    editTextPwscurr.setError("Please enter your current password to authenticate");
                    editTextPwscurr.requestFocus();
                }else{
                    progressbar.setVisibility(View.VISIBLE);

                    //Reauthenticate user now
                    AuthCredential credential = EmailAuthProvider.getCredential(firebaseUser.getEmail(),userPwdCurr);
                    firebaseUser.reauthenticate(credential).addOnCompleteListener(new OnCompleteListener<Void>() {
                        @Override
                        public void onComplete(@NonNull Task<Void> task) {
                            if(task.isSuccessful()){
                                progressbar.setVisibility(View.GONE);
                                editTextPwscurr.setEnabled(false);
                                editTextPwdConfirmNew.setEnabled(true);
                                editTextPwdNew.setEnabled(true);

                                btnReAuthenticated.setEnabled(false);
                                btnChangePwd.setEnabled(true);

                                textViewAunthenticated.setText("You are verified."+
                                        "You can change password now!");
                                Toast.makeText(updatePassword.this, "Password has been verified."+"Change Password now", Toast.LENGTH_SHORT).show();
                                btnChangePwd.setBackgroundTintList(ContextCompat.getColorStateList(updatePassword.this,R.color.verygreen));
                                btnChangePwd.setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public void onClick(View view) {
                                        changePwd(firebaseUser);
                                    }
                                });
                            }else{
                                try{
                                    throw task.getException();
                                }catch(Exception e){
                                    Toast.makeText(updatePassword.this, e.getMessage(), Toast.LENGTH_SHORT).show();
                                }
                            }
                            progressbar.setVisibility(View.GONE);
                        }
                    });
                }
            }
        });
    }

    private void changePwd(FirebaseUser firebaseUser) {
        String userPwdNew= editTextPwdNew.getText().toString();
        String userPwdConfimNew = editTextPwdConfirmNew.getText().toString();
        if (TextUtils.isEmpty(userPwdNew)) {
            Toast.makeText(this, "New Password is needed", Toast.LENGTH_SHORT).show();
            editTextPwdNew.setError("PLease enter your new password");
            editTextPwdNew.requestFocus();
        }else if(TextUtils.isEmpty(userPwdConfimNew)){
            Toast.makeText(this, "Please confirm your new password.", Toast.LENGTH_SHORT).show();
            editTextPwdConfirmNew.setError("Please re-enter your new password");
            editTextPwdConfirmNew.requestFocus();

        }else if(!userPwdNew.matches((userPwdConfimNew))){
            Toast.makeText(this, "Password incorrect", Toast.LENGTH_SHORT).show();
            editTextPwdConfirmNew.setError("Please re-enter same password ");
            editTextPwdConfirmNew.requestFocus();
        }else if(!userPwdCurr.matches(userPwdNew)){
            Toast.makeText(this, "New password can not be same as old password", Toast.LENGTH_SHORT).show();
            editTextPwdNew.setError("Please enter a new password");
            editTextPwdNew.requestFocus();
        }else{
            progressbar.setVisibility(View.VISIBLE);
            firebaseUser.updatePassword(userPwdNew).addOnCompleteListener(new OnCompleteListener<Void>() {
                @Override
                public void onComplete(@NonNull Task<Void> task) {
                    if(task.isComplete()){
                        Toast.makeText(updatePassword.this, "Password has been changed", Toast.LENGTH_SHORT).show();
                        Intent i=new Intent(updatePassword.this,MainActivity.class);
                        startActivity(i);
                        finish();
                    }else{
                        try{
                            throw task.getException();
                        }catch(Exception e){
                            Toast.makeText(updatePassword.this, e.getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    }
                    progressbar.setVisibility(View.GONE);
                }
            });
        }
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
            Intent intent=new Intent(updatePassword.this,UpdateProfileActivity.class);
            startActivity(intent);
            finish();
        }
        else if (id==R.id.menu_update_email) {
            Intent intent=new Intent(updatePassword.this,updateEmail.class);
            startActivity(intent);
            finish();
        }
        else if (id==R.id.menu_settings) {
            Toast.makeText(updatePassword.this, "Clicked on Settings", Toast.LENGTH_SHORT).show();
        }
        else if (id==R.id.menu_change_password) {
            Intent intent=new Intent(updatePassword.this,updatePassword.class);
            startActivity(intent);
            finish();
        }
        else if (id==R.id.menu_delete_profile) {
            Intent intent=new Intent(updatePassword.this,deleteProile.class);
            startActivity(intent);
            //  finish();

        }
        else if (id==R.id.menu_logout) {
            authProfile.signOut();
            Toast.makeText(updatePassword.this, "Logged Out", Toast.LENGTH_SHORT).show();
            Intent intent=new Intent(updatePassword.this,MainActivity.class);

            //clear stack to prevent coming back tosame page
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();//close user profile activity

        }
        else{
            Toast.makeText(updatePassword.this, "something went wrong!", Toast.LENGTH_SHORT).show();
        }
        return super.onOptionsItemSelected(item);
    }
}