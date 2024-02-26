package com.example.plantify.Fragments;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.Toast;

import com.example.plantify.Adapters.AdapterPost;
import com.example.plantify.AddPostActivity;
import com.example.plantify.Login_activity;
import com.example.plantify.Model.ModelPost;
import com.example.plantify.R;
import com.example.plantify.Register_activity;
import com.example.plantify.x_potato;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

public class Postsfragment extends Fragment {

    FirebaseAuth firebaseAuth;
    CardView _post_logincard;
    ProgressBar progressbar;
    Button button_post_register,button_post_login;
    RecyclerView recyclerView;

    FloatingActionButton floatBtn;
    List<ModelPost> postList;
    AdapterPost adapterPost;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_postsfragment, container, false);
        firebaseAuth=FirebaseAuth.getInstance();
        FirebaseUser firebaseUser=firebaseAuth.getCurrentUser();

        FloatingActionButton floatBtn = view.findViewById(R.id.floatBtn);
        floatBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(getActivity(), AddPostActivity.class);
                if(firebaseUser!=null){
                    startActivity(intent);
                }
                else{
                    Toast.makeText(Postsfragment.this.getActivity(), "Please Login", Toast.LENGTH_SHORT).show();
                }

            }
        });


        progressbar=(ProgressBar)view.findViewById(R.id.progressbar);
        _post_logincard=(CardView)view.findViewById(R.id._post_logincard);
        button_post_login=(Button) view.findViewById(R.id.button_post_login);
        button_post_register=(Button)view.findViewById(R.id.button_post_register);


        firebaseAuth=FirebaseAuth.getInstance();
        //recycler views and its properties
        recyclerView= view.findViewById(R.id.postsRecyclerview);
        LinearLayoutManager layoutManager = new LinearLayoutManager(getActivity());
        //show newest post first , for this load from last
        layoutManager.setStackFromEnd(true);
        layoutManager.setReverseLayout(true);
        //set layout to recycler view
        recyclerView.setLayoutManager(layoutManager);
        //init  post list
        postList= new ArrayList<>();



        if(firebaseUser!=null){
            checkIfEmailisVerified(firebaseUser);
            //progressbar.setVisibility(View.VISIBLE);
            loadPost();
        }
        else {
            _post_logincard.setVisibility(View.VISIBLE);

            button_post_login.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(getActivity(), Login_activity.class);
                    startActivity(intent);
                }
            });
            button_post_register.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(getActivity(), Register_activity.class);
                    startActivity(intent);
                }
            });

        }


        return view;




    }



    private void checkIfEmailisVerified(FirebaseUser firebaseUser) {
        if(!firebaseUser.isEmailVerified()){
            showAlertDialog();

        }

    }

    private void showAlertDialog() {
        //setup alert builer
        AlertDialog.Builder builder=new AlertDialog.Builder(Postsfragment.this.getActivity());
        builder.setTitle("email is not Verified");
        builder.setMessage("please verify your email. You cannot login without email verification next time.");
        //open email if user taps continue
        builder.setPositiveButton("Continue", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                Intent intent = new Intent(Intent.ACTION_MAIN);
                intent.addCategory(Intent.CATEGORY_APP_EMAIL);
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);//open email in new window not in our app
                startActivity(intent);
            }

        });
    }


    private void loadPost() {
        //path of all post
        DatabaseReference ref= FirebaseDatabase.getInstance().getReference("Posts");
        //get all data from this ref
        ref.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                postList.clear();
                for(DataSnapshot ds: snapshot.getChildren()){
                    ModelPost modelPost = ds.getValue(ModelPost.class);
                    postList.add(modelPost);

                    //adapter
                    adapterPost =new AdapterPost(getActivity(),postList);
                    //set adapter to recycler view
                    recyclerView.setAdapter(adapterPost);
                }
               // progressbar.setVisibility(View.GONE);
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
//in case of error
                Toast.makeText(getActivity(), ""+error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void searchPost(String searchQuery){

    }

    private void openactivity(){
        Intent intent=new Intent(this.getActivity(), x_potato.class);
        startActivity(intent);
    }
}
