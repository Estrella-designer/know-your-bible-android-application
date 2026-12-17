package com.example.knowyourbiblequizapp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.example.knowyourbiblequizapp.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ItemCarouselBinding implements ViewBinding {
    public final ImageView carouselImage;
    private final CardView rootView;

    private ItemCarouselBinding(CardView rootView, ImageView carouselImage) {
        this.rootView = rootView;
        this.carouselImage = carouselImage;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static ItemCarouselBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemCarouselBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View root = inflater.inflate(R.layout.item_carousel, parent, false);
        if (attachToParent) {
            parent.addView(root);
        }
        return bind(root);
    }

    public static ItemCarouselBinding bind(View rootView) {
        int id = R.id.carouselImage;
        ImageView carouselImage = (ImageView) ViewBindings.findChildViewById(rootView, id);
        if (carouselImage != null) {
            return new ItemCarouselBinding((CardView) rootView, carouselImage);
        }
        String missingId = rootView.getResources().getResourceName(id);
        throw new NullPointerException("Missing required view with ID: ".concat(missingId));
    }
}
