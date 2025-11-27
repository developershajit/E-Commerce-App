package com.arman.e_commerce;

import static androidx.constraintlayout.helper.widget.MotionEffect.TAG;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SearchView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcher;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.agrawalsuneet.dotsloader.loaders.CircularDotsLoader;
import com.agrawalsuneet.dotsloader.loaders.LazyLoader;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieDrawable;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.denzcoskun.imageslider.ImageSlider;
import com.google.android.gms.ads.AdRequest;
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
import java.util.HashSet;
import java.util.Set;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import soup.neumorphism.NeumorphCardView;

public class MainActivity extends AppCompatActivity {

    NafisBottomNavigation bottomnavigation;
    TextView textview;
    ImageView inbox,notification;
    SearchView searchView;
    ImageSlider imageSlider;
    GridView gridView;
    LazyLoader lazy_progressber;
    LinearLayout lay_lotte;
    LottieAnimationView lotte;
    ConstraintLayout cons_lay;
    ArrayList<HashMap<String,String> > reviewArrayList;

    ArrayList<HashMap<String,String> > arrayList = new ArrayList<>();
    HashMap<String,String> hashMap;


    MyAdapter myAdapter;
    ArrayList<String> favoriteProductList = new ArrayList<>();


    // Meow Botton Intans Variable
    public  static final int ID_HOME = 1;
    public static  final int ID_CART = 2;
    public static  final int ID_ACCOUNT = 3;
    public static final int ID_FAVORITE = 4;

    int currentSelectedId = ID_HOME;



    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

   // XML All Wedgets Indentity in android Code Start✅

        bottomnavigation = findViewById(R.id.bottomnavigation);
        textview = findViewById(R.id.textview);
        inbox = findViewById(R.id.inbox);
        notification = findViewById(R.id.notification);
        searchView = findViewById(R.id.searchView);
        imageSlider = findViewById(R.id.imageSlider);
        gridView = findViewById(R.id.gridView);
        lazy_progressber = findViewById(R.id.lazy_progressber);
        cons_lay = findViewById(R.id.cons_lay);
        lay_lotte = findViewById(R.id.lay_lotte);
        lotte = findViewById(R.id.lotte);


    // XML All Wedgets Indentity in android Code End❎

// =========================<<<<<<<<<<<<<<======>>>>>>>>>>>>>>>+++++++++++++++====================================================

        // Inbox ImageView setOnClickListener Start✅

        inbox.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int previousID = currentSelectedId;
                inbox.setImageResource(R.drawable.selected_mess);
                gridView.setVisibility(View.GONE);
                notification.setVisibility(View.GONE);
                inbox.setVisibility(View.GONE);
                searchView.setVisibility(View.GONE);
                textview.setVisibility(View.GONE);
                lay_lotte.setVisibility(View.VISIBLE);
                lotte.setAnimation(R.raw.inbox);
                lotte.playAnimation();
                lotte.setRepeatCount(LottieDrawable.INFINITE);

            }
        });// Inbox Imageview setOnClickListener End❎

// =========================<<<<<<<<<<<<<<======>>>>>>>>>>>>>>>+++++++++++++++====================================================

        // Notification ImageView setOnClickListener Start code✅

        notification.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                notification.setImageResource(R.drawable.selected_notifi);
                gridView.setVisibility(View.GONE);
                notification.setVisibility(View.GONE);
                inbox.setVisibility(View.GONE);
                searchView.setVisibility(View.GONE);
                textview.setVisibility(View.GONE);

                lay_lotte.setVisibility(View.VISIBLE);
                lotte.setAnimation(R.raw.notificaton);
                lotte.playAnimation();
                lotte.setRepeatCount(LottieDrawable.INFINITE);



            }
        });

        // Notification ImageView setOnClickListener End Code❎






 // =========================<<<<<<<<<<<<<<======>>>>>>>>>>>>>>>+++++++++++++++====================================================
         // Search View Start✅
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextChange(String nextText) {

                myAdapter.getFilter().filter(nextText);

                return false;
            }

            @Override
            public boolean onQueryTextSubmit(String text) {

                myAdapter.getFilter().filter(text);

                return false;
            }
        });
        // Search View End❎

