package com.example.plantify.Adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.plantify.R;
import com.example.plantify.Model.ModelUser;
import com.squareup.picasso.Picasso;

import java.util.List;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class AdapterUser extends  RecyclerView.Adapter<AdapterUser.Myholder>{
    @NonNull
    Context context;
    List<ModelUser> userList;

    //constructor

    public AdapterUser(@NonNull Context context, List<ModelUser> userList) {
        this.context = context;
        this.userList = userList;
    }

    @Override
    public Myholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        //inflate layout row_user.xml
        View view = LayoutInflater.from(context).inflate(R.layout.row_users,parent,false);

        return new Myholder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull Myholder holder, int position) {
//get data
        String userImage =userList.get(position).getDisplayPics();
        String userName = userList.get(position).getFullName();
        String userEmail = userList.get(position).getEmail();

        //set data
        holder.mEmailTv.setText(userEmail);
        holder.mNameTV.setText(userName);
        try {
            Picasso.with(context).load(userImage)
                    .placeholder(R.drawable.profilepicture)
                    .into(holder.mavatarIv);
        }catch (Exception e){

        }

        //handle item click
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(context, ""+userEmail, Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public int getItemCount() {
        return userList.size();
    }

    //view holder class
    class Myholder extends RecyclerView.ViewHolder{
        ImageView mavatarIv;
        TextView mNameTV,mEmailTv;


        public Myholder(@NonNull View itemView) {
            super(itemView);

            //init view
            mavatarIv= itemView.findViewById(R.id.AvatarIV);
            mNameTV=itemView.findViewById(R.id.nameTv);
            mEmailTv=itemView.findViewById(R.id.emailTv);
        }
    }
}
