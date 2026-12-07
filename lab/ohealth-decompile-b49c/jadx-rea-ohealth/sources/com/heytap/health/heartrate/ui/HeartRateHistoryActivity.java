package com.heytap.health.heartrate.ui;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.widget.ActionMenuView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.band.cities.CityBean;
import com.heytap.health.base.R$color;
import com.heytap.health.base.R$id;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.base.resposiveui.config.NearUIConfig;
import com.heytap.health.base.resposiveui.config.a;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.base.view.ViewPagerTabLayout;
import com.heytap.health.health.family.FamilyMoreDataDetailConfigBean;
import com.heytap.health.health_base.R$array;
import com.heytap.health.heartrate.R$layout;
import com.heytap.health.heartrate.R$menu;
import com.heytap.health.heartrate.R$string;
import com.heytap.health.heartrate.ui.HeartRateHistoryActivity;
import com.heytap.health.heartrate.viewmodel.HeartRateChartStyleViewModel;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.nh2;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.rlo;
import com.oplus.aiunit.vision.sm8;
import com.oplus.aiunit.vision.uxn;
import com.platform.account.webview.constant.Constants;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = "/heartrate/HeartRateHistoryActivity")
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 D2\u00020\u00012\u00020\u0002:\u0002EFB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\u0004J\u001d\u0010\f\u001a\u00020\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0016\u0010\u0004J\u0017\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010\u001f\u001a\u00020\u00122\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ\u0017\u0010\"\u001a\u00020\u00122\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J#\u0010(\u001a\u00020\u00052\n\u0010%\u001a\u00060$R\u00020\u00002\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0005H\u0002¢\u0006\u0004\b*\u0010\u0004R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00106\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00109\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010=\u001a\u00020:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010A\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010C\u001a\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bB\u0010\u0014¨\u0006G"}, d2 = {"Lcom/heytap/health/heartrate/ui/HeartRateHistoryActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "", "<init>", "()V", "", "Ga", "initView", "Ha", "za", "Lkotlin/Function0;", "block", "Ka", "(Lkotlin/jvm/functions/Function0;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "allowViewSizeControl", "()Z", "enableCardTransition", Constants.JS_ACTION_ON_RESUME, "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "onPrepareOptionsMenu", "Landroid/view/MotionEvent;", "ev", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "Lcom/heytap/health/heartrate/ui/HeartRateHistoryActivity$HeartRatePagerAdapter;", "adapter", "", "position", "xa", "(Lcom/heytap/health/heartrate/ui/HeartRateHistoryActivity$HeartRatePagerAdapter;I)V", "Ia", "Lcom/coui/appcompat/toolbar/COUIToolbar;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/coui/appcompat/toolbar/COUIToolbar;", "mCOUIToolbar", "Landroidx/viewpager2/widget/ViewPager2;", "j", "Landroidx/viewpager2/widget/ViewPager2;", "mViewPager2", "Lcom/heytap/health/heartrate/viewmodel/HeartRateChartStyleViewModel;", "k", "Lcom/heytap/health/heartrate/viewmodel/HeartRateChartStyleViewModel;", "mChartStyleViewModel", CmcdData.STREAM_TYPE_LIVE, "I", "defaultPosition", "", CmcdData.OBJECT_TYPE_MANIFEST, "J", "defaultTimestamp", "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "n", "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "familyDetailConfig", "Ba", "isFromFamily", "o", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "HeartRatePagerAdapter", "heartrate_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class HeartRateHistoryActivity extends BaseActivity {

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: i, reason: from kotlin metadata */
    public COUIToolbar mCOUIToolbar;

    /* renamed from: j, reason: from kotlin metadata */
    public ViewPager2 mViewPager2;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public HeartRateChartStyleViewModel mChartStyleViewModel;

    /* renamed from: l, reason: from kotlin metadata */
    public int defaultPosition;

    /* renamed from: m, reason: from kotlin metadata */
    public long defaultTimestamp;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public FamilyMoreDataDetailConfigBean familyDetailConfig;

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0012\u001a\u00020\u000b¢\u0006\u0004\b\u0013\u0010\u000fJ\u0017\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/heytap/health/heartrate/ui/HeartRateHistoryActivity$HeartRatePagerAdapter;", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "Landroidx/fragment/app/FragmentActivity;", "fragmentActivity", "", "", "tabList", "", "timestamp", "<init>", "(Lcom/heytap/health/heartrate/ui/HeartRateHistoryActivity;Landroidx/fragment/app/FragmentActivity;[Ljava/lang/String;J)V", "", "position", "Landroidx/fragment/app/Fragment;", "createFragment", "(I)Landroidx/fragment/app/Fragment;", "getItemCount", "()I", CityBean.POS, "u", "Lcom/heytap/health/base/base/BaseFragment;", "frg", "w", "(Lcom/heytap/health/base/base/BaseFragment;)Lcom/heytap/health/base/base/BaseFragment;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "[Ljava/lang/String;", "j", "J", "getTimestamp", "()J", "Landroidx/fragment/app/FragmentManager;", "k", "Lkotlin/Lazy;", "v", "()Landroidx/fragment/app/FragmentManager;", "fragmentManager", "heartrate_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class HeartRatePagerAdapter extends FragmentStateAdapter {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final String[] tabList;

        /* renamed from: j, reason: from kotlin metadata */
        public final long timestamp;

        /* renamed from: k, reason: from kotlin metadata */
        @NotNull
        public final Lazy fragmentManager;
        public final /* synthetic */ HeartRateHistoryActivity l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HeartRatePagerAdapter(@NotNull HeartRateHistoryActivity heartRateHistoryActivity, @NotNull final FragmentActivity fragmentActivity, String[] tabList, long j) {
            super(fragmentActivity);
            Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
            Intrinsics.checkNotNullParameter(tabList, "tabList");
            this.l = heartRateHistoryActivity;
            this.tabList = tabList;
            this.timestamp = j;
            this.fragmentManager = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.q59
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return HeartRateHistoryActivity.HeartRatePagerAdapter.t(fragmentActivity);
                }
            });
        }

        public static final FragmentManager t(FragmentActivity fragmentActivity) {
            FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            return supportFragmentManager;
        }

        private final FragmentManager v() {
            return (FragmentManager) this.fragmentManager.getValue();
        }

        @Override // androidx.viewpager2.adapter.FragmentStateAdapter
        @NotNull
        public Fragment createFragment(int position) {
            f2b.c("HeartRateHistoryActivity", "createFragment position is " + position);
            return position != 0 ? position != 1 ? position != 2 ? w(new HeartRateHistoryYearFragment()) : w(new HeartRateHistoryMonthFragment()) : w(new HeartRateHistoryWeekFragment()) : w(HeartRateHistoryDayFragment.INSTANCE.a(this.timestamp));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: getItemCount */
        public int getJ() {
            return this.tabList.length;
        }

        @Nullable
        public final Fragment u(int pos) {
            List<Fragment> fragments = v().getFragments();
            Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
            if (fragments.size() > 0 && pos < this.tabList.length && pos >= 0) {
                return fragments.get(pos);
            }
            return null;
        }

        public final BaseFragment w(BaseFragment frg) {
            Bundle arguments = frg.getArguments();
            if (arguments == null) {
                arguments = new Bundle();
            }
            arguments.putSerializable("ARGUMENT_MORE_DATA_DETAIL", this.l.familyDetailConfig);
            frg.setArguments(arguments);
            return frg;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/heytap/health/heartrate/ui/HeartRateHistoryActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "timestamp", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;J)V", "", "TAG", "Ljava/lang/String;", "TAG_TIME_STAMP", "START_DATE_WEEK", "START_DATE_MONTH", "heartrate_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.heartrate.ui.HeartRateHistoryActivity$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void a(@NotNull Context context, long timestamp) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) HeartRateHistoryActivity.class);
            intent.putExtra("tag_time_stamp", timestamp);
            context.startActivity(intent);
        }

        public Companion() {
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

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/heytap/health/heartrate/ui/HeartRateHistoryActivity$initView$2", "Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "onPageSelected", "", "position", "", "heartrate_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.heartrate.ui.HeartRateHistoryActivity$initView$2, reason: invalid class name */
    public static final class AnonymousClass2 extends ViewPager2.OnPageChangeCallback {
        public final /* synthetic */ HeartRatePagerAdapter j;

        public AnonymousClass2(HeartRatePagerAdapter heartRatePagerAdapter) {
            this.j = heartRatePagerAdapter;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit b(int i) {
            int i2 = i + 1;
            pqc.a().a("moduleid", 2).a("position1", Integer.valueOf(i2)).b();
            pqc.d().a("moduleid", 2).a("position1", Integer.valueOf(i2)).b();
            return Unit.INSTANCE;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageSelected(final int position) {
            super.onPageSelected(position);
            f2b.c("HeartRateHistoryActivity", "onPageSelected position is " + position);
            HeartRateHistoryActivity.this.xa(this.j, position);
            HeartRateHistoryActivity.this.invalidateOptionsMenu();
            HeartRateHistoryActivity.this.Ka(new Function0() { // from class: com.oplus.aiunit.vision.r59
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return HeartRateHistoryActivity.AnonymousClass2.b(position);
                }
            });
        }
    }

    public static final Unit Aa(HeartRateHistoryActivity heartRateHistoryActivity, Boolean bool) {
        heartRateHistoryActivity.invalidateOptionsMenu();
        return Unit.INSTANCE;
    }

    private final boolean Ba() {
        return this.familyDetailConfig != null;
    }

    @JvmStatic
    public static final void Ca(@NotNull Context context, long j) {
        INSTANCE.a(context, j);
    }

    public static final Unit Da() {
        pqc.d().a("moduleid", -1).b();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Ea() {
        pqc.a().a("moduleid", 1).a("position1", 2).b();
        return Unit.INSTANCE;
    }

    public static final Unit Fa(HeartRateHistoryActivity heartRateHistoryActivity) {
        HeartRateChartStyleViewModel heartRateChartStyleViewModel = heartRateHistoryActivity.mChartStyleViewModel;
        if (heartRateChartStyleViewModel == null || !heartRateChartStyleViewModel.p()) {
            pqc.a().a("moduleid", 1).a("position1", 1).a("position2", 2).b();
        } else {
            pqc.a().a("moduleid", 1).a("position1", 1).a("position2", 1).b();
        }
        return Unit.INSTANCE;
    }

    private final void Ga() {
        try {
            String stringExtra = getIntent().getStringExtra("tab");
            if (stringExtra != null) {
                this.defaultPosition = Integer.parseInt(stringExtra);
            }
        } catch (Exception e) {
            sm8.b("HeartRateHistoryActivity", e.toString());
        }
        this.defaultTimestamp = getIntent().getLongExtra("tag_time_stamp", 0L);
        Intent intent = getIntent();
        this.familyDetailConfig = (FamilyMoreDataDetailConfigBean) (intent != null ? intent.getSerializableExtra("ARGUMENT_MORE_DATA_DETAIL") : null);
    }

    private final void Ha() {
        String strE = GsonUtil.e(getResources().getDisplayMetrics());
        f2b.o("HeartRateHistoryActivity", "density str:" + strE);
        hnh.m("health_common_sp_name").B("display_vertical_screen", strE);
    }

    public static final void Ja(HeartRateHistoryActivity heartRateHistoryActivity) {
        if (heartRateHistoryActivity.isFinishing() || heartRateHistoryActivity.isDestroyed()) {
            return;
        }
        nh2 nh2Var = new nh2(heartRateHistoryActivity);
        nh2Var.T(heartRateHistoryActivity.getString(R$string.health_heart_rate_change_guide_tip));
        nh2Var.U(true);
        View childAt = heartRateHistoryActivity.mCOUIToolbar;
        if (childAt == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCOUIToolbar");
            childAt = null;
        }
        COUIToolbar cOUIToolbar = heartRateHistoryActivity.mCOUIToolbar;
        if (cOUIToolbar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCOUIToolbar");
            cOUIToolbar = null;
        }
        int childCount = cOUIToolbar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            COUIToolbar cOUIToolbar2 = heartRateHistoryActivity.mCOUIToolbar;
            if (cOUIToolbar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCOUIToolbar");
                cOUIToolbar2 = null;
            }
            if (cOUIToolbar2.getChildAt(i) instanceof ActionMenuView) {
                COUIToolbar cOUIToolbar3 = heartRateHistoryActivity.mCOUIToolbar;
                if (cOUIToolbar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mCOUIToolbar");
                    cOUIToolbar3 = null;
                }
                childAt = cOUIToolbar3.getChildAt(i);
                Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
            }
        }
        nh2Var.a0(childAt, 4, true, uxn.d(heartRateHistoryActivity, 10.0f), 0);
        hnh.m("health_heart_rate_share_preference").D("heart_rate_guide_bubble", true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ka(Function0<Unit> block) {
        if (Ba()) {
            return;
        }
        block.invoke();
    }

    private final void initView() throws Resources.NotFoundException {
        View viewFindViewById = findViewById(R$id.lib_base_toolbar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        COUIToolbar cOUIToolbar = (COUIToolbar) viewFindViewById;
        this.mCOUIToolbar = cOUIToolbar;
        ViewPager2 viewPager2 = null;
        if (cOUIToolbar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCOUIToolbar");
            cOUIToolbar = null;
        }
        cOUIToolbar.setTitle(getString(R$string.health_heart_rate));
        COUIToolbar cOUIToolbar2 = this.mCOUIToolbar;
        if (cOUIToolbar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCOUIToolbar");
            cOUIToolbar2 = null;
        }
        cOUIToolbar2.setBackgroundColor(getColor(R$color.lib_base_card_white_bg));
        COUIToolbar cOUIToolbar3 = this.mCOUIToolbar;
        if (cOUIToolbar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCOUIToolbar");
            cOUIToolbar3 = null;
        }
        initToolbar(this, cOUIToolbar3, true);
        String[] stringArray = getResources().getStringArray(R$array.health_base_tab_list);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        final ViewPagerTabLayout viewPagerTabLayout = (ViewPagerTabLayout) findViewById(com.heytap.health.heartrate.R$id.tab_layout_heart_rate_history);
        viewPagerTabLayout.setTabsText(stringArray);
        a.m(viewPagerTabLayout.getContext()).p().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.p59
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HeartRateHistoryActivity.ya(viewPagerTabLayout, (NearUIConfig.Status) obj);
            }
        }));
        rlo.d(this, viewPagerTabLayout);
        View viewFindViewById2 = findViewById(com.heytap.health.heartrate.R$id.viewpager_heart_rate_history);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.mViewPager2 = (ViewPager2) viewFindViewById2;
        HeartRatePagerAdapter heartRatePagerAdapter = new HeartRatePagerAdapter(this, this, stringArray, this.defaultTimestamp);
        ViewPager2 viewPager22 = this.mViewPager2;
        if (viewPager22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager2");
            viewPager22 = null;
        }
        viewPager22.setOffscreenPageLimit(3);
        ViewPager2 viewPager23 = this.mViewPager2;
        if (viewPager23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager2");
            viewPager23 = null;
        }
        viewPager23.setAdapter(heartRatePagerAdapter);
        ViewPager2 viewPager24 = this.mViewPager2;
        if (viewPager24 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager2");
            viewPager24 = null;
        }
        viewPager24.registerOnPageChangeCallback(new AnonymousClass2(heartRatePagerAdapter));
        ViewPager2 viewPager25 = this.mViewPager2;
        if (viewPager25 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager2");
        } else {
            viewPager2 = viewPager25;
        }
        viewPager2.setCurrentItem(this.defaultPosition);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ya(ViewPagerTabLayout viewPagerTabLayout, NearUIConfig.Status status) {
        Intrinsics.checkNotNullParameter(status, "status");
        viewPagerTabLayout.setSliderWidth(oth.a(viewPagerTabLayout.getContext(), status == NearUIConfig.Status.FOLD ? 76.0f : 112.0f));
        return Unit.INSTANCE;
    }

    private final void za() {
        HeartRateChartStyleViewModel heartRateChartStyleViewModel = (HeartRateChartStyleViewModel) new ViewModelProvider(this).get(HeartRateChartStyleViewModel.class);
        heartRateChartStyleViewModel.r().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.o59
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HeartRateHistoryActivity.Aa(this.i, (Boolean) obj);
            }
        }));
        this.mChartStyleViewModel = heartRateChartStyleViewModel;
    }

    public final void Ia() {
        if (hnh.m("health_heart_rate_share_preference").h("heart_rate_guide_bubble", false)) {
            return;
        }
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.n59
            @Override // java.lang.Runnable
            public final void run() {
                HeartRateHistoryActivity.Ja(this.i);
            }
        }, 1000L);
    }

    @Override // com.heytap.health.base.base.BaseViewSizeControl
    public boolean allowViewSizeControl() {
        return false;
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(@NotNull MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        try {
            return super.dispatchTouchEvent(ev);
        } catch (Exception e) {
            sm8.b("HeartRateHistoryActivity", "dispatchTouchEvent:" + e);
            return false;
        }
    }

    @Override // com.oplus.aiunit.vision.y31
    public boolean enableCardTransition() {
        return true;
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) throws Resources.NotFoundException {
        super.onCreate(savedInstanceState);
        changeStatusBarStyle(this, getColor(R$color.lib_base_card_white_bg));
        getWindow().getDecorView().setBackgroundColor(getColor(R$color.lib_base_common_background_color));
        setContentView(R$layout.health_heart_rate_activity_history);
        Ga();
        initView();
        za();
        Ha();
        Ka(new Function0() { // from class: com.oplus.aiunit.vision.m59
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HeartRateHistoryActivity.Da();
            }
        });
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(@NotNull Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        getMenuInflater().inflate(R$menu.health_heart_rate_history_activity_menu, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() == com.heytap.health.heartrate.R$id.about) {
            startActivity(new Intent(this, (Class<?>) HeartRateDescriptionActivity.class));
            Ka(new Function0() { // from class: com.oplus.aiunit.vision.k59
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return HeartRateHistoryActivity.Ea();
                }
            });
            return true;
        }
        if (item.getItemId() != com.heytap.health.heartrate.R$id.style) {
            return super.onOptionsItemSelected(item);
        }
        Ka(new Function0() { // from class: com.oplus.aiunit.vision.l59
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HeartRateHistoryActivity.Fa(this.i);
            }
        });
        HeartRateChartStyleViewModel heartRateChartStyleViewModel = this.mChartStyleViewModel;
        if (heartRateChartStyleViewModel != null) {
            heartRateChartStyleViewModel.o();
        }
        return true;
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(@Nullable Menu menu) {
        MenuItem menuItemFindItem;
        if (menu != null && (menuItemFindItem = menu.findItem(com.heytap.health.heartrate.R$id.style)) != null) {
            HeartRateChartStyleViewModel heartRateChartStyleViewModel = this.mChartStyleViewModel;
            menuItemFindItem.setTitle((heartRateChartStyleViewModel == null || !heartRateChartStyleViewModel.p()) ? getString(R$string.health_heart_rate_change_line_chart) : getString(R$string.health_heart_rate_change_candle_chart));
            ViewPager2 viewPager2 = this.mViewPager2;
            if (viewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewPager2");
                viewPager2 = null;
            }
            menuItemFindItem.setVisible(viewPager2.getCurrentItem() == 0);
        }
        return super.onPrepareOptionsMenu(menu);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        Ia();
    }

    public final void xa(HeartRatePagerAdapter adapter, int position) {
        Fragment fragmentU = adapter.u(position);
        Fragment fragmentU2 = adapter.u(position - 1);
        Fragment fragmentU3 = adapter.u(position + 1);
        if (fragmentU instanceof HeartRateHistoryBaseFragment) {
            ((HeartRateHistoryBaseFragment) fragmentU).v1();
        }
        if (fragmentU2 instanceof HeartRateHistoryBaseFragment) {
            ((HeartRateHistoryBaseFragment) fragmentU2).s1();
        }
        if (fragmentU3 instanceof HeartRateHistoryBaseFragment) {
            ((HeartRateHistoryBaseFragment) fragmentU3).s1();
        }
    }
}
