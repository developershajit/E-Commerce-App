package com.arman.e_commerce;

import static androidx.constraintlayout.helper.widget.MotionEffect.TAG;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.bumptech.glide.Glide;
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

import java.util.ArrayList;
import java.util.HashMap;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import soup.neumorphism.NeumorphButton;
import com.arman.e_commerce.MainActivity;

public class FavoriteActivity extends AppCompatActivity {

    LinearLayout favorite_layout;
    ArrayList<HashMap<String,String>> allProducts;
    ArrayList<String> favoriteId;
    NafisBottomNavigation bottomnavigation;
    AdView adView;
    InterstitialAd interstitialAd;
    LinearLayout lay_bannerAd;

    // Note: ID_HOME, ID_CART ইত্যাদি সবসময় MainActivity থেকে পাবলিক স্ট্যাটিক ফাইনাল হিসেবে অ্যাক্সেস করা হচ্ছে।

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_favorite);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Favorite XML All wedgets view identity Start✅
        favorite_layout = findViewById(R.id.favorite_layout);
        bottomnavigation = findViewById(R.id.bottomnavigation);
        lay_bannerAd = findViewById(R.id.lay_bannerAd);
        // Favorite XML All wedgets view identity End❎

        // Mobile Admob Ad Initlization Start code here✅

        new Thread(
                () -> {
                    // Initialize the Google Mobile Ads SDK on a background thread.
                    MobileAds.initialize(this, initializationStatus -> {});
                })
                .start();
        // Mobile Admob Ad Initlization End code here❎

 //======================================================================================================================

        // LoadBannerAds Start✅
            loadBannerAd();
        // LoadBanner Ads End❎
 //============================================================================================
        // show Banner Ad Start✅
        showBannerAd();
        // Show Banner Ad End❎
// ====================================================================================================================================
        // LoadInterstitial Ad Start✅
          loadInterstitialAds();
        // LoadInterStitial Ad End❎

// ====================================================================================================================================

        // Bottom Navigation Icon set code Start✅
        // নিশ্চিত করুন যে MainActivity.ID_XXX গুলো public static final
        bottomnavigation.add(new NafisBottomNavigation.Model(MainActivity.ID_HOME,R.drawable.home));
        bottomnavigation.add(new NafisBottomNavigation.Model(MainActivity.ID_FAVORITE,R.drawable.favorite));
        // Bottom Navigation Icon set code End❎

        //=======================================<<<<<<<<<<<<<<===============>>>>>>>>>>>>>========================================================

        // Bottom Navigation setOnClickMenuListener Start✅
        bottomnavigation.setOnClickMenuListener(new Function1<NafisBottomNavigation.Model, Unit>() {
            @Override
            public Unit invoke(NafisBottomNavigation.Model model) {
                // YOUR CODES

                // ✅ ফিক্স: টাস্ক স্ট্যাক ক্লিয়ারিং লজিক
                if (model.getId() != MainActivity.ID_FAVORITE) {

                    Intent intent;
                    Class<?> destinationClass;

                    if (model.getId() == MainActivity.ID_HOME){

                        destinationClass = MainActivity.class;

                    }  else {

                        return null;
                    }


                    intent = new Intent(FavoriteActivity.this, destinationClass);

                    // ✅ এই লাইনগুলো আপনার নেভিগেশন সমস্যা সমাধান করবে
                    intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                    startActivity(intent);
                    finish(); // FavoriteActivity বন্ধ করে দিন

                } else if (model.getId() == MainActivity.ID_FAVORITE) {
                    // একই অ্যাক্টিভিটিতে কোনো কাজ করার দরকার নেই
                    Toast.makeText(FavoriteActivity.this,"Already in Favorites",Toast.LENGTH_SHORT).show();
                }

                return null;
            }
        });
        // Bottom Navigation setOnClickMenuListener End❎

        // Bottom Navigation Java Code Here End❎

        // ===================================
        // Data Loading Logic Start
 // ===========================================================================================================

        // MainActivity All Data Received to FavoriteActivity Start✅
        if (getIntent().hasExtra("all_product_list")){
            allProducts = (ArrayList<HashMap<String,String>>) getIntent().getSerializableExtra("all_product_list");
            favoriteId =  getIntent().getStringArrayListExtra("favorite_id");

            if (favoriteId !=null && !favoriteId.isEmpty()){
                loadFavoriteItems();
            } else {
                // No Favorite Items Data
                TextView textView = new TextView(this);
                textView.setText("Yoh have no favorite items yet?");
                favorite_layout.addView(textView);
            }
        }
        // MainActivity All Data Received to FavoriteActivity End❎

    } // onCreate Method end❎

