package com.heytap.health.cervical_vertebra.ui;

import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$color;
import com.heytap.health.base.R$id;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.resposiveui.config.NearUIConfig;
import com.heytap.health.base.resposiveui.config.a;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.base.view.ViewPagerTabLayout;
import com.heytap.health.cervical_vertebra.R$layout;
import com.heytap.health.cervical_vertebra.R$menu;
import com.heytap.health.cervical_vertebra.R$string;
import com.heytap.health.cervical_vertebra.bean.CSData;
import com.heytap.health.cervical_vertebra.bean.HandsetState;
import com.heytap.health.cervical_vertebra.ui.CervicalSpineActivity;
import com.heytap.health.cervical_vertebra.viewmodel.HandsetStateViewModel;
import com.heytap.health.health.cervicalspine.CervicalSpineHistoryService;
import com.oplus.aiunit.vision.bt;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.rlo;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.vh6;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = "/cs/CervicalSpineActivity")
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 >2\u00020\u0001:\u0001?B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u000e\u0010\u0003J\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u0003R$\u0010$\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R#\u0010,\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020'0%8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\"\u00103\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001b\u00109\u001a\u0002048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0018\u0010=\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006@"}, d2 = {"Lcom/heytap/health/cervical_vertebra/ui/CervicalSpineActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "", "sa", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "allowViewSizeControl", "()Z", "enableCardTransition", "onRestart", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "", "position", "Lcom/heytap/health/cervical_vertebra/ui/CSBaseFragment;", "ua", "(I)Lcom/heytap/health/cervical_vertebra/ui/CSBaseFragment;", "Ca", "Lcom/heytap/health/health/cervicalspine/CervicalSpineHistoryService;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/health/cervicalspine/CervicalSpineHistoryService;", "getMCervicalSpineHistoryService", "()Lcom/heytap/health/health/cervicalspine/CervicalSpineHistoryService;", "setMCervicalSpineHistoryService", "(Lcom/heytap/health/health/cervicalspine/CervicalSpineHistoryService;)V", "mCervicalSpineHistoryService", "", "", "Lcom/heytap/health/cervical_vertebra/bean/CSData;", "j", "Ljava/util/Map;", "ta", "()Ljava/util/Map;", "allMonthDataMap", "k", "J", "wa", "()J", "Ba", "(J)V", "mFirstDataTime", "Lcom/heytap/health/cervical_vertebra/viewmodel/HandsetStateViewModel;", CmcdData.STREAM_TYPE_LIVE, "Lkotlin/Lazy;", "va", "()Lcom/heytap/health/cervical_vertebra/viewmodel/HandsetStateViewModel;", "handsetStateVM", "Lcom/heytap/health/cervical_vertebra/bean/HandsetState;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/heytap/health/cervical_vertebra/bean/HandsetState;", "handState", "n", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCervicalSpineActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CervicalSpineActivity.kt\ncom/heytap/health/cervical_vertebra/ui/CervicalSpineActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,206:1\n808#2,11:207\n*S KotlinDebug\n*F\n+ 1 CervicalSpineActivity.kt\ncom/heytap/health/cervical_vertebra/ui/CervicalSpineActivity\n*L\n199#1:207,11\n*E\n"})
/* loaded from: classes8.dex */
public final class CervicalSpineActivity extends BaseActivity {

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public CervicalSpineHistoryService mCervicalSpineHistoryService;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Map<Long, CSData> allMonthDataMap = new LinkedHashMap();

