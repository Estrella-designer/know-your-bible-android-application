package com.example.knowyourbiblequizapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.splashscreen.SplashScreen;
import androidx.core.splashscreen.SplashScreenViewProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.viewpager2.widget.ViewPager2;
import com.example.knowyourbiblequizapp.databinding.ActivityMainBinding;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0014J\b\u0010\u001c\u001a\u00020\u0019H\u0002J\b\u0010\u001d\u001a\u00020\u0010H\u0002J\b\u0010\u001e\u001a\u00020\u0019H\u0002J\b\u0010\u001f\u001a\u00020\u0019H\u0002J\b\u0010 \u001a\u00020\u0019H\u0002J\b\u0010!\u001a\u00020\u0019H\u0002J\b\u0010\"\u001a\u00020\u0019H\u0002J\b\u0010#\u001a\u00020\u0019H\u0014J\b\u0010$\u001a\u00020\u0019H\u0014J\b\u0010%\u001a\u00020\u0019H\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0010X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u0016X\u0082.¢\u0006\u0004\n\u0002\u0010\u0017¨\u0006&"}, d2 = {"Lcom/example/knowyourbiblequizapp/MainActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "binding", "Lcom/example/knowyourbiblequizapp/databinding/ActivityMainBinding;", "imageSliderJob", "Lkotlinx/coroutines/Job;", "imageHandler", "Ljava/util/Timer;", "carouselImages", "", "", "categories", "Lcom/example/knowyourbiblequizapp/CategoryItem;", "prefsName", "", "prefLastQuoteDate", "prefLastQuoteIndex", "sharedPreferences", "Landroid/content/SharedPreferences;", "allQuotes", "", "[Ljava/lang/String;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "displayDailyQuote", "getCurrentDateString", "setupViewPager", "setupCategoryRecyclerView", "startAutoSlideShowTimer", "stopAutoSlideShowTimer", "stopAutoSlideShowCoroutine", "onResume", "onPause", "onDestroy", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
public final class MainActivity extends AppCompatActivity {
    public static final int $stable = 8;
    private String[] allQuotes;
    private ActivityMainBinding binding;
    private Timer imageHandler;
    private Job imageSliderJob;
    private SharedPreferences sharedPreferences;
    private final List<Integer> carouselImages = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.drawable.slide1), Integer.valueOf(R.drawable.slide2), Integer.valueOf(R.drawable.slide3), Integer.valueOf(R.drawable.slide4), Integer.valueOf(R.drawable.slide5), Integer.valueOf(R.drawable.slide6), Integer.valueOf(R.drawable.slide7)});
    private final List<CategoryItem> categories = CollectionsKt.listOf((Object[]) new CategoryItem[]{new CategoryItem("Pentateuch", R.drawable.pentateuch), new CategoryItem("Historical Books", R.drawable.historical_books), new CategoryItem("Poetry and Wisdom", R.drawable.poetry_and_wisdom), new CategoryItem("Prophets", R.drawable.prophets), new CategoryItem("Gospels", R.drawable.gospels), new CategoryItem("Acts and Early Church", R.drawable.acts_and_early_church), new CategoryItem("Epistles", R.drawable.epistles), new CategoryItem("Revelation", R.drawable.revelation), new CategoryItem("General Knowledge", R.drawable.general_knowledge)});
    private final String prefsName = "QuotePrefs";
    private final String prefLastQuoteDate = "lastQuoteDate";
    private final String prefLastQuoteIndex = "lastQuoteIndex";

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        SplashScreen splashScreen = SplashScreen.INSTANCE.installSplashScreen(this);
        super.onCreate(savedInstanceState);
        this.binding = ActivityMainBinding.inflate(getLayoutInflater());
        ActivityMainBinding activityMainBinding = this.binding;
        ActivityMainBinding activityMainBinding2 = null;
        if (activityMainBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding = null;
        }
        setContentView(activityMainBinding.getRoot());
        final Ref.BooleanRef keepSplashOnScreen = new Ref.BooleanRef();
        keepSplashOnScreen.element = true;
        splashScreen.setKeepOnScreenCondition(new SplashScreen.KeepOnScreenCondition() { // from class: com.example.knowyourbiblequizapp.MainActivity$$ExternalSyntheticLambda0
            @Override // androidx.core.splashscreen.SplashScreen.KeepOnScreenCondition
            public final boolean shouldKeepOnScreen() {
                return keepSplashOnScreen.element;
            }
        });
        boolean withFadeInForContent = savedInstanceState == null;
        if (withFadeInForContent) {
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation.setDuration(700L);
            alphaAnimation.setFillAfter(true);
            alphaAnimation.setStartOffset(300L);
            ActivityMainBinding activityMainBinding3 = this.binding;
            if (activityMainBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityMainBinding2 = activityMainBinding3;
            }
            activityMainBinding2.getRoot().startAnimation(alphaAnimation);
        }
        setupViewPager();
        setupCategoryRecyclerView();
        this.sharedPreferences = getSharedPreferences(this.prefsName, 0);
        this.allQuotes = getResources().getStringArray(R.array.daily_bible_quotes);
        displayDailyQuote();
        splashScreen.setOnExitAnimationListener(new SplashScreen.OnExitAnimationListener() { // from class: com.example.knowyourbiblequizapp.MainActivity$$ExternalSyntheticLambda1
            @Override // androidx.core.splashscreen.SplashScreen.OnExitAnimationListener
            public final void onSplashScreenExit(SplashScreenViewProvider splashScreenViewProvider) {
                MainActivity.onCreate$lambda$2(this.f$0, splashScreenViewProvider);
            }
        });
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.example.knowyourbiblequizapp.MainActivity$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                keepSplashOnScreen.element = false;
            }
        }, 1200L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$2(MainActivity this$0, final SplashScreenViewProvider splashScreenView) {
        Intrinsics.checkNotNullParameter(splashScreenView, "splashScreenView");
        Animation fadeOut = AnimationUtils.loadAnimation(this$0, R.anim.splash_fade_out);
        fadeOut.setAnimationListener(new Animation.AnimationListener() { // from class: com.example.knowyourbiblequizapp.MainActivity$onCreate$2$1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                splashScreenView.remove();
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }
        });
        splashScreenView.getView().startAnimation(fadeOut);
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ba  */
    private final void displayDailyQuote() {
        int i;
        SharedPreferences sharedPreferences;
        String quoteText;
        ActivityMainBinding activityMainBinding;
        String[] strArr = this.allQuotes;
        if (strArr == null) {
            Intrinsics.throwUninitializedPropertyAccessException("allQuotes");
            strArr = null;
        }
        if (strArr.length == 0) {
            ActivityMainBinding activityMainBinding2 = this.binding;
            if (activityMainBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityMainBinding2 = null;
            }
            TextView textView = activityMainBinding2.quoteBodyTextView;
            if (textView != null) {
                textView.setText(getString(R.string.no_quotes_available));
            }
            ActivityMainBinding activityMainBinding3 = this.binding;
            if (activityMainBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityMainBinding = null;
            } else {
                activityMainBinding = activityMainBinding3;
            }
            TextView textView2 = activityMainBinding.quoteAuthorTextView;
            if (textView2 != null) {
                textView2.setText("");
                return;
            }
            return;
        }
        String todayDateString = getCurrentDateString();
        SharedPreferences sharedPreferences2 = this.sharedPreferences;
        if (sharedPreferences2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sharedPreferences");
            sharedPreferences2 = null;
        }
        String lastQuoteDate = sharedPreferences2.getString(this.prefLastQuoteDate, "");
        SharedPreferences sharedPreferences3 = this.sharedPreferences;
        if (sharedPreferences3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sharedPreferences");
            sharedPreferences3 = null;
        }
        int currentQuoteIndex = sharedPreferences3.getInt(this.prefLastQuoteIndex, -1);
        if (!Intrinsics.areEqual(todayDateString, lastQuoteDate) || currentQuoteIndex == -1) {
            currentQuoteIndex++;
            String[] strArr2 = this.allQuotes;
            if (strArr2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("allQuotes");
                strArr2 = null;
            }
            if (currentQuoteIndex >= strArr2.length) {
                currentQuoteIndex = 0;
            }
            SharedPreferences sharedPreferences4 = this.sharedPreferences;
            if (sharedPreferences4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sharedPreferences");
                sharedPreferences4 = null;
            }
            SharedPreferences.Editor editorEdit = sharedPreferences4.edit();
            i = 0;
            editorEdit.putString(this.prefLastQuoteDate, todayDateString).putInt(this.prefLastQuoteIndex, currentQuoteIndex);
            editorEdit.apply();
        } else {
            i = 0;
        }
        if (currentQuoteIndex >= 0) {
            String[] strArr3 = this.allQuotes;
            if (strArr3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("allQuotes");
                strArr3 = null;
            }
            if (currentQuoteIndex >= strArr3.length) {
                currentQuoteIndex = 0;
                sharedPreferences = this.sharedPreferences;
                if (sharedPreferences == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sharedPreferences");
                    sharedPreferences = null;
                }
                SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
                editorEdit2.putInt(this.prefLastQuoteIndex, 0);
                editorEdit2.apply();
            }
        } else {
            currentQuoteIndex = 0;
            sharedPreferences = this.sharedPreferences;
            if (sharedPreferences == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sharedPreferences");
                sharedPreferences = null;
            }
            SharedPreferences.Editor editorEdit3 = sharedPreferences.edit();
            editorEdit3.putInt(this.prefLastQuoteIndex, 0);
            editorEdit3.apply();
        }
        String[] strArr4 = this.allQuotes;
        if (strArr4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("allQuotes");
            strArr4 = null;
        }
        String quoteEntry = strArr4[currentQuoteIndex];
        String[] strArr5 = new String[1];
        strArr5[i] = "##";
        List parts = StringsKt.split$default((CharSequence) quoteEntry, strArr5, false, 0, 6, (Object) null);
        if (parts.isEmpty()) {
            quoteText = getString(R.string.quote_not_found);
            Intrinsics.checkNotNullExpressionValue(quoteText, "getString(...)");
        } else {
            quoteText = (String) parts.get(i);
        }
        String authorText = parts.size() > 1 ? (String) parts.get(1) : "";
        ActivityMainBinding activityMainBinding4 = this.binding;
        if (activityMainBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding4 = null;
        }
        TextView textView3 = activityMainBinding4.quoteBodyTextView;
        if (textView3 != null) {
            textView3.setText(quoteText);
        }
        ActivityMainBinding activityMainBinding5 = this.binding;
        if (activityMainBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding5 = null;
        }
        TextView textView4 = activityMainBinding5.quoteAuthorTextView;
        if (textView4 != null) {
            textView4.setText(authorText);
        }
    }

    private final String getCurrentDateString() {
        Calendar calendar = Calendar.getInstance();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        String str = dateFormat.format(calendar.getTime());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final void setupViewPager() {
        ActivityMainBinding activityMainBinding = this.binding;
        ActivityMainBinding activityMainBinding2 = null;
        if (activityMainBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding = null;
        }
        activityMainBinding.viewPager.setAdapter(new ImageCarouselAdapter(this.carouselImages));
        ActivityMainBinding activityMainBinding3 = this.binding;
        if (activityMainBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityMainBinding2 = activityMainBinding3;
        }
        activityMainBinding2.viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.example.knowyourbiblequizapp.MainActivity.setupViewPager.1
        });
    }

    private final void setupCategoryRecyclerView() {
        int columns = getResources().getInteger(R.integer.category_grid_columns);
        ActivityMainBinding activityMainBinding = this.binding;
        ActivityMainBinding activityMainBinding2 = null;
        if (activityMainBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding = null;
        }
        activityMainBinding.categoryRecycler.setLayoutManager(new GridLayoutManager(this, columns));
        CategoryAdapter categoryAdapter = new CategoryAdapter(this.categories, new Function1() { // from class: com.example.knowyourbiblequizapp.MainActivity$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MainActivity.setupCategoryRecyclerView$lambda$7(this.f$0, (CategoryItem) obj);
            }
        });
        ActivityMainBinding activityMainBinding3 = this.binding;
        if (activityMainBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding3 = null;
        }
        activityMainBinding3.categoryRecycler.setAdapter(categoryAdapter);
        ActivityMainBinding activityMainBinding4 = this.binding;
        if (activityMainBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding4 = null;
        }
        activityMainBinding4.categoryRecycler.setHasFixedSize(true);
        ActivityMainBinding activityMainBinding5 = this.binding;
        if (activityMainBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityMainBinding2 = activityMainBinding5;
        }
        activityMainBinding2.categoryRecycler.setNestedScrollingEnabled(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupCategoryRecyclerView$lambda$7(MainActivity this$0, CategoryItem selectedCategory) {
        Intrinsics.checkNotNullParameter(selectedCategory, "selectedCategory");
        Intent intent = new Intent(this$0, (Class<?>) QuizActivity.class);
        intent.putExtra("category", selectedCategory.getName());
        this$0.startActivity(intent);
        return Unit.INSTANCE;
    }

    private final void startAutoSlideShowTimer() {
        stopAutoSlideShowTimer();
        this.imageHandler = new Timer();
        Timer timer = this.imageHandler;
        if (timer != null) {
            timer.schedule(new C06781(), 3000L, 3000L);
        }
    }

    /* JADX INFO: renamed from: com.example.knowyourbiblequizapp.MainActivity$startAutoSlideShowTimer$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/example/knowyourbiblequizapp/MainActivity$startAutoSlideShowTimer$1", "Ljava/util/TimerTask;", "run", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    public static final class C06781 extends TimerTask {
        C06781() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            MainActivity mainActivity = MainActivity.this;
            final MainActivity mainActivity2 = MainActivity.this;
            mainActivity.runOnUiThread(new Runnable() { // from class: com.example.knowyourbiblequizapp.MainActivity$startAutoSlideShowTimer$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    MainActivity.C06781.run$lambda$0(mainActivity2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void run$lambda$0(MainActivity this$0) {
            if (!this$0.carouselImages.isEmpty()) {
                ActivityMainBinding activityMainBinding = this$0.binding;
                ActivityMainBinding activityMainBinding2 = null;
                if (activityMainBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityMainBinding = null;
                }
                int nextItem = (activityMainBinding.viewPager.getCurrentItem() + 1) % this$0.carouselImages.size();
                ActivityMainBinding activityMainBinding3 = this$0.binding;
                if (activityMainBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityMainBinding2 = activityMainBinding3;
                }
                activityMainBinding2.viewPager.setCurrentItem(nextItem, true);
            }
        }
    }

    private final void stopAutoSlideShowTimer() {
        Timer timer = this.imageHandler;
        if (timer != null) {
            timer.cancel();
        }
        this.imageHandler = null;
    }

    private final void stopAutoSlideShowCoroutine() {
        Job job = this.imageSliderJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        startAutoSlideShowTimer();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        stopAutoSlideShowTimer();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        stopAutoSlideShowTimer();
        stopAutoSlideShowCoroutine();
    }
}
