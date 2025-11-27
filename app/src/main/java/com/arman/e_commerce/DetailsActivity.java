package com.arman.e_commerce;

import static androidx.constraintlayout.helper.widget.MotionEffect.TAG;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.agrawalsuneet.dotsloader.loaders.AllianceLoader;
import com.bumptech.glide.Glide;
import com.denzcoskun.imageslider.ImageSlider;
import com.denzcoskun.imageslider.constants.ScaleTypes;
import com.denzcoskun.imageslider.models.SlideModel;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;
import com.nafis.bottomnavigation.NafisBottomNavigation;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;

import soup.neumorphism.NeumorphButton;


public class DetailsActivity extends AppCompatActivity {

   public static ArrayList<HashMap<String,String>> reviewlist = new ArrayList<>();
    TextView category_txt,price_txt,discountpercentage_txt,brand_txt,rating_txt,stock_txt,weight_txt,description_txt,comment_txt;
    ImageView productImage,inbox_share;
    Button add_to_cart,buy_now;
    ImageSlider imageSlider;
   private  InterstitialAd interstitialAd;


    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_details);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

    //==============================<<<<<<<<==========>>>>>>>>>>=================================================================================
        // Admob Ads Initlization Code Here in Android Start✅

        new Thread(
                () -> {
                    // Initialize the Google Mobile Ads SDK on a background thread.
                    MobileAds.initialize(this, initializationStatus -> {});
                })
                .start();

        // Admob Ads Initlization Code Here in Android End❎

        // Interstitial ads method start✅
         loadInterstitialAds();
        // Interstitial ads method End❎
 //===================================================================

 //=================================>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>><<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<


        // Details Activity All XML Weidgets Indentity fine Start✅
        inbox_share = findViewById(R.id.inbox_share);
        add_to_cart = findViewById(R.id.add_to_cart);
        buy_now = findViewById(R.id.buy_now);
        category_txt = findViewById(R.id.category);
        price_txt = findViewById(R.id.price);
        discountpercentage_txt = findViewById(R.id.discountpercentage);
        brand_txt = findViewById(R.id.brand);
        rating_txt = findViewById(R.id.rating);
        stock_txt = findViewById(R.id.stock);
        weight_txt = findViewById(R.id.weight);
        description_txt = findViewById(R.id.description);
        comment_txt = findViewById(R.id.comment);
        imageSlider = findViewById(R.id.imageSlider);



   // Details Activity All XML Weidgets Indentity fine End❎

//================================⭐⭐⭐⭐⭐⭐⭐⭐⭐⭐⭐⭐======================================================

        // buy_now setOnClicListener Start✅
       buy_now.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View view) {

              showFullScreenAds();

           }
       }); // buy_now setOnClickListener End❎