// =========================<<<<<<<<<<<<<<======>>>>>>>>>>>>>>>+++++++++++++++====================================================


// =================================================<<<<<<<<<<<<<<======>>>>>>>>>>>>>>>+++++++++++++++============================================

     // Meow Bottom Navigation Library in Android Code Start✅

        bottomnavigation.add(new NafisBottomNavigation.Model(ID_HOME,R.drawable.home));
        bottomnavigation.add(new NafisBottomNavigation.Model(ID_CART,R.drawable.add_to_cart));
        bottomnavigation.add(new NafisBottomNavigation.Model(ID_FAVORITE,R.drawable.favorite));
        bottomnavigation.add(new NafisBottomNavigation.Model(ID_ACCOUNT,R.drawable.account));

// =================================================<<<<<<<<<<<<<<======>>>>>>>>>>>>>>>+++++++++++++++============================================

            // Bottom Navigation setOnClickMenuListener Start✅
            bottomnavigation.setOnClickMenuListener(new Function1<NafisBottomNavigation.Model, Unit>() {
                @Override
                public Unit invoke(NafisBottomNavigation.Model model) {
                    // YOUR CODES

                    if (model.getId() == ID_HOME){

                        gridView.setVisibility(View.VISIBLE);
                        notification.setVisibility(View.VISIBLE);
                        inbox.setVisibility(View.VISIBLE);
                        searchView.setVisibility(View.VISIBLE);
                        textview.setVisibility(View.VISIBLE);
                        lay_lotte.setVisibility(View.GONE);
                        bottomnavigation.setSelected( ID_HOME == model.getId());

                        Toast.makeText(MainActivity.this,"This is Home Icons",Toast.LENGTH_SHORT).show();

                    } else if (model.getId() == ID_CART) {

                        gridView.setVisibility(View.GONE);
                        notification.setVisibility(View.GONE);
                        inbox.setVisibility(View.GONE);
                        searchView.setVisibility(View.GONE);
                        textview.setVisibility(View.GONE);
//                        inbox.setImageResource(R.drawable.messages);
//                        notification.setImageResource(R.drawable.notifications);
                        lay_lotte.setVisibility(View.VISIBLE);
                        lotte.setAnimation(R.raw.cart);
                        lotte.playAnimation();
                        lotte.setRepeatCount(LottieDrawable.INFINITE);

                        Toast.makeText(MainActivity.this,"Add to Cart",Toast.LENGTH_SHORT).show();

                    } else if (model.getId() == ID_ACCOUNT) {

                        gridView.setVisibility(View.GONE);
                        notification.setVisibility(View.GONE);
                        inbox.setVisibility(View.GONE);
                        searchView.setVisibility(View.GONE);
                        textview.setVisibility(View.GONE);
//                        inbox.setImageResource(R.drawable.messages);
//                        notification.setImageResource(R.drawable.notifications);
                        lay_lotte.setVisibility(View.VISIBLE);
                        lotte.setAnimation(R.raw.profile);
                        lotte.playAnimation();
                        lotte.setRepeatCount(LottieDrawable.INFINITE);

                        Toast.makeText(MainActivity.this,"This is Account Icons",Toast.LENGTH_SHORT).show();

                    } else if (model.getId() == ID_FAVORITE) {

                        gridView.setVisibility(View.GONE);
                        notification.setVisibility(View.GONE);
                        inbox.setVisibility(View.GONE);
                        searchView.setVisibility(View.GONE);
                        textview.setVisibility(View.GONE);
//                        inbox.setImageResource(R.drawable.messages);
//                        notification.setImageResource(R.drawable.notifications);
                        lay_lotte.setVisibility(View.VISIBLE);
                        lotte.setAnimation(R.raw.loading);
                        lotte.playAnimation();
                        lotte.setRepeatCount(LottieDrawable.INFINITE);

                         Intent intent = new Intent(MainActivity.this, FavoriteActivity.class);
                        intent.putExtra("all_product_list",arrayList);
                        intent.putStringArrayListExtra("favorite_id",favoriteProductList);
                        Toast.makeText(MainActivity.this,"Favorite Items",Toast.LENGTH_SHORT).show();
                        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);

                        startActivity(intent);

                    }

                    return null;
                }
            });
            // Bottom Navigation setOnClickMenuListener End❎



        // =========================<<<<<<<<<<<<<<======>>>>>>>>>>>>>>>+++++++++++++++===================================================

        // Bottom Navigation setOnShowListener Start✅
        bottomnavigation.setOnShowListener(new Function1<NafisBottomNavigation.Model, Unit>() {
            @Override
            public Unit invoke(NafisBottomNavigation.Model model) {
                // YOUR CODES

                if (model.getId() == ID_HOME){




                } else if (model.getId() == ID_CART) {




                } else if (model.getId()== ID_FAVORITE) {




                } else if (model.getId() == ID_ACCOUNT) {




                }



                return null;
            }
        });
        // Bottom Navigation setOnShowListener End❎

