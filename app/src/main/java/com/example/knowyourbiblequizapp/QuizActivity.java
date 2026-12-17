package com.example.knowyourbiblequizapp;

import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.media.AudioAttributes;
import android.media.SoundPool;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.lifecycle.LifecycleOwnerKt;
import com.google.firebase.FirebaseApp;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: QuizActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u000105H\u0014J\b\u00106\u001a\u000203H\u0002J\u0010\u00107\u001a\u0002032\u0006\u00108\u001a\u00020\"H\u0002J\u0010\u00109\u001a\u0002032\u0006\u0010:\u001a\u00020\u0010H\u0002J\b\u0010;\u001a\u00020\"H\u0002J\u0010\u0010<\u001a\u0002032\u0006\u0010=\u001a\u00020\"H\u0002J\b\u0010>\u001a\u000203H\u0002J\u0010\u0010?\u001a\u0002032\u0006\u0010@\u001a\u00020\nH\u0002J\b\u0010A\u001a\u000203H\u0002J\b\u0010B\u001a\u000203H\u0002J\b\u0010C\u001a\u000203H\u0003J\b\u0010D\u001a\u000203H\u0002J\b\u0010E\u001a\u000203H\u0002J\b\u0010F\u001a\u000203H\u0002J\u0018\u0010G\u001a\u0002032\u0006\u0010@\u001a\u00020\n2\u0006\u0010H\u001a\u00020\u001aH\u0002J\b\u0010I\u001a\u000203H\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020(X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020(X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u001a0,X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006J"}, d2 = {"Lcom/example/knowyourbiblequizapp/QuizActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "timerTextView", "Landroid/widget/TextView;", "scoreTextView", "questionTextView", "resultOverlay", "option1", "Landroid/widget/Button;", "option2", "option3", "option4", "nextButton", "nextButtonEnabledColor", "", "nextButtonDisabledColor", "quizContentGroup", "Landroidx/constraintlayout/widget/Group;", "noInternetLayout", "Landroid/view/View;", "okButton", "database", "Lcom/google/firebase/database/DatabaseReference;", "currentQuestionIndex", "", "score", "questionsList", "", "Lcom/example/knowyourbiblequizapp/Question;", "selectedAnswer", "correctAnswer", "isAnswered", "", "selectedButton", "quizCategoryName", "quizOverallTimer", "Landroid/os/CountDownTimer;", "quizTotalTimeInMillis", "", "timerInterval", "timeTakenInMillis", "originalButtonColors", "", "soundPool", "Landroid/media/SoundPool;", "soundIdCorrect", "soundIdWrong", "soundPoolLoaded", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "bindViews", "setInteractiveElementsEnabled", "isEnabled", "loadQuestionsFromFirebase", "category", "isNetworkAvailable", "showNoInternetDisplay", "show", "displayQuestion", "onOptionClicked", "button", "resetUI", "showFeedbackAndProceed", "updateScore", "startOverallQuizTimer", "goToScoreScreen", "fadeToNextQuestion", "animateColorTransition", "toColor", "onDestroy", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
public final class QuizActivity extends AppCompatActivity {
    public static final int $stable = 8;
    private int currentQuestionIndex;
    private DatabaseReference database;
    private boolean isAnswered;
    private Button nextButton;
    private View noInternetLayout;
    private Button okButton;
    private Button option1;
    private Button option2;
    private Button option3;
    private Button option4;
    private TextView questionTextView;
    private String quizCategoryName;
    private Group quizContentGroup;
    private CountDownTimer quizOverallTimer;
    private TextView resultOverlay;
    private int score;
    private TextView scoreTextView;
    private Button selectedButton;
    private int soundIdCorrect;
    private int soundIdWrong;
    private SoundPool soundPool;
    private boolean soundPoolLoaded;
    private long timeTakenInMillis;
    private TextView timerTextView;
    private final String nextButtonEnabledColor = "#5192f5";
    private final String nextButtonDisabledColor = "#6d7c8c";
    private List<Question> questionsList = new ArrayList();
    private String selectedAnswer = "";
    private String correctAnswer = "";
    private final long quizTotalTimeInMillis = 300000;
    private final long timerInterval = 1000;
    private final Map<Button, Integer> originalButtonColors = new LinkedHashMap();

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        FirebaseApp.initializeApp(this);
        setContentView(R.layout.activity_quiz);
        bindViews();
        AudioAttributes audioAttributes = new AudioAttributes.Builder().setUsage(14).setContentType(4).build();
        this.soundPool = new SoundPool.Builder().setMaxStreams(2).setAudioAttributes(audioAttributes).build();
        SoundPool soundPool = this.soundPool;
        Button button = null;
        if (soundPool == null) {
            Intrinsics.throwUninitializedPropertyAccessException("soundPool");
            soundPool = null;
        }
        soundPool.setOnLoadCompleteListener(new SoundPool.OnLoadCompleteListener() { // from class: com.example.knowyourbiblequizapp.QuizActivity$$ExternalSyntheticLambda0
            @Override // android.media.SoundPool.OnLoadCompleteListener
            public final void onLoadComplete(SoundPool soundPool2, int i, int i2) {
                QuizActivity.onCreate$lambda$0(this.f$0, soundPool2, i, i2);
            }
        });
        SoundPool soundPool2 = this.soundPool;
        if (soundPool2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("soundPool");
            soundPool2 = null;
        }
        this.soundIdCorrect = soundPool2.load(this, R.raw.correct_answer, 1);
        SoundPool soundPool3 = this.soundPool;
        if (soundPool3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("soundPool");
            soundPool3 = null;
        }
        this.soundIdWrong = soundPool3.load(this, R.raw.wrong_answer, 1);
        setInteractiveElementsEnabled(false);
        Button button2 = this.okButton;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("okButton");
            button2 = null;
        }
        button2.setOnClickListener(new View.OnClickListener() { // from class: com.example.knowyourbiblequizapp.QuizActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QuizActivity.onCreate$lambda$1(this.f$0, view);
            }
        });
        Button[] buttonArr = new Button[4];
        Button button3 = this.option1;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("option1");
            button3 = null;
        }
        buttonArr[0] = button3;
        Button button4 = this.option2;
        if (button4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("option2");
            button4 = null;
        }
        buttonArr[1] = button4;
        Button button5 = this.option3;
        if (button5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("option3");
            button5 = null;
        }
        buttonArr[2] = button5;
        Button button6 = this.option4;
        if (button6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("option4");
            button6 = null;
        }
        buttonArr[3] = button6;
        Iterable<Button> optionButtons = CollectionsKt.listOf((Object[]) buttonArr);
        for (final Button button7 : optionButtons) {
            button7.setOnClickListener(new View.OnClickListener() { // from class: com.example.knowyourbiblequizapp.QuizActivity$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.onOptionClicked(button7);
                }
            });
        }
        Button button8 = this.nextButton;
        if (button8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nextButton");
            button8 = null;
        }
        button8.setOnClickListener(new View.OnClickListener() { // from class: com.example.knowyourbiblequizapp.QuizActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QuizActivity.onCreate$lambda$4(this.f$0, view);
            }
        });
        String categoryNameFromIntent = getIntent().getStringExtra("category");
        if (categoryNameFromIntent == null) {
            Toast.makeText(this, "Error: No category selected.", 1).show();
            finish();
            return;
        }
        this.quizCategoryName = categoryNameFromIntent;
        if (isNetworkAvailable()) {
            String str = this.quizCategoryName;
            Intrinsics.checkNotNull(str);
            loadQuestionsFromFirebase(str);
            return;
        }
        showNoInternetDisplay(true);
        setInteractiveElementsEnabled(false);
        Button button9 = this.okButton;
        if (button9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("okButton");
        } else {
            button = button9;
        }
        button.setEnabled(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0(QuizActivity this$0, SoundPool soundPool, int i, int status) {
        boolean z;
        if (status == 0) {
            z = true;
        } else {
            Toast.makeText(this$0, "Error loading sound effects", 0).show();
            z = false;
        }
        this$0.soundPoolLoaded = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$1(QuizActivity this$0, View it) {
        Intent intent = new Intent(this$0, (Class<?>) MainActivity.class);
        intent.setFlags(335544320);
        this$0.startActivity(intent);
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$4(QuizActivity this$0, View it) {
        if (this$0.isAnswered) {
            this$0.showFeedbackAndProceed();
        }
    }

    private final void bindViews() {
        this.timerTextView = (TextView) findViewById(R.id.timerTextView);
        this.scoreTextView = (TextView) findViewById(R.id.scoreTextView);
        this.questionTextView = (TextView) findViewById(R.id.questionTextView);
        this.resultOverlay = (TextView) findViewById(R.id.resultOverlay);
        this.option1 = (Button) findViewById(R.id.option1);
        this.option2 = (Button) findViewById(R.id.option2);
        this.option3 = (Button) findViewById(R.id.option3);
        this.option4 = (Button) findViewById(R.id.option4);
        this.nextButton = (Button) findViewById(R.id.nextButton);
        this.quizContentGroup = (Group) findViewById(R.id.quizContentGroup);
        this.noInternetLayout = findViewById(R.id.noInternetLayout);
        this.okButton = (Button) findViewById(R.id.okButton);
        Button button = this.nextButton;
        Button button2 = null;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nextButton");
            button = null;
        }
        button.setBackgroundColor(Color.parseColor(this.nextButtonDisabledColor));
        Button button3 = this.nextButton;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nextButton");
            button3 = null;
        }
        button3.setEnabled(false);
        Button button4 = this.option1;
        if (button4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("option1");
            button4 = null;
        }
        button4.setBackgroundColor(Color.parseColor("#1769a5"));
        Button button5 = this.option2;
        if (button5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("option2");
            button5 = null;
        }
        button5.setBackgroundColor(Color.parseColor("#45376c"));
        Button button6 = this.option3;
        if (button6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("option3");
            button6 = null;
        }
        button6.setBackgroundColor(Color.parseColor("#1769a5"));
        Button button7 = this.option4;
        if (button7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("option4");
            button7 = null;
        }
        button7.setBackgroundColor(Color.parseColor("#45376c"));
        Map<Button, Integer> map = this.originalButtonColors;
        Button button8 = this.option1;
        if (button8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("option1");
            button8 = null;
        }
        map.put(button8, Integer.valueOf(Color.parseColor("#1769a5")));
        Map<Button, Integer> map2 = this.originalButtonColors;
        Button button9 = this.option2;
        if (button9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("option2");
            button9 = null;
        }
        map2.put(button9, Integer.valueOf(Color.parseColor("#45376c")));
        Map<Button, Integer> map3 = this.originalButtonColors;
        Button button10 = this.option3;
        if (button10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("option3");
            button10 = null;
        }
        map3.put(button10, Integer.valueOf(Color.parseColor("#1769a5")));
        Map<Button, Integer> map4 = this.originalButtonColors;
        Button button11 = this.option4;
        if (button11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("option4");
        } else {
            button2 = button11;
        }
        map4.put(button2, Integer.valueOf(Color.parseColor("#45376c")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setInteractiveElementsEnabled(boolean isEnabled) {
        Button button = this.option1;
        Button button2 = null;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("option1");
            button = null;
        }
        button.setEnabled(isEnabled);
        Button button3 = this.option2;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("option2");
            button3 = null;
        }
        button3.setEnabled(isEnabled);
        Button button4 = this.option3;
        if (button4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("option3");
            button4 = null;
        }
        button4.setEnabled(isEnabled);
        Button button5 = this.option4;
        if (button5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("option4");
            button5 = null;
        }
        button5.setEnabled(isEnabled);
        Button button6 = this.nextButton;
        if (button6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nextButton");
            button6 = null;
        }
        button6.setEnabled(isEnabled && this.selectedButton != null);
        float alphaValue = isEnabled ? 1.0f : 0.5f;
        Button button7 = this.option1;
        if (button7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("option1");
            button7 = null;
        }
        button7.setAlpha(alphaValue);
        Button button8 = this.option2;
        if (button8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("option2");
            button8 = null;
        }
        button8.setAlpha(alphaValue);
        Button button9 = this.option3;
        if (button9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("option3");
            button9 = null;
        }
        button9.setAlpha(alphaValue);
        Button button10 = this.option4;
        if (button10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("option4");
            button10 = null;
        }
        button10.setAlpha(alphaValue);
        Button button11 = this.nextButton;
        if (button11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nextButton");
        } else {
            button2 = button11;
        }
        button2.setAlpha(alphaValue);
    }

    private final void loadQuestionsFromFirebase(String category) {
        setInteractiveElementsEnabled(false);
        showNoInternetDisplay(false);
        this.database = FirebaseDatabase.getInstance().getReference("questions").child(category);
        DatabaseReference databaseReference = this.database;
        if (databaseReference == null) {
            Intrinsics.throwUninitializedPropertyAccessException("database");
            databaseReference = null;
        }
        databaseReference.addListenerForSingleValueEvent(new ValueEventListener() { // from class: com.example.knowyourbiblequizapp.QuizActivity.loadQuestionsFromFirebase.1
            @Override // com.google.firebase.database.ValueEventListener
            public void onDataChange(DataSnapshot snapshot) {
                Intrinsics.checkNotNullParameter(snapshot, "snapshot");
                Button button = null;
                if (snapshot.exists() && snapshot.hasChildren()) {
                    QuizActivity.this.questionsList.clear();
                    for (DataSnapshot questionSnap : snapshot.getChildren()) {
                        Question question = (Question) questionSnap.getValue(Question.class);
                        if (question != null) {
                            QuizActivity.this.questionsList.add(question);
                        }
                    }
                    if (!QuizActivity.this.questionsList.isEmpty()) {
                        Collections.shuffle(QuizActivity.this.questionsList);
                        if (QuizActivity.this.questionsList.size() > 10) {
                            QuizActivity.this.questionsList = CollectionsKt.toMutableList((Collection) CollectionsKt.take(QuizActivity.this.questionsList, 10));
                        }
                        QuizActivity.this.displayQuestion();
                        if (QuizActivity.this.currentQuestionIndex == 0 && QuizActivity.this.quizOverallTimer == null) {
                            QuizActivity.this.startOverallQuizTimer();
                            return;
                        }
                        return;
                    }
                    Toast.makeText(QuizActivity.this, "Could not load questions.", 0).show();
                    QuizActivity.this.showNoInternetDisplay(true);
                    Button button2 = QuizActivity.this.okButton;
                    if (button2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("okButton");
                    } else {
                        button = button2;
                    }
                    button.setEnabled(true);
                    return;
                }
                Toast.makeText(QuizActivity.this, "No questions found for this category.", 1).show();
                QuizActivity.this.showNoInternetDisplay(true);
                Button button3 = QuizActivity.this.okButton;
                if (button3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("okButton");
                } else {
                    button = button3;
                }
                button.setEnabled(true);
            }

            @Override // com.google.firebase.database.ValueEventListener
            public void onCancelled(DatabaseError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                Toast.makeText(QuizActivity.this, "Failed to load questions. Check your connection.", 1).show();
                QuizActivity.this.showNoInternetDisplay(true);
                Button button = QuizActivity.this.okButton;
                if (button == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("okButton");
                    button = null;
                }
                button.setEnabled(true);
                QuizActivity.this.setInteractiveElementsEnabled(false);
            }
        });
    }

    private final boolean isNetworkAvailable() {
        NetworkCapabilities capabilities;
        Object systemService = getSystemService("connectivity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
        Network network = connectivityManager.getActiveNetwork();
        if (network == null || (capabilities = connectivityManager.getNetworkCapabilities(network)) == null) {
            return false;
        }
        return capabilities.hasCapability(12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showNoInternetDisplay(boolean show) {
        View view = this.noInternetLayout;
        Button button = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("noInternetLayout");
            view = null;
        }
        view.setVisibility(show ? 0 : 8);
        Group group = this.quizContentGroup;
        if (group == null) {
            Intrinsics.throwUninitializedPropertyAccessException("quizContentGroup");
            group = null;
        }
        group.setVisibility(show ? 8 : 0);
        if (show) {
            Button button2 = this.okButton;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("okButton");
            } else {
                button = button2;
            }
            button.setEnabled(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void displayQuestion() {
        resetUI();
        if (this.questionsList.isEmpty() || this.currentQuestionIndex >= this.questionsList.size()) {
            goToScoreScreen();
            return;
        }
        Question currentQuestion = this.questionsList.get(this.currentQuestionIndex);
        TextView textView = this.questionTextView;
        Button button = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("questionTextView");
            textView = null;
        }
        textView.setText(currentQuestion.getQuestion());
        Button button2 = this.option1;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("option1");
            button2 = null;
        }
        button2.setText(currentQuestion.getOption1());
        Button button3 = this.option2;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("option2");
            button3 = null;
        }
        button3.setText(currentQuestion.getOption2());
        Button button4 = this.option3;
        if (button4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("option3");
            button4 = null;
        }
        button4.setText(currentQuestion.getOption3());
        Button button5 = this.option4;
        if (button5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("option4");
        } else {
            button = button5;
        }
        button.setText(currentQuestion.getOption4());
        this.correctAnswer = currentQuestion.getAnswer();
        updateScore();
        this.isAnswered = false;
        this.selectedAnswer = "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onOptionClicked(Button button) {
        int originalColor;
        if (button.isEnabled()) {
            Button button2 = null;
            if (Intrinsics.areEqual(this.selectedButton, button)) {
                Integer num = this.originalButtonColors.get(button);
                originalColor = num != null ? num.intValue() : -7829368;
                animateColorTransition(button, originalColor);
                this.selectedAnswer = "";
                this.selectedButton = null;
                this.isAnswered = false;
                Button button3 = this.nextButton;
                if (button3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("nextButton");
                    button3 = null;
                }
                button3.setEnabled(false);
                Button button4 = this.nextButton;
                if (button4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("nextButton");
                } else {
                    button2 = button4;
                }
                button2.setBackgroundColor(Color.parseColor(this.nextButtonDisabledColor));
                return;
            }
            Button button5 = this.selectedButton;
            if (button5 != null) {
                Integer num2 = this.originalButtonColors.get(button5);
                originalColor = num2 != null ? num2.intValue() : -7829368;
                animateColorTransition(button5, originalColor);
            }
            animateColorTransition(button, -12303292);
            this.selectedAnswer = button.getText().toString();
            this.selectedButton = button;
            this.isAnswered = true;
            Button button6 = this.nextButton;
            if (button6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nextButton");
                button6 = null;
            }
            button6.setEnabled(true);
            Button button7 = this.nextButton;
            if (button7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nextButton");
            } else {
                button2 = button7;
            }
            button2.setBackgroundColor(Color.parseColor(this.nextButtonEnabledColor));
        }
    }

    private final void resetUI() {
        Button[] buttonArr = new Button[4];
        Button button = this.option1;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("option1");
            button = null;
        }
        buttonArr[0] = button;
        Button button2 = this.option2;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("option2");
            button2 = null;
        }
        buttonArr[1] = button2;
        Button button3 = this.option3;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("option3");
            button3 = null;
        }
        buttonArr[2] = button3;
        Button button4 = this.option4;
        if (button4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("option4");
            button4 = null;
        }
        buttonArr[3] = button4;
        for (Button button5 : CollectionsKt.listOf((Object[]) buttonArr)) {
            Integer num = this.originalButtonColors.get(button5);
            button5.setBackgroundColor(num != null ? num.intValue() : -3355444);
            button5.setAlpha(1.0f);
        }
        Button button6 = this.nextButton;
        if (button6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nextButton");
            button6 = null;
        }
        button6.setEnabled(false);
        Button button7 = this.nextButton;
        if (button7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nextButton");
            button7 = null;
        }
        button7.setBackgroundColor(Color.parseColor(this.nextButtonDisabledColor));
        Button button8 = this.nextButton;
        if (button8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nextButton");
            button8 = null;
        }
        button8.setAlpha(1.0f);
        TextView textView = this.resultOverlay;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resultOverlay");
            textView = null;
        }
        textView.setVisibility(8);
        this.selectedButton = null;
        setInteractiveElementsEnabled(true);
    }

    private final void showFeedbackAndProceed() {
        SoundPool soundPool;
        SoundPool soundPool2;
        setInteractiveElementsEnabled(false);
        boolean isCorrect = Intrinsics.areEqual(this.selectedAnswer, this.correctAnswer);
        int points = isCorrect ? 20 : 0;
        if (isCorrect) {
            this.score++;
            if (this.soundPoolLoaded && this.soundIdCorrect != 0) {
                SoundPool soundPool3 = this.soundPool;
                if (soundPool3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("soundPool");
                    soundPool2 = null;
                } else {
                    soundPool2 = soundPool3;
                }
                soundPool2.play(this.soundIdCorrect, 1.0f, 1.0f, 0, 0, 1.0f);
            }
        } else if (this.soundPoolLoaded && this.soundIdWrong != 0) {
            SoundPool soundPool4 = this.soundPool;
            if (soundPool4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("soundPool");
                soundPool = null;
            } else {
                soundPool = soundPool4;
            }
            soundPool.play(this.soundIdWrong, 1.0f, 1.0f, 0, 0, 1.0f);
        }
        updateScore();
        TextView textView = this.resultOverlay;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resultOverlay");
            textView = null;
        }
        textView.setText(isCorrect ? "Correct! +" + points : "Wrong! +0");
        textView.setBackgroundColor(isCorrect ? Color.parseColor("#9900B300") : Color.parseColor("#99D32F2F"));
        textView.setAlpha(0.0f);
        textView.setVisibility(0);
        textView.animate().alpha(1.0f).setDuration(400L).start();
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getMain(), null, new C06792(null), 2, null);
    }

    /* JADX INFO: renamed from: com.example.knowyourbiblequizapp.QuizActivity$showFeedbackAndProceed$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: QuizActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.example.knowyourbiblequizapp.QuizActivity$showFeedbackAndProceed$2", f = "QuizActivity.kt", i = {}, l = {369, 373}, m = "invokeSuspend", n = {}, s = {})
    static final class C06792 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C06792(Continuation<? super C06792> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return QuizActivity.this.new C06792(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C06792) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0033  */
        /* JADX WARN: Code duplicated, block: B:16:0x0062 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:19:0x0081  */
        /* JADX WARN: Code duplicated, block: B:20:0x0087  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            TextView textView;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (DelayKt.delay(1500L, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    textView = QuizActivity.this.resultOverlay;
                    if (textView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("resultOverlay");
                        textView = null;
                    }
                    ViewPropertyAnimator duration = textView.animate().alpha(0.0f).setDuration(400L);
                    final QuizActivity quizActivity = QuizActivity.this;
                    duration.withEndAction(new Runnable() { // from class: com.example.knowyourbiblequizapp.QuizActivity$showFeedbackAndProceed$2$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            QuizActivity.C06792.invokeSuspend$lambda$0(quizActivity);
                        }
                    }).start();
                    this.label = 2;
                    if (DelayKt.delay(400L, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    QuizActivity.this.currentQuestionIndex++;
                    if (QuizActivity.this.currentQuestionIndex < QuizActivity.this.questionsList.size()) {
                        QuizActivity.this.fadeToNextQuestion();
                    } else {
                        QuizActivity.this.goToScoreScreen();
                    }
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure($result);
                    textView = QuizActivity.this.resultOverlay;
                    if (textView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("resultOverlay");
                        textView = null;
                    }
                    ViewPropertyAnimator duration2 = textView.animate().alpha(0.0f).setDuration(400L);
                    final QuizActivity quizActivity2 = QuizActivity.this;
                    duration2.withEndAction(new Runnable() { // from class: com.example.knowyourbiblequizapp.QuizActivity$showFeedbackAndProceed$2$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            QuizActivity.C06792.invokeSuspend$lambda$0(quizActivity2);
                        }
                    }).start();
                    this.label = 2;
                    if (DelayKt.delay(400L, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    QuizActivity.this.currentQuestionIndex++;
                    if (QuizActivity.this.currentQuestionIndex < QuizActivity.this.questionsList.size()) {
                        QuizActivity.this.fadeToNextQuestion();
                    } else {
                        QuizActivity.this.goToScoreScreen();
                    }
                    return Unit.INSTANCE;
                case 2:
                    ResultKt.throwOnFailure($result);
                    QuizActivity.this.currentQuestionIndex++;
                    if (QuizActivity.this.currentQuestionIndex < QuizActivity.this.questionsList.size()) {
                        QuizActivity.this.fadeToNextQuestion();
                    } else {
                        QuizActivity.this.goToScoreScreen();
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0(QuizActivity this$0) {
            TextView textView = this$0.resultOverlay;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("resultOverlay");
                textView = null;
            }
            textView.setVisibility(8);
        }
    }

    private final void updateScore() {
        TextView textView = this.scoreTextView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scoreTextView");
            textView = null;
        }
        textView.setText("Score: " + (this.score * 20));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.example.knowyourbiblequizapp.QuizActivity$startOverallQuizTimer$1] */
    public final void startOverallQuizTimer() {
        if (this.quizOverallTimer != null) {
            CountDownTimer countDownTimer = this.quizOverallTimer;
            if (countDownTimer == null) {
                Intrinsics.throwUninitializedPropertyAccessException("quizOverallTimer");
                countDownTimer = null;
            }
            countDownTimer.cancel();
        }
        this.timeTakenInMillis = 0L;
        this.quizOverallTimer = new CountDownTimer(this.quizTotalTimeInMillis, this.timerInterval) { // from class: com.example.knowyourbiblequizapp.QuizActivity.startOverallQuizTimer.1
            @Override // android.os.CountDownTimer
            public void onTick(long millisUntilFinished) {
                long secondsRemaining = millisUntilFinished / ((long) 1000);
                long j = 60;
                long minutes = secondsRemaining / j;
                long seconds = secondsRemaining % j;
                TextView textView = QuizActivity.this.timerTextView;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("timerTextView");
                    textView = null;
                }
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format(Locale.US, "Time: %02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(minutes), Long.valueOf(seconds)}, 2));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                textView.setText(str);
                QuizActivity.this.timeTakenInMillis = QuizActivity.this.quizTotalTimeInMillis - millisUntilFinished;
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                TextView textView = QuizActivity.this.timerTextView;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("timerTextView");
                    textView = null;
                }
                textView.setText("Time's Up!");
                BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(QuizActivity.this), null, null, new QuizActivity$startOverallQuizTimer$1$onFinish$1(QuizActivity.this, null), 3, null);
            }
        }.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void goToScoreScreen() {
        if (this.quizOverallTimer != null) {
            CountDownTimer countDownTimer = this.quizOverallTimer;
            if (countDownTimer == null) {
                Intrinsics.throwUninitializedPropertyAccessException("quizOverallTimer");
                countDownTimer = null;
            }
            countDownTimer.cancel();
        }
        Intent intent = new Intent(this, (Class<?>) ScoreActivity.class);
        intent.putExtra("score", this.score * 20);
        intent.putExtra("total", !this.questionsList.isEmpty() ? this.questionsList.size() * 20 : 0);
        intent.putExtra("timeTaken", this.timeTakenInMillis);
        intent.putExtra("quizCategory", this.quizCategoryName);
        startActivity(intent);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fadeToNextQuestion() {
        TextView[] textViewArr = new TextView[6];
        TextView textView = this.questionTextView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("questionTextView");
            textView = null;
        }
        textViewArr[0] = textView;
        Button button = this.option1;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("option1");
            button = null;
        }
        textViewArr[1] = button;
        Button button2 = this.option2;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("option2");
            button2 = null;
        }
        textViewArr[2] = button2;
        Button button3 = this.option3;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("option3");
            button3 = null;
        }
        textViewArr[3] = button3;
        Button button4 = this.option4;
        if (button4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("option4");
            button4 = null;
        }
        textViewArr[4] = button4;
        Button button5 = this.nextButton;
        if (button5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nextButton");
            button5 = null;
        }
        textViewArr[5] = button5;
        List contentViews = CollectionsKt.listOf((Object[]) textViewArr);
        Iterator it = contentViews.iterator();
        while (it.hasNext()) {
            ((TextView) it.next()).animate().alpha(0.0f).setDuration(300L).start();
        }
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getMain(), null, new AnonymousClass2(contentViews, null), 2, null);
    }

    /* JADX INFO: renamed from: com.example.knowyourbiblequizapp.QuizActivity$fadeToNextQuestion$2, reason: invalid class name */
    /* JADX INFO: compiled from: QuizActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.example.knowyourbiblequizapp.QuizActivity$fadeToNextQuestion$2", f = "QuizActivity.kt", i = {}, l = {441}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<TextView> $contentViews;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(List<? extends TextView> list, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$contentViews = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return QuizActivity.this.new AnonymousClass2(this.$contentViews, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (DelayKt.delay(300L, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            QuizActivity.this.displayQuestion();
            for (TextView textView : this.$contentViews) {
                textView.setAlpha(0.0f);
                textView.animate().alpha(1.0f).setDuration(300L).start();
            }
            return Unit.INSTANCE;
        }
    }

    private final void animateColorTransition(Button button, int toColor) {
        Drawable background = button.getBackground();
        ColorDrawable colorDrawable = background instanceof ColorDrawable ? (ColorDrawable) background : null;
        int fromColor = colorDrawable != null ? colorDrawable.getColor() : -7829368;
        ObjectAnimator.ofObject(button, "backgroundColor", new ArgbEvaluator(), Integer.valueOf(fromColor), Integer.valueOf(toColor)).setDuration(350L).start();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        SoundPool soundPool = this.soundPool;
        CountDownTimer countDownTimer = null;
        if (soundPool == null) {
            Intrinsics.throwUninitializedPropertyAccessException("soundPool");
            soundPool = null;
        }
        soundPool.release();
        if (this.quizOverallTimer != null) {
            CountDownTimer countDownTimer2 = this.quizOverallTimer;
            if (countDownTimer2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("quizOverallTimer");
            } else {
                countDownTimer = countDownTimer2;
            }
            countDownTimer.cancel();
        }
    }
}