//====================================<<<<<<<<==========>>>>>>>>>===================================================================

      // Imageslider in Products Detalis Image Show in Android Start✅

        String JsonImageList = getIntent().getStringExtra("image_list");

        ArrayList<SlideModel> imageList = new ArrayList<>();

        String title = getIntent().getStringExtra("title");


        try {
            JSONArray imageArray = new JSONArray(JsonImageList);


            for (int j=0; j<imageArray.length(); j++){

                String imageurl = imageArray.getString(j);



                if (imageurl != null && !imageurl.isEmpty()){


                    imageList.add(new SlideModel(imageurl,null,ScaleTypes.FIT));

                } else Toast.makeText(getApplicationContext(),"Image Loading Faild",Toast.LENGTH_SHORT).show();

            } // for each loop end❎


            imageSlider.setImageList(imageList,ScaleTypes.FIT);

        } catch (JSONException e) {

            throw new RuntimeException(e);
        }


        // ImageSlider Library in android End❎

    // Intent Parse Valve Recived in Android Start✅

        String price = getIntent().getStringExtra("price");
        String description = getIntent().getStringExtra("description");
        String category = getIntent().getStringExtra("category");
        String discountpercentage = getIntent().getStringExtra("discountpercentage");
        String rating = getIntent().getStringExtra("rating");
        String stock = getIntent().getStringExtra("stock");
        String brand = getIntent().getStringExtra("brand");
        String weight = getIntent().getStringExtra("weight");
    // Intent Parse Valve Recived in Android End❎



        String reviewJSArray = getIntent().getStringExtra("product_review");

        StringBuilder allReviews = new StringBuilder();


        if (reviewJSArray != null && !reviewJSArray.isEmpty()){

        try {

            JSONArray reviewArray = new JSONArray(reviewJSArray);

            if (reviewArray.length() == 0) {
                allReviews.append("No reviews available for this product.");
            }

            for (int x=0; x<reviewArray.length(); x++){

                JSONObject review = reviewArray.getJSONObject(x);

                    allReviews.append("⭐ Rating: ").append(review.get("reviewRating")).append("\n")
                            .append("👤 Name: ").append(review.get("reviewerName")).append("\n")
                            .append("💬 Comment: ").append(review.get("comment")).append("\n")
                            .append("📅 Date: ").append(review.get("date")).append("\n")
                            .append("✉️ Email: ").append(review.get("reviewerEmail")).append("\n\n\n");

                      }



        } catch (JSONException e) {

            allReviews.append("Failed to load reviews.");
            Toast.makeText(getApplicationContext(),e.getMessage(),Toast.LENGTH_SHORT).show();
        }

        } else {

            allReviews.append("Reviews not found.");

        }

        comment_txt.setText(allReviews.toString());


        // All Details Activity XML Weidgets set all json data Start✅

         category_txt.setText(category);
         price_txt.append(price);
         discountpercentage_txt.append(discountpercentage);
         brand_txt.setText(brand);
         rating_txt.append(rating);
         stock_txt.append(stock);
         weight_txt.append(weight);
         description_txt.setText(description);
        if (brand != null && !brand.isEmpty()){

             brand_txt.setText("Brand: "+brand);

        } else {

        brand_txt.setText("Only Product");

        }

        if (price != null && !price.isEmpty()) {

            buy_now.setText("Buy Now\n$" + price);
        } else {
           // price_txt.setText("Price not available");
            buy_now.setText("Buy Now");
        }

        // All Details Activity XML Weidgets set all json data End❎
//=======================================================================================================================
  //=======================================================================================================================
    //=======================================================================================================================
     //=======================================================================================================================


    } // onCreate Method End❎

//=======================================================================================================================

    // showfullScreenAds Method Start✅
    private void  showFullScreenAds(){

        if (interstitialAd != null) {
            interstitialAd.show(DetailsActivity.this);
        } else {
            Log.d("ads", "The interstitial ad is still loading.");
        }

    } //showFullScreenAds Method End❎

//===============================================================================================

    // loadInterstitialAds Method Start✅\
    protected void loadInterstitialAds(){

    // Interstitial ads All Code Here Start✅
        InterstitialAd.load(
                this,
                getString(R.string.interstitial_ad_id),
                new AdRequest.Builder().build(),
                new InterstitialAdLoadCallback() {
                    @Override
                    public void onAdLoaded(@NonNull InterstitialAd interstitialAd) {
                        Log.d("TAG", "Ad was loaded.");
                        DetailsActivity.this.interstitialAd = interstitialAd;

                        interstitialAd.setFullScreenContentCallback(
                                new FullScreenContentCallback() {
                                    @Override
                                    public void onAdDismissedFullScreenContent() {
                                        // Called when fullscreen content is dismissed.
                                        Log.d(TAG, "The ad was dismissed.");
                                        // Make sure to set your reference to null so you don't
                                        // show it a second time.
                                       DetailsActivity.this.interstitialAd = null;
                                       loadInterstitialAds();
                                    }

                                    @Override
                                    public void onAdFailedToShowFullScreenContent(AdError adError) {
                                        // Called when fullscreen content failed to show.
                                        Log.d(TAG, "The ad failed to show.");
                                        // Make sure to set your reference to null so you don't
                                        // show it a second time.
                                        DetailsActivity.this.interstitialAd = null;
                                    }

                                    @Override
                                    public void onAdShowedFullScreenContent() {
                                        // Called when fullscreen content is shown.
                                        Log.d(TAG, "The ad was shown.");
                                    }

                                    @Override
                                    public void onAdImpression() {
                                        // Called when an impression is recorded for an ad.
                                        Log.d(TAG, "The ad recorded an impression.");
                                    }

                                    @Override
                                    public void onAdClicked() {
                                        // Called when ad is clicked.
                                        Log.d(TAG, "The ad was clicked.");
                                    }
                                });


                    }

                    @Override
                    public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                        Log.d("loaderror", loadAdError.getMessage());
                        interstitialAd = null;

                    }

                    });


                } // loadInterstitialAds Method End❎


//=======================================================================================================================================================

//=======================================================================================================================================================

//=======================================================================================================================================================

} // DetailsActivity End❎