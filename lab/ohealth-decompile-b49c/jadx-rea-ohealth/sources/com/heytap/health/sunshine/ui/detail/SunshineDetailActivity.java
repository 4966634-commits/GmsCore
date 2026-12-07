package com.heytap.health.sunshine.ui.detail;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.app.AlertDialog;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$color;
import com.heytap.health.base.R$id;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.resposiveui.config.NearUIConfig;
import com.heytap.health.base.view.ViewPagerTabLayout;
import com.heytap.health.healthbase.view.MultiTouchViewPage;
import com.heytap.health.sunshine.R$array;
import com.heytap.health.sunshine.R$layout;
import com.heytap.health.sunshine.R$menu;
import com.heytap.health.sunshine.R$string;
import com.heytap.health.sunshine.ui.detail.SunshineDetailActivity;
import com.heytap.health.sunshine.viewmodel.SimpleSunshineDurationViewModel;
import com.heytap.health.sunshine.viewmodel.SunshineStatChartVM;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.h9o;
import com.oplus.aiunit.vision.orf;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.rlo;
import com.oplus.aiunit.vision.yx8;
import com.oplus.aiunit.vision.zx8;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "/sunshine/SunshineDetailActivity")
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\b\b\u0007\u0018\u0000 O2\u00020\u0001:\u0003PQRB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u0019\u0010\r\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0018\u0010\u0003R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u00198\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR\u0018\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8\u0002X\u0082D¢\u0006\u0006\n\u0004\b$\u0010%R\"\u0010,\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020)0(0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010.\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010\u001bR\u001b\u00104\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u001b\u00108\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u00101\u001a\u0004\b6\u00107R\u001d\u0010<\u001a\u0004\u0018\u00010#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u00101\u001a\u0004\b:\u0010;R\u001b\u0010A\u001a\u00020=8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b>\u00101\u001a\u0004\b?\u0010@R\u001b\u0010F\u001a\u00020B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u00101\u001a\u0004\bD\u0010ER\u0014\u0010J\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u001a\u0010N\u001a\b\u0012\u0004\u0012\u00020#0K8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bL\u0010M¨\u0006S"}, d2 = {"Lcom/heytap/health/sunshine/ui/detail/SunshineDetailActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "", "Qa", "Ra", "Ua", "initView", "La", "Sa", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/Menu;", "menu", "", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "onDestroy", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "I", "minPickerValue", "j", "maxPickerValue", "Landroidx/appcompat/app/AlertDialog;", "k", "Landroidx/appcompat/app/AlertDialog;", "valuePickerDialog", "", CmcdData.STREAM_TYPE_LIVE, "Ljava/lang/String;", "extraTraceId", "", "Ljava/lang/Class;", "Landroidx/fragment/app/Fragment;", CmcdData.OBJECT_TYPE_MANIFEST, "Ljava/util/List;", "fragmentList", "n", "defaultPosition", "", "o", "Lkotlin/Lazy;", "Ha", "()J", "sourceLocationTime", TtmlNode.TAG_P, "Ma", "()Z", "isNatural", "q", "Ja", "()Ljava/lang/String;", "wisdomCardType", "Lcom/heytap/health/sunshine/viewmodel/SunshineStatChartVM;", "r", "Fa", "()Lcom/heytap/health/sunshine/viewmodel/SunshineStatChartVM;", "mStatViewModel", "Lcom/heytap/health/sunshine/viewmodel/SimpleSunshineDurationViewModel;", CmcdData.STREAMING_FORMAT_SS, "Ga", "()Lcom/heytap/health/sunshine/viewmodel/SimpleSunshineDurationViewModel;", "mSunshineDurationViewModel", "Lcom/heytap/health/sunshine/ui/detail/SunshineDetailActivity$b;", "t", "Lcom/heytap/health/sunshine/ui/detail/SunshineDetailActivity$b;", "sunshineDataRefreshReceiver", "", "Ia", "()[Ljava/lang/String;", "tabTitles", "u", "SunshinePagerAdapter", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "sunshine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSunshineDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SunshineDetailActivity.kt\ncom/heytap/health/sunshine/ui/detail/SunshineDetailActivity\n+ 2 ColorDrawable.kt\nandroidx/core/graphics/drawable/ColorDrawableKt\n*L\n1#1,279:1\n28#2:280\n*S KotlinDebug\n*F\n+ 1 SunshineDetailActivity.kt\ncom/heytap/health/sunshine/ui/detail/SunshineDetailActivity\n*L\n89#1:280\n*E\n"})
/* loaded from: classes11.dex */
public final class SunshineDetailActivity extends BaseActivity {
    public static final int v = 8;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public AlertDialog valuePickerDialog;

