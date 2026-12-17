package com.example.knowyourbiblequizapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.example.knowyourbiblequizapp.databinding.ActivityScoreBinding;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: ScoreActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0015R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/example/knowyourbiblequizapp/ScoreActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "binding", "Lcom/example/knowyourbiblequizapp/databinding/ActivityScoreBinding;", "currentQuizCategory", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
public final class ScoreActivity extends AppCompatActivity {
    public static final int $stable = 8;
    private ActivityScoreBinding binding;
    private String currentQuizCategory;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.binding = ActivityScoreBinding.inflate(getLayoutInflater());
        ActivityScoreBinding activityScoreBinding = this.binding;
        ActivityScoreBinding activityScoreBinding2 = null;
        if (activityScoreBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityScoreBinding = null;
        }
        setContentView(activityScoreBinding.getRoot());
        int finalScore = getIntent().getIntExtra("score", 0);
        long timeTakenMillis = getIntent().getLongExtra("timeTaken", 0L);
        this.currentQuizCategory = getIntent().getStringExtra("quizCategory");
        ActivityScoreBinding activityScoreBinding3 = this.binding;
        if (activityScoreBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityScoreBinding3 = null;
        }
        activityScoreBinding3.scoreText.setText(getString(R.string.score_activity_your_score, new Object[]{Integer.valueOf(finalScore)}));
        long secondsTakenTotal = timeTakenMillis / ((long) 1000);
        long j = 60;
        long minutes = secondsTakenTotal / j;
        long seconds = secondsTakenTotal % j;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String timeTakenFormatted = String.format(Locale.US, "%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(minutes), Long.valueOf(seconds)}, 2));
        Intrinsics.checkNotNullExpressionValue(timeTakenFormatted, "format(...)");
        ActivityScoreBinding activityScoreBinding4 = this.binding;
        if (activityScoreBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityScoreBinding4 = null;
        }
        activityScoreBinding4.timeTakenTextView.setText(getString(R.string.score_activity_time_taken_format, new Object[]{timeTakenFormatted}));
        ActivityScoreBinding activityScoreBinding5 = this.binding;
        if (activityScoreBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityScoreBinding5 = null;
        }
        activityScoreBinding5.playAgainButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.knowyourbiblequizapp.ScoreActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ScoreActivity.onCreate$lambda$1(this.f$0, view);
            }
        });
        ActivityScoreBinding activityScoreBinding6 = this.binding;
        if (activityScoreBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityScoreBinding2 = activityScoreBinding6;
        }
        activityScoreBinding2.homeButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.knowyourbiblequizapp.ScoreActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ScoreActivity.onCreate$lambda$2(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$1(ScoreActivity this$0, View it) {
        if (this$0.currentQuizCategory != null) {
            Intent intent = new Intent(this$0, (Class<?>) QuizActivity.class);
            intent.putExtra("category", this$0.currentQuizCategory);
            this$0.startActivity(intent);
            this$0.finish();
            return;
        }
        Toast.makeText(this$0, "Category not found, returning to home.", 0).show();
        Intent intent2 = new Intent(this$0, (Class<?>) MainActivity.class);
        intent2.setFlags(335544320);
        this$0.startActivity(intent2);
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$2(ScoreActivity this$0, View it) {
        Intent intent = new Intent(this$0, (Class<?>) MainActivity.class);
        intent.setFlags(335544320);
        this$0.startActivity(intent);
        this$0.finish();
    }
}
