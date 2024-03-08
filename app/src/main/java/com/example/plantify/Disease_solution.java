package com.example.plantify;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

public class Disease_solution extends AppCompatActivity {
TextView textviewset,diseaseDescription,textviewSolution;

//ImageView setimg1,setimg2,setimg3,setimg4;

ImageView review1,review2,review3;

String dis;

String diseasepreicted;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_disease_solution);

        review1=(ImageView)findViewById(R.id.review1);

        review2=(ImageView)findViewById(R.id.review2);

        review3=(ImageView)findViewById(R.id.review3);

        review1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(Disease_solution.this, "sad", Toast.LENGTH_SHORT).show();
            }
        });

        review2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(Disease_solution.this, "Neutral", Toast.LENGTH_SHORT).show();
            }
        });
        
        review3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(Disease_solution.this, "Very Happy", Toast.LENGTH_SHORT).show();
            }
        });

        textviewset=(TextView) findViewById(R.id.textviewset);
        diseaseDescription=(TextView)findViewById(R.id.diseaseDescription);
        textviewSolution=(TextView)findViewById(R.id.textviewSolution);


        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            diseasepreicted = extras.getString("key");

            //The key argument here must match that used in the other activity
            dis=diseasepreicted;

        }
//        setimg1=findViewById(R.id.setimg1);
//        setimg2=findViewById(R.id.setimg2);
//        setimg3=findViewById(R.id.setimg3);
//        setimg4=findViewById(R.id.setimg4);

        /**
         setimg1.setImageResource(R.drawable.);
         setimg2.setImageResource(R.drawable.);
         setimg3.setImageResource(R.drawable.);
         setimg4.setImageResource(R.drawable.);
         **/



        //potato


        if(dis.equals("Disease : Potato Early Blight")){

            textviewset.setText(dis);
            diseaseDescription.setText("Potato early blight disease is caused by the fungal pathogen Alternaria solani.\n" +
                    "\n" +
                    "The disease leads to small, dark, and sunken lesions on potato leaves, stems, and tubers.\n" +
                    "\n" +
                    "These lesions can merge and cause significant damage to the plant, reducing yield.\n" +
                    "\n" +
                    "The fungus thrives in warm, humid conditions and can spread through contaminated soil and plant material.\n" +
                    "\n" +
                    "Early detection and management are essential to prevent economic losses in potato production.");


            textviewSolution.setText("Cultural practices, such as crop rotation, removing infected plant parts, and use of resistant potato varieties, can help manage early blight disease.\n" +
                    "\n" +
                    "Fungicides can also be effective in controlling the disease, but their effectiveness may decrease over time.\n" +
                    "\n" +
                    "Integrated pest management strategies, which combine cultural practices, resistant varieties, and judicious use of fungicides, can provide effective prevention and management of early blight disease.\n" +
                    "\n" +
                    "Regular monitoring of potato crops for symptoms of the disease can aid in early detection and timely intervention.\n" +
                    "\n" +
                    "Overall, the goal is to minimize the impact of the disease on potato production through a combination of preventive measures and management strategies.");

//            setimg1.setImageResource(R.drawable.z_peb_a);
//            setimg2.setImageResource(R.drawable.z_peb_b);
//            setimg3.setImageResource(R.drawable.z_peb_c);
//            setimg4.setImageResource(R.drawable.z_peb_d);
        }

        else if (dis.equals( "Disease : Potato Late blight")) {
            textviewset.setText(dis);
            diseaseDescription.setText("Potato late blight is a devastating plant disease caused by the pathogen Phytophthora infestans.\n" +
                    "\n" +
                    "It can infect all aerial parts of the plant and cause significant yield losses in potato crops.\n" +
                    "\n" +
                    "Symptoms include dark lesions on leaves, stems, and tubers, as well as a white mold growth on the undersides of leaves in humid conditions.\n" +
                    "\n" +
                    "The disease spreads rapidly in wet and cool weather, making it a significant threat to potato production in many regions of the world.\n" +
                    "\n" +
                    "Effective management strategies include planting resistant potato varieties, practicing good crop hygiene, and using fungicides.");

            textviewSolution.setText("Plant resistant potato varieties that are less susceptible to late blight.\n" +
                    "\n" +
                    "Practice good crop hygiene, such as removing infected plant debris from the field and rotating crops.\n" +
                    "\n" +
                    "Use fungicides, but make sure to follow the instructions carefully and rotate between different modes of action to prevent the pathogen from developing resistance.\n" +
                    "\n" +
                    "Monitor the weather closely and adjust management practices accordingly, such as increasing fungicide application frequency during periods of high humidity.\n" +
                    "\n" +
                    "Consider using cultural methods like intercropping with non-host plants or applying biocontrol agents to suppress the pathogen.\n" +
                    "\n" );
//            setimg1.setImageResource(R.drawable.z_potatolb_a);
//            setimg2.setImageResource(R.drawable.z_potatolb_b);
//            setimg3.setImageResource(R.drawable.z_potatolb_c);
//            setimg4.setImageResource(R.drawable.z_potatolb_d);
        }

        //tomato


        else if (dis.equals("Disease : Tomato Bacterial spot")) {
            textviewset.setText(dis);
            diseaseDescription.setText("Tomato bacterial spot is a disease caused by the bacterium Xanthomonas campestris pv. vesicatoria.\n" +
                    "\n" +
                    "Symptoms include small, water-soaked spots on leaves and fruit that eventually turn brown and sunken with a yellow halo.\n" +
                    "\n" +
                    "The spots may coalesce and form large lesions that can cause defoliation and fruit drop.\n" +
                    "\n" +
                    "The disease is spread by splashing water and contact with infected plant debris, and is favored by warm and humid conditions.\n" +
                    "\n" +
                    "Infected seeds and transplants can also introduce the pathogen into the field.");

            textviewSolution.setText("Plant resistant tomato varieties that are less susceptible to bacterial spot.\n" +
                    "\n" +
                    "Practice good crop hygiene by removing infected plant debris from the field and rotating crops.\n" +
                    "\n" +
                    "Use copper-based fungicides, but make sure to follow the instructions carefully and avoid using them excessively to prevent phytotoxicity.\n" +
                    "\n" +
                    "Adjust irrigation practices to minimize water splash and leaf wetness, and improve air circulation within the crop.\n" +
                    "\n" +
                    "Consider using cultural methods like intercropping with non-host plants or applying biocontrol agents to suppress the pathogen.");
//            setimg1.setImageResource(R.drawable.strawberry_bg);

        }
        else if (dis.equals( "Disease : Tomato Early blight")) {
            textviewset.setText(dis);
            diseaseDescription.setText("Tomato early blight is a fungal disease caused by Alternaria solani.\n" +
                    "\n" +
                    "Symptoms include small, dark spots on older leaves that eventually enlarge and develop a concentric ring pattern, as well as stem lesions and fruit spots.\n" +
                    "\n" +
                    "Severe infections can cause significant defoliation and reduce fruit quality and yield.\n" +
                    "\n" +
                    "The disease is favored by warm and humid conditions, and can survive in infected plant debris and soil for several years.\n" +
                    "\n" +
                    "It can also be introduced into the field through infected seeds and transplants.");

            textviewSolution.setText("Plant resistant tomato varieties that are less susceptible to early blight.\n" +
                    "\n" +
                    "Practice good crop hygiene by removing infected plant debris from the field and rotating crops.\n" +
                    "\n" +
                    "Use fungicides, but make sure to follow the instructions carefully and rotate between different modes of action to prevent the pathogen from developing resistance.\n" +
                    "\n" +
                    "Adjust irrigation practices to minimize leaf wetness and improve air circulation within the crop.\n" +
                    "\n" +
                    "Consider using cultural methods like intercropping with non-host plants or applying biocontrol agents to suppress the pathogen.");
//            setimg1.setImageResource(R.drawable.strawberry_bg);
        }

        else if (dis.equals("Disease :  Tomato Late blight")) {
            textviewset.setText(dis);
            diseaseDescription.setText("Tomato late blight is a destructive fungal disease caused by Phytophthora infestans.\n" +
                    "\n" +
                    "Symptoms include water-soaked lesions on leaves that rapidly enlarge and turn brown, as well as stem lesions and fruit rot.\n" +
                    "\n" +
                    "The disease can cause significant defoliation and complete crop loss within a few days under favorable conditions.\n" +
                    "\n" +
                    "It is favored by cool and humid weather, and can spread rapidly through wind-dispersed spores.\n" +
                    "\n" +
                    "Infected seeds and transplants can also introduce the pathogen into the field.");

            textviewSolution.setText("Plant resistant tomato varieties that are less susceptible to late blight.\n" +
                    "\n" +
                    "Practice good crop hygiene by removing infected plant debris from the field and rotating crops.\n" +
                    "\n" +
                    "Use fungicides, but make sure to follow the instructions carefully and rotate between different modes of action to prevent the pathogen from developing resistance.\n" +
                    "\n" +
                    "Monitor the weather closely and adjust management practices accordingly, such as increasing fungicide application frequency during periods of high humidity.\n" +
                    "\n" +
                    "Consider using cultural methods like intercropping with non-host plants or applying biocontrol agents to suppress the pathogen.");
//            setimg1.setImageResource(R.drawable.strawberry_bg);

        }

        else if (dis.equals( "Disease : Tomato Leaf_Mold")) {
            textviewset.setText(dis);
            diseaseDescription.setText("Tomato leaf mold is a fungal disease caused by Passalora fulva.\n" +
                    "\n" +
                    "Symptoms include pale yellow spots on the upper surface of leaves that eventually turn brown and develop a velvety mold growth on the underside of leaves.\n" +
                    "\n" +
                    "The disease can cause significant defoliation and reduce fruit quality and yield.\n" +
                    "\n" +
                    "It is favored by high humidity and temperatures between 68-86°F (20-30°C).\n" +
                    "\n" +
                    "The pathogen can overwinter in infected plant debris and is often introduced into the field through infected seeds and transplants.");

            textviewSolution.setText("Plant resistant tomato varieties that are less susceptible to leaf mold.\n" +
                    "\n" +
                    "Practice good crop hygiene by removing infected plant debris from the field and rotating crops.\n" +
                    "\n" +
                    "Use fungicides, but make sure to follow the instructions carefully and rotate between different modes of action to prevent the pathogen from developing resistance.\n" +
                    "\n" +
                    "Adjust irrigation practices to minimize leaf wetness and improve air circulation within the crop.\n" +
                    "\n" +
                    "Consider using cultural methods like intercropping with non-host plants or applying biocontrol agents to suppress the pathogen.");
//            setimg1.setImageResource(R.drawable.strawberry_bg);
        }

        //pepperbell

        else if (dis.equals("Disease : Pepper_Bell Bacterial spot")) {
            textviewset.setText(dis);
            diseaseDescription.setText("Pepper bell bacterial spot is a disease caused by the bacterium Xanthomonas campestris pv. vesicatoria.\n" +
                    "\n" +
                    "Symptoms include small, water-soaked lesions on leaves and fruit that eventually turn brown and sunken with a yellow halo.\n" +
                    "\n" +
                    "The spots may coalesce and form large lesions that can cause defoliation and fruit drop.\n" +
                    "\n" +
                    "The disease is spread by splashing water and contact with infected plant debris, and is favored by warm and humid conditions.\n" +
                    "\n" +
                    "Infected seeds and transplants can also introduce the pathogen into the field.");

            textviewSolution.setText("Plant resistant pepper bell varieties that are less susceptible to bacterial spot.\n" +
                    "\n" +
                    "Practice good crop hygiene by removing infected plant debris from the field and rotating crops.\n" +
                    "\n" +
                    "Use copper-based bactericides, but make sure to follow the instructions carefully and avoid using them excessively to prevent phytotoxicity.\n" +
                    "\n" +
                    "Adjust irrigation practices to minimize water splash and leaf wetness, and improve air circulation within the crop.\n" +
                    "\n" +
                    "Consider using cultural methods like intercropping with non-host plants or applying biocontrol agents to suppress the pathogen.");
//            setimg1.setImageResource(R.drawable.z_peb_a);
//            setimg2.setImageResource(R.drawable.z_peb_b);
//            setimg3.setImageResource(R.drawable.z_peb_c);
//            setimg4.setImageResource(R.drawable.z_peb_d);
        }


        //corn


        else if (dis.equals("Disease : Cercospora leaf spot Gray leaf spot ")) {
            textviewset.setText(dis);
            diseaseDescription.setText("Cercospora leaf spot and Gray leaf spot are fungal diseases that can affect several crops, including corn and soybean.\n" +
                    "\n" +
                    "Symptoms include circular to oblong brown lesions with a yellow halo on leaves, which can coalesce and cause significant defoliation.\n" +
                    "\n" +
                    "The diseases are favored by warm and humid weather, and can survive in infected plant debris and soil for several years.\n" +
                    "\n" +
                    "They can also be introduced into the field through infected seeds and residues on farm equipment.\n" +
                    "\n" +
                    "The severity of the diseases can be influenced by factors such as crop density, tillage practices, and the use of fungicides.");

            textviewSolution.setText("Plant resistant varieties that are less susceptible to Cercospora leaf spot and Gray leaf spot.\n" +
                    "\n" +
                    "Practice good crop hygiene by removing infected plant debris from the field and rotating crops.\n" +
                    "\n" +
                    "Use fungicides, but make sure to follow the instructions carefully and rotate between different modes of action to prevent the pathogens from developing resistance.\n" +
                    "\n" +
                    "Adjust planting density and tillage practices to improve air circulation and reduce humidity within the crop.\n" +
                    "\n" +
                    "Consider using cultural methods like intercropping with non-host plants or applying biocontrol agents to suppress the pathogens.");
//            setimg1.setImageResource(R.drawable.z_corn_gray_leaf_spot_d);
//            setimg2.setImageResource(R.drawable.z_corn_gray_leaf_spot_a);
//            setimg3.setImageResource(R.drawable.z_corn_gray_leaf_spot_b);
//            setimg4.setImageResource(R.drawable.z_corn_gray_leaf_spot_c);

        }
        else if (dis.equals( "Disease : Common rust")) {
            textviewset.setText(dis);
            diseaseDescription.setText("Common rust is a fungal disease that affects corn plants.\n" +
                    "\n" +
                    "Symptoms include small, circular to elongated brownish-orange pustules on leaves, which can rupture and release powdery orange spores.\n" +
                    "\n" +
                    "The disease is favored by warm temperatures between 68-77°F (20-25°C) and high humidity.\n" +
                    "\n" +
                    "It can be introduced into the field through infected plant debris and windborne spores from neighboring fields.\n" +
                    "\n" +
                    "Common rust is typically not a major threat to corn yields, but severe infections can cause premature leaf drop and reduce photosynthetic capacity.");

            textviewSolution.setText("Plant resistant corn varieties that are less susceptible to common rust.\n" +
                    "\n" +
                    "Practice good crop hygiene by removing infected plant debris from the field and rotating crops.\n" +
                    "\n" +
                    "Use fungicides, but make sure to follow the instructions carefully and apply them preventively when conditions are favorable for disease development.\n" +
                    "\n" +
                    "Adjust planting density and tillage practices to improve air circulation and reduce humidity within the crop.\n" +
                    "\n" +
                    "Monitor the crop regularly for signs of common rust and take action if the disease reaches economic thresholds.");
//            setimg1.setImageResource(R.drawable.z_corn_common_rust_a);
//            setimg2.setImageResource(R.drawable.z_corn_common_rust_b);
//            setimg3.setImageResource(R.drawable.z_corn_common_rust_c);
//            setimg4.setImageResource(R.drawable.z_corn_common_rust_d);

        }
        else if (dis.equals("Disease : Northern_Leaf_Blight")) {
            textviewset.setText(dis);
            diseaseDescription.setText("Northern leaf blight is a fungal disease that affects corn plants.\n" +
                    "\n" +
                    "Symptoms include cigar-shaped brown lesions on leaves, which can elongate and cause significant defoliation in severe infections.\n" +
                    "\n" +
                    "The disease is favored by moderate temperatures between 65-80°F (18-27°C), high humidity, and prolonged leaf wetness.\n" +
                    "\n" +
                    "It can be introduced into the field through infected plant debris and windborne spores from neighboring fields.\n" +
                    "\n" +
                    "Northern leaf blight can cause significant yield losses if left unmanaged.");

            textviewSolution.setText("Plant resistant corn varieties that are less susceptible to northern leaf blight.\n" +
                    "\n" +
                    "Practice good crop hygiene by removing infected plant debris from the field and rotating crops.\n" +
                    "\n" +
                    "Use fungicides, but make sure to follow the instructions carefully and apply them preventively when conditions are favorable for disease development.\n" +
                    "\n" +
                    "Adjust planting density and tillage practices to improve air circulation and reduce humidity within the crop.\n" +
                    "\n" +
                    "Monitor the crop regularly for signs of northern leaf blight and take action if the disease reaches economic thresholds");
//            setimg1.setImageResource(R.drawable.z_corn_northern_leaf_blight_a);
//            setimg2.setImageResource(R.drawable.z_corn_northern_leaf_blight_b);
//            setimg3.setImageResource(R.drawable.z_corn_northern_leaf_blight_c);
//            setimg4.setImageResource(R.drawable.z_corn_northern_leaf_blight_d);

        }

        //cherry


        else if (dis.equals("Disease: Cherry Powdery mildew")) {
            textviewset.setText(dis);
            diseaseDescription.setText("Cherry powdery mildew is a fungal disease that affects cherry trees.\n" +
                    "\n" +
                    "Symptoms include a white powdery coating on leaves, shoots, and fruit.\n" +
                    "\n" +
                    "The disease is favored by warm, dry conditions and high humidity.\n" +
                    "\n" +
                    "It can spread rapidly in crowded plantings or where air circulation is poor.\n" +
                    "\n" +
                    "Cherry powdery mildew can reduce fruit quality and yield if left unmanaged.");

            textviewSolution.setText("Plant resistant cherry varieties that are less susceptible to powdery mildew.\n" +
                    "\n" +
                    "Prune trees regularly to improve air circulation and reduce humidity within the canopy.\n" +
                    "\n" +
                    "Use fungicides, but make sure to follow the instructions carefully and apply them preventively when conditions are favorable for disease development.\n" +
                    "\n" +
                    "Remove infected plant material from the orchard and dispose of it properly.\n" +
                    "\n" +
                    "Monitor the orchard regularly for signs of powdery mildew and take action if the disease reaches economic thresholds.");
//            setimg1.setImageResource(R.drawable.z_cherry_powdery_midew_a);
//            setimg2.setImageResource(R.drawable.z_cherry_powdery_midew_b);
//            setimg3.setImageResource(R.drawable.z_cherry_powdery_midew_c);
//            setimg4.setImageResource(R.drawable.z_cherry_powdery_midew_d);

        }


        //grapes

        else if (dis.equals("Disease : Grape Black rot")) {
            textviewset.setText(dis);
            diseaseDescription.setText("Grape black rot is a fungal disease that affects grapevines.\n" +
                    "\n" +
                    "Symptoms include small, circular, brown lesions on leaves, which can expand and cause defoliation in severe infections.\n" +
                    "\n" +
                    "The disease is favored by warm, humid weather and can spread rapidly in crowded plantings or where air circulation is poor.\n" +
                    "\n" +
                    "Infected fruit develops small, black spots that can lead to fruit rot and berry drop.\n" +
                    "\n" +
                    "Grape black rot can cause significant yield losses if left unmanaged.");

            textviewSolution.setText("Plant resistant grape varieties that are less susceptible to black rot.\n" +
                    "\n" +
                    "Prune vines regularly to improve air circulation and reduce humidity within the canopy.\n" +
                    "\n" +
                    "Use fungicides, but make sure to follow the instructions carefully and apply them preventively when conditions are favorable for disease development.\n" +
                    "\n" +
                    "Remove infected plant material from the vineyard and dispose of it properly.\n" +
                    "\n" +
                    "Monitor the vineyard regularly for signs of black rot and take action if the disease reaches economic thresholds.");
//            setimg1.setImageResource(R.drawable.z_grape_black_rot_a);
//            setimg2.setImageResource(R.drawable.z_grape_black_rot_b);
//            setimg3.setImageResource(R.drawable.z_grape_black_rot_c);
//            setimg4.setImageResource(R.drawable.z_grape_black_rot_d);


        }
        else if (dis.equals("Disease : Grape Esca (Black_Measles)")) {
            textviewset.setText(dis);
            diseaseDescription.setText("Grape Esca, also known as Black Measles, is a fungal disease that affects grapevines.\n" +
                    "\n" +
                    "Symptoms include yellowing between the veins of leaves, which then turn brown and die.\n" +
                    "\n" +
                    "Infected vines may also develop dark streaks in the wood and premature defoliation.\n" +
                    "\n" +
                    "The disease is caused by a complex of fungi that infect the roots, trunks, and branches of the grapevine.\n" +
                    "\n" +
                    "Grape Esca can cause significant yield losses if left unmanaged.");

            textviewSolution.setText("Plant certified disease-free grapevines and rootstocks.\n" +
                    "\n" +
                    "Prune vines regularly to remove infected wood and improve air circulation within the canopy.\n" +
                    "\n" +
                    "Use fungicides, but make sure to follow the instructions carefully and apply them preventively when conditions are favorable for disease development.\n" +
                    "\n" +
                    "Manage vine stress by avoiding over-fertilization or over-irrigation, which can make the vines more susceptible to Esca.\n" +
                    "\n" +
                    "Monitor the vineyard regularly for signs of Esca and take action if the disease reaches economic thresholds.");
//            setimg1.setImageResource(R.drawable.z_grape_esca_bm_a);
//            setimg2.setImageResource(R.drawable.z_grape_esca_bm_b);
//            setimg3.setImageResource(R.drawable.z_grape_esca_bm_c);
//            setimg4.setImageResource(R.drawable.z_grape_esca_bm_d);
        }

        else if (dis.equals("Grape Leaf blight (Isariopsis Leaf Spot)")) {
            textviewset.setText(dis);
            diseaseDescription.setText("Grape Leaf blight, also known as Isariopsis Leaf Spot, is a fungal disease that affects grape leaves.\n" +
                    "\n" +
                    "Symptoms include small, angular spots on leaves that may turn yellow and eventually brown with a reddish-purple border.\n" +
                    "\n" +
                    "Severe infections can lead to defoliation, which can reduce fruit quality and yield.\n" +
                    "\n" +
                    "The disease is caused by the fungus Isariopsis griseola and can be more prevalent in wet and humid conditions.\n" +
                    "\n" +
                    "Grape Leaf blight can cause significant damage if left unmanaged.");

            textviewSolution.setText("Plant disease-resistant grape varieties and rootstocks.\n" +
                    "\n" +
                    "Prune vines regularly to improve air circulation within the canopy and reduce humidity.\n" +
                    "\n" +
                    "Use fungicides, but make sure to follow the instructions carefully and apply them preventively when conditions are favorable for disease development.\n" +
                    "\n" +
                    "Monitor the vineyard regularly for signs of Isariopsis Leaf Spot and take action if the disease reaches economic thresholds.\n" +
                    "\n" +
                    "Practice good sanitation by removing infected leaves and debris from the vineyard.");
//            setimg1.setImageResource(R.drawable.z_grape_leaf_blight_a);
//            setimg2.setImageResource(R.drawable.z_grape_leaf_blight_b);
//            setimg3.setImageResource(R.drawable.z_grape_leaf_blight_c);
//            setimg4.setImageResource(R.drawable.z_grape_leaf_blight_d);
        }



        //peach
        else if (dis.equals("Disease : Peach Bacterial spot")) {
            textviewset.setText(dis);
            diseaseDescription.setText("Peach bacterial spot is a disease caused by the bacterium Xanthomonas arboricola pv. pruni.\n" +
                    "\n" +
                    "Symptoms include small, circular, water-soaked spots on leaves, fruit, and twigs that may turn dark and sunken with yellow halos.\n" +
                    "\n" +
                    "Infected fruit can become distorted, cracked, and drop prematurely, leading to reduced yield and fruit quality.\n" +
                    "\n" +
                    "The disease is more prevalent in warm and humid conditions, and can be spread by rain, wind, and contaminated tools and equipment.\n" +
                    "\n" +
                    "Peach bacterial spot can cause significant damage if left unmanaged.");

            textviewSolution.setText("Use resistant peach cultivars when available.\n" +
                    "\n" +
                    "Avoid overhead irrigation and minimize leaf wetness by using drip or furrow irrigation.\n" +
                    "\n" +
                    "Apply copper-based bactericides preventively in the spring before bud break and after harvest, following label instructions.\n" +
                    "\n" +
                    "Practice good sanitation by removing and destroying infected plant parts and debris from the orchard.\n" +
                    "\n" +
                    "Monitor the orchard regularly for symptoms and take action if the disease reaches economic thresholds.");
//            setimg1.setImageResource(R.drawable.z_peach_bacterial_spot_a);
//            setimg2.setImageResource(R.drawable.z_peach_bacterial_spot_b);
//            setimg3.setImageResource(R.drawable.z_peach_bacterial_spot_c);
//            setimg4.setImageResource(R.drawable.z_peach_bacterial_spot_d);
        }



        //apple


        else if (dis.equals("Disease : Apple_scab")) {
            textviewset.setText(dis);
            diseaseDescription.setText("Apple scab is a fungal disease caused by the pathogen Venturia inaequalis.\n" +
                    "\n" +
                    "Symptoms include olive-green or brownish-black spots on leaves, which may enlarge and turn yellow or brown with a velvety texture.\n" +
                    "\n" +
                    "Infected fruit can also develop brown, scabby lesions that may crack and become deformed, rendering them unmarketable.\n" +
                    "\n" +
                    "The disease is favored by cool and wet weather, and can spread rapidly in orchards with poor air circulation and sanitation.\n" +
                    "\n" +
                    "Apple scab can cause significant yield losses and reduce fruit quality if left untreated.");

            textviewSolution.setText("Plant resistant apple varieties when available.\n" +
                    "\n" +
                    "Practice good orchard sanitation by removing fallen leaves and debris, and avoiding excessive irrigation.\n" +
                    "\n" +
                    "Apply fungicides preventively in the spring before bud break and continue through the growing season as needed, following label instructions.\n" +
                    "\n" +
                    "Improve air circulation in the orchard by pruning trees to allow for better sunlight and airflow.\n" +
                    "\n" +
                    "Monitor the orchard regularly for symptoms and take action if the disease reaches economic thresholds.");
//            setimg1.setImageResource(R.drawable.z_appleas_a);
//            setimg2.setImageResource(R.drawable.z_appleas_c);
//            setimg3.setImageResource(R.drawable.z_pplas_b);
//            setimg4.setImageResource(R.drawable.z_appleas_d);

        }
        else if (dis.equals("Disease : Black_rot")) {
            textviewset.setText(dis);
            diseaseDescription.setText("Black rot in apples is caused by the fungus Botryosphaeria obtusa.\n" +
                    "\n" +
                    "Symptoms include cankers on branches and trunk, as well as sunken, circular lesions on fruit.\n" +
                    "\n" +
                    "Infected fruit will often develop dark, shriveled rot with concentric rings.\n" +
                    "\n" +
                    "Warm, wet weather and wounds on the fruit are ideal conditions for the disease to spread.\n" +
                    "\n" +
                    "The fungus overwinters in infected wood and can also be spread through infected pruning tools or by rain splash.\n" +
                    "\n" +
                    "\n");

            textviewSolution.setText("Cultural controls for black rot in apples include removing infected fruit and pruning out cankers during dry weather.\n" +
                    "\n" +
                    "Good orchard sanitation practices, such as removing and destroying fallen leaves and fruit, can also help reduce the spread of the disease.\n" +
                    "\n" +
                    "Fungicides can be effective when applied preventatively during periods of high disease pressure.\n" +
                    "\n" +
                    "Proper pruning techniques and training of the trees can also help to promote good air circulation and reduce the risk of infection.\n" +
                    "\n" +
                    "Additionally, choosing disease-resistant apple varieties and planting them in well-drained soil can help prevent the occurrence of black rot.");
//            setimg1.setImageResource(R.drawable.z_apple_black_rot_a);
//            setimg2.setImageResource(R.drawable.z_apple_black_rot_b);
//            setimg3.setImageResource(R.drawable.z_apple_black_rot_c);
//            setimg4.setImageResource(R.drawable.z_apple_black_rot_d);
        }

        else if (dis.equals("Disease : Cedar Apple rust")) {
            textviewset.setText(dis);
            diseaseDescription.setText("Yellow spots appear on the upper surface of leaves in early spring, eventually developing into orange or brown circular spots with a red border.\n" +
                    "\n" +
                    "The undersides of the spots on the leaves develop small, raised, black dots called aecia, which produce spores that infect cedar trees.\n" +
                    "\n" +
                    "Infected apples develop small, yellowish spots on the surface, which gradually enlarge and turn brown, with raised pustules on the surface.\n" +
                    "\n" +
                    "In severe cases, the fruit can become deformed, cracked, and drop prematurely.\n" +
                    "\n" +
                    "The disease is caused by the fungus Gymnosporangium juniperi-virginianae, which requires both apple and cedar trees to complete its life cycle.");

            textviewSolution.setText("Remove any nearby Eastern Red Cedar trees, which serve as the alternate host for the fungus.\n" +
                    "\n" +
                    "Apply a fungicide in the spring when the orange spores are first visible on the cedar trees, and continue treatments as necessary.\n" +
                    "\n" +
                    "Choose resistant apple cultivars when planting new trees.\n" +
                    "\n" +
                    "Improve air circulation around the trees by pruning and thinning branches to reduce humidity.\n" +
                    "\n" +
                    "Rake up and dispose of any infected leaves and debris to reduce the inoculum source.");
//            setimg1.setImageResource(R.drawable.z_apple_cr_a);
//            setimg2.setImageResource(R.drawable.z_apple_cr_b);
//            setimg3.setImageResource(R.drawable.z_apple_cr_c);
//            setimg4.setImageResource(R.drawable.z_apple_cr_d);
        }

        //strawberry

        else if (dis.equals("Disease : Strawberry Leaf scorch")) {
            textviewset.setText(dis);
            diseaseDescription.setText("The leaves of the strawberry plant turn yellow, and the margins of the leaves become brown and scorched.\n" +
                    "\n" +
                    "Small, dark purple spots may appear on the underside of the leaves, eventually enlarging and turning dark brown.\n" +
                    "\n" +
                    "As the disease progresses, the leaves may become distorted and curl downward.\n" +
                    "\n" +
                    "The fungus responsible for this disease overwinters on infected leaves, stems, and petioles and can be spread by wind, rain, or contaminated equipment.\n" +
                    "\n" +
                    "The disease is often more severe during periods of cool, wet weather.");

            textviewSolution.setText("Remove and destroy any infected plant material to reduce the spread of the disease.\n" +
                    "\n" +
                    "Use drip irrigation to avoid wetting the foliage and creating a favorable environment for the disease.\n" +
                    "\n" +
                    "Apply fungicides according to the manufacturer's instructions.\n" +
                    "\n" +
                    "Improve air circulation by pruning and thinning plants to reduce humidity levels.\n" +
                    "\n" +
                    "Plant resistant cultivars when possible to reduce the risk of infection.");
//            setimg1.setImageResource(R.drawable.z_strawberry_leaf_scorch_a);
//            setimg2.setImageResource(R.drawable.z_strawberry_leaf_scorch_b);
//            setimg3.setImageResource(R.drawable.z_strawberry_leaf_scorch_c);
//            setimg4.setImageResource(R.drawable.z_strawberry_leaf_scorch_d);
        }

        //cotton

        else if (dis.equals("Disease : Bacterial blight")) {
            textviewset.setText(dis);
            diseaseDescription.setText("Water-soaked spots on leaves that later turn brown and necrotic\n" +
                    "\n" +
                    "Lesions on the stems that can cause wilting and death of the plant\n" +
                    "\n" +
                    "Defoliation of the cotton plant\n" +
                    "\n" +
                    "Reduced boll size and seed production\n" +
                    "\n" +
                    "Spread of the disease through infected seeds or plant debris in the soil");

            textviewSolution.setText("Plant resistant cotton varieties, as they have built-in immunity to bacterial blight.\n" +
                    "\n" +
                    "Practice crop rotation to prevent the buildup of the pathogen in the soil.\n" +
                    "\n" +
                    "Keep fields free from weeds and debris, as these can harbor the bacteria that cause bacterial blight.\n" +
                    "\n" +
                    "Use copper-based bactericides as a preventative measure in the early stages of the disease.\n" +
                    "\n" +
                    "Practice good sanitation practices to prevent the spread of the disease between fields, such as cleaning equipment and tools between uses.");
//            setimg1.setImageResource(R.drawable.z_cotton_bacterial_blight_a);
//            setimg2.setImageResource(R.drawable.z_cotton_bacterial_blight_b);
//            setimg3.setImageResource(R.drawable.z_cotton_bacterial_blight_c);
//            setimg4.setImageResource(R.drawable.z_cotton_bacterial_blight_d);
        }
        else if (dis.equals("Disease : curl virus")) {
            textviewset.setText(dis);
            diseaseDescription.setText(
                    "Cotton curl virus disease is a viral infection that targets cotton plants.\n" +
                            "\n" +
                            "Symptoms manifest as curling and distortion of the leaves, often accompanied by yellowing or mottling.\n" +
                            "\n" +
                            "The virus is transmitted by insect vectors such as aphids and whiteflies, which feed on infected plants and then spread the virus to healthy ones.\n" +
                            "\n" +
                            "Warm temperatures and high humidity favor the spread and severity of the disease.\n" +
                            "\n" +
                            "Infected plants may experience reduced yield and quality, posing significant economic losses to cotton growers.");

            textviewSolution.setText("Management of cotton curl virus disease involves implementing several preventive measures and control strategies:\n" +
                    "\n" +
                    "1. Planting resistant varieties: Utilize cotton varieties that are resistant to the virus, where available.\n" +
                    "\n" +
                    "2. Vector control: Implement measures to control the population of insect vectors such as aphids and whiteflies, which transmit the virus. This may involve the use of insecticides or biological control methods.\n" +
                    "\n" +
                    "3. Weed management: Eliminate weeds that can serve as alternative hosts for the virus, reducing the reservoir of infection.\n" +
                    "\n" +
                    "4. Crop sanitation: Remove and destroy infected plants to prevent the further spread of the virus within the field.\n" +
                    "\n" +
                    "5. Monitoring and early detection: Regularly inspect crops for symptoms of the disease and take prompt action if infection is detected, such as implementing control measures or removing infected plants.\n" +
                    "\n" +
                    "By integrating these strategies, growers can mitigate the impact of cotton curl virus disease and protect their cotton crops.");
//            setimg1.setImageResource(R.drawable.z_cotton_curl_virus_a);
//            setimg2.setImageResource(R.drawable.z_cotton_curl_virus_b);
//            setimg3.setImageResource(R.drawable.z_cotton_curl_virus_c);
//            setimg4.setImageResource(R.drawable.z_cotton_curl_virus_d);
        }

        else if (dis.equals("Disease : Fussarium wilt")) {
            textviewset.setText(dis);
            diseaseDescription.setText("Fusarium wilt is a fungal disease that affects cotton plants.\n" +
                    "\n" +
                    "Symptoms include wilting of leaves and branches, yellowing of the leaves, and stunting of the plant's growth.\n" +
                    "\n" +
                    "The fungus can survive in the soil for many years, and infection can occur through the roots.\n" +
                    "\n" +
                    "Hot and dry conditions can exacerbate the disease.\n" +
                    "\n" +
                    "The fungus can spread rapidly through the field and cause significant damage to the cotton crop.");

            textviewSolution.setText("Crop rotation: Planting non-host crops like corn or soybeans in rotation with cotton can help reduce the build-up of the fungus in the soil.\n" +
                    "\n" +
                    "Resistant varieties: Planting cotton varieties that are resistant or tolerant to Fusarium wilt can help prevent the disease from taking hold.\n" +
                    "\n" +
                    "Fungicides: In cases where Fusarium wilt is a persistent problem, fungicides can be used to protect plants and reduce the severity of symptoms.\n" +
                    "\n" +
                    "Soil fumigation: Fumigating the soil before planting can help reduce the population of Fusarium fungus in the soil.\n" +
                    "\n" +
                    "Proper irrigation and drainage: Maintaining proper irrigation and drainage can help prevent the disease from spreading, as the fungus thrives in damp conditions.");
//            setimg1.setImageResource(R.drawable.z_cotton_fussarium_wilt_a);
//            setimg2.setImageResource(R.drawable.z_cotton_fussarium_wilt_b);
//            setimg3.setImageResource(R.drawable.z_cotton_fussarium_wilt_c);
//            setimg4.setImageResource(R.drawable.z_cotton_fussarium_wilt_d);
        }

        //rose

        else if (dis.equals("Disease : Black Spot")) {
            textviewset.setText(dis);
            diseaseDescription.setText("Black spots on rose leaves: Black spots may have fringed or yellow edges and can merge to cover entire leaves.\n" +
                    "\n" +
                    "Defoliation: Infected leaves may turn yellow and fall off the plant.\n" +
                    "\n" +
                    "Stem cankers: The disease can cause stem cankers that are dark brown to black and sunken.\n" +
                    "\n" +
                    "Reduced plant vigor: The plant may become less vigorous and produce fewer flowers.\n" +
                    "\n" +
                    "Wet conditions: The disease is caused by the fungus Diplocarpon rosae and thrives in warm and wet conditions."+"\n" );

            textviewSolution.setText("Remove any infected plant debris from around the rose bush and dispose of it.\n" +
                    "\n" +
                    "Avoid getting water on the leaves of the rose bush, as the disease spreads through water.\n" +
                    "\n" +
                    "Apply a fungicide labeled for black spot to the rose bush, following the instructions carefully.\n" +
                    "\n" +
                    "Prune the rose bush to improve air circulation and sunlight penetration to reduce humidity around the leaves.\n" +
                    "\n" +
                    "Consider planting black spot resistant rose varieties in the future.");
//            setimg1.setImageResource(R.drawable.z_rose_black_spot_a);
//            setimg2.setImageResource(R.drawable.z_rose_black_spot_b);
//            setimg3.setImageResource(R.drawable.z_rose_black_spot_c);
//            setimg4.setImageResource(R.drawable.z_rose_black_spot_d);
        }

        else if (dis.equals("Disease : Downy Mildew")) {
            textviewset.setText(dis);
            diseaseDescription.setText("Downy mildew is a fungal disease that affects roses and is caused by the pathogen Peronospora sparsa.\n" +
                    "\n" +
                    "Symptoms of downy mildew include purple or red spots on the upper surface of the leaves, yellowing of the leaves, and a fuzzy grey or purple growth on the underside of the leaves.\n" +
                    "\n" +
                    "The disease is caused by warm and humid weather conditions, and it spreads rapidly during the rainy season.\n" +
                    "\n" +
                    "Plants that are infected with downy mildew should be immediately removed and destroyed to prevent the disease from spreading.\n" +
                    "\n" +
                    "To prevent the disease, it is important to ensure good air circulation around the plants, avoid watering the plants from above, and remove any infected plant debris from the area.");

            textviewSolution.setText("Remove and destroy any infected plant parts or entire plants.\n" +
                    "\n" +
                    "Avoid overhead watering, which can promote the spread of the disease.\n" +
                    "\n" +
                    "Improve air circulation around plants by pruning, thinning, or staking as needed.\n" +
                    "\n" +
                    "Apply fungicides labeled for use against Downy Mildew, following instructions carefully.\n" +
                    "\n" +
                    "Use disease-resistant rose cultivars whenever possible.");
//            setimg1.setImageResource(R.drawable.z_rose_downy_mildew_a);
//            setimg2.setImageResource(R.drawable.z_rose_downy_mildew_b);
//            setimg3.setImageResource(R.drawable.z_rose_downy_mildew_c);
//            setimg4.setImageResource(R.drawable.z_rose_downy_mildew_d);        }


        }

    }
}