package com.heytap.health.hrv.ui.achievement;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.ActionMenuView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.badlogic.gdx.backends.android.AndroidFragmentApplication;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalAchievement;
import com.heytap.health.base.R$color;
import com.heytap.health.base.R$drawable;
import com.heytap.health.base.R$id;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.base.resposiveui.config.NearUIConfig;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.base.view.ViewPagerTabLayout;
import com.heytap.health.device_settings.setting.IDeviceSettingService;
import com.heytap.health.healthbase.view.MultiTouchViewPage;
import com.heytap.health.hrv.R$array;
import com.heytap.health.hrv.R$layout;
import com.heytap.health.hrv.R$menu;
import com.heytap.health.hrv.R$string;
import com.heytap.health.hrv.constant.HrvConstant;
import com.heytap.health.hrv.ui.achievement.AchievementHistoryActivity;
import com.heytap.health.hrv.viewmodel.AchievementVM;
import com.oplus.aiunit.vision.bc6;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.g9o;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.heh;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.hrh;
import com.oplus.aiunit.vision.meh;
import com.oplus.aiunit.vision.nh2;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.rlo;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.z35;
import com.oplus.aiunit.vision.z45;
import com.platform.account.webview.constant.Constants;
import java.lang.reflect.InvocationTargetException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "/hrv/AchievementHistoryActivity")
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0007\b\u0007\u0018\u0000 R2\u00020\u00012\u00020\u0002:\u0002STB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0014\u0010\u0004J\u001f\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001b\u0010\u0004J\u0019\u0010\u001e\u001a\u00020\u00052\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0005H\u0014¢\u0006\u0004\b \u0010\u0004J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020!H\u0016¢\u0006\u0004\b$\u0010#J\u0017\u0010'\u001a\u00020!2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020!2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,J)\u00101\u001a\u00020\u00052\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020-2\b\u0010\u0010\u001a\u0004\u0018\u000100H\u0014¢\u0006\u0004\b1\u00102J\r\u00103\u001a\u00020\u0005¢\u0006\u0004\b3\u0010\u0004R\"\u00109\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020605048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010<\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010>\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010;R\u0018\u0010B\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010E\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010I\u001a\u00020F8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010M\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u001a\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00150N8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bO\u0010P¨\u0006U"}, d2 = {"Lcom/heytap/health/hrv/ui/achievement/AchievementHistoryActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "Lcom/badlogic/gdx/backends/android/AndroidFragmentApplication$b;", "<init>", "()V", "", "Da", "initView", "Aa", "xa", "Ljava/time/LocalDate;", "Fa", "()Ljava/time/LocalDate;", "Landroid/content/Context;", "context", "Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalAchievement;", "data", "Ia", "(Landroid/content/Context;Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalAchievement;)V", "za", "Ga", "", "key", "Landroid/graphics/Bitmap;", "bitmap", "Ha", "(Ljava/lang/String;Landroid/graphics/Bitmap;)V", "Ja", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", Constants.JS_ACTION_ON_RESUME, "", "allowViewSizeControl", "()Z", "enableCardTransition", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "", "requestCode", "resultCode", "Landroid/content/Intent;", "onActivityResult", "(IILandroid/content/Intent;)V", "Ea", "", "Ljava/lang/Class;", "Landroidx/fragment/app/Fragment;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/util/List;", "fragmentList", "j", "I", "defaultPosition", "k", "fragmentPosition", "Lcom/heytap/health/hrv/viewmodel/AchievementVM;", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/health/hrv/viewmodel/AchievementVM;", "viewModel", CmcdData.OBJECT_TYPE_MANIFEST, "Z", "isSupportAchSkipToday", "Lcom/coui/appcompat/toolbar/COUIToolbar;", "n", "Lcom/coui/appcompat/toolbar/COUIToolbar;", "mCOUIToolbar", "Lcom/oplus/aiunit/vision/nh2;", "o", "Lcom/oplus/aiunit/vision/nh2;", "mCOUIToolTips", "", "ya", "()[Ljava/lang/String;", "tabTitles", TtmlNode.TAG_P, "AchievementPagerAdapter", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAchievementHistoryActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AchievementHistoryActivity.kt\ncom/heytap/health/hrv/ui/achievement/AchievementHistoryActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n*L\n1#1,405:1\n1869#2,2:406\n51#3:408\n*S KotlinDebug\n*F\n+ 1 AchievementHistoryActivity.kt\ncom/heytap/health/hrv/ui/achievement/AchievementHistoryActivity\n*L\n348#1:406,2\n393#1:408\n*E\n"})
/* loaded from: classes10.dex */
public final class AchievementHistoryActivity extends BaseActivity implements AndroidFragmentApplication.b {
    public static final int q = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final List<Class<? extends Fragment>> fragmentList = CollectionsKt.listOf((Object[]) new Class[]{AchievementDayFragment.class, AchMonthDetailFragmentV2.class});