// Meow Bottom Navigation Library in Android Code End❎

// =========================<<<<<<<<<<<<<<======>>>>>>>>>>>>>>>+++++++++++++++====================================================

 // =========================<<<<<<<<<<<<<<======>>>>>>>>>>>>>>>+++++++++++++++====================================================

        lazy_progressber.setVisibility(View.VISIBLE);
        // Volley Library in Android JSON Request Start✅

        String url = "https://dummyjson.com/products";

        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.GET, url, null, new Response.Listener<JSONObject>() {
            @Override
            public void onResponse(JSONObject jsonObject) {
                Log.d("respons",jsonObject.toString());
                lazy_progressber.setVisibility(View.GONE);

                try {
                    JSONArray jsonArray = jsonObject.getJSONArray("products");

                  // forLoop Products JsonArrary Start✅
                    for (int i=0; i<jsonArray.length();i++){

                        JSONObject ItemObject = jsonArray.getJSONObject(i);

                        String id = ItemObject.getString("id");
                        String title = ItemObject.getString("title");
                        String price = ItemObject.getString("price");
                        String description = ItemObject.getString("description");
                        String category = ItemObject.getString("category");
                        String discountpercentage = ItemObject.getString("discountPercentage");
                        String rating = ItemObject.getString("rating");
                        String stock = ItemObject.getString("stock");
                        String brand = ItemObject.optString("brand");
                        String weight = ItemObject.getString("weight");

                        // Server to Products Image Respons Start✅
                        JSONArray imageArray = ItemObject.getJSONArray("images");
                        ArrayList<String> ProductImage = new ArrayList<>();
                        Log.d("image",imageArray.toString());

                        for (int ima=0; ima<imageArray.length(); ima++){

                            ProductImage.add(imageArray.getString(ima));

                        } // image arrary for end❎

                        String imageUrl = imageArray.getString(0); // First Products Image GridView Show
                        // Server to Products Image Respons End❎


                         // HashMap Value in Assing in Androdi Start✅
                        hashMap = new HashMap<>();
                        hashMap.put("id",id);
                        hashMap.put("title",title);
                        hashMap.put("price",price);
                        hashMap.put("image_url",imageUrl);
                        hashMap.put("image_list",new JSONArray(ProductImage).toString());
                        hashMap.put("description",description);
                        hashMap.put("category",category);
                        hashMap.put("discountpercentage",discountpercentage);
                        hashMap.put("rating",rating);
                        hashMap.put("stock",stock);
                        hashMap.put("brand",brand);
                        hashMap.put("weight",weight);
                        arrayList.add(hashMap);
                       // HashMap Value in Assing in Androdi End❎

                       reviewArrayList  = new ArrayList<>();
                        JSONArray reviewArray = ItemObject.getJSONArray("reviews");

                        // reviewArray for loop in android Start✅
                        for (int x=0; x<reviewArray.length(); x++){

                            JSONObject reviewObject = reviewArray.getJSONObject(x);
                            String reviewRating = reviewObject.getString("rating");
                            String comment = reviewObject.getString("comment");
                            String date = reviewObject.getString("date");
                            String reviewerName = reviewObject.getString("reviewerName");
                            String reviewerEmail = reviewObject.getString("reviewerEmail");

                            // HashMap Value in Assing in Androdi Start✅
                            HashMap<String,String>  reviewMap = new HashMap<>();
                            reviewMap.put("reviewRating",reviewRating);
                            reviewMap.put("comment",comment);
                            reviewMap.put("date",date);
                            reviewMap.put("reviewerName",reviewerName);
                            reviewMap.put("reviewerEmail",reviewerEmail);
                            reviewArrayList.add(reviewMap);
                            hashMap.put("product_review",new JSONArray(reviewArrayList).toString());

                        } // reviewArray for loop in android end❎

                    } // Main forLoop Products JsonArrary End❎

                    //GridView set MyAdapter in Android Start✅
                      myAdapter = new MyAdapter();
                    gridView.setAdapter(myAdapter);

                    loadFavoriteList();

                    updateFavoriteBadgeCount();

                    //GridView set MyAdapter in Android End❎





                } catch (JSONException e) {

                    Toast.makeText(getApplicationContext(),e.getMessage(),Toast.LENGTH_SHORT).show();

                }


            }
        },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError volleyError) {

                        Toast.makeText(getApplicationContext(),volleyError.getMessage(),Toast.LENGTH_SHORT).show();

                    }
                });

          RequestQueue requestQueue = Volley.newRequestQueue(this);
          requestQueue.add(jsonObjectRequest);

        // Volley Library in Android JSON Request End❎

