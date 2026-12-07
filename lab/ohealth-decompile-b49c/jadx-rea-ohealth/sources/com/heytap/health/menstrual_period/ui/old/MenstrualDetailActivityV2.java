package com.heytap.health.menstrual_period.ui.old;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.compose.ComponentActivityKt;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.coui.appcompat.panel.COUIPanelFragment;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.view.OnPageChangeCallback;
import com.heytap.health.base.view.calendar.a;
import com.heytap.health.menstrual.data.CycleSetting;
import com.heytap.health.menstrual_period.R$color;
import com.heytap.health.menstrual_period.R$id;
import com.heytap.health.menstrual_period.R$menu;
import com.heytap.health.menstrual_period.R$string;
import com.heytap.health.menstrual_period.adapter.MenstrualMonthAdapter;
import com.heytap.health.menstrual_period.datahandler.SimpleSymptom;
import com.heytap.health.menstrual_period.device.CycleDeviceApi;
import com.heytap.health.menstrual_period.ui.AddSymptomActivity;
import com.heytap.health.menstrual_period.ui.MenstrualCalendarFrag;
import com.heytap.health.menstrual_period.ui.PeriodSettingActivity;
import com.heytap.health.menstrual_period.ui.old.MenstrualDetailActivityV2;
import com.heytap.health.menstrual_period.view.compose.CycleAnalysisListKt;
import com.heytap.health.menstrual_period.viewmodel.CycleViewModel;
import com.heytap.health.menstrual_period.viewmodel.HistoryAnalysisViewModel;
import com.heytap.health.menstrual_period.viewmodel.SymptomViewModel;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.bk4;
import com.oplus.aiunit.vision.bra;
import com.oplus.aiunit.vision.dsn;
import com.oplus.aiunit.vision.dv0;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fl4;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.mo5;
import com.oplus.aiunit.vision.mqc;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.vh6;
import com.oplus.aiunit.vision.vn3;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.win;
import com.oplus.aiunit.vision.y45;
import java.time.LocalDate;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "/menstrual_period/MenstrualDetailActivityV2")
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 I2\u00020\u00012\u00020\u0002:\u0001JB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\r\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u0004J\u0019\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001b\u0010\u0019J\u000f\u0010\u001c\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b$\u0010%R\u001b\u0010+\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001b\u00100\u001a\u00020,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010(\u001a\u0004\b.\u0010/R\u001b\u00105\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u0010(\u001a\u0004\b3\u00104R\u001b\u0010:\u001a\u0002068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u0010(\u001a\u0004\b8\u00109R\u0018\u0010>\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u001b\u0010C\u001a\u00020?8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u0010(\u001a\u0004\bA\u0010BR\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020E0D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010G¨\u0006K"}, d2 = {"Lcom/heytap/health/menstrual_period/ui/old/MenstrualDetailActivityV2;", "Lcom/heytap/health/base/base/BaseActivity;", "", "<init>", "()V", "Landroidx/viewpager2/widget/ViewPager2;", "viewpager2", "", "mb", "(Landroidx/viewpager2/widget/ViewPager2;)V", "hb", "xb", "yb", "ub", "vb", "", "toEditMode", "Lcom/coui/appcompat/panel/COUIPanelFragment;", "Za", "(Z)Lcom/coui/appcompat/panel/COUIPanelFragment;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "isFullScreen", "()Z", "allowViewSizeControl", "enableCardTransition", "Ma", "(Landroidx/compose/runtime/Composer;I)V", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "Lcom/heytap/health/menstrual_period/viewmodel/CycleViewModel;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/Lazy;", "bb", "()Lcom/heytap/health/menstrual_period/viewmodel/CycleViewModel;", "cycleViewModel", "Lcom/heytap/health/menstrual_period/viewmodel/SymptomViewModel;", "j", "db", "()Lcom/heytap/health/menstrual_period/viewmodel/SymptomViewModel;", "symptomViewModel", "Lcom/heytap/health/menstrual_period/viewmodel/HistoryAnalysisViewModel;", "k", "cb", "()Lcom/heytap/health/menstrual_period/viewmodel/HistoryAnalysisViewModel;", "historyAnalysisViewModel", "Lcom/oplus/aiunit/vision/dsn;", CmcdData.STREAM_TYPE_LIVE, "eb", "()Lcom/oplus/aiunit/vision/dsn;", "trackUtil", "Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;", "dialogFragment", "Lcom/heytap/health/menstrual_period/adapter/MenstrualMonthAdapter;", "n", "fb", "()Lcom/heytap/health/menstrual_period/adapter/MenstrualMonthAdapter;", "vpAdapter", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "o", "Landroidx/activity/result/ActivityResultLauncher;", "launcher", TtmlNode.TAG_P, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMenstrualDetailActivityV2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenstrualDetailActivityV2.kt\ncom/heytap/health/menstrual_period/ui/old/MenstrualDetailActivityV2\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,411:1\n73#2,7:412\n80#2:447\n74#2,6:448\n80#2:482\n84#2:507\n74#2,6:508\n80#2:542\n84#2:565\n84#2:570\n78#3,11:419\n78#3,11:454\n91#3:506\n78#3,11:514\n91#3:564\n91#3:569\n456#4,8:430\n464#4,3:444\n456#4,8:465\n464#4,3:479\n467#4,3:503\n456#4,8:525\n464#4,3:539\n467#4,3:561\n467#4,3:566\n3737#5,6:438\n3737#5,6:473\n3737#5,6:533\n154#6:483\n154#6:484\n1225#7,6:485\n1225#7,6:491\n1225#7,6:497\n1225#7,6:543\n1225#7,6:549\n1225#7,6:555\n*S KotlinDebug\n*F\n+ 1 MenstrualDetailActivityV2.kt\ncom/heytap/health/menstrual_period/ui/old/MenstrualDetailActivityV2\n*L\n133#1:412,7\n133#1:447\n135#1:448,6\n135#1:482\n135#1:507\n155#1:508,6\n155#1:542\n155#1:565\n133#1:570\n133#1:419,11\n135#1:454,11\n135#1:506\n155#1:514,11\n155#1:564\n133#1:569\n133#1:430,8\n133#1:444,3\n135#1:465,8\n135#1:479,3\n135#1:503,3\n155#1:525,8\n155#1:539,3\n155#1:561,3\n133#1:566,3\n133#1:438,6\n135#1:473,6\n155#1:533,6\n136#1:483\n138#1:484\n140#1:485,6\n142#1:491,6\n144#1:497,6\n161#1:543,6\n178#1:549,6\n191#1:555,6\n*E\n"})
/* loaded from: classes10.dex */
public final class MenstrualDetailActivityV2 extends BaseActivity {
    public static final int q = 8;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public COUIBottomSheetDialogFragment dialogFragment;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Lazy cycleViewModel = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.ezb
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MenstrualDetailActivityV2.Ya(this.i);
        }
    });

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Lazy symptomViewModel = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.jzb
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MenstrualDetailActivityV2.zb(this.i);
        }
    });

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Lazy historyAnalysisViewModel = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.kzb
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MenstrualDetailActivityV2.gb(this.i);
        }
    });

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Lazy trackUtil = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.lzb
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MenstrualDetailActivityV2.Ab();
        }
    });

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Lazy vpAdapter = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.mzb
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MenstrualDetailActivityV2.Bb(this.i);
        }
    });

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final ActivityResultLauncher<Intent> launcher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.oplus.aiunit.vision.nzb
        @Override // androidx.activity.result.ActivityResultCallback
        public final void onActivityResult(Object obj) {
            MenstrualDetailActivityV2.tb(this.a, (ActivityResult) obj);
        }
    });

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

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/menstrual_period/ui/old/MenstrualDetailActivityV2$c", "Lcom/heytap/health/base/view/calendar/a$c;", "Ljava/time/LocalDate;", "date", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/time/LocalDate;)V", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements a.c {
        public c() {
        }

        @Override // com.heytap.health.base.view.calendar.a.c
        public void a(LocalDate date) {
            Intrinsics.checkNotNullParameter(date, "date");
            f2b.o("MenstrualDetailActivityV2", "onClickMonthDate:" + date);
            MenstrualDetailActivityV2.this.eb().i(date);
            MenstrualDetailActivityV2.this.bb().M0(date);
            MenstrualDetailActivityV2.this.db().W(date);
        }
    }

    public static final dsn Ab() {
        return new dsn();
    }

    public static final MenstrualMonthAdapter Bb(MenstrualDetailActivityV2 menstrualDetailActivityV2) {
        return new MenstrualMonthAdapter(new mo5(menstrualDetailActivityV2.bb(), CollectionsKt.emptyList(), menstrualDetailActivityV2.new c()));
    }

    public static final Unit Na(MenstrualDetailActivityV2 menstrualDetailActivityV2) {
        menstrualDetailActivityV2.yb();
        return Unit.INSTANCE;
    }

    public static final Unit Oa(MenstrualDetailActivityV2 menstrualDetailActivityV2) {
        menstrualDetailActivityV2.ub();
        return Unit.INSTANCE;
    }

    public static final Unit Pa(MenstrualDetailActivityV2 menstrualDetailActivityV2) {
        menstrualDetailActivityV2.vb();
        return Unit.INSTANCE;
    }

    public static final ViewPager2 Qa(MenstrualDetailActivityV2 menstrualDetailActivityV2, Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewPager2 viewPager2 = new ViewPager2(menstrualDetailActivityV2);
        viewPager2.setLayoutParams(new ViewGroup.LayoutParams(-1, w0h.b(bra.j() ? 396.0f : 372.0f)));
        menstrualDetailActivityV2.mb(viewPager2);
        return viewPager2;
    }

    public static final Unit Ra(MenstrualDetailActivityV2 menstrualDetailActivityV2, LocalDate it) {
        Intrinsics.checkNotNullParameter(it, "it");
        f2b.o("MenstrualDetailActivityV2", "go to SymptomDetail");
        ActivityResultLauncher<Intent> activityResultLauncher = menstrualDetailActivityV2.launcher;
        Intent intent = new Intent(menstrualDetailActivityV2, (Class<?>) AddSymptomActivity.class);
        intent.putExtra("symptomDate", menstrualDetailActivityV2.db().G().getValue());
        activityResultLauncher.launch(intent);
        return Unit.INSTANCE;
    }

    public static final Unit Sa(MenstrualDetailActivityV2 menstrualDetailActivityV2, LocalDate startDate, LocalDate endDate, boolean z) {
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        f2b.o("MenstrualDetailActivityV2", "onClickBtn " + startDate + " - " + endDate + Consistents.SPLIT_DOS + z);
        if (menstrualDetailActivityV2.bb().v0(startDate)) {
            iin.e(w0h.j(R$string.menstrual_cycle_has_end));
        }
        menstrualDetailActivityV2.bb().B0(startDate, endDate, z);
        if (y45.o(startDate, endDate)) {
            menstrualDetailActivityV2.fb().notifyItemChanged(menstrualDetailActivityV2.fb().u(endDate), CollectionsKt.listOf(Integer.valueOf(MenstrualMonthAdapter.Event.STYLE.getType()), CollectionsKt.listOf((Object[]) new LocalDate[]{startDate, endDate}), Boolean.valueOf(z)));
        } else {
            MenstrualMonthAdapter menstrualMonthAdapterFb = menstrualDetailActivityV2.fb();
            int iU = menstrualDetailActivityV2.fb().u(startDate);
            MenstrualMonthAdapter.Event event = MenstrualMonthAdapter.Event.STYLE;
            menstrualMonthAdapterFb.notifyItemChanged(iU, CollectionsKt.listOf(Integer.valueOf(event.getType()), CollectionsKt.listOf((Object[]) new LocalDate[]{startDate, y45.j(startDate)}), Boolean.valueOf(z)));
            menstrualDetailActivityV2.fb().notifyItemChanged(menstrualDetailActivityV2.fb().u(endDate), CollectionsKt.listOf(Integer.valueOf(event.getType()), CollectionsKt.listOf((Object[]) new LocalDate[]{y45.w(endDate), endDate}), Boolean.valueOf(z)));
        }
        return Unit.INSTANCE;
    }

    public static final Unit Ta(MenstrualDetailActivityV2 menstrualDetailActivityV2, int i, Composer composer, int i2) {
        menstrualDetailActivityV2.Ma(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final CycleViewModel Ya(MenstrualDetailActivityV2 menstrualDetailActivityV2) {
        return (CycleViewModel) new ViewModelProvider(menstrualDetailActivityV2).get(CycleViewModel.class);
    }

    private final COUIPanelFragment Za(boolean toEditMode) {
        MenstrualCalendarFrag menstrualCalendarFrag = new MenstrualCalendarFrag();
        Bundle bundle = new Bundle();
        bundle.putBoolean("calendarEditMode", toEditMode);
        bundle.putSerializable("calendarPosDate", bb().U());
        menstrualCalendarFrag.setArguments(bundle);
        return menstrualCalendarFrag;
    }

    public static /* synthetic */ COUIPanelFragment ab(MenstrualDetailActivityV2 menstrualDetailActivityV2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return menstrualDetailActivityV2.Za(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CycleViewModel bb() {
        return (CycleViewModel) this.cycleViewModel.getValue();
    }

    private final HistoryAnalysisViewModel cb() {
        return (HistoryAnalysisViewModel) this.historyAnalysisViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SymptomViewModel db() {
        return (SymptomViewModel) this.symptomViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final dsn eb() {
        return (dsn) this.trackUtil.getValue();
    }

    public static final HistoryAnalysisViewModel gb(MenstrualDetailActivityV2 menstrualDetailActivityV2) {
        return (HistoryAnalysisViewModel) new ViewModelProvider(menstrualDetailActivityV2).get(HistoryAnalysisViewModel.class);
    }

    private final void hb() {
        if (bb().t0()) {
            return;
        }
        bb().f0().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.yyb
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MenstrualDetailActivityV2.ib((Integer) obj);
            }
        }));
        db().I().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.zyb
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MenstrualDetailActivityV2.jb((Integer) obj);
            }
        }));
        bb().C0();
        db().P();
        bb().G0();
        db().S();
        bb().a0().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.azb
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MenstrualDetailActivityV2.kb(this.i, (List) obj);
            }
        }));
        bb().Y().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.bzb
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MenstrualDetailActivityV2.lb(this.i, (CycleViewModel.CycleDate) obj);
            }
        }));
        xb();
    }

    public static final Unit ib(Integer num) {
        return Unit.INSTANCE;
    }

    public static final Unit jb(Integer num) {
        return Unit.INSTANCE;
    }

    public static final Unit kb(MenstrualDetailActivityV2 menstrualDetailActivityV2, List list) {
        bk4.INSTANCE.b("MenstrualDetailActivityV2", "all cycle data back:" + list);
        MenstrualMonthAdapter menstrualMonthAdapterFb = menstrualDetailActivityV2.fb();
        Intrinsics.checkNotNull(list);
        menstrualMonthAdapterFb.y(list);
        return Unit.INSTANCE;
    }

    public static final Unit lb(MenstrualDetailActivityV2 menstrualDetailActivityV2, CycleViewModel.CycleDate bVar) {
        f2b.o("MenstrualDetailActivityV2", "cycle curDate changed:" + bVar);
        int iZ = menstrualDetailActivityV2.fb().z(bVar.getLocalDate());
        f2b.o("MenstrualDetailActivityV2", "cycle curDate changed:" + bVar + ", monthIndex:" + iZ + ", vpCurItem:" + menstrualDetailActivityV2.bb().q0().getValue());
        menstrualDetailActivityV2.bb().q0().setValue(Integer.valueOf(iZ));
        return Unit.INSTANCE;
    }

    public static final Unit nb(ViewPager2 viewPager2, Integer num) {
        f2b.o("MenstrualDetailActivityV2", "vp vpPosLiveDataChange:" + num + ",curItem:" + viewPager2.getCurrentItem());
        int currentItem = viewPager2.getCurrentItem();
        if (num == null || num.intValue() != currentItem) {
            Intrinsics.checkNotNull(num);
            viewPager2.setCurrentItem(num.intValue(), false);
        }
        return Unit.INSTANCE;
    }

    public static final Unit ob(final MenstrualDetailActivityV2 menstrualDetailActivityV2, ViewPager2 viewPager2, final CycleViewModel.CycleDate bVar) {
        f2b.o("MenstrualDetailActivityV2", "vpPosLiveDataChange:" + bVar);
        final int iZ = menstrualDetailActivityV2.fb().z(bVar.getLocalDate());
        viewPager2.post(new Runnable() { // from class: com.oplus.aiunit.vision.izb
            @Override // java.lang.Runnable
            public final void run() {
                MenstrualDetailActivityV2.pb(this.i, iZ, bVar);
            }
        });
        return Unit.INSTANCE;
    }

    public static final void pb(MenstrualDetailActivityV2 menstrualDetailActivityV2, int i, CycleViewModel.CycleDate bVar) {
        menstrualDetailActivityV2.fb().notifyItemChanged(i, CollectionsKt.listOf(Integer.valueOf(MenstrualMonthAdapter.Event.SELECTED.getType()), CollectionsKt.listOf(bVar.getLocalDate())));
    }

    public static final Unit qb(MenstrualDetailActivityV2 menstrualDetailActivityV2, List list) {
        f2b.o(MenstrualCalendarFrag.TAG, "refreshCycleList, size:" + list.size());
        MenstrualMonthAdapter menstrualMonthAdapterFb = menstrualDetailActivityV2.fb();
        Intrinsics.checkNotNull(list);
        menstrualMonthAdapterFb.y(list);
        return Unit.INSTANCE;
    }

    public static final Unit rb(MenstrualDetailActivityV2 menstrualDetailActivityV2, Boolean bool) {
        f2b.o("MenstrualDetailActivityV2", "from CycleDeviceApi cycleChangeLiveData");
        menstrualDetailActivityV2.bb().G0();
        return Unit.INSTANCE;
    }

    public static final Unit sb(MenstrualDetailActivityV2 menstrualDetailActivityV2, Boolean bool) {
        f2b.o("MenstrualDetailActivityV2", "from CycleDeviceApi symptomChangeLiveData");
        menstrualDetailActivityV2.db().S();
        return Unit.INSTANCE;
    }

    public static final void tb(MenstrualDetailActivityV2 menstrualDetailActivityV2, ActivityResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        f2b.o("MenstrualDetailActivityV2", "resultBack ：" + it.getResultCode());
        if (it.getResultCode() == -1) {
            Intent data = it.getData();
            String stringExtra = data != null ? data.getStringExtra("symptomHasChanged") : null;
            f2b.o("MenstrualDetailActivityV2", "symptomHasChange ：" + stringExtra);
            if (stringExtra == null || stringExtra.length() == 0) {
                return;
            }
            List<SimpleSymptom> list = (List) new Gson().fromJson(stringExtra, new TypeToken<List<? extends SimpleSymptom>>() { // from class: com.heytap.health.menstrual_period.ui.old.MenstrualDetailActivityV2$launcher$1$changedSymptomList$1
            }.getType());
            SymptomViewModel symptomViewModelDb = menstrualDetailActivityV2.db();
            Intrinsics.checkNotNull(list);
            symptomViewModelDb.O(list);
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit wb(MenstrualDetailActivityV2 menstrualDetailActivityV2, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(357294452, i, -1, "com.heytap.health.menstrual_period.ui.old.MenstrualDetailActivityV2.onCreate.<anonymous> (MenstrualDetailActivityV2.kt:118)");
            }
            menstrualDetailActivityV2.Ma(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private final void xb() {
        boolean booleanExtra = getIntent().getBooleanExtra("fromCycleSetting", false);
        f2b.o("MenstrualDetailActivityV2", "parseIntent " + booleanExtra);
        if (booleanExtra) {
            CycleSetting cycleSettingO = fl4.INSTANCE.o();
            long latestDay = cycleSettingO.getLatestDay();
            int periodDays = cycleSettingO.getPeriodDays();
            f2b.o("MenstrualDetailActivityV2", "parseIntent " + y45.A(latestDay, null, 1, null) + Consistents.SPLIT_DOS + periodDays);
            if (latestDay > 0) {
                CycleViewModel cycleViewModelBb = bb();
                LocalDate localDateA = y45.A(latestDay, null, 1, null);
                LocalDate localDateA2 = y45.A(y45.a(latestDay, periodDays), null, 1, null);
                LocalDate localDateNow = LocalDate.now();
                Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
                cycleViewModelBb.B0(localDateA, (LocalDate) RangesKt.coerceAtMost(localDateA2, localDateNow), true);
            }
        }
    }

    private final void yb() {
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = this.dialogFragment;
        if (cOUIBottomSheetDialogFragment != null) {
            cOUIBottomSheetDialogFragment.dismiss();
        }
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment2 = new COUIBottomSheetDialogFragment();
        this.dialogFragment = cOUIBottomSheetDialogFragment2;
        cOUIBottomSheetDialogFragment2.setDraggable(false);
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment3 = this.dialogFragment;
        if (cOUIBottomSheetDialogFragment3 != null) {
            cOUIBottomSheetDialogFragment3.setMainPanelFragment(ab(this, false, 1, null));
        }
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment4 = this.dialogFragment;
        if (cOUIBottomSheetDialogFragment4 != null) {
            cOUIBottomSheetDialogFragment4.show(getSupportFragmentManager(), "calendarPanelFragment");
        }
    }

    public static final SymptomViewModel zb(MenstrualDetailActivityV2 menstrualDetailActivityV2) {
        return (SymptomViewModel) new ViewModelProvider(menstrualDetailActivityV2).get(SymptomViewModel.class);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void Ma(@Nullable Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-239457521);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-239457521, i2, -1, "com.heytap.health.menstrual_period.ui.old.MenstrualDetailActivityV2.Page (MenstrualDetailActivityV2.kt:131)");
            }
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            Modifier.Companion companion = Modifier.INSTANCE;
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Vertical top = arrangement.getTop();
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, companion2.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(companion);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            String strJ = w0h.j(R$string.menstrual_cycle_title);
            int i3 = R$color.menstrual_common_bg;
            Modifier modifierM202backgroundbw27NRU$default = BackgroundKt.m202backgroundbw27NRU$default(companion, ColorKt.Color(w0h.e(i3)), null, 2, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM202backgroundbw27NRU$default);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy2, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(40)), composerStartRestartGroup, 6);
            mqc.d(this, strJ, composerStartRestartGroup, i2 & 14);
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(10)), composerStartRestartGroup, 6);
            CycleViewModel cycleViewModelBb = bb();
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(this);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.ozb
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MenstrualDetailActivityV2.Oa(this.i);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function0 function0 = (Function0) objRememberedValue;
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(this);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.pzb
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MenstrualDetailActivityV2.Pa(this.i);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            Function0 function02 = (Function0) objRememberedValue2;
            boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(this);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.oplus.aiunit.vision.qzb
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MenstrualDetailActivityV2.Na(this.i);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            win.e(cycleViewModelBb, function0, function02, (Function0) objRememberedValue3, composerStartRestartGroup, 0, 0);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            ScrollState scrollStateRememberScrollState = ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
            AnimatedVisibilityKt.AnimatedVisibility(columnScopeInstance, scrollStateRememberScrollState.getValue() > 0, (Modifier) null, (EnterTransition) null, (ExitTransition) null, (String) null, vn3.a.b(), composerStartRestartGroup, 1572870, 30);
            Modifier modifierVerticalScroll$default = ScrollKt.verticalScroll$default(companion, scrollStateRememberScrollState, false, null, false, 14, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor3 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierVerticalScroll$default);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor3);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl3 = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyColumnMeasurePolicy3, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            Modifier modifierC = dv0.c(BackgroundKt.m202backgroundbw27NRU$default(companion, ColorKt.Color(w0h.e(i3)), null, 2, null));
            boolean zChangedInstance4 = composerStartRestartGroup.changedInstance(this);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function1() { // from class: com.oplus.aiunit.vision.uyb
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MenstrualDetailActivityV2.Qa(this.i, (Context) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            AndroidView_androidKt.AndroidView((Function1) objRememberedValue4, modifierC, null, composerStartRestartGroup, 0, 4);
            SymptomViewModel symptomViewModelDb = db();
            CycleViewModel cycleViewModelBb2 = bb();
            HistoryAnalysisViewModel historyAnalysisViewModelCb = cb();
            boolean zChangedInstance5 = composerStartRestartGroup.changedInstance(this);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance5 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function1() { // from class: com.oplus.aiunit.vision.vyb
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MenstrualDetailActivityV2.Ra(this.i, (LocalDate) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            Function1 function1 = (Function1) objRememberedValue5;
            boolean zChangedInstance6 = composerStartRestartGroup.changedInstance(this);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance6 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = new Function3() { // from class: com.oplus.aiunit.vision.wyb
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return MenstrualDetailActivityV2.Sa(this.i, (LocalDate) obj, (LocalDate) obj2, ((Boolean) obj3).booleanValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            CycleAnalysisListKt.D(symptomViewModelDb, cycleViewModelBb2, historyAnalysisViewModelCb, function1, (Function3) objRememberedValue6, false, false, true, composerStartRestartGroup, 14352384, 0);
            composerStartRestartGroup = composerStartRestartGroup;
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.xyb
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MenstrualDetailActivityV2.Ta(this.i, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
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

    public final MenstrualMonthAdapter fb() {
        return (MenstrualMonthAdapter) this.vpAdapter.getValue();
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.oplus.aiunit.vision.v31
    public boolean isFullScreen() {
        return true;
    }

    public final void mb(final ViewPager2 viewpager2) {
        viewpager2.setOffscreenPageLimit(1);
        viewpager2.setAdapter(fb());
        viewpager2.setOrientation(0);
        viewpager2.registerOnPageChangeCallback(new OnPageChangeCallback(viewpager2) { // from class: com.heytap.health.menstrual_period.ui.old.MenstrualDetailActivityV2$initVp2$1
            @Override // com.heytap.health.base.view.OnPageChangeCallback
            public void a(int position, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder beforeViewHolder, RecyclerView.ViewHolder afterViewHolder) {
                LocalDate localDateS = this.fb().s(position);
                f2b.o("MenstrualDetailActivityV2", "onPageSelected " + position + ", relativeMonth:" + localDateS + ", cycleCurDate:" + this.bb().U());
                LocalDate localDateNow = LocalDate.now();
                Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
                if (y45.o(localDateS, localDateNow)) {
                    localDateS = LocalDate.now();
                }
                Intrinsics.checkNotNull(localDateS);
                if (y45.o(localDateS, this.bb().U())) {
                    return;
                }
                this.bb().M0(localDateS);
                this.db().W(localDateS);
            }
        });
        f2b.o("MenstrualDetailActivityV2", "set vp2 relative data:" + Intrinsics.areEqual(Looper.getMainLooper(), Looper.myLooper()));
        bb().q0().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.czb
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MenstrualDetailActivityV2.nb(viewpager2, (Integer) obj);
            }
        }));
        bb().Y().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.dzb
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MenstrualDetailActivityV2.ob(this.i, viewpager2, (CycleViewModel.CycleDate) obj);
            }
        }));
        bb().a0().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.fzb
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MenstrualDetailActivityV2.qb(this.i, (List) obj);
            }
        }));
        CycleDeviceApi.Companion companion = CycleDeviceApi.INSTANCE;
        companion.a().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.gzb
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MenstrualDetailActivityV2.rb(this.i, (Boolean) obj);
            }
        }));
        companion.b().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.hzb
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MenstrualDetailActivityV2.sb(this.i, (Boolean) obj);
            }
        }));
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        hb();
        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(357294452, true, new Function2() { // from class: com.oplus.aiunit.vision.tyb
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return MenstrualDetailActivityV2.wb(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }), 1, null);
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
        if (itemId == R$id.menu_item_menstrual_period_setting) {
            eb().l();
            this.launcher.launch(new Intent(this, (Class<?>) PeriodSettingActivity.class));
        } else if (itemId == R$id.menu_item_menstrual_desc) {
            eb().k();
            u1.c().a("/menstrual_period/PeriodDescActivity").navigation(this);
        }
        return super.onOptionsItemSelected(item);
    }

    public final void ub() {
        Integer value = bb().q0().getValue();
        int iIntValue = (value != null ? value.intValue() : 0) - 1;
        f2b.o("MenstrualDetailActivityV2", "viewpager last set cur item:" + iIntValue);
        if (iIntValue >= 0) {
            bb().q0().setValue(Integer.valueOf(iIntValue));
        }
    }

    public final void vb() {
        Integer value = bb().q0().getValue();
        int iIntValue = (value != null ? value.intValue() : 0) + 1;
        f2b.o("MenstrualDetailActivityV2", "viewpager next set cur item:" + iIntValue);
        if (iIntValue < fb().getJ()) {
            bb().q0().setValue(Integer.valueOf(iIntValue));
        }
    }
}
