package com.example.knowyourbiblequizapp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager2.widget.ViewPager2;
import com.example.knowyourbiblequizapp.R;
import com.google.android.material.card.MaterialCardView;

/* JADX INFO: loaded from: classes3.dex */
public final class ActivityMainBinding implements ViewBinding {
    public final TextView SubtextTextView;
    public final MaterialCardView aboutMeCard;
    public final TextView aboutMeDescriptionTextView;
    public final TextView aboutMeTitleTextView;
    public final MaterialCardView carouselCard;
    public final TextView categoriesTitleTextView;
    public final RecyclerView categoryRecycler;
    public final TextView quoteAuthorTextView;
    public final TextView quoteBodyTextView;
    public final TextView quoteTitleTextView;
    private final NestedScrollView rootView;
    public final ViewPager2 viewPager;
    public final TextView welcomeTextView;

    private ActivityMainBinding(NestedScrollView rootView, TextView SubtextTextView, MaterialCardView aboutMeCard, TextView aboutMeDescriptionTextView, TextView aboutMeTitleTextView, MaterialCardView carouselCard, TextView categoriesTitleTextView, RecyclerView categoryRecycler, TextView quoteAuthorTextView, TextView quoteBodyTextView, TextView quoteTitleTextView, ViewPager2 viewPager, TextView welcomeTextView) {
        this.rootView = rootView;
        this.SubtextTextView = SubtextTextView;
        this.aboutMeCard = aboutMeCard;
        this.aboutMeDescriptionTextView = aboutMeDescriptionTextView;
        this.aboutMeTitleTextView = aboutMeTitleTextView;
        this.carouselCard = carouselCard;
        this.categoriesTitleTextView = categoriesTitleTextView;
        this.categoryRecycler = categoryRecycler;
        this.quoteAuthorTextView = quoteAuthorTextView;
        this.quoteBodyTextView = quoteBodyTextView;
        this.quoteTitleTextView = quoteTitleTextView;
        this.viewPager = viewPager;
        this.welcomeTextView = welcomeTextView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public NestedScrollView getRoot() {
        return this.rootView;
    }

    public static ActivityMainBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ActivityMainBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View root = inflater.inflate(R.layout.activity_main, parent, false);
        if (attachToParent) {
            parent.addView(root);
        }
        return bind(root);
    }

    public static ActivityMainBinding bind(View rootView) {
        int id = R.id.SubtextTextView;
        TextView SubtextTextView = (TextView) ViewBindings.findChildViewById(rootView, id);
        if (SubtextTextView != null) {
            id = R.id.aboutMeCard;
            MaterialCardView aboutMeCard = (MaterialCardView) ViewBindings.findChildViewById(rootView, id);
            if (aboutMeCard != null) {
                id = R.id.aboutMeDescriptionTextView;
                TextView aboutMeDescriptionTextView = (TextView) ViewBindings.findChildViewById(rootView, id);
                if (aboutMeDescriptionTextView != null) {
                    id = R.id.aboutMeTitleTextView;
                    TextView aboutMeTitleTextView = (TextView) ViewBindings.findChildViewById(rootView, id);
                    if (aboutMeTitleTextView != null) {
                        id = R.id.carouselCard;
                        MaterialCardView carouselCard = (MaterialCardView) ViewBindings.findChildViewById(rootView, id);
                        if (carouselCard != null) {
                            id = R.id.categoriesTitleTextView;
                            TextView categoriesTitleTextView = (TextView) ViewBindings.findChildViewById(rootView, id);
                            if (categoriesTitleTextView != null) {
                                id = R.id.categoryRecycler;
                                RecyclerView categoryRecycler = (RecyclerView) ViewBindings.findChildViewById(rootView, id);
                                if (categoryRecycler != null) {
                                    id = R.id.quoteAuthorTextView;
                                    TextView quoteAuthorTextView = (TextView) ViewBindings.findChildViewById(rootView, id);
                                    if (quoteAuthorTextView != null) {
                                        id = R.id.quoteBodyTextView;
                                        TextView quoteBodyTextView = (TextView) ViewBindings.findChildViewById(rootView, id);
                                        if (quoteBodyTextView != null) {
                                            id = R.id.quoteTitleTextView;
                                            TextView quoteTitleTextView = (TextView) ViewBindings.findChildViewById(rootView, id);
                                            if (quoteTitleTextView != null) {
                                                id = R.id.viewPager;
                                                ViewPager2 viewPager = (ViewPager2) ViewBindings.findChildViewById(rootView, id);
                                                if (viewPager != null) {
                                                    id = R.id.welcomeTextView;
                                                    TextView welcomeTextView = (TextView) ViewBindings.findChildViewById(rootView, id);
                                                    if (welcomeTextView != null) {
                                                        return new ActivityMainBinding((NestedScrollView) rootView, SubtextTextView, aboutMeCard, aboutMeDescriptionTextView, aboutMeTitleTextView, carouselCard, categoriesTitleTextView, categoryRecycler, quoteAuthorTextView, quoteBodyTextView, quoteTitleTextView, viewPager, welcomeTextView);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        String missingId = rootView.getResources().getResourceName(id);
        throw new NullPointerException("Missing required view with ID: ".concat(missingId));
    }
}