    /* renamed from: k, reason: from kotlin metadata */
    public long mFirstDataTime = System.currentTimeMillis();

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Lazy handsetStateVM = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.l23
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CervicalSpineActivity.xa(this.i);
        }
    });

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public HandsetState handState;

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

    public static final Unit Aa(CervicalSpineActivity cervicalSpineActivity, HandsetState handsetState) {
        cervicalSpineActivity.handState = handsetState;
        return Unit.INSTANCE;
    }

    private final void sa() {
        f2b.o("CervicalSpineActivity", "fetchCervicalSpineHistoryData when on resume");
        CervicalSpineHistoryService cervicalSpineHistoryService = this.mCervicalSpineHistoryService;
        if (cervicalSpineHistoryService != null) {
            Intrinsics.checkNotNull(cervicalSpineHistoryService);
            cervicalSpineHistoryService.s3();
        }
    }

    public static final HandsetStateViewModel xa(CervicalSpineActivity cervicalSpineActivity) {
        return (HandsetStateViewModel) new ViewModelProvider(cervicalSpineActivity).get(HandsetStateViewModel.class);
    }

    public static final void ya(CervicalSpineActivity cervicalSpineActivity) {
        Object objNavigation = u1.c().a("/cervicalspine/CervicalSpineService").navigation();
        Intrinsics.checkNotNull(objNavigation, "null cannot be cast to non-null type com.heytap.health.health.cervicalspine.CervicalSpineHistoryService");
        cervicalSpineActivity.mCervicalSpineHistoryService = (CervicalSpineHistoryService) objNavigation;
        cervicalSpineActivity.sa();
    }

    public static final Unit za(ViewPagerTabLayout viewPagerTabLayout, NearUIConfig.Status status) {
        Intrinsics.checkNotNullParameter(status, "status");
        viewPagerTabLayout.setSliderWidth(oth.a(viewPagerTabLayout.getContext(), status == NearUIConfig.Status.FOLD ? 76.0f : 112.0f));
        return Unit.INSTANCE;
    }

    public final void Ba(long j) {
        this.mFirstDataTime = j;
    }

    public final void Ca() {
        f2b.o("CervicalSpineActivity", " tagHasInDetail");
        hnh.m("cervical_has_in_detail_table_name").D("cervical_has_in_detail_key", true);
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

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().getDecorView().setBackground(new ColorDrawable(getColor(R$color.lib_base_common_background_color)));
        setContentView(R$layout.health_cs_activity_main);
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.i23
            @Override // java.lang.Runnable
            public final void run() {
                CervicalSpineActivity.ya(this.i);
            }
        });
        int i = R$color.lib_base_card_white_bg;
        changeStatusBarStyle(this, ContextCompat.getColor(this, i));
        Ca();
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        cOUIToolbar.setBackgroundColor(getColor(i));
        initToolbar(this, cOUIToolbar, true);
        setTitle(getString(R$string.health_cs_title));
        String[] strArr = {getString(com.heytap.health.health_base.R$string.health_base_tab_day), getString(com.heytap.health.health_base.R$string.health_base_tab_week), getString(com.heytap.health.health_base.R$string.health_base_tab_month), getString(com.heytap.health.health_base.R$string.health_base_tab_year)};
        final ViewPagerTabLayout viewPagerTabLayout = (ViewPagerTabLayout) findViewById(com.heytap.health.cervical_vertebra.R$id.tab_layout_cs);
        viewPagerTabLayout.setTabsText(strArr);
        a.m(viewPagerTabLayout.getContext()).p().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.j23
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CervicalSpineActivity.za(viewPagerTabLayout, (NearUIConfig.Status) obj);
            }
        }));
        rlo.d(this, viewPagerTabLayout);
        ViewPager2 viewPager2 = (ViewPager2) findViewById(com.heytap.health.cervical_vertebra.R$id.viewpager_cs);
        final int i2 = 4;
        viewPager2.setAdapter(new FragmentStateAdapter(this) { // from class: com.heytap.health.cervical_vertebra.ui.CervicalSpineActivity$onCreate$3$1

            /* renamed from: i, reason: from kotlin metadata */
            public final List<CSBaseFragment> fragmentList;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                this.fragmentList = CollectionsKt.listOf((Object[]) new CSBaseFragment[]{CSDayFragment.INSTANCE.a(), CSWeekFragment.H.a(), CSMonthFragment.L.a(), CSYearFragment.H.a()});
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            /* renamed from: getItemCount, reason: from getter */
            public int getJ() {
                return i2;
            }

            @Override // androidx.viewpager2.adapter.FragmentStateAdapter
            /* renamed from: s, reason: merged with bridge method [inline-methods] */
            public CSBaseFragment createFragment(int position) {
                return this.fragmentList.get(position);
            }
        });
        viewPager2.setOffscreenPageLimit(4);
        viewPager2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.heytap.health.cervical_vertebra.ui.CervicalSpineActivity$onCreate$3$2
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                f2b.o("CervicalSpineActivity", "onPageSelected position is " + position);
                int i3 = position + 1;
                pqc.a().a("moduleid", 2).a("position1", Integer.valueOf(i3)).b();
                pqc.d().a("moduleid", 2).a("position1", Integer.valueOf(i3)).b();
                CSBaseFragment cSBaseFragmentUa = this.i.ua(position);
                if (cSBaseFragmentUa != null) {
                    cSBaseFragmentUa.W0();
                }
                CSBaseFragment cSBaseFragmentUa2 = this.i.ua(position - 1);
                if (cSBaseFragmentUa2 != null) {
                    cSBaseFragmentUa2.X0();
                }
                CSBaseFragment cSBaseFragmentUa3 = this.i.ua(i3);
                if (cSBaseFragmentUa3 != null) {
                    cSBaseFragmentUa3.X0();
                }
            }
        });
        String stringExtra = getIntent().getStringExtra("tab");
        if (stringExtra != null) {
            viewPager2.setCurrentItem(RangesKt.coerceAtMost(RangesKt.coerceAtLeast(Integer.parseInt(stringExtra), 0), 3));
        }
        va().v().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.k23
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CervicalSpineActivity.Aa(this.i, (HandsetState) obj);
            }
        }));
        va().C();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(@NotNull Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        getMenuInflater().inflate(R$menu.health_cs_action_cs_menu, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (vh6.b()) {
            return true;
        }
        int itemId = item.getItemId();
        if (itemId == com.heytap.health.cervical_vertebra.R$id.menu_item_cs_setting) {
            pqc.a().a("moduleid", 1).a("position1", 1).b();
            va().F(this, 2);
        } else if (itemId == 16908332 && !bt.j().c("MainActivity")) {
            u1.c().a("/app/MainActivity").navigation();
        }
        return super.onOptionsItemSelected(item);
    }

    @Override // android.app.Activity
    public void onRestart() {
        super.onRestart();
        f2b.o("CervicalSpineActivity", "onRestart()");
        sa();
    }

    @NotNull
    public final Map<Long, CSData> ta() {
        return this.allMonthDataMap;
    }

    @Nullable
    public final CSBaseFragment ua(int position) {
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : fragments) {
            if (obj instanceof CSBaseFragment) {
                arrayList.add(obj);
            }
        }
        if (position < 0 || position >= arrayList.size()) {
            return null;
        }
        return (CSBaseFragment) arrayList.get(position);
    }

    public final HandsetStateViewModel va() {
        return (HandsetStateViewModel) this.handsetStateVM.getValue();
    }

    /* renamed from: wa, reason: from getter */
    public final long getMFirstDataTime() {
        return this.mFirstDataTime;
    }
}
