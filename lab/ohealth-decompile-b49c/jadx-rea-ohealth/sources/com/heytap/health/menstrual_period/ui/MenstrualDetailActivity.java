package com.heytap.health.menstrual_period.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.coui.appcompat.panel.COUIPanelFragment;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.health.base.R$id;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.ui.widget.HealthSegmentButtonLayout;
import com.heytap.health.healthbase.view.MultiTouchViewPage;
import com.heytap.health.menstrual_period.R$array;
import com.heytap.health.menstrual_period.R$color;
import com.heytap.health.menstrual_period.R$layout;
import com.heytap.health.menstrual_period.R$menu;
import com.heytap.health.menstrual_period.R$string;
import com.heytap.health.menstrual_period.datahandler.SimpleSymptom;
import com.heytap.health.menstrual_period.ui.MenstrualDetailActivity;
import com.heytap.health.menstrual_period.ui.fragment.MenstrualCalendarFragment;
import com.heytap.health.menstrual_period.ui.fragment.MenstrualCycleFragment;
import com.heytap.health.menstrual_period.viewmodel.CycleViewModel;
import com.heytap.health.menstrual_period.viewmodel.SymptomViewModel;
import com.oplus.aiunit.vision.dsn;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.vh6;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "/menstrual_period/MenstrualDetailActivity")
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 U2\u00020\u00012\u00020\u0002:\u0002VWB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u0019\u0010\u000b\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ \u0010\u0014\u001a\u00020\u00052\u0011\u0010\u0013\u001a\r\u0012\u0004\u0012\u00020\u00050\u0011¢\u0006\u0002\b\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0005¢\u0006\u0004\b\u001e\u0010\u0004J\r\u0010\u001f\u001a\u00020\u0005¢\u0006\u0004\b\u001f\u0010\u0004J\u000f\u0010 \u001a\u00020\u0005H\u0002¢\u0006\u0004\b \u0010\u0004J\u0019\u0010#\u001a\u00020\"2\b\b\u0002\u0010!\u001a\u00020\rH\u0002¢\u0006\u0004\b#\u0010$R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00104\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u001b\u0010:\u001a\u0002058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u001b\u0010?\u001a\u00020;8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u00107\u001a\u0004\b=\u0010>R\u001b\u0010D\u001a\u00020@8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bA\u00107\u001a\u0004\bB\u0010CR\u0018\u0010H\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010L\u001a\u00020I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u001a\u0010Q\u001a\b\u0012\u0004\u0012\u00020N0M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0011\u0010T\u001a\u00020I8F¢\u0006\u0006\u001a\u0004\bR\u0010S¨\u0006X"}, d2 = {"Lcom/heytap/health/menstrual_period/ui/MenstrualDetailActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "", "<init>", "()V", "", "Ha", "initView", "Da", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "allowViewSizeControl", "()Z", "enableCardTransition", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", DataCollection.CONTENT, "Ia", "(Lkotlin/jvm/functions/Function2;)V", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "Ka", "Ea", "Ga", "toEditMode", "Lcom/coui/appcompat/panel/COUIPanelFragment;", "wa", "(Z)Lcom/coui/appcompat/panel/COUIPanelFragment;", "Lcom/coui/appcompat/toolbar/COUIToolbar;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/coui/appcompat/toolbar/COUIToolbar;", "mCOUIToolbar", "Lcom/heytap/health/healthbase/view/MultiTouchViewPage;", "j", "Lcom/heytap/health/healthbase/view/MultiTouchViewPage;", "mViewPager", "Lcom/heytap/health/base/ui/widget/HealthSegmentButtonLayout;", "k", "Lcom/heytap/health/base/ui/widget/HealthSegmentButtonLayout;", "mSegmentLayout", "Landroidx/compose/ui/platform/ComposeView;", CmcdData.STREAM_TYPE_LIVE, "Landroidx/compose/ui/platform/ComposeView;", "dateBarCompose", "Lcom/heytap/health/menstrual_period/viewmodel/CycleViewModel;", CmcdData.OBJECT_TYPE_MANIFEST, "Lkotlin/Lazy;", "za", "()Lcom/heytap/health/menstrual_period/viewmodel/CycleViewModel;", "cycleViewModel", "Lcom/heytap/health/menstrual_period/viewmodel/SymptomViewModel;", "n", "Aa", "()Lcom/heytap/health/menstrual_period/viewmodel/SymptomViewModel;", "symptomViewModel", "Lcom/oplus/aiunit/vision/dsn;", "o", "Ba", "()Lcom/oplus/aiunit/vision/dsn;", "trackUtil", "Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;", TtmlNode.TAG_P, "Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;", "dialogFragment", "", "q", "I", "defaultPosition", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "r", "Landroidx/activity/result/ActivityResultLauncher;", "launcher", "ya", "()I", "currentPagerPosition", CmcdData.STREAMING_FORMAT_SS, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "MenstrualPagerAdapter", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMenstrualDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenstrualDetailActivity.kt\ncom/heytap/health/menstrual_period/ui/MenstrualDetailActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,290:1\n1869#2,2:291\n*S KotlinDebug\n*F\n+ 1 MenstrualDetailActivity.kt\ncom/heytap/health/menstrual_period/ui/MenstrualDetailActivity\n*L\n184#1:291,2\n*E\n"})
/* loaded from: classes10.dex */
public final class MenstrualDetailActivity extends BaseActivity {
    public static final int t = 8;

