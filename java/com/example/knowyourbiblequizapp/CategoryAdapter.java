package com.example.knowyourbiblequizapp;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.example.knowyourbiblequizapp.databinding.ItemCategoryBinding;
import com.google.android.material.card.MaterialCardView;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CategoryAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00142\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002\u0014\u0015B)\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u001c\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u001c\u0010\u0010\u001a\u00020\b2\n\u0010\u0011\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u000fH\u0016J\b\u0010\u0013\u001a\u00020\u000fH\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/example/knowyourbiblequizapp/CategoryAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/example/knowyourbiblequizapp/CategoryAdapter$CategoryViewHolder;", "categories", "", "Lcom/example/knowyourbiblequizapp/CategoryItem;", "onItemClick", "Lkotlin/Function1;", "", "<init>", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "holder", "position", "getItemCount", "Companion", "CategoryViewHolder", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
public final class CategoryAdapter extends RecyclerView.Adapter<CategoryViewHolder> {
    private static final String TAG = "CategoryAdapter";
    private final List<CategoryItem> categories;
    private final Function1<CategoryItem, Unit> onItemClick;
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public CategoryAdapter(List<CategoryItem> categories, Function1<? super CategoryItem, Unit> onItemClick) {
        Intrinsics.checkNotNullParameter(categories, "categories");
        Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
        this.categories = categories;
        this.onItemClick = onItemClick;
        Log.d(TAG, "Adapter initialized with " + this.categories.size() + " categories.");
        if (!this.categories.isEmpty()) {
            return;
        }
        Log.w(TAG, "Warning: Categories list is empty at adapter initialization!");
    }

    /* JADX INFO: compiled from: CategoryAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/example/knowyourbiblequizapp/CategoryAdapter$CategoryViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/example/knowyourbiblequizapp/databinding/ItemCategoryBinding;", "<init>", "(Lcom/example/knowyourbiblequizapp/CategoryAdapter;Lcom/example/knowyourbiblequizapp/databinding/ItemCategoryBinding;)V", "getBinding", "()Lcom/example/knowyourbiblequizapp/databinding/ItemCategoryBinding;", "bind", "", "categoryItem", "Lcom/example/knowyourbiblequizapp/CategoryItem;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    public final class CategoryViewHolder extends RecyclerView.ViewHolder {
        private final ItemCategoryBinding binding;
        final /* synthetic */ CategoryAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CategoryViewHolder(CategoryAdapter this$0, ItemCategoryBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = this$0;
            this.binding = binding;
        }

        public final ItemCategoryBinding getBinding() {
            return this.binding;
        }

        public final void bind(final CategoryItem categoryItem) {
            Intrinsics.checkNotNullParameter(categoryItem, "categoryItem");
            Log.d(CategoryAdapter.TAG, "Binding item: " + categoryItem.getName() + " with image ID " + categoryItem.getImageResId());
            try {
                this.binding.categoryImage.setImageResource(categoryItem.getImageResId());
                this.binding.categoryName.setText(categoryItem.getName());
                MaterialCardView root = this.binding.getRoot();
                final CategoryAdapter categoryAdapter = this.this$0;
                root.setOnClickListener(new View.OnClickListener() { // from class: com.example.knowyourbiblequizapp.CategoryAdapter$CategoryViewHolder$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        CategoryAdapter.CategoryViewHolder.bind$lambda$0(categoryItem, categoryAdapter, view);
                    }
                });
            } catch (Exception e) {
                Log.e(CategoryAdapter.TAG, "Error binding view for " + categoryItem.getName() + ": " + e.getMessage(), e);
                this.binding.categoryName.setText("Error");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(CategoryItem $categoryItem, CategoryAdapter this$0, View it) {
            Log.d(CategoryAdapter.TAG, $categoryItem.getName() + " clicked.");
            this$0.onItemClick.invoke($categoryItem);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public CategoryViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Log.d(TAG, "onCreateViewHolder called, viewType: " + viewType);
        ItemCategoryBinding binding = ItemCategoryBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(binding, "inflate(...)");
        return new CategoryViewHolder(this, binding);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(CategoryViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Log.d(TAG, "onBindViewHolder called for position: " + position);
        if (position < this.categories.size()) {
            holder.bind(this.categories.get(position));
        } else {
            Log.e(TAG, "Attempted to bind view for out of bounds position: " + position + ". Categories size: " + this.categories.size());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        int count = this.categories.size();
        Log.d(TAG, "getItemCount called, returning: " + count);
        return count;
    }
}