//===========================================<<<<<<<<==============>>>>>>>>>>>>>>===============================

    private void loadFavoriteItems(){
        LayoutInflater layoutInflater = LayoutInflater.from(this);

        for ( String favoid : favoriteId){

            // ✅ ফিক্স: মেথড নাম ঠিক করা হয়েছে
            HashMap<String,String> favoriteProduct = findProductById(favoid);

            if (favoriteProduct != null){

                View favoView = layoutInflater.inflate(R.layout.favorite_item,favorite_layout,false);


                ImageView image = favoView.findViewById(R.id.fav_product_image);
                TextView category = favoView.findViewById(R.id.category);
                TextView title = favoView.findViewById(R.id.title);
                TextView price = favoView.findViewById(R.id.price);
                NeumorphButton buyNow = favoView.findViewById(R.id.buyNow);


                Glide.with( this).load(favoriteProduct.get("image_url")).placeholder(R.drawable.placeholder_imagejpg).error(R.drawable.placeholder_imagejpg).into(image);
                category.setText(favoriteProduct.get("category"));
                title.setText(favoriteProduct.get("title"));
                price.setText("$"+favoriteProduct.get("price"));

                buyNow.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {

                         showFullScreenAds();
                       Toast.makeText(getApplicationContext(),"New Interstitial Ad",Toast.LENGTH_SHORT).show();

                    }
                }); // buy_now botton setOnClickListener End❎


               favorite_layout.addView(favoView);

            }

        }

    } // loadFavoriteItems Method Create End❎

//===========================================<<<<<<<<==============>>>>>>>>>>>>>>===============================

    // ✅ ফিক্স: মেথড নাম finProductByid থেকে findProductById করা হয়েছে
    private HashMap<String,String> findProductById(String id){

        if (allProducts == null) return null;

        for (HashMap<String,String> product : allProducts){

            if (product.get("id") != null && product.get("id").equals(id)){
                return product;
            }

        }

        return null;
    } // finProductById method End❎

//=========================================================================================================================


    // loadBannerAds method Start✅
     private void loadBannerAd(){

        adView = new AdView(this);
        adView.setAdUnitId(getString(R.string.banner_ad_id));
// Request an anchored adaptive banner with a width of 360.
        adView.setAdSize(AdSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(this, 360));
        lay_bannerAd.removeAllViews();
        lay_bannerAd.addView(adView);

    }// loadBannerAds method End❎

//===========================================================================================================================

    // showBannerAd Method Start✅

    private void showBannerAd(){

        AdRequest adRequest = new AdRequest.Builder().build();
        adView.loadAd(adRequest);

    } // showBannerAd Method End❎

//===========================================================================================================================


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
                        FavoriteActivity.this.interstitialAd = interstitialAd;

                        interstitialAd.setFullScreenContentCallback(
                                new FullScreenContentCallback() {
                                    @Override
                                    public void onAdDismissedFullScreenContent() {
                                        // Called when fullscreen content is dismissed.
                                        Log.d(TAG, "The ad was dismissed.");
                                        // Make sure to set your reference to null so you don't
                                        // show it a second time.
                                        FavoriteActivity.this.interstitialAd = null;
                                        loadInterstitialAds();
                                    }

                                    @Override
                                    public void onAdFailedToShowFullScreenContent(AdError adError) {
                                        // Called when fullscreen content failed to show.
                                        Log.d(TAG, "The ad failed to show.");
                                        // Make sure to set your reference to null so you don't
                                        // show it a second time.
                                        FavoriteActivity.this.interstitialAd = null;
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

//===========================================================================================================================


    // showfullScreenAds Method Start✅
    private void  showFullScreenAds(){

        if (interstitialAd != null) {
            interstitialAd.show(FavoriteActivity.this);
        } else {
            Log.d("ads", "The interstitial ad is still loading.");
        }

    } //showFullScreenAds Method End❎

//===========================================================================================================================

} // Favorite Activity End❎