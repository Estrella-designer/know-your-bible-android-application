package com.example.knowyourbiblequizapp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.example.knowyourbiblequizapp.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ActivityScoreBinding implements ViewBinding {
    public final Button homeButton;
    public final Button playAgainButton;
    private final LinearLayout rootView;
    public final TextView scoreText;
    public final TextView scoreTitleTextView;
    public final TextView timeTakenTextView;

    private ActivityScoreBinding(LinearLayout rootView, Button homeButton, Button playAgainButton, TextView scoreText, TextView scoreTitleTextView, TextView timeTakenTextView) {
        this.rootView = rootView;
        this.homeButton = homeButton;
        this.playAgainButton = playAgainButton;
        this.scoreText = scoreText;
        this.scoreTitleTextView = scoreTitleTextView;
        this.timeTakenTextView = timeTakenTextView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ActivityScoreBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ActivityScoreBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View root = inflater.inflate(R.layout.activity_score, parent, false);
        if (attachToParent) {
            parent.addView(root);
        }
        return bind(root);
    }

    public static ActivityScoreBinding bind(View rootView) {
        int id = R.id.homeButton;
        Button homeButton = (Button) ViewBindings.findChildViewById(rootView, id);
        if (homeButton != null) {
            id = R.id.playAgainButton;
            Button playAgainButton = (Button) ViewBindings.findChildViewById(rootView, id);
            if (playAgainButton != null) {
                id = R.id.scoreText;
                TextView scoreText = (TextView) ViewBindings.findChildViewById(rootView, id);
                if (scoreText != null) {
                    id = R.id.scoreTitleTextView;
                    TextView scoreTitleTextView = (TextView) ViewBindings.findChildViewById(rootView, id);
                    if (scoreTitleTextView != null) {
                        id = R.id.timeTakenTextView;
                        TextView timeTakenTextView = (TextView) ViewBindings.findChildViewById(rootView, id);
                        if (timeTakenTextView != null) {
                            return new ActivityScoreBinding((LinearLayout) rootView, homeButton, playAgainButton, scoreText, scoreTitleTextView, timeTakenTextView);
                        }
                    }
                }
            }
        }
        String missingId = rootView.getResources().getResourceName(id);
        throw new NullPointerException("Missing required view with ID: ".concat(missingId));
    }
}