    /* renamed from: n, reason: from kotlin metadata */
    public int defaultPosition;

    /* renamed from: i, reason: from kotlin metadata */
    public final int minPickerValue = 2;

    /* renamed from: j, reason: from kotlin metadata */
    public final int maxPickerValue = 24;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final String extraTraceId = "sunshine_refresh_trace_id";

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final List<Class<? extends Fragment>> fragmentList = CollectionsKt.listOf((Object[]) new Class[]{SunshineDayFragment.class, SunshineStatFragment.class, SunshineStatFragment.class, SunshineStatFragment.class});

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Lazy sourceLocationTime = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.qul
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Long.valueOf(SunshineDetailActivity.Ta(this.i));
        }
    });

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final Lazy isNatural = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.rul
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(SunshineDetailActivity.Na(this.i));
        }
    });

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Lazy wisdomCardType = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.sul
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SunshineDetailActivity.Va(this.i);
        }
    });

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final Lazy mStatViewModel = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.tul
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SunshineDetailActivity.Oa(this.i);
        }
    });

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final Lazy mSunshineDurationViewModel = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.uul
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SunshineDetailActivity.Pa(this.i);
        }
    });

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final b sunshineDataRefreshReceiver = new b(this);

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\r"}, d2 = {"Lcom/heytap/health/sunshine/ui/detail/SunshineDetailActivity$SunshinePagerAdapter;", "Landroidx/fragment/app/FragmentStatePagerAdapter;", "fm", "Landroidx/fragment/app/FragmentManager;", "<init>", "(Lcom/heytap/health/sunshine/ui/detail/SunshineDetailActivity;Landroidx/fragment/app/FragmentManager;)V", "getItem", "Landroidx/fragment/app/Fragment;", "position", "", "getCount", "getPageTitle", "", "sunshine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class SunshinePagerAdapter extends FragmentStatePagerAdapter {
        public final /* synthetic */ SunshineDetailActivity a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SunshinePagerAdapter(@NotNull SunshineDetailActivity sunshineDetailActivity, FragmentManager fm) {
            super(fm, 1);
            Intrinsics.checkNotNullParameter(fm, "fm");
            this.a = sunshineDetailActivity;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return this.a.Ia().length;
        }

        @Override // androidx.fragment.app.FragmentStatePagerAdapter
        @NotNull
        public Fragment getItem(int position) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
            Object obj;
            List list = this.a.fragmentList;
            if (position < 0 || position >= list.size()) {
                obj = SunshineDayFragment.class;
                if (position != 0 && (position == 1 || position == 2 || position == 3)) {
                    obj = SunshineStatFragment.class;
                }
            } else {
                obj = list.get(position);
            }
            Object objNewInstance = ((Class) obj).getDeclaredConstructor(null).newInstance(null);
            SunshineDetailActivity sunshineDetailActivity = this.a;
            Fragment fragment = (Fragment) objNewInstance;
            Bundle bundle = new Bundle();
            bundle.putInt("FRAG_POSITION", position);
            yx8.a(bundle, position, sunshineDetailActivity.Ha(), sunshineDetailActivity.Ma(), sunshineDetailActivity.Ja());
            fragment.setArguments(bundle);
            Intrinsics.checkNotNullExpressionValue(objNewInstance, "apply(...)");
            return fragment;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @Nullable
        public CharSequence getPageTitle(int position) {
            return (CharSequence) ArraysKt.getOrNull(this.a.Ia(), position);
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u0011\u001a\u0010\u0012\f\u0012\n \u000e*\u0004\u0018\u00010\u00020\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/heytap/health/sunshine/ui/detail/SunshineDetailActivity$b;", "Landroid/content/BroadcastReceiver;", "Lcom/heytap/health/sunshine/ui/detail/SunshineDetailActivity;", "activity", "<init>", "(Lcom/heytap/health/sunshine/ui/detail/SunshineDetailActivity;)V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/ref/WeakReference;", "activityRef", "sunshine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends BroadcastReceiver {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final WeakReference<SunshineDetailActivity> activityRef;

        public b(@NotNull SunshineDetailActivity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            this.activityRef = new WeakReference<>(activity);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(@Nullable Context context, @Nullable Intent intent) {
            int intExtra;
            SunshineDetailActivity sunshineDetailActivity = this.activityRef.get();
            if (sunshineDetailActivity == null || sunshineDetailActivity.isFinishing() || sunshineDetailActivity.isDestroyed()) {
                return;
            }
            if (Intrinsics.areEqual("com.heytap.health.action_data_refresh", intent != null ? intent.getAction() : null) && (intExtra = intent.getIntExtra("refresh_type", -1)) == 27) {
                String stringExtra = intent.getStringExtra(sunshineDetailActivity.extraTraceId);
                if (stringExtra == null) {
                    stringExtra = "no_trace_id";
                }
                f2b.c("SunshineDetailActivity", "Received sunshine refresh broadcast, preparing to fetch data, traceId=" + stringExtra + ", action=" + intent.getAction() + ", refreshType=" + intExtra);
                sunshineDetailActivity.Fa().w("broadcast", stringExtra);
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public c(Function1 function) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public final String[] Ia() throws Resources.NotFoundException {
        String[] stringArray = getResources().getStringArray(R$array.health_sunshine_data_tab_list);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        return stringArray;
    }

    public static final Unit Ka(ViewPagerTabLayout viewPagerTabLayout, NearUIConfig.Status status) {
        Intrinsics.checkNotNullParameter(status, "status");
        viewPagerTabLayout.setSliderWidth(oth.a(viewPagerTabLayout.getContext(), status == NearUIConfig.Status.FOLD ? 76.0f : 112.0f));
        return Unit.INSTANCE;
    }

    private final void La() {
        SunshineStatChartVM sunshineStatChartVMFa = Fa();
        String ssoid = bm.a().getSsoid();
        if (ssoid == null) {
            ssoid = "";
        }
        sunshineStatChartVMFa.C(ssoid);
        Fa().w("activity_init", "init_" + System.currentTimeMillis());
        h9o.a.b("SunshineDetailActivity", "SunshineDetailActivity initialized");
    }

    public static final boolean Na(SunshineDetailActivity sunshineDetailActivity) {
        return zx8.a.a(sunshineDetailActivity.getIntent());
    }

    public static final SunshineStatChartVM Oa(SunshineDetailActivity sunshineDetailActivity) {
        return (SunshineStatChartVM) new ViewModelProvider(sunshineDetailActivity).get(SunshineStatChartVM.class);
    }

    public static final SimpleSunshineDurationViewModel Pa(SunshineDetailActivity sunshineDetailActivity) {
        return (SimpleSunshineDurationViewModel) new ViewModelProvider(sunshineDetailActivity).get(SimpleSunshineDurationViewModel.class);
    }

    private final void Qa() {
        try {
            Integer numC = zx8.a.c(getIntent());
            if (numC != null) {
                int iIntValue = numC.intValue();
                this.defaultPosition = iIntValue;
                f2b.c("SunshineDetailActivity", "parseIntent tab = " + iIntValue);
            }
            if (Ha() > 0) {
                f2b.c("SunshineDetailActivity", "parseIntent sourceLocationTime = " + Ha());
            }
        } catch (Exception e) {
            f2b.c("SunshineDetailActivity", "parseIntent exception: " + e);
        }
    }

    public static final long Ta(SunshineDetailActivity sunshineDetailActivity) {
        return zx8.a.b(sunshineDetailActivity.getIntent());
    }

    public static final String Va(SunshineDetailActivity sunshineDetailActivity) {
        return zx8.a.d(sunshineDetailActivity.getIntent());
    }

    private final void initView() throws Resources.NotFoundException {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        cOUIToolbar.setTitle(R$string.health_sunshine_title);
        cOUIToolbar.setBackgroundColor(getColor(R$color.lib_base_card_white_bg));
        initToolbar(this, cOUIToolbar, true);
        final ViewPagerTabLayout viewPagerTabLayout = (ViewPagerTabLayout) findViewById(com.heytap.health.sunshine.R$id.tab_layout_sunshine_detail);
        viewPagerTabLayout.setTabsText(Ia());
        com.heytap.health.base.resposiveui.config.a.m(viewPagerTabLayout.getContext()).p().observe(this, new c(new Function1() { // from class: com.oplus.aiunit.vision.vul
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SunshineDetailActivity.Ka(viewPagerTabLayout, (NearUIConfig.Status) obj);
            }
        }));
        rlo.d(this, viewPagerTabLayout);
        MultiTouchViewPage multiTouchViewPage = (MultiTouchViewPage) findViewById(com.heytap.health.sunshine.R$id.viewpager_sunshine_detail);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        multiTouchViewPage.setAdapter(new SunshinePagerAdapter(this, supportFragmentManager));
        multiTouchViewPage.setCurrentItem(this.defaultPosition, false);
        multiTouchViewPage.setOffscreenPageLimit(3);
        multiTouchViewPage.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.heytap.health.sunshine.ui.detail.SunshineDetailActivity.initView.2
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int state) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int position) {
            }
        });
    }

    public final SunshineStatChartVM Fa() {
        return (SunshineStatChartVM) this.mStatViewModel.getValue();
    }

    public final SimpleSunshineDurationViewModel Ga() {
        return (SimpleSunshineDurationViewModel) this.mSunshineDurationViewModel.getValue();
    }

    public final long Ha() {
        return ((Number) this.sourceLocationTime.getValue()).longValue();
    }

    public final String Ja() {
        return (String) this.wisdomCardType.getValue();
    }

    public final boolean Ma() {
        return ((Boolean) this.isNatural.getValue()).booleanValue();
    }

    public final void Ra() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.heytap.health.action_data_refresh");
        f2b.c("SunshineDetailActivity", "registerSunshineDataRefreshReceiver action=com.heytap.health.action_data_refresh");
        orf.a(this, this.sunshineDataRefreshReceiver, intentFilter, 4);
    }

    public final void Sa() {
        AlertDialog alertDialog = this.valuePickerDialog;
        if (alertDialog == null || !alertDialog.isShowing()) {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new SunshineDetailActivity$showValuePickerDialog$1(this, null), 3, null);
        }
    }

    public final void Ua() {
        try {
            f2b.c("SunshineDetailActivity", "unregisterSunshineDataRefreshReceiver");
            orf.c(this, this.sunshineDataRefreshReceiver);
        } catch (Exception e) {
            f2b.c("SunshineDetailActivity", "Unregister sunshine data refresh receiver exception: " + e.getMessage());
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) throws Resources.NotFoundException {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.health_sunshine_detail_activity);
        getWindow().getDecorView().setBackground(new ColorDrawable(getColor(R$color.lib_base_card_white_bg)));
        Qa();
        initView();
        La();
        Ra();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(@NotNull Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        getMenuInflater().inflate(R$menu.health_sunshine_menu_description, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        Ua();
        AlertDialog alertDialog = this.valuePickerDialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        this.valuePickerDialog = null;
        super.onDestroy();
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        int itemId = item.getItemId();
        if (itemId == com.heytap.health.sunshine.R$id.setting) {
            Sa();
        } else if (itemId == com.heytap.health.sunshine.R$id.description) {
            startActivity(new Intent(this, (Class<?>) SunshineDescriptionActivity.class));
        }
        return super.onOptionsItemSelected(item);
    }
}