//============================++++++++++++++++<<<<<<<<+++++++++>>>>>>>>>>>>>>>======================================

        // AlartDilag onBreckPressed Method Start✅

          getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
              @Override
              public void handleOnBackPressed() {

             AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);

                 builder.setMessage("Do you want to exit ?");
                 builder.setTitle("Alert ?");
                 builder.setIcon(R.drawable.alert);
                 builder.setCancelable(false);

                 builder.setPositiveButton("YES", new DialogInterface.OnClickListener() {
                     @Override
                     public void onClick(DialogInterface dialogInterface, int i) {

                        finish();

                     }
                 });

                 builder.setNegativeButton("NO", new DialogInterface.OnClickListener() {
                     @Override
                     public void onClick(DialogInterface dialogInterface, int i) {

                         dialogInterface.cancel();
                     }
                 });

                builder.show();

              }

          });// AlartDilag onBreckPressed Method End❎






    } // onCreate Main Method end in Android❎


// =========================<<<<<<<<<<<<<<======>>>>>>>>>>>>>>>+++++++++++++++====================================

  // Method updateFavoriteBadgeCount Start✅

    private void updateFavoriteBadgeCount(){

        int count = favoriteProductList.size();

        bottomnavigation.setCount(ID_FAVORITE,String.valueOf(count));
       // ✅ নতুন: ব্যাজ আপডেট করার পর সেভ করে দিন
        saveFavoriteList();

    }

  // Method updateFavoriteBadgeCount Start✅

// =========================<<<<<<<<<<<<<<======>>>>>>>>>>>>>>>+++++++++++++++====================================


     // saveFavoriteList Method Start✅
     protected void saveFavoriteList(){

        SharedPreferences preferences = getSharedPreferences(""+getString(R.string.app_name),MODE_PRIVATE);
        SharedPreferences.Editor editor = preferences.edit();

        Set<String> set = new HashSet<>(favoriteProductList);

        editor.putStringSet("favorite_id",set);
        editor.apply();

    } // saveFavoriteList Method End❎

// =========================<<<<<<<<<<<<<<======>>>>>>>>>>>>>>>+++++++++++++++====================================

    // loadFavoriteList Method Start✅
    protected  void loadFavoriteList(){

        SharedPreferences preferences = getSharedPreferences(""+getString(R.string.app_name),MODE_PRIVATE);

        Set<String> saveSet = preferences.getStringSet("favorite_id",new HashSet<>());

        favoriteProductList.clear();
        favoriteProductList.addAll(saveSet);

    } // loadFavoriteList Method End❎

