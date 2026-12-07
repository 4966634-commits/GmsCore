package com.heytap.health.hrv.hrv;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.band.cities.CityBean;
import com.heytap.health.base.R$color;
import com.heytap.health.base.R$id;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.resposiveui.config.NearUIConfig;
import com.heytap.health.base.resposiveui.config.a;
import com.heytap.health.base.view.ViewPagerTabLayout;
import com.heytap.health.health.family.FamilyMoreDataDetailConfigBean;
import com.heytap.health.health_base.R$array;
import com.heytap.health.hrv.R$layout;
import com.heytap.health.hrv.R$string;
import com.heytap.health.hrv.hrv.HrvHistoryActivity;
import com.heytap.health.hrv.hrv.util.HrvDataType;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.rlo;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "/hrv/HrvHistoryActivity")
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 22\u00020\u0001:\u000234B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0013\u001a\u00020\u00042\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001d\u001a\u00020\u00042\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010\u001f\u001a\u00020\u00042\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001f\u0010\u001eR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"R$\u0010+\u001a\u0004\u0018\u00010$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0011\u00101\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b0\u0010\r¨\u00065"}, d2 = {"Lcom/heytap/health/hrv/hrv/HrvHistoryActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "", "initView", "wa", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "allowViewSizeControl", "()Z", "", "ua", "()J", "Lkotlin/Function0;", "block", "ta", "(Lkotlin/jvm/functions/Function0;)V", "Lcom/heytap/health/hrv/hrv/HrvHistoryActivity$b;", "adapter", "", "position", "sa", "(Lcom/heytap/health/hrv/hrv/HrvHistoryActivity$b;I)V", "Landroidx/fragment/app/Fragment;", "fragment", "ra", "(Landroidx/fragment/app/Fragment;)V", "qa", "Landroidx/viewpager2/widget/ViewPager2;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroidx/viewpager2/widget/ViewPager2;", "mViewPager2", "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "j", "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "va", "()Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "setFamilyDetailConfig", "(Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;)V", "familyDetailConfig", "Lcom/heytap/health/hrv/hrv/util/HrvDataType;", "k", "Lcom/heytap/health/hrv/hrv/util/HrvDataType;", "hrvDataType", "ya", "isFromFamily", CmcdData.STREAM_TYPE_LIVE, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class HrvHistoryActivity extends BaseActivity {

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int m = 8;

    /* renamed from: i, reason: from kotlin metadata */
    public ViewPager2 mViewPager2;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public FamilyMoreDataDetailConfigBean familyDetailConfig;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public HrvDataType hrvDataType = HrvDataType.ALL_DAY;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/heytap/health/hrv/hrv/HrvHistoryActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "currentDayTime", "", "allDay", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;JZ)V", "", "TAG", "Ljava/lang/String;", "CURRENT_DAY_TIME", "ALL_DAY", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.hrv.hrv.HrvHistoryActivity$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(@NotNull Context context, long currentDayTime, boolean allDay) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) HrvHistoryActivity.class);
            intent.putExtra("currentDayTime", currentDayTime);
            intent.putExtra("allDay", allDay);
            context.startActivity(intent);
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0010\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\rR\u001c\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0019\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/heytap/health/hrv/hrv/HrvHistoryActivity$b;", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "Landroidx/fragment/app/FragmentActivity;", "fragmentActivity", "", "", "tabList", "<init>", "(Landroidx/fragment/app/FragmentActivity;[Ljava/lang/String;)V", "", "position", "Landroidx/fragment/app/Fragment;", "createFragment", "(I)Landroidx/fragment/app/Fragment;", "getItemCount", "()I", CityBean.POS, "u", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "[Ljava/lang/String;", "Landroidx/fragment/app/FragmentManager;", "j", "Lkotlin/Lazy;", "v", "()Landroidx/fragment/app/FragmentManager;", "fragmentManager", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends FragmentStateAdapter {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final String[] tabList;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final Lazy fragmentManager;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull final FragmentActivity fragmentActivity, @NotNull String[] tabList) {
            super(fragmentActivity);
            Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
            Intrinsics.checkNotNullParameter(tabList, "tabList");
            this.tabList = tabList;
            this.fragmentManager = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.sj9
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return HrvHistoryActivity.b.t(fragmentActivity);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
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
            f2b.o("HrvHistoryAct", "createFragment position:" + position);
            return position != 0 ? position != 1 ? position != 2 ? new HrvYearFragment() : new HrvMonthFragment() : new HrvWeekFragment() : new HrvDayFragment();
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

    private final void initView() throws Resources.NotFoundException {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        cOUIToolbar.setBackgroundColor(getColor(R$color.lib_base_card_white_bg));
        if (getIntent().getBooleanExtra("allDay", true)) {
            this.hrvDataType = HrvDataType.ALL_DAY;
            cOUIToolbar.setTitle(getString(R$string.health_hrv_history_act_title_all_day));
        } else {
            this.hrvDataType = HrvDataType.SLEEP;
            cOUIToolbar.setTitle(getString(R$string.health_hrv_history_act_title));
        }
        initToolbar(this, cOUIToolbar, true);
        String[] stringArray = getResources().getStringArray(R$array.health_base_tab_list);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        final ViewPagerTabLayout viewPagerTabLayout = (ViewPagerTabLayout) findViewById(com.heytap.health.hrv.R$id.view_pager_tab_layout);
        viewPagerTabLayout.setTabsText(stringArray);
        a.m(viewPagerTabLayout.getContext()).p().observe(this, new c(new Function1() { // from class: com.oplus.aiunit.vision.rj9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HrvHistoryActivity.xa(viewPagerTabLayout, (NearUIConfig.Status) obj);
            }
        }));
        rlo.d(this, viewPagerTabLayout);
        View viewFindViewById = findViewById(com.heytap.health.hrv.R$id.viewpager2);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.mViewPager2 = (ViewPager2) viewFindViewById;
        final b bVar = new b(this, stringArray);
        ViewPager2 viewPager2 = this.mViewPager2;
        ViewPager2 viewPager22 = null;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager2");
            viewPager2 = null;
        }
        viewPager2.setOffscreenPageLimit(3);
        ViewPager2 viewPager23 = this.mViewPager2;
        if (viewPager23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager2");
            viewPager23 = null;
        }
        viewPager23.setAdapter(bVar);
        ViewPager2 viewPager24 = this.mViewPager2;
        if (viewPager24 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager2");
        } else {
            viewPager22 = viewPager24;
        }
        viewPager22.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.heytap.health.hrv.hrv.HrvHistoryActivity.initView.2
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                f2b.c("HrvHistoryAct", "onPageSelected position is " + position);
                HrvHistoryActivity.this.sa(bVar, position);
            }
        });
    }

    private final void wa() {
        Intent intent = getIntent();
        this.familyDetailConfig = (FamilyMoreDataDetailConfigBean) (intent != null ? intent.getSerializableExtra("ARGUMENT_MORE_DATA_DETAIL") : null);
    }

    public static final Unit xa(ViewPagerTabLayout viewPagerTabLayout, NearUIConfig.Status status) {
        Intrinsics.checkNotNullParameter(status, "status");
        viewPagerTabLayout.setSliderWidth(oth.a(viewPagerTabLayout.getContext(), status == NearUIConfig.Status.FOLD ? 76.0f : 112.0f));
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.base.base.BaseViewSizeControl
    public boolean allowViewSizeControl() {
        return false;
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) throws Resources.NotFoundException {
        changeStatusBarStyle(this, getColor(R$color.lib_base_card_white_bg));
        super.onCreate(savedInstanceState);
        setContentView(R$layout.health_hrv_history);
        getWindow().getDecorView().setBackground(new ColorDrawable(getColor(R$color.lib_base_common_background_color)));
        initView();
        wa();
    }

    public final void qa(Fragment fragment) {
        if (fragment instanceof HrvBaseFragment) {
            ((HrvBaseFragment) fragment).w0();
        } else if (fragment instanceof HrvDayFragment) {
            ((HrvDayFragment) fragment).u0();
        }
    }

    public final void ra(Fragment fragment) {
        if (fragment instanceof HrvBaseFragment) {
            ((HrvBaseFragment) fragment).x0();
        } else if (fragment instanceof HrvDayFragment) {
            ((HrvDayFragment) fragment).w0();
        }
    }

    public final void sa(b adapter, int position) {
        Fragment fragmentU = adapter.u(position);
        Fragment fragmentU2 = adapter.u(position - 1);
        Fragment fragmentU3 = adapter.u(position + 1);
        ra(fragmentU);
        qa(fragmentU2);
        qa(fragmentU3);
    }

    public final void ta(@NotNull Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (ya()) {
            return;
        }
        block.invoke();
    }

    public final long ua() {
        FamilyMoreDataDetailConfigBean familyMoreDataDetailConfigBean = this.familyDetailConfig;
        if (familyMoreDataDetailConfigBean != null) {
            return familyMoreDataDetailConfigBean.getDayTime();
        }
        return 0L;
    }

    @Nullable
    /* renamed from: va, reason: from getter */
    public final FamilyMoreDataDetailConfigBean getFamilyDetailConfig() {
        return this.familyDetailConfig;
    }

    public final boolean ya() {
        return this.familyDetailConfig != null;
    }
}
