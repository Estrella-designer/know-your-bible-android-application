package com.example.knowyourbiblequizapp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.example.knowyourbiblequizapp.R;
import com.google.android.material.card.MaterialCardView;

/* JADX INFO: loaded from: classes3.dex */
public final class ItemCategoryBinding implements ViewBinding {
    public final ImageView categoryImage;
    public final TextView categoryName;
    private final MaterialCardView rootView;

    private ItemCategoryBinding(MaterialCardView rootView, ImageView categoryImage, TextView categoryName) {
        this.rootView = rootView;
        this.categoryImage = categoryImage;
        this.categoryName = categoryName;
    }

    @Override // androidx.viewbinding.ViewBinding
    public MaterialCardView getRoot() {
        return this.rootView;
    }

    public static ItemCategoryBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemCategoryBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View root = inflater.inflate(R.layout.item_category, parent, false);
        if (attachToParent) {
            parent.addView(root);
        }
        return bind(root);
    }

    public static ItemCategoryBinding bind(View rootView) {
        int id = R.id.categoryImage;
        ImageView categoryImage = (ImageView) ViewBindings.findChildViewById(rootView, id);
        if (categoryImage != null) {
            id = R.id.categoryName;
            TextView categoryName = (TextView) ViewBindings.findChildViewById(rootView, id);
            if (categoryName != null) {
                return new ItemCategoryBinding((MaterialCardView) rootView, categoryImage, categoryName);
            }
        }
        String missingId = rootView.getResources().getResourceName(id);
        throw new NullPointerException("Missing required view with ID: ".concat(missingId));
    }
}