//========================================================================================================================================
    // onResume method start✅
    @Override
    protected void onResume() {
        super.onResume();

        // ✅ এই মেথড কলগুলো নিশ্চিত করবে যে FavoriteActivity থেকে ফেরার পর কাউন্ট আপডেট হবে
        loadFavoriteList();
        updateFavoriteBadgeCount();

        // GridView-কে বলুন নতুন ফেভারিট স্ট্যাটাস দেখাতে
        if (myAdapter != null) {
            myAdapter.notifyDataSetChanged();
        }
    } // onResume method End❎



// =========================<<<<<<<<<<<<<<======>>>>>>>>>>>>>>>+++++++++++++++====================================


  protected class MyAdapter extends BaseAdapter implements Filterable {

      // আসল ডেটা লিস্ট এবং ফিল্টার করা লিস্ট
      private ArrayList<HashMap<String, String>> originalList; // সব ডেটা থাকবে
      private ArrayList<HashMap<String, String>> filteredList; // ফিল্টার করা ডেটা এখানে থাকবে

      public MyAdapter() {
          // কনস্ট্রাক্টর পরিবর্তন: দুটি লিস্টকেই arrayList (আপনার গ্লোবাল লিস্ট) দিয়ে শুরু করুন
          this.originalList = arrayList;
          this.filteredList = arrayList;
      }
      @Override
      public int getCount() {

          return filteredList.size();
      }

      @Override
      public Object getItem(int i) {
          return null;
      }

      @Override
      public long getItemId(int i) {
          return 0;
      }

      @Override
      public View getView(int i, View view, ViewGroup viewGroup) {

          LayoutInflater layoutInflater = getLayoutInflater();
          View Myview = layoutInflater.inflate(R.layout.grid_items,null);

          // Grid Item All Wedgets Identity
          TextView txt_title = Myview.findViewById(R.id.txt_title);
          TextView txt_price = Myview.findViewById(R.id.txt_price);
          ImageView product_image = Myview.findViewById(R.id.product_image);
          ImageView favorite_image = Myview.findViewById(R.id.favorite_image);
          CircularDotsLoader dot_progressber = Myview.findViewById(R.id.dot_progressber);
          NeumorphCardView neumorphCardView = Myview.findViewById(R.id.neu_carview);


          HashMap<String,String> hashMap1 = filteredList.get(i);// Main ArrayList in Products in Android

          String id = hashMap1.get("id");
          String title = hashMap1.get("title");
          String price = hashMap1.get("price");
          String image_url = hashMap1.get("image_url");
          String description = hashMap1.get("description");
          String category = hashMap1.get("category");
          String discountpercentage = hashMap1.get("discountpercentage");
          String rating = hashMap1.get("rating");
          String stock = hashMap1.get("stock");
          String brand = hashMap1.get("brand");
          String weight = hashMap1.get("weight");


  // =================================================================================================

          txt_title.setText(title);
          txt_price.setText("$"+price);

            // Glide ImageLoader Library in Android Start✅
               Glide
                  .with(getApplicationContext())
                  .load(image_url)
                  .centerCrop()
                  .error(R.drawable.placeholder_imagejpg)
                  .listener(new RequestListener<Drawable>() {
                           @Override
                           public boolean onLoadFailed(@Nullable GlideException e, Object model, Target<Drawable> target, boolean isFirstResource) {

                            // লোডিং ব্যর্থ হলে লোডার লুকান এবং ইমেজ দেখান (বা একটি ত্রুটি ছবি)
                            dot_progressber.setVisibility(View.GONE);
                            product_image.setVisibility(View.VISIBLE);
                              return false;
                           }

                           @Override
                           public boolean onResourceReady(Drawable resource, Object model, Target<Drawable> target, DataSource dataSource, boolean isFirstResource) {
                               // লোডিং শেষ হলে লোডার লুকান এবং ইমেজ দেখান
                               dot_progressber.setVisibility(View.GONE);
                               product_image.setVisibility(View.VISIBLE);

                               return false;
                           }
                       })

               .into(product_image);
          // Glide ImageLoader Library in Android End❎

      // =================================================================================================



          if (favoriteProductList.contains(id)){

              favorite_image.setImageResource(R.drawable.favorite_seleted);


          } else {

              favorite_image.setImageResource(R.drawable.favorite);
          }

          // Favorite_image setOnClickListener Start✅

          favorite_image.setOnClickListener(new View.OnClickListener() {
              @Override
              public void onClick(View view) {

                  if (favoriteProductList.contains(id)){

                      favoriteProductList.remove(id);
                      favorite_image.setImageResource(R.drawable.favorite);
                      Toast.makeText(getApplicationContext(),"remove from Favorites",Toast.LENGTH_SHORT).show();

                  } else {

                      favoriteProductList.add(id);
                      favorite_image.setImageResource(R.drawable.favorite_seleted);
                      Toast.makeText(getApplicationContext(),"added to Favorites",Toast.LENGTH_SHORT).show();

                  }

                  updateFavoriteBadgeCount();



              }
          });

          // Favorite_image setOnClickListener End❎

// =====================================<<<<<<<<<<<<<===============>>>>>>>>>>>>>>>=======================================================



          // CardView SetoNClickListiner Start✅
          neumorphCardView.setOnClickListener(new View.OnClickListener() {
              @Override
              public void onClick(View view) {


                 Intent intent = new Intent(MainActivity.this,DetailsActivity.class);
                 intent.putExtra("title",title);
                 intent.putExtra("price",price);
                 intent.putExtra("description",description);
                 intent.putExtra("category",category);
                 intent.putExtra("discountpercentage",discountpercentage);
                 intent.putExtra("rating",rating);
                 intent.putExtra("stock",stock);
                 intent.putExtra("brand",brand);
                 intent.putExtra("image_list",hashMap1.get("image_list"));
                 intent.putExtra("product_review",hashMap1.get("product_review"));
                 intent.putExtra("brand",brand);
                 intent.putExtra("weight",weight);
                 DetailsActivity.reviewlist = reviewArrayList;
                 startActivity(intent);

              }
          });
        // CardView SetoNClickListiner End❎



          return Myview;

      } // getView Method End❎

      @Override
      public Filter getFilter() {

     return new Filter() {

         @Override
         protected FilterResults performFiltering(CharSequence charSequence) {

             FilterResults results = new FilterResults();

             ArrayList<HashMap<String,String>> suggestions = new ArrayList<>();

             if (charSequence == null || charSequence.length() == 0) {

              // কোনো সার্চ টেক্সট না থাকলে, আসল লিস্টটিই দেখান
                suggestions.addAll(originalList);
             } else {

                 String Filterpettern = charSequence.toString().toLowerCase().trim();

                 for (HashMap<String,String> item : originalList){

                     String ProductName = item.get("title").toLowerCase();

                     if (ProductName.contains(Filterpettern)){

                         suggestions.add(item);

                     }

                 }

             }


             results.values = suggestions;
             results.count = suggestions.size();

             return results;
         } // performFiltering Method end

         @Override
         protected void publishResults(CharSequence charSequence, FilterResults filterResults) {
              // ফিল্টার করার ফলাফল filteredList-এ সেট করুন এবং GridView আপডেট করুন

             filteredList = (ArrayList<HashMap<String,String>>) filterResults.values;

             notifyDataSetChanged(); // GridView কে নতুন ডেটা লোড করার জন্য বলুন

         }
     };
      }

  } // MyAdapter Class end❎


// =========================<<<<<<<<<<<<<<======>>>>>>>>>>>>>>>+++++++++++++++====================================





// =========================<<<<<<<<<<<<<<======>>>>>>>>>>>>>>>+++++++++++++++====================================
} // MainAcitivity Class End in Android❎