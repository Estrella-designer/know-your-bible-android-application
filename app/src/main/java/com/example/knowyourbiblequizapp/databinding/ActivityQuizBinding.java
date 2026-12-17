package com.example.knowyourbiblequizapp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.example.knowyourbiblequizapp.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ActivityQuizBinding implements ViewBinding {
    public final ConstraintLayout constraintLayout;
    public final Button nextButton;
    public final LinearLayout noInternetLayout;
    public final Button okButton;
    public final Button option1;
    public final Button option2;
    public final Button option3;
    public final Button option4;
    public final LinearLayout optionsGroup;
    public final TextView questionTextView;
    public final ConstraintLayout quizContentContainer;
    public final Group quizContentGroup;
    public final TextView resultOverlay;
    private final ConstraintLayout rootView;
    public final TextView scoreTextView;
    public final TextView timerTextView;
    public final LinearLayout topBar;

    private ActivityQuizBinding(ConstraintLayout rootView, ConstraintLayout constraintLayout, Button nextButton, LinearLayout noInternetLayout, Button okButton, Button option1, Button option2, Button option3, Button option4, LinearLayout optionsGroup, TextView questionTextView, ConstraintLayout quizContentContainer, Group quizContentGroup, TextView resultOverlay, TextView scoreTextView, TextView timerTextView, LinearLayout topBar) {
        this.rootView = rootView;
        this.constraintLayout = constraintLayout;
        this.nextButton = nextButton;
        this.noInternetLayout = noInternetLayout;
        this.okButton = okButton;
        this.option1 = option1;
        this.option2 = option2;
        this.option3 = option3;
        this.option4 = option4;
        this.optionsGroup = optionsGroup;
        this.questionTextView = questionTextView;
        this.quizContentContainer = quizContentContainer;
        this.quizContentGroup = quizContentGroup;
        this.resultOverlay = resultOverlay;
        this.scoreTextView = scoreTextView;
        this.timerTextView = timerTextView;
        this.topBar = topBar;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityQuizBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ActivityQuizBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View root = inflater.inflate(R.layout.activity_quiz, parent, false);
        if (attachToParent) {
            parent.addView(root);
        }
        return bind(root);
    }

    public static ActivityQuizBinding bind(View rootView) {
        ConstraintLayout constraintLayout = (ConstraintLayout) rootView;
        int id = R.id.nextButton;
        Button nextButton = (Button) ViewBindings.findChildViewById(rootView, id);
        if (nextButton != null) {
            id = R.id.noInternetLayout;
            LinearLayout noInternetLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, id);
            if (noInternetLayout != null) {
                id = R.id.okButton;
                Button okButton = (Button) ViewBindings.findChildViewById(rootView, id);
                if (okButton != null) {
                    id = R.id.option1;
                    Button option1 = (Button) ViewBindings.findChildViewById(rootView, id);
                    if (option1 != null) {
                        id = R.id.option2;
                        Button option2 = (Button) ViewBindings.findChildViewById(rootView, id);
                        if (option2 != null) {
                            id = R.id.option3;
                            Button option3 = (Button) ViewBindings.findChildViewById(rootView, id);
                            if (option3 != null) {
                                id = R.id.option4;
                                Button option4 = (Button) ViewBindings.findChildViewById(rootView, id);
                                if (option4 != null) {
                                    id = R.id.optionsGroup;
                                    LinearLayout optionsGroup = (LinearLayout) ViewBindings.findChildViewById(rootView, id);
                                    if (optionsGroup != null) {
                                        id = R.id.questionTextView;
                                        TextView questionTextView = (TextView) ViewBindings.findChildViewById(rootView, id);
                                        if (questionTextView != null) {
                                            id = R.id.quizContentContainer;
                                            ConstraintLayout quizContentContainer = (ConstraintLayout) ViewBindings.findChildViewById(rootView, id);
                                            if (quizContentContainer != null) {
                                                Group quizContentGroup = (Group) ViewBindings.findChildViewById(rootView, R.id.quizContentGroup);
                                                id = R.id.resultOverlay;
                                                TextView resultOverlay = (TextView) ViewBindings.findChildViewById(rootView, id);
                                                if (resultOverlay != null) {
                                                    id = R.id.scoreTextView;
                                                    TextView scoreTextView = (TextView) ViewBindings.findChildViewById(rootView, id);
                                                    if (scoreTextView != null) {
                                                        id = R.id.timerTextView;
                                                        TextView timerTextView = (TextView) ViewBindings.findChildViewById(rootView, id);
                                                        if (timerTextView != null) {
                                                            id = R.id.topBar;
                                                            LinearLayout topBar = (LinearLayout) ViewBindings.findChildViewById(rootView, id);
                                                            if (topBar != null) {
                                                                return new ActivityQuizBinding((ConstraintLayout) rootView, constraintLayout, nextButton, noInternetLayout, okButton, option1, option2, option3, option4, optionsGroup, questionTextView, quizContentContainer, quizContentGroup, resultOverlay, scoreTextView, timerTextView, topBar);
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
            }
        }
        String missingId = rootView.getResources().getResourceName(id);
        throw new NullPointerException("Missing required view with ID: ".concat(missingId));
    }
}
