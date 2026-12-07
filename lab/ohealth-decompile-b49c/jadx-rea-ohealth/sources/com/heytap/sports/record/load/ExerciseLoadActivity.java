package com.heytap.sports.record.load;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.coui.appcompat.poplist.b;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$color;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.view.ViewPagerTabLayout;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.heytap.sports.R$menu;
import com.heytap.sports.R$string;
import com.heytap.sports.record.details.RecordDetailsInstructionActivity;
import com.heytap.sports.record.load.ExerciseLoadActivity;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jre;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.rlo;
import com.oplus.aiunit.vision.v1;
import com.support.appcompat.R$drawable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 52\u00020\u0001:\u00016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\bJ\u0019\u0010\r\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R#\u0010\u001d\u001a\n \u0018*\u0004\u0018\u00010\u00170\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR#\u0010\"\u001a\n \u0018*\u0004\u0018\u00010\u001e0\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010!R!\u0010(\u001a\b\u0012\u0004\u0012\u00020$0#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\u001a\u001a\u0004\b&\u0010'R&\u0010/\u001a\r\u0012\t\u0012\u00070*¢\u0006\u0002\b+0)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010\u001a\u001a\u0004\b-\u0010.R!\u00104\u001a\b\u0012\u0004\u0012\u0002000)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u0010\u001a\u001a\u0004\b2\u00103¨\u00067"}, d2 = {"Lcom/heytap/sports/record/load/ExerciseLoadActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "", "Fa", "", "isFullScreen", "()Z", "allowViewSizeControl", "isNavigationBarColorTransparent", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "Landroid/view/View;", "baseView", "Ka", "(Landroid/view/View;)V", "Lcom/heytap/health/base/view/ViewPagerTabLayout;", "kotlin.jvm.PlatformType", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/Lazy;", "Ea", "()Lcom/heytap/health/base/view/ViewPagerTabLayout;", "viewPagerTabLayout", "Landroidx/viewpager2/widget/ViewPager2;", "j", "Ba", "()Landroidx/viewpager2/widget/ViewPager2;", "mViewPager", "", "Lcom/heytap/sports/record/load/ExerciseLoadFragment;", "k", "Aa", "()Ljava/util/List;", "fragments", "", "", "Lkotlin/jvm/internal/EnhancedNullability;", CmcdData.STREAM_TYPE_LIVE, "Da", "()[Ljava/lang/String;", "tabTextArr", "Lcom/heytap/sports/record/load/ExerciseLoadPage;", CmcdData.OBJECT_TYPE_MANIFEST, "Ca", "()[Lcom/heytap/sports/record/load/ExerciseLoadPage;", "pageArr", "n", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExerciseLoadActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExerciseLoadActivity.kt\ncom/heytap/sports/record/load/ExerciseLoadActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,128:1\n1#2:129\n*E\n"})
/* loaded from: classes7.dex */
public final class ExerciseLoadActivity extends BaseActivity {
    public static final int o = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewPagerTabLayout = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.k47
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ExerciseLoadActivity.Na(this.i);
        }
    });

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Lazy mViewPager = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.l47
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ExerciseLoadActivity.Ia(this.i);
        }
    });

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Lazy fragments = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.m47
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ExerciseLoadActivity.za();
        }
    });

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Lazy tabTextArr = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.n47
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ExerciseLoadActivity.Ma(this.i);
        }
    });

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Lazy pageArr = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.o47
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ExerciseLoadActivity.Ja();
        }
    });

    private final ViewPager2 Ba() {
        return (ViewPager2) this.mViewPager.getValue();
    }

    private final ViewPagerTabLayout Ea() {
        return (ViewPagerTabLayout) this.viewPagerTabLayout.getValue();
    }

    private final void Fa() {
        rlo.d(this, Ea());
        Ea().setTabsText(Da());
        ViewPager2 viewPager2Ba = Ba();
        final FragmentManager supportFragmentManager = getSupportFragmentManager();
        final Lifecycle lifecycle = getLifecycle();
        viewPager2Ba.setAdapter(new FragmentStateAdapter(supportFragmentManager, lifecycle) { // from class: com.heytap.sports.record.load.ExerciseLoadActivity$initViewPager$1
            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            /* renamed from: getItemCount */
            public int getJ() {
                return this.i.Aa().size();
            }

            @Override // androidx.viewpager2.adapter.FragmentStateAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
            public long getItemId(int position) {
                return this.i.Ca()[position].getI();
            }

            @Override // androidx.viewpager2.adapter.FragmentStateAdapter
            /* renamed from: s, reason: merged with bridge method [inline-methods] */
            public ExerciseLoadFragment createFragment(int position) {
                return (ExerciseLoadFragment) this.i.Aa().get(position);
            }
        });
        Ba().setUserInputEnabled(true);
        Ba().setOffscreenPageLimit(3);
        Ea().addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.oplus.aiunit.vision.q47
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                ExerciseLoadActivity.Ga(this.i, view, i, i2, i3, i4, i5, i6, i7, i8);
            }
        });
        Ea().setItemClickListener(new ViewPagerTabLayout.b() { // from class: com.oplus.aiunit.vision.r47
            @Override // com.heytap.health.base.view.ViewPagerTabLayout.b
            public final void a(int i) {
                ExerciseLoadActivity.Ha(i);
            }
        });
        Ba().registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.heytap.sports.record.load.ExerciseLoadActivity$initViewPager$4
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                f2b.o("ExerciseLoadActivity", "ViewPager page:" + position);
            }
        });
    }

    public static final void Ga(ExerciseLoadActivity exerciseLoadActivity, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        exerciseLoadActivity.Ea().setSliderWidth(((view.getWidth() - (view.getPaddingStart() + view.getPaddingEnd())) - ((oth.a(exerciseLoadActivity, 4.0f) * exerciseLoadActivity.Da().length) * 2)) / exerciseLoadActivity.Da().length);
    }

    public static final void Ha(int i) {
        f2b.o("ExerciseLoadActivity", "viewPagerTabLayout item:" + i);
    }

    public static final ViewPager2 Ia(ExerciseLoadActivity exerciseLoadActivity) {
        return (ViewPager2) exerciseLoadActivity.findViewById(R$id.view_pager);
    }

    public static final ExerciseLoadPage[] Ja() {
        return new ExerciseLoadPage[]{ExerciseLoadPage.WEEK, ExerciseLoadPage.MONTH, ExerciseLoadPage.YEAR};
    }

    public static final void La(b bVar, AdapterView adapterView, View view, int i, long j) {
        bVar.dismiss();
        v1 v1Var = v1.a;
        RecordDetailsInstructionActivity.Companion companion = RecordDetailsInstructionActivity.INSTANCE;
        v1Var.a("/sports/RecordDetailInstructionActivity", MapsKt.mapOf(TuplesKt.to("type", "exercise_load")));
    }

    public static final String[] Ma(ExerciseLoadActivity exerciseLoadActivity) {
        return new String[]{exerciseLoadActivity.getResources().getString(R$string.sports_exercise_load_week), exerciseLoadActivity.getResources().getString(R$string.sports_exercise_load_month), exerciseLoadActivity.getResources().getString(R$string.sports_exercise_load_year)};
    }

    public static final ViewPagerTabLayout Na(ExerciseLoadActivity exerciseLoadActivity) {
        return (ViewPagerTabLayout) exerciseLoadActivity.findViewById(R$id.tab_layout);
    }

    public static final List za() {
        return ExerciseLoadFragment.INSTANCE.c();
    }

    public final List<ExerciseLoadFragment> Aa() {
        return (List) this.fragments.getValue();
    }

    public final ExerciseLoadPage[] Ca() {
        return (ExerciseLoadPage[]) this.pageArr.getValue();
    }

    public final String[] Da() {
        return (String[]) this.tabTextArr.getValue();
    }

    public final void Ka(View baseView) {
        final b bVar = new b(this);
        bVar.setOutsideTouchable(true);
        String string = getString(R$string.sports_exercise_load_evaluate_card_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        bVar.j0(CollectionsKt.listOf(new jre.a().I(string).F(true).x()));
        bVar.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.oplus.aiunit.vision.s47
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
                ExerciseLoadActivity.La(bVar, adapterView, view, i, j);
            }
        });
        bVar.q0(baseView);
    }

    @Override // com.heytap.health.base.base.BaseViewSizeControl
    public boolean allowViewSizeControl() {
        return false;
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.oplus.aiunit.vision.v31
    public boolean isFullScreen() {
        return true;
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.oplus.aiunit.vision.v31
    public boolean isNavigationBarColorTransparent() {
        return true;
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.sports_exercise_load_activity);
        changeStatusBarStyle(this, getColor(R$color.lib_base_card_white_bg));
        initToolbar(this, (COUIToolbar) findViewById(R$id.toolbar), true);
        setTitle(R$string.sports_home_exercise_load_card_title);
        Fa();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(@Nullable Menu menu) {
        View actionView;
        getMenuInflater().inflate(R$menu.sports_excise_load_menu, menu);
        MenuItem menuItemFindItem = menu != null ? menu.findItem(R$id.more) : null;
        if (menuItemFindItem != null) {
            AppCompatImageView appCompatImageView = new AppCompatImageView(this);
            int iA = oth.a(this, 24.0f);
            appCompatImageView.setLayoutParams(new ViewGroup.LayoutParams(iA, iA));
            appCompatImageView.setImageResource(R$drawable.coui_toolbar_menu_icon_more);
            menuItemFindItem.setActionView(appCompatImageView);
        }
        if (menuItemFindItem != null && (actionView = menuItemFindItem.getActionView()) != null) {
            actionView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.p47
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.i.Ka(view);
                }
            });
        }
        return super.onCreateOptionsMenu(menu);
    }
}