    /* renamed from: j, reason: from kotlin metadata */
    public int defaultPosition;

    /* renamed from: k, reason: from kotlin metadata */
    public int fragmentPosition = this.defaultPosition;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public AchievementVM viewModel;

    /* renamed from: m, reason: from kotlin metadata */
    public boolean isSupportAchSkipToday;

    /* renamed from: n, reason: from kotlin metadata */
    public COUIToolbar mCOUIToolbar;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public nh2 mCOUIToolTips;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\r"}, d2 = {"Lcom/heytap/health/hrv/ui/achievement/AchievementHistoryActivity$AchievementPagerAdapter;", "Landroidx/fragment/app/FragmentStatePagerAdapter;", "fm", "Landroidx/fragment/app/FragmentManager;", "<init>", "(Lcom/heytap/health/hrv/ui/achievement/AchievementHistoryActivity;Landroidx/fragment/app/FragmentManager;)V", "getItem", "Landroidx/fragment/app/Fragment;", "position", "", "getCount", "getPageTitle", "", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class AchievementPagerAdapter extends FragmentStatePagerAdapter {
        public final /* synthetic */ AchievementHistoryActivity a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AchievementPagerAdapter(@NotNull AchievementHistoryActivity achievementHistoryActivity, FragmentManager fm) {
            super(fm, 1);
            Intrinsics.checkNotNullParameter(fm, "fm");
            this.a = achievementHistoryActivity;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return this.a.ya().length;
        }

        @Override // androidx.fragment.app.FragmentStatePagerAdapter
        @NotNull
        public Fragment getItem(int position) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
            List list = this.a.fragmentList;
            Object objNewInstance = ((Class) ((position < 0 || position >= list.size()) ? (position == 0 || position != 1) ? AchievementDayFragment.class : AchMonthDetailFragmentV2.class : list.get(position))).getDeclaredConstructor(null).newInstance(null);
            AchievementHistoryActivity achievementHistoryActivity = this.a;
            Fragment fragment = (Fragment) objNewInstance;
            Bundle bundle = new Bundle();
            bundle.putBoolean("isSupportAchSkipToday", achievementHistoryActivity.isSupportAchSkipToday);
            String stringExtra = achievementHistoryActivity.getIntent().getStringExtra("date");
            if (stringExtra != null) {
                bundle.putString("date", stringExtra);
            }
            fragment.setArguments(bundle);
            Intrinsics.checkNotNullExpressionValue(objNewInstance, "apply(...)");
            return fragment;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @Nullable
        public CharSequence getPageTitle(int position) {
            return (CharSequence) ArraysKt.getOrNull(this.a.ya(), position);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public b(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.i = function;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.i;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.i.invoke(obj);
        }
    }