    /* renamed from: i, reason: from kotlin metadata */
    public COUIToolbar mCOUIToolbar;

    /* renamed from: j, reason: from kotlin metadata */
    public MultiTouchViewPage mViewPager;

    /* renamed from: k, reason: from kotlin metadata */
    public HealthSegmentButtonLayout mSegmentLayout;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public ComposeView dateBarCompose;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public COUIBottomSheetDialogFragment dialogFragment;

    /* renamed from: q, reason: from kotlin metadata */
    public int defaultPosition;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Lazy cycleViewModel = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.nyb
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MenstrualDetailActivity.va(this.i);
        }
    });

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Lazy symptomViewModel = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.oyb
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MenstrualDetailActivity.La(this.i);
        }
    });

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Lazy trackUtil = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.pyb
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MenstrualDetailActivity.Ma();
        }
    });

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final ActivityResultLauncher<Intent> launcher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.oplus.aiunit.vision.qyb
        @Override // androidx.activity.result.ActivityResultCallback
        public final void onActivityResult(Object obj) {
            MenstrualDetailActivity.Fa(this.a, (ActivityResult) obj);
        }
    });

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/heytap/health/menstrual_period/ui/MenstrualDetailActivity$MenstrualPagerAdapter;", "Landroidx/fragment/app/FragmentStatePagerAdapter;", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "", "", "tabList", "<init>", "(Lcom/heytap/health/menstrual_period/ui/MenstrualDetailActivity;Landroidx/fragment/app/FragmentManager;[Ljava/lang/String;)V", "", "position", "Landroidx/fragment/app/Fragment;", "getItem", "(I)Landroidx/fragment/app/Fragment;", "getCount", "()I", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "[Ljava/lang/String;", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class MenstrualPagerAdapter extends FragmentStatePagerAdapter {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String[] tabList;
        public final /* synthetic */ MenstrualDetailActivity b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MenstrualPagerAdapter(@NotNull MenstrualDetailActivity menstrualDetailActivity, @NotNull FragmentManager fragmentManager, String[] tabList) {
            super(fragmentManager);
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            Intrinsics.checkNotNullParameter(tabList, "tabList");
            this.b = menstrualDetailActivity;
            this.tabList = tabList;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return this.tabList.length;
        }

        @Override // androidx.fragment.app.FragmentStatePagerAdapter
        @NotNull
        public Fragment getItem(int position) {
            f2b.c("MenstrualDetailActivity", "getItem position=" + position);
            if (position != 0 && position == 1) {
                return new MenstrualCycleFragment();
            }
            return new MenstrualCalendarFragment();
        }
    }

    private final SymptomViewModel Aa() {
        return (SymptomViewModel) this.symptomViewModel.getValue();
    }

    public static final void Ca(MenstrualDetailActivity menstrualDetailActivity) {
        menstrualDetailActivity.Ga();
    }

    private final void Da() {
        f2b.o("MenstrualDetailActivity", "initData: first time, prefetch and query data");
        if (za().t0()) {
            f2b.o("MenstrualDetailActivity", "initData: already initialized, skip prefetch");
            return;
        }
        za().C0();
        Aa().P();
        za().G0();
        Aa().S();
        za().P0();
    }

    public static final void Fa(MenstrualDetailActivity menstrualDetailActivity, ActivityResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        f2b.o("MenstrualDetailActivity", "resultBack:" + it.getResultCode());
        if (it.getResultCode() == -1) {
            Intent data = it.getData();
            String stringExtra = data != null ? data.getStringExtra("symptomHasChanged") : null;
            f2b.o("MenstrualDetailActivity", "symptomHasChange:" + stringExtra);
            if (stringExtra == null || stringExtra.length() == 0) {
                return;
            }
            List<SimpleSymptom> list = (List) new Gson().fromJson(stringExtra, new TypeToken<List<? extends SimpleSymptom>>() { // from class: com.heytap.health.menstrual_period.ui.MenstrualDetailActivity$launcher$1$changedSymptomList$1
            }.getType());
            SymptomViewModel symptomViewModelAa = menstrualDetailActivity.Aa();
            Intrinsics.checkNotNull(list);
            symptomViewModelAa.O(list);
        }
    }

    private final void Ha() {
        try {
            String stringExtra = getIntent().getStringExtra("tab");
            f2b.c("MenstrualDetailActivity", "parseIntent tab = " + stringExtra);
            if (stringExtra != null) {
                this.defaultPosition = Integer.parseInt(stringExtra);
            }
        } catch (Exception e) {
            f2b.g("MenstrualDetailActivity", "parseIntent exception: " + e);
        }
        new dsn().j(this.defaultPosition + 1);
    }

    @Composable
    public static final Unit Ja(Function2 function2, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1663630260, i, -1, "com.heytap.health.menstrual_period.ui.MenstrualDetailActivity.setSharedDateBarContent.<anonymous> (MenstrualDetailActivity.kt:175)");
            }
            function2.invoke(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final SymptomViewModel La(MenstrualDetailActivity menstrualDetailActivity) {
        return (SymptomViewModel) new ViewModelProvider(menstrualDetailActivity).get(SymptomViewModel.class);
    }

    public static final dsn Ma() {
        return new dsn();
    }

    private final void initView() throws Resources.NotFoundException {
        View viewFindViewById = findViewById(R$id.lib_base_toolbar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        COUIToolbar cOUIToolbar = (COUIToolbar) viewFindViewById;
        this.mCOUIToolbar = cOUIToolbar;
        MultiTouchViewPage multiTouchViewPage = null;
        if (cOUIToolbar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCOUIToolbar");
            cOUIToolbar = null;
        }
        cOUIToolbar.setTitle(getString(R$string.menstrual_cycle_title));
        COUIToolbar cOUIToolbar2 = this.mCOUIToolbar;
        if (cOUIToolbar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCOUIToolbar");
            cOUIToolbar2 = null;
        }
        cOUIToolbar2.setBackgroundColor(getColor(R$color.menstrual_common_bg));
        COUIToolbar cOUIToolbar3 = this.mCOUIToolbar;
        if (cOUIToolbar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCOUIToolbar");
            cOUIToolbar3 = null;
        }
        initToolbar(this, cOUIToolbar3, true);
        View viewFindViewById2 = findViewById(com.heytap.health.menstrual_period.R$id.segment_menstrual_detail);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.mSegmentLayout = (HealthSegmentButtonLayout) viewFindViewById2;
        this.dateBarCompose = (ComposeView) findViewById(com.heytap.health.menstrual_period.R$id.compose_date_bar);
        View viewFindViewById3 = findViewById(com.heytap.health.menstrual_period.R$id.viewpager_menstrual_detail);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.mViewPager = (MultiTouchViewPage) viewFindViewById3;
        String[] stringArray = getResources().getStringArray(R$array.health_menstrual_period_tab_list);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        HealthSegmentButtonLayout healthSegmentButtonLayout = this.mSegmentLayout;
        if (healthSegmentButtonLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSegmentLayout");
            healthSegmentButtonLayout = null;
        }
        healthSegmentButtonLayout.setSegmentButtons(stringArray);
        try {
            HealthSegmentButtonLayout healthSegmentButtonLayout2 = this.mSegmentLayout;
            if (healthSegmentButtonLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSegmentLayout");
                healthSegmentButtonLayout2 = null;
            }
            Method method = healthSegmentButtonLayout2.getClass().getMethod("setMaterialEffectEnabled", Boolean.TYPE);
            HealthSegmentButtonLayout healthSegmentButtonLayout3 = this.mSegmentLayout;
            if (healthSegmentButtonLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSegmentLayout");
                healthSegmentButtonLayout3 = null;
            }
            method.invoke(healthSegmentButtonLayout3, Boolean.FALSE);
        } catch (Throwable th) {
            f2b.v("MenstrualDetailActivity", "setMaterialEffectEnabled skipped: " + th.getMessage());
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        MenstrualPagerAdapter menstrualPagerAdapter = new MenstrualPagerAdapter(this, supportFragmentManager, stringArray);
        MultiTouchViewPage multiTouchViewPage2 = this.mViewPager;
        if (multiTouchViewPage2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
            multiTouchViewPage2 = null;
        }
        multiTouchViewPage2.setOffscreenPageLimit(2);
        MultiTouchViewPage multiTouchViewPage3 = this.mViewPager;
        if (multiTouchViewPage3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
            multiTouchViewPage3 = null;
        }
        multiTouchViewPage3.setAdapter(menstrualPagerAdapter);
        MultiTouchViewPage multiTouchViewPage4 = this.mViewPager;
        if (multiTouchViewPage4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
            multiTouchViewPage4 = null;
        }
        multiTouchViewPage4.setCurrentItem(this.defaultPosition, false);
        MultiTouchViewPage multiTouchViewPage5 = this.mViewPager;
        if (multiTouchViewPage5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
            multiTouchViewPage5 = null;
        }
        multiTouchViewPage5.post(new Runnable() { // from class: com.oplus.aiunit.vision.ryb
            @Override // java.lang.Runnable
            public final void run() {
                MenstrualDetailActivity.Ca(this.i);
            }
        });
        MultiTouchViewPage multiTouchViewPage6 = this.mViewPager;
        if (multiTouchViewPage6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
        } else {
            multiTouchViewPage = multiTouchViewPage6;
        }
        multiTouchViewPage.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.heytap.health.menstrual_period.ui.MenstrualDetailActivity.initView.2
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int state) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int position) {
                f2b.c("MenstrualDetailActivity", "onPageSelected position=" + position);
                new dsn().j(position + 1);
                MenstrualDetailActivity.this.Ga();
                MenstrualDetailActivity.this.invalidateOptionsMenu();
            }
        });
    }

    public static final CycleViewModel va(MenstrualDetailActivity menstrualDetailActivity) {
        return (CycleViewModel) new ViewModelProvider(menstrualDetailActivity).get(CycleViewModel.class);
    }

    public static /* synthetic */ COUIPanelFragment xa(MenstrualDetailActivity menstrualDetailActivity, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return menstrualDetailActivity.wa(z);
    }

    private final CycleViewModel za() {
        return (CycleViewModel) this.cycleViewModel.getValue();
    }

    public final dsn Ba() {
        return (dsn) this.trackUtil.getValue();
    }

    public final void Ea() {
        f2b.o("MenstrualDetailActivity", "go to SymptomDetail");
        ActivityResultLauncher<Intent> activityResultLauncher = this.launcher;
        Intent intent = new Intent(this, (Class<?>) AddSymptomActivity.class);
        intent.putExtra("symptomDate", Aa().G().getValue());
        activityResultLauncher.launch(intent);
    }

    public final void Ga() {
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        for (Fragment fragment : fragments) {
            if (fragment instanceof MenstrualCalendarFragment) {
                if (ya() == 0) {
                    ((MenstrualCalendarFragment) fragment).Y1();
                }
            } else if ((fragment instanceof MenstrualCycleFragment) && ya() == 1) {
                ((MenstrualCycleFragment) fragment).L1();
            }
        }
    }

    @ComposableInferredTarget(scheme = "[0[0]]")
    public final void Ia(@NotNull final Function2<? super Composer, ? super Integer, Unit> content) {
        Intrinsics.checkNotNullParameter(content, "content");
        ComposeView composeView = this.dateBarCompose;
        if (composeView != null) {
            composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-1663630260, true, new Function2() { // from class: com.oplus.aiunit.vision.syb
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MenstrualDetailActivity.Ja(content, (Composer) obj, ((Integer) obj2).intValue());
                }
            }));
        }
    }

    public final void Ka() {
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = this.dialogFragment;
        if (cOUIBottomSheetDialogFragment == null || !cOUIBottomSheetDialogFragment.isAdded()) {
            COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment2 = this.dialogFragment;
            if (cOUIBottomSheetDialogFragment2 != null) {
                cOUIBottomSheetDialogFragment2.dismiss();
            }
            COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment3 = new COUIBottomSheetDialogFragment();
            cOUIBottomSheetDialogFragment3.setDraggable(false);
            cOUIBottomSheetDialogFragment3.setMainPanelFragment(xa(this, false, 1, null));
            cOUIBottomSheetDialogFragment3.setIsShowInMaxHeight(false);
            this.dialogFragment = cOUIBottomSheetDialogFragment3;
            cOUIBottomSheetDialogFragment3.show(getSupportFragmentManager(), "calendarPanelFragment");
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

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) throws Resources.NotFoundException {
        super.onCreate(savedInstanceState);
        changeStatusBarStyle(getColor(R$color.menstrual_common_bg));
        setContentView(R$layout.health_menstrual_period_activity_detail);
        Ha();
        initView();
        Da();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(@NotNull Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        getMenuInflater().inflate(R$menu.health_menstrual_period_menu, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (vh6.b()) {
            return true;
        }
        int itemId = item.getItemId();
        if (itemId == com.heytap.health.menstrual_period.R$id.menu_item_menstrual_period_setting) {
            Ba().l();
            startActivity(new Intent(this, (Class<?>) PeriodSettingActivity.class));
        } else if (itemId == com.heytap.health.menstrual_period.R$id.menu_item_menstrual_desc) {
            Ba().k();
            u1.c().a("/menstrual_period/PeriodDescActivity").navigation(this);
        }
        return super.onOptionsItemSelected(item);
    }

    public final COUIPanelFragment wa(boolean toEditMode) {
        MenstrualCalendarFrag menstrualCalendarFrag = new MenstrualCalendarFrag();
        Bundle bundle = new Bundle();
        bundle.putBoolean("calendarEditMode", toEditMode);
        bundle.putSerializable("calendarPosDate", za().U());
        menstrualCalendarFrag.setArguments(bundle);
        return menstrualCalendarFrag;
    }

    public final int ya() {
        MultiTouchViewPage multiTouchViewPage = this.mViewPager;
        if (multiTouchViewPage == null) {
            return this.defaultPosition;
        }
        if (multiTouchViewPage == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
            multiTouchViewPage = null;
        }
        return multiTouchViewPage.getCurrentItem();
    }
}
