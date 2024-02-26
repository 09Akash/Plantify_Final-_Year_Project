package com.example.plantify.Adapters;


import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.plantify.Model.ModelComment;
import com.example.plantify.R;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.List;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class AdapterComment extends RecyclerView.Adapter<AdapterComment.MyHolder> {

    Context context;
    List<ModelComment> commentList;
    String myEmail,postId;

    public AdapterComment(Context context, List<ModelComment> commentList, String myEmail, String postId) {
        this.context = context;
        this.commentList = commentList;
        this.myEmail = myEmail;
        this.postId = postId;
    }


    @NonNull
    @Override
    public MyHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.row_comments,parent,false);
        return new MyHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyHolder holder, int position) {
        String uName = commentList.get(position).getuName();
        String uEmail=commentList.get(position).getuEmail();
        String cId = commentList.get(position).getcId();
        String comment= commentList.get(position).getComment();
        String timeStamp = commentList.get(position).getTimeStamp();


//        Calendar c=Calendar.getInstance(Locale.getDefault());
//        c.setTimeInMillis(Long.parseLong(timeStamp));
//        String ptime = DateFormat.format("dd/MM/yyyy hh:mm:aa",c).toString();

        holder.nameTv.setText(uName);
        holder.commentTv.setText(comment);
        //   holder.timeTv.setText(ptime);

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // if(uEmail.equals(myEmail)){
                AlertDialog.Builder builder=new AlertDialog.Builder(view.getRootView().getContext());
                builder.setTitle("Delete");
                builder.setMessage("Do you really want to delete this comment ?");
                builder.setPositiveButton("Delete", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        deleteComment(cId);
                    }
                });
                builder.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface.dismiss();
                    }
                });
                builder.create().show();
                //  }
                //else{
                //      Toast.makeText(context, "Can't delete others comment..", Toast.LENGTH_SHORT).show();
                // }
            }
        });


    }

    private void deleteComment(String cid) {
        DatabaseReference ref= FirebaseDatabase.getInstance().getReference("Posts").child(postId);
        ref.child("Comments").child(cid).removeValue();
        ref.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                String comments = ""+snapshot.child("pComments").getValue();
                int newCommentBal= Integer.parseInt(comments)-1;
                ref.child("pComments").setValue(""+newCommentBal);
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });
    }

    @Override
    public int getItemCount() {
        return commentList.size();
    }

    class MyHolder extends RecyclerView.ViewHolder{
        ImageView avtarIv;
        TextView nameTv,commentTv,timeTv;

        public MyHolder(@NonNull View itemView) {
            super(itemView);
            avtarIv =itemView.findViewById(R.id.avatarIv);
            nameTv =itemView.findViewById(R.id.nameTv);
            commentTv =itemView.findViewById(R.id.commentTv);
            //timeTv =itemView.findViewById(R.id.timeTv);

        }
    }
}