    private final void Aa() {
        LiveData<Map<LocalDate, List<PhysicalMentalAchievement>>> liveDataP;
        AchievementVM achievementVM = (AchievementVM) new ViewModelProvider(this).get(AchievementVM.class);
        this.viewModel = achievementVM;
        if (achievementVM != null && (liveDataP = achievementVM.P()) != null) {
            liveDataP.observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.iq
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AchievementHistoryActivity.Ba(this.i, (Map) obj);
                }
            }));
        }
        boolean zBooleanValue = g9o.a.b().getSecond().booleanValue();
        this.isSupportAchSkipToday = zBooleanValue;
        f2b.c("AchievementHistoryActivity", "isSupportAchSkipToday:" + zBooleanValue);
    }

    public static final Unit Ba(AchievementHistoryActivity achievementHistoryActivity, Map map) {
        f2b.o("AchievementHistoryActivity", "data callBack end");
        List list = (List) map.get(LocalDate.now());
        achievementHistoryActivity.Ia(achievementHistoryActivity, list != null ? (PhysicalMentalAchievement) CollectionsKt.firstOrNull(list) : null);
        return Unit.INSTANCE;
    }

    public static final Unit Ca(ViewPagerTabLayout viewPagerTabLayout, NearUIConfig.Status status) {
        Intrinsics.checkNotNullParameter(status, "status");
        viewPagerTabLayout.setSliderWidth(oth.a(viewPagerTabLayout.getContext(), status == NearUIConfig.Status.FOLD ? 158.0f : 200.0f));
        return Unit.INSTANCE;
    }

    private final void Da() {
        try {
            String stringExtra = getIntent().getStringExtra("tab");
            f2b.c("AchievementHistoryActivity", "parseIntent tab = " + stringExtra);
            if (stringExtra != null) {
                this.defaultPosition = Integer.parseInt(stringExtra);
            }
            this.fragmentPosition = this.defaultPosition;
        } catch (Exception e) {
            f2b.g("AchievementHistoryActivity", "parseIntent exception: " + e);
        }
    }

    public static final void Ka(AchievementHistoryActivity achievementHistoryActivity) {
        nh2 nh2Var;
        nh2 nh2Var2;
        if (achievementHistoryActivity.isFinishing() || achievementHistoryActivity.isDestroyed() || (nh2Var = achievementHistoryActivity.mCOUIToolTips) == null || nh2Var.isShowing() || (nh2Var2 = achievementHistoryActivity.mCOUIToolTips) == null) {
            return;
        }
        nh2Var2.U(true);
        nh2Var2.T(achievementHistoryActivity.getResources().getString(R$string.health_hrv_tool_tips));
        View childAt = achievementHistoryActivity.mCOUIToolbar;
        if (childAt == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCOUIToolbar");
            childAt = null;
        }
        COUIToolbar cOUIToolbar = achievementHistoryActivity.mCOUIToolbar;
        if (cOUIToolbar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCOUIToolbar");
            cOUIToolbar = null;
        }
        int childCount = cOUIToolbar.getChildCount();
        int i = 0;
        while (true) {
            if (i < childCount) {
                COUIToolbar cOUIToolbar2 = achievementHistoryActivity.mCOUIToolbar;
                if (cOUIToolbar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mCOUIToolbar");
                    cOUIToolbar2 = null;
                }
                View childAt2 = cOUIToolbar2.getChildAt(i);
                if ((childAt2 instanceof ActionMenuView) && ((ViewGroup) childAt2).getChildCount() != 0) {
                    ActionMenuView actionMenuView = (ActionMenuView) childAt2;
                    childAt = actionMenuView.getChildAt(actionMenuView.getChildCount() - 1);
                    Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                    break;
                }
                i++;
            } else {
                break;
            }
        }
        nh2Var2.Y(childAt, 128);
        hnh.m("PHYSICAL_MENTAL_NAME").D("SETTING_GUIDE_TIP", true);
    }

    private final void initView() throws Resources.NotFoundException {
        View viewFindViewById = findViewById(R$id.lib_base_toolbar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        COUIToolbar cOUIToolbar = (COUIToolbar) viewFindViewById;
        this.mCOUIToolbar = cOUIToolbar;
        COUIToolbar cOUIToolbar2 = null;
        if (cOUIToolbar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCOUIToolbar");
            cOUIToolbar = null;
        }
        cOUIToolbar.setTitle(R$string.health_hrv_achievement_title);
        COUIToolbar cOUIToolbar3 = this.mCOUIToolbar;
        if (cOUIToolbar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCOUIToolbar");
            cOUIToolbar3 = null;
        }
        cOUIToolbar3.setBackgroundColor(getColor(R$color.lib_base_card_white_bg));
        COUIToolbar cOUIToolbar4 = this.mCOUIToolbar;
        if (cOUIToolbar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCOUIToolbar");
        } else {
            cOUIToolbar2 = cOUIToolbar4;
        }
        initToolbar(this, cOUIToolbar2, true);
        final ViewPagerTabLayout viewPagerTabLayout = (ViewPagerTabLayout) findViewById(com.heytap.health.hrv.R$id.tab_layout_achievement_hrv);
        viewPagerTabLayout.setTabsText(ya());
        com.heytap.health.base.resposiveui.config.a.m(viewPagerTabLayout.getContext()).p().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.hq
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AchievementHistoryActivity.Ca(viewPagerTabLayout, (NearUIConfig.Status) obj);
            }
        }));
        rlo.d(this, viewPagerTabLayout);
        MultiTouchViewPage multiTouchViewPage = (MultiTouchViewPage) findViewById(com.heytap.health.hrv.R$id.viewpager_achievement);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        multiTouchViewPage.setAdapter(new AchievementPagerAdapter(this, supportFragmentManager));
        multiTouchViewPage.setCurrentItem(this.defaultPosition, false);
        multiTouchViewPage.setOffscreenPageLimit(3);
        multiTouchViewPage.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.heytap.health.hrv.ui.achievement.AchievementHistoryActivity.initView.2
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int state) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int position) {
                AchievementHistoryActivity.this.fragmentPosition = position;
                List<Fragment> fragments = AchievementHistoryActivity.this.getSupportFragmentManager().getFragments();
                Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
                for (Fragment fragment : fragments) {
                }
            }
        });
        this.mCOUIToolTips = new nh2(this);
    }

    private final void xa() {
        LocalDate localDateFa = Fa();
        f2b.o("AchievementHistoryActivity", "fetchData focusDate:" + localDateFa);
        AchievementVM achievementVM = this.viewModel;
        if (achievementVM != null) {
            AchievementVM.I(achievementVM, localDateFa, false, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String[] ya() throws Resources.NotFoundException {
        String[] stringArray = getResources().getStringArray(R$array.health_hrv_achievement_tab_list);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        return stringArray;
    }

    public final void Ea() {
        f2b.o("AchievementHistoryActivity", "act refreshData");
        AchievementVM achievementVM = this.viewModel;
        if (achievementVM != null) {
            LocalDate localDateNow = LocalDate.now();
            Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
            achievementVM.H(localDateNow, true);
        }
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        for (Fragment fragment : fragments) {
            if (fragment instanceof BaseFragment) {
                BaseFragment baseFragment = (BaseFragment) fragment;
                if (baseFragment.getActivity() != null) {
                    if (fragment instanceof AchievementDayFragment) {
                        AchievementDayFragment achievementDayFragment = (AchievementDayFragment) fragment;
                        achievementDayFragment.M0(true);
                        achievementDayFragment.initData();
                    }
                    if (fragment instanceof AchMonthDetailFragmentV2) {
                        AchMonthDetailFragmentV2 achMonthDetailFragmentV2 = (AchMonthDetailFragmentV2) fragment;
                        achMonthDetailFragmentV2.c1(true);
                        achMonthDetailFragmentV2.b1();
                    }
                } else {
                    f2b.g("AchievementHistoryActivity", "fragment not attached to an activity.:" + baseFragment.hashCode() + ", act:" + hashCode());
                }
            }
        }
    }

    public final LocalDate Fa() {
        LocalDate localDateT;
        Long lA = hrh.a.a(getIntent());
        if (lA != null && (localDateT = z45.t(lA.longValue())) != null) {
            return localDateT;
        }
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
        return localDateNow;
    }

    public final void Ga() {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AchievementHistoryActivity$screenShotAndShare$1(this, null), 3, null);
    }

    public final void Ha(String key, Bitmap bitmap) {
        f2b.o("AchievementHistoryActivity", "send bitmap " + key + zzfjs.zzaO + bitmap.getByteCount());
        heh.b().g(new meh(key, bitmap));
    }

    public final void Ia(Context context, PhysicalMentalAchievement data) {
        if (data == null) {
            return;
        }
        int level = data.getLevel();
        HrvConstant.AchievementLevel achievementLevel = HrvConstant.AchievementLevel.PERFECT;
        boolean z = level == achievementLevel.getValue() || z35.h(data);
        int i = h55.i(System.currentTimeMillis());
        boolean z2 = i == data.getDate();
        boolean z3 = hnh.m("PHYSICAL_MENTAL_NAME").o("SHOW_MEDAL_DATE") < i;
        boolean z4 = LocalDateTime.now().getHour() >= 22;
        if (z && z2 && z3 && z4) {
            if (z35.h(data)) {
                AchievementMedalActivity.INSTANCE.a(context, achievementLevel.getValue());
            } else {
                AchievementMedalActivity.INSTANCE.a(context, data.getLevel());
            }
            hnh.m("PHYSICAL_MENTAL_NAME").z("SHOW_MEDAL_DATE", i);
        }
    }

    public final void Ja() {
        if (!this.isSupportAchSkipToday) {
            f2b.o("AchievementHistoryActivity", "isSupportAchSkipToday is false");
        } else if (hnh.m("PHYSICAL_MENTAL_NAME").h("SETTING_GUIDE_TIP", false)) {
            f2b.o("AchievementHistoryActivity", "showGuideTip is already show Tip");
        } else {
            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.jq
                @Override // java.lang.Runnable
                public final void run() {
                    AchievementHistoryActivity.Ka(this.i);
                }
            }, 150L);
        }
    }

    @Override // com.heytap.health.base.base.BaseViewSizeControl
    public boolean allowViewSizeControl() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.y31
    public boolean enableCardTransition() {
        return true;
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode > 0) {
            Ea();
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) throws Resources.NotFoundException {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.health_hrv_achievement_history_activity);
        changeStatusBarStyle(this, ContextCompat.getColor(this, R$color.lib_base_card_white_bg));
        getWindow().getDecorView().setBackgroundColor(getColor(R$color.lib_base_common_background_color));
        Da();
        initView();
        Aa();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(@NotNull Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        Object objNavigation = u1.c().a("/settings/device/DeviceSettingServiceImpl").navigation();
        Intrinsics.checkNotNull(objNavigation, "null cannot be cast to non-null type com.heytap.health.device_settings.setting.IDeviceSettingService");
        if (((IDeviceSettingService) objNavigation).c()) {
            getMenuInflater().inflate(R$menu.health_hrv_menu_share_setting, menu);
        } else {
            getMenuInflater().inflate(R$menu.health_hrv_menu_share, menu);
        }
        bc6.b(menu.findItem(com.heytap.health.hrv.R$id.menu_share), R$drawable.lib_base_menu_share_xiaomi);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() == com.heytap.health.hrv.R$id.menu_share) {
            Ga();
        } else if (item.getItemId() == com.heytap.health.hrv.R$id.menu_setting) {
            nh2 nh2Var = this.mCOUIToolTips;
            if (nh2Var != null) {
                nh2Var.dismiss();
            }
            za();
        } else if (item.getItemId() == com.heytap.health.hrv.R$id.menu_description) {
            u1.c().a("/hrv/AchDescriptionActivity").navigation(this);
        }
        return super.onOptionsItemSelected(item);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        xa();
        Ja();
    }

    public final void za() {
        u1.c().a("/settings/sporthealth/PhysicalMentalHealthGoalSettingActivity").navigation(this, 2);
    }
}
