package com.heytap.health.daily.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$color;
import com.heytap.health.base.R$id;
import com.heytap.health.base.R$string;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.resposiveui.config.NearUIConfig;
import com.heytap.health.base.resposiveui.config.a;
import com.heytap.health.base.view.ViewPagerTabLayout;
import com.heytap.health.daily.R$menu;
import com.heytap.health.daily.bean.ConsumptionCompareData;
import com.heytap.health.daily.databinding.HealthDailyActivityConsumptionHistoryBinding;
import com.heytap.health.daily.ui.ConsumptionHistoryActivity;
import com.heytap.health.daily.ui.fragment.DailyConsumptionBaseFragment;
import com.heytap.health.daily.ui.fragment.DailyConsumptionDayFragment;
import com.heytap.health.daily.ui.fragment.DailyConsumptionMonthFragment;
import com.heytap.health.daily.ui.fragment.DailyConsumptionWeekFragment;
import com.heytap.health.daily.ui.fragment.DailyConsumptionYearFragment;
import com.heytap.health.daily.viewmodel.ConsumptionGoalViewModel;
import com.heytap.health.devicemanager.api.WatchPairService;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.iln;
import com.oplus.aiunit.vision.n04;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.rlo;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.vh6;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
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

@Route(path = "/daily/ConsumptionHistoryActivity")
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 I2\u00020\u00012\u00020\u0002:\u0001JB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001b\u0010\rR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"R\u001b\u0010)\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R#\u00101\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020,0*8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\"\u00108\u001a\u00020+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R$\u0010@\u001a\u0004\u0018\u0001098\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u0016\u0010D\u001a\u00020A8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bB\u0010CR\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00160E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010G¨\u0006K"}, d2 = {"Lcom/heytap/health/daily/ui/ConsumptionHistoryActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "", "<init>", "()V", "", "wa", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "allowViewSizeControl", "()Z", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "", "position", "Lcom/heytap/health/daily/ui/fragment/DailyConsumptionBaseFragment;", "ta", "(I)Lcom/heytap/health/daily/ui/fragment/DailyConsumptionBaseFragment;", "enableCardTransition", "Lcom/oplus/aiunit/vision/n04;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/oplus/aiunit/vision/n04;", "goalSettingDialog", "Lcom/heytap/health/daily/viewmodel/ConsumptionGoalViewModel;", "j", "Lcom/heytap/health/daily/viewmodel/ConsumptionGoalViewModel;", "viewModel", "Lcom/heytap/health/devicemanager/api/WatchPairService;", "k", "Lkotlin/Lazy;", "va", "()Lcom/heytap/health/devicemanager/api/WatchPairService;", "watchPairService", "", "", "Lcom/heytap/health/daily/bean/ConsumptionCompareData;", CmcdData.STREAM_TYPE_LIVE, "Ljava/util/Map;", "ra", "()Ljava/util/Map;", "allMonthDataMap", CmcdData.OBJECT_TYPE_MANIFEST, "J", "sa", "()J", "za", "(J)V", "firstDataTime", "Ljava/time/LocalDate;", "n", "Ljava/time/LocalDate;", "ua", "()Ljava/time/LocalDate;", "setJumpDate", "(Ljava/time/LocalDate;)V", "jumpDate", "Lcom/heytap/health/daily/databinding/HealthDailyActivityConsumptionHistoryBinding;", "o", "Lcom/heytap/health/daily/databinding/HealthDailyActivityConsumptionHistoryBinding;", "binding", "Landroidx/lifecycle/Observer;", TtmlNode.TAG_P, "Landroidx/lifecycle/Observer;", "mObserverChangeGoalData", "q", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "daily_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConsumptionHistoryActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConsumptionHistoryActivity.kt\ncom/heytap/health/daily/ui/ConsumptionHistoryActivity\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,182:1\n37#2:183\n36#2,3:184\n808#3,11:187\n*S KotlinDebug\n*F\n+ 1 ConsumptionHistoryActivity.kt\ncom/heytap/health/daily/ui/ConsumptionHistoryActivity\n*L\n78#1:183\n78#1:184,3\n152#1:187,11\n*E\n"})
/* loaded from: classes10.dex */
public final class ConsumptionHistoryActivity extends BaseActivity {

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public n04 goalSettingDialog;

    /* renamed from: j, reason: from kotlin metadata */
    public ConsumptionGoalViewModel viewModel;

    /* renamed from: m, reason: from kotlin metadata */
    public long firstDataTime;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public LocalDate jumpDate;

    /* renamed from: o, reason: from kotlin metadata */
    public HealthDailyActivityConsumptionHistoryBinding binding;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Lazy watchPairService = LazyKt.lazy(LazyThreadSafetyMode.NONE, new Function0() { // from class: com.oplus.aiunit.vision.o04
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ConsumptionHistoryActivity.Aa();
        }
    });

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Map<Long, ConsumptionCompareData> allMonthDataMap = new LinkedHashMap();

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final Observer<Integer> mObserverChangeGoalData = new Observer() { // from class: com.oplus.aiunit.vision.p04
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            ConsumptionHistoryActivity.xa(this.i, ((Integer) obj).intValue());
        }
    };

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

    public static final WatchPairService Aa() {
        Object objNavigation = u1.c().a("/watch/WatchPairServiceImpl").navigation();
        Intrinsics.checkNotNull(objNavigation, "null cannot be cast to non-null type com.heytap.health.devicemanager.api.WatchPairService");
        return (WatchPairService) objNavigation;
    }

    private final void wa() {
        ConsumptionGoalViewModel consumptionGoalViewModel = (ConsumptionGoalViewModel) ViewModelProviders.of(this).get(ConsumptionGoalViewModel.class);
        this.viewModel = consumptionGoalViewModel;
        if (consumptionGoalViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            consumptionGoalViewModel = null;
        }
        consumptionGoalViewModel.p().observe(this, this.mObserverChangeGoalData);
    }

    public static final void xa(ConsumptionHistoryActivity consumptionHistoryActivity, int i) {
        try {
            int i2 = i / 1000;
            f2b.o("ConsumptionHistoryActivity", "set consumption goal, targetGoalValue : " + i2);
            iin.e(consumptionHistoryActivity.getString(R$string.lib_base_goal_setting_success));
            consumptionHistoryActivity.va().w1(i2);
            ConsumptionGoalViewModel consumptionGoalViewModel = consumptionHistoryActivity.viewModel;
            if (consumptionGoalViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                consumptionGoalViewModel = null;
            }
            consumptionGoalViewModel.o().setValue(Integer.valueOf(i2));
        } catch (Exception e) {
            f2b.g("ConsumptionHistoryActivity", e.getMessage());
        }
    }

    public static final Unit ya(ConsumptionHistoryActivity consumptionHistoryActivity, NearUIConfig.Status status) {
        Intrinsics.checkNotNullParameter(status, "status");
        float f = status == NearUIConfig.Status.FOLD ? 76.0f : 112.0f;
        HealthDailyActivityConsumptionHistoryBinding healthDailyActivityConsumptionHistoryBinding = consumptionHistoryActivity.binding;
        HealthDailyActivityConsumptionHistoryBinding healthDailyActivityConsumptionHistoryBinding2 = null;
        if (healthDailyActivityConsumptionHistoryBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthDailyActivityConsumptionHistoryBinding = null;
        }
        ViewPagerTabLayout viewPagerTabLayout = healthDailyActivityConsumptionHistoryBinding.j;
        HealthDailyActivityConsumptionHistoryBinding healthDailyActivityConsumptionHistoryBinding3 = consumptionHistoryActivity.binding;
        if (healthDailyActivityConsumptionHistoryBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            healthDailyActivityConsumptionHistoryBinding2 = healthDailyActivityConsumptionHistoryBinding3;
        }
        viewPagerTabLayout.setSliderWidth(oth.a(healthDailyActivityConsumptionHistoryBinding2.j.getContext(), f));
        return Unit.INSTANCE;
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
        HealthDailyActivityConsumptionHistoryBinding healthDailyActivityConsumptionHistoryBindingC = HealthDailyActivityConsumptionHistoryBinding.c(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(healthDailyActivityConsumptionHistoryBindingC, "inflate(...)");
        this.binding = healthDailyActivityConsumptionHistoryBindingC;
        HealthDailyActivityConsumptionHistoryBinding healthDailyActivityConsumptionHistoryBinding = null;
        if (healthDailyActivityConsumptionHistoryBindingC == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthDailyActivityConsumptionHistoryBindingC = null;
        }
        setContentView(healthDailyActivityConsumptionHistoryBindingC.getRoot());
        changeStatusBarStyle(this, ContextCompat.getColor(this, R$color.lib_base_card_white_bg));
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        cOUIToolbar.setTitle(getString(com.heytap.health.daily.R$string.health_daily_card_total_calorie));
        Intent intent = getIntent();
        this.jumpDate = (LocalDate) (intent != null ? intent.getSerializableExtra("jump_date") : null);
        initToolbar(this, cOUIToolbar, true);
        ArrayList arrayList = new ArrayList();
        String string = getString(com.heytap.health.health_base.R$string.health_base_tab_day);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        arrayList.add(string);
        String string2 = getString(com.heytap.health.health_base.R$string.health_base_tab_week);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        arrayList.add(string2);
        String string3 = getString(com.heytap.health.health_base.R$string.health_base_tab_month);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        arrayList.add(string3);
        String string4 = getString(com.heytap.health.health_base.R$string.health_base_tab_year);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        arrayList.add(string4);
        HealthDailyActivityConsumptionHistoryBinding healthDailyActivityConsumptionHistoryBinding2 = this.binding;
        if (healthDailyActivityConsumptionHistoryBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthDailyActivityConsumptionHistoryBinding2 = null;
        }
        healthDailyActivityConsumptionHistoryBinding2.j.setTabsText((String[]) arrayList.toArray(new String[0]));
        HealthDailyActivityConsumptionHistoryBinding healthDailyActivityConsumptionHistoryBinding3 = this.binding;
        if (healthDailyActivityConsumptionHistoryBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthDailyActivityConsumptionHistoryBinding3 = null;
        }
        ViewPager2 viewPager2 = healthDailyActivityConsumptionHistoryBinding3.m;
        final int size = arrayList.size();
        viewPager2.setAdapter(new FragmentStateAdapter(this) { // from class: com.heytap.health.daily.ui.ConsumptionHistoryActivity$onCreate$1$1

            /* renamed from: i, reason: from kotlin metadata */
            public final List<DailyConsumptionBaseFragment> fragmentList;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                this.fragmentList = CollectionsKt.listOf((Object[]) new DailyConsumptionBaseFragment[]{DailyConsumptionDayFragment.INSTANCE.a(), DailyConsumptionWeekFragment.W.a(), DailyConsumptionMonthFragment.W.a(), DailyConsumptionYearFragment.W.a()});
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            /* renamed from: getItemCount, reason: from getter */
            public int getJ() {
                return size;
            }

            @Override // androidx.viewpager2.adapter.FragmentStateAdapter
            /* renamed from: s, reason: merged with bridge method [inline-methods] */
            public DailyConsumptionBaseFragment createFragment(int position) {
                return this.fragmentList.get(position);
            }
        });
        viewPager2.setOffscreenPageLimit(size);
        viewPager2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.heytap.health.daily.ui.ConsumptionHistoryActivity$onCreate$1$2
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                f2b.c("ConsumptionHistoryActivity", "onPageSelected position is " + position);
                DailyConsumptionBaseFragment dailyConsumptionBaseFragmentTa = this.i.ta(position);
                if (dailyConsumptionBaseFragmentTa != null) {
                    dailyConsumptionBaseFragmentTa.X1();
                }
                DailyConsumptionBaseFragment dailyConsumptionBaseFragmentTa2 = this.i.ta(position - 1);
                if (dailyConsumptionBaseFragmentTa2 != null) {
                    dailyConsumptionBaseFragmentTa2.Y1();
                }
                DailyConsumptionBaseFragment dailyConsumptionBaseFragmentTa3 = this.i.ta(position + 1);
                if (dailyConsumptionBaseFragmentTa3 != null) {
                    dailyConsumptionBaseFragmentTa3.Y1();
                }
            }
        });
        String stringExtra = getIntent().getStringExtra("pageIndex");
        if (stringExtra != null) {
            viewPager2.setCurrentItem(RangesKt.coerceAtMost(RangesKt.coerceAtLeast(Integer.parseInt(stringExtra), 0), 3));
        }
        HealthDailyActivityConsumptionHistoryBinding healthDailyActivityConsumptionHistoryBinding4 = this.binding;
        if (healthDailyActivityConsumptionHistoryBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthDailyActivityConsumptionHistoryBinding4 = null;
        }
        a.m(healthDailyActivityConsumptionHistoryBinding4.j.getContext()).p().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.q04
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConsumptionHistoryActivity.ya(this.i, (NearUIConfig.Status) obj);
            }
        }));
        HealthDailyActivityConsumptionHistoryBinding healthDailyActivityConsumptionHistoryBinding5 = this.binding;
        if (healthDailyActivityConsumptionHistoryBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            healthDailyActivityConsumptionHistoryBinding = healthDailyActivityConsumptionHistoryBinding5;
        }
        rlo.d(this, healthDailyActivityConsumptionHistoryBinding.j);
        wa();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(@NotNull Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        getMenuInflater().inflate(R$menu.health_daily_action_consumption_menu, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (vh6.b()) {
            return true;
        }
        int itemId = item.getItemId();
        if (itemId == com.heytap.health.daily.R$id.target_goal) {
            if (!iln.c()) {
                HealthDailyActivityConsumptionHistoryBinding healthDailyActivityConsumptionHistoryBinding = this.binding;
                if (healthDailyActivityConsumptionHistoryBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    healthDailyActivityConsumptionHistoryBinding = null;
                }
                n04 n04Var = new n04(this, healthDailyActivityConsumptionHistoryBinding.l);
                this.goalSettingDialog = n04Var;
                n04Var.j();
            }
        } else if (itemId == com.heytap.health.daily.R$id.explanation) {
            pqc.a().a("moduleid", 1).a("position1", 2).b();
            startActivity(new Intent(this, (Class<?>) ConsumptionExplanationActivity.class));
        }
        return super.onOptionsItemSelected(item);
    }

    @NotNull
    public final Map<Long, ConsumptionCompareData> ra() {
        return this.allMonthDataMap;
    }

    /* renamed from: sa, reason: from getter */
    public final long getFirstDataTime() {
        return this.firstDataTime;
    }

    @Nullable
    public final DailyConsumptionBaseFragment ta(int position) {
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : fragments) {
            if (obj instanceof DailyConsumptionBaseFragment) {
                arrayList.add(obj);
            }
        }
        if (position < 0 || position >= arrayList.size()) {
            return null;
        }
        return (DailyConsumptionBaseFragment) arrayList.get(position);
    }

    @Nullable
    /* renamed from: ua, reason: from getter */
    public final LocalDate getJumpDate() {
        return this.jumpDate;
    }

    public final WatchPairService va() {
        return (WatchPairService) this.watchPairService.getValue();
    }

    public final void za(long j) {
        this.firstDataTime = j;
    }
}
