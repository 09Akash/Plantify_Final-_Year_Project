package com.example.plantify.Adapters;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.text.format.DateFormat;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;


import com.example.plantify.Model.ModelPost;
import com.example.plantify.PostDetails;
import com.example.plantify.R;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.Query;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.squareup.picasso.Picasso;

import java.util.Calendar;
import java.util.List;
import java.util.Locale;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class AdapterPost extends RecyclerView.Adapter<AdapterPost.MyHolder> {
    Context context;
    List<ModelPost> postList ;
    String myEmail;
    String myName;
    private DatabaseReference likesRef;
    private DatabaseReference postsRef;
    boolean mProcessLike= false;
    public AdapterPost(Context context, List<ModelPost> postList) {
        this.context = context;
        this.postList = postList;
        myEmail = FirebaseAuth.getInstance().getCurrentUser().getEmail();
        myName = FirebaseAuth.getInstance().getCurrentUser().getDisplayName();
        likesRef=FirebaseDatabase.getInstance().getReference().child("Likes");
        postsRef=FirebaseDatabase.getInstance().getReference().child("Posts");

    }

    @NonNull
    @Override
    public MyHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        //inflate layout row_post.xml
        View view= LayoutInflater.from(context).inflate(R.layout.row_posts,parent,false);
        return new MyHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyHolder holder, @SuppressLint("RecyclerView") int position) {
        //get data
        //  final String uid=postList.get(position).getuId();
        String pid=postList.get(position).getpId();
        String uEmail=postList.get(position).getuEmail();
        String pTitle=postList.get(position).getpTitle();

        //edited yt
    //    String pfullusername=postList.get(position).getpfullusername();


        String pDesc=postList.get(position).getpDesc();
        String pTime=postList.get(position).getpTime();
        String pImage=postList.get(position).getpImage();
        String uName=postList.get(position).getuName();
        String pLikes = postList.get(position).getpLikes();
        String pComments = postList.get(position).getpComments();

        Calendar c=Calendar.getInstance(Locale.getDefault());
        c.setTimeInMillis(Long.parseLong(pTime));
        String ptime = DateFormat.format("dd/MM/yyyy hh:mm:aa",c).toString();


        //edited yt
        holder.uNameTv.setText(uName);
        //holder.uNameTv.setText(pfullusername);
        holder.pTitleTv.setText(pTitle);

        holder.pTimeTv.setText(ptime);
        holder.pDesctv.setText(pDesc);
        holder.pLikesTv.setText(pLikes+" Likes");
        holder.pCommentsTv.setText(pComments+" Comments");
        setLikes(holder,pid);

        //set post img
        if(pImage.equals("noImage")){
            //hide imageview
            holder.pImageIv.setVisibility(View.GONE);
        }else{
            holder.pImageIv.setVisibility(View.VISIBLE);
            try{
                // Picasso.get().load(pImage).into(holder.uPicture)
                // Picasso.with(profilePictureActivity.this).load(uri).into(imageview_profile_picture);
                Picasso.with(context).load(pImage).into(holder.pImageIv);
            }catch (Exception e){

            }
        }
        //handle button click
        holder.moreBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowMoreOptions(holder.moreBtn,uEmail,myEmail,pid,pImage);



            }
        });

        holder.likeBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int pLikes= Integer.parseInt((String) postList.get(position).getpLikes());


                mProcessLike= true;
                String postIde=postList.get(position).getpId();
                likesRef.addValueEventListener(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        if(mProcessLike){
                            if(snapshot.child(postIde).hasChild(myName)){
                                postsRef.child(postIde).child("pLikes").setValue(""+(pLikes-1));
                                likesRef.child(postIde).child(myName).removeValue();
                                mProcessLike=false;
                            }
                            else {
                                postsRef.child(postIde).child("pLikes").setValue(""+(pLikes+1));
                                likesRef.child(postIde).child(myName).setValue("Liked");
                                mProcessLike=false;
                            }
                        }
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {

                    }
                });
                // Toast.makeText(context, "Like ", Toast.LENGTH_SHORT).show();
            }
        });
        holder.commentBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent = new Intent(context, PostDetails.class);
                intent.putExtra("postId",pid);
                context.startActivity(intent);
            }
        });
        holder.shareBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Toast.makeText(context, "Share ", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void setLikes(MyHolder holder, String postKey) {
        likesRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if(snapshot.child(postKey).hasChild(myName)){
                    holder.likeBtn.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.ic_liked,0,0,0);
                    holder.likeBtn.setText("Liked");
                }else{
                    holder.likeBtn.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.ic_like,0,0,0);
                    holder.likeBtn.setText("Like");
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });
    }

    private void ShowMoreOptions(ImageButton moreBtn, String uEmail, String myEmail, String pid, String pImage) {
        //creating pop up menu currently having options delete ,we will add more options later
        PopupMenu popupMenu = new PopupMenu(context,moreBtn, Gravity.END);
        if(myEmail.equals(uEmail)){
            //add items in menu
            popupMenu.getMenu().add(Menu.NONE,0,0,"Delete");
        }
        popupMenu.getMenu().add(Menu.NONE,2,0,"View Detail");

        //item click listener
        popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
            @Override
            public boolean onMenuItemClick(MenuItem menuItem) {
                int id  =menuItem.getItemId();
                if(id==0){
                    //delete is clicked
                    beginDelete(pid,pImage);
                }
                else if(id==1){
                    Intent intent = new Intent(context,PostDetails.class);
                    intent.putExtra("postId",pid);
                    context.startActivity(intent);
                }
                return false;
            }
        });
        //show menu
        popupMenu.show();
    }

    private void beginDelete(String pid, String pImage) {
        if(pImage.equals("noImage")){
            deleteWithoutImage(pid);
        }else{
            deleteWithImage(pid,pImage);
        }
    }

    private void deleteWithImage(String pid, String pImage) {
        ProgressDialog pd= new ProgressDialog(context);
        pd.setMessage("Deleting..");

        StorageReference picRef = FirebaseStorage.getInstance().getReferenceFromUrl(pImage);
        picRef.delete()
                .addOnSuccessListener(new OnSuccessListener<Void>() {
                    @Override
                    public void onSuccess(Void unused) {
                        Query fquery =FirebaseDatabase.getInstance().getReference("Posts").orderByChild("pId").equalTo(pid);
                        fquery.addListenerForSingleValueEvent(new ValueEventListener() {
                            @Override
                            public void onDataChange(@NonNull DataSnapshot snapshot) {
                                for(DataSnapshot ds: snapshot.getChildren()){
                                    ds.getRef().removeValue();
                                }
                                Toast.makeText(context, "Deleted Successfully", Toast.LENGTH_SHORT).show();
                                pd.dismiss();
                            }

                            @Override
                            public void onCancelled(@NonNull DatabaseError error) {

                            }
                        });
                    }
                })
                .addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        pd.dismiss();
                        Toast.makeText(context, ""+e.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });
    }

    private void deleteWithoutImage(String pid) {
        ProgressDialog pd= new ProgressDialog(context);
        pd.setMessage("Deleting..");

        Query fquery =FirebaseDatabase.getInstance().getReference("Posts").orderByChild("pId").equalTo(pid);
        fquery.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                for(DataSnapshot ds: snapshot.getChildren()){
                    ds.getRef().removeValue();
                }
                Toast.makeText(context, "Deleted Successfully", Toast.LENGTH_SHORT).show();
                pd.dismiss();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });
    }


    @Override
    public int getItemCount() {
        return postList.size();
    }

    //view holder clAss
    class MyHolder extends RecyclerView.ViewHolder{


        //views from row_post.xml
        ImageView uPicture,pImageIv;
        TextView uNameTv,pTimeTv,pTitleTv,pDesctv,pLikesTv,pCommentsTv;
        ImageButton moreBtn;
        Button likeBtn,commentBtn,shareBtn;

        public MyHolder(@NonNull View itemView) {
            super(itemView);

            pImageIv = itemView.findViewById(R.id.pImageIv);
            uNameTv = itemView.findViewById(R.id.uNameTv);
            pTimeTv = itemView.findViewById(R.id.pTimeTv);
            pTitleTv = itemView.findViewById(R.id.pTitleTv);
            pDesctv = itemView.findViewById(R.id.pDescriptionTv);
            pLikesTv = itemView.findViewById(R.id.pLikesTv);
            pCommentsTv = itemView.findViewById(R.id.pCommentsTv);
            moreBtn = itemView.findViewById(R.id.moreBtn);
            likeBtn = itemView.findViewById(R.id.likeBtn);
            shareBtn = itemView.findViewById(R.id.shareBtn);
            commentBtn = itemView.findViewById(R.id.coomentBtn);
        }
    }
}
