package com.heytap.health.menstrual_period.ui;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import androidx.activity.compose.ComponentActivityKt;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.livedata.LiveDataAdapterKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.unit.Dp;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.menstrual_period.R$color;
import com.heytap.health.menstrual_period.R$drawable;
import com.heytap.health.menstrual_period.data.SymptomType;
import com.heytap.health.menstrual_period.datahandler.CycleDataHandler;
import com.heytap.health.menstrual_period.ui.MenstrualSymptomStatActivity;
import com.heytap.health.menstrual_period.viewmodel.HistoryAnalysisViewModel;
import com.heytap.health.menstrual_period.viewmodel.SymptomStatViewModel;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.Cycle;
import com.oplus.aiunit.vision.mqc;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.y45;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0015\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001a\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0018\u0010\u0019¨\u0006#²\u0006 \u0010 \u001a\u0016\u0012\u0004\u0012\u00020\u001e \u001f*\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d0\u001d8\nX\u008a\u0084\u0002²\u0006\u0012\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u001d8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/heytap/health/menstrual_period/ui/MenstrualSymptomStatActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "", "isFullScreen", "()Z", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/heytap/health/menstrual_period/data/SymptomType$SymptomValueBase;", "valueBase", "ra", "(Lcom/heytap/health/menstrual_period/data/SymptomType$SymptomValueBase;)V", "Lcom/heytap/health/menstrual_period/viewmodel/HistoryAnalysisViewModel;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/Lazy;", "pa", "()Lcom/heytap/health/menstrual_period/viewmodel/HistoryAnalysisViewModel;", "historyAnalysisViewModel", "Lcom/heytap/health/menstrual_period/viewmodel/SymptomStatViewModel;", "j", "qa", "()Lcom/heytap/health/menstrual_period/viewmodel/SymptomStatViewModel;", "symptomStatViewModel", "k", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "", "Lcom/oplus/aiunit/vision/xh4;", "kotlin.jvm.PlatformType", "cycleList", "Ljava/time/LocalDate;", "dateList", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMenstrualSymptomStatActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenstrualSymptomStatActivity.kt\ncom/heytap/health/menstrual_period/ui/MenstrualSymptomStatActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 10 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 11 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,683:1\n70#2,11:684\n70#2,11:695\n1869#3:706\n1869#3,2:707\n1870#3:709\n1869#3,2:712\n774#3:714\n865#3:715\n295#3,2:716\n866#3:718\n1869#3,2:719\n1878#3,2:871\n1880#3:875\n81#4:710\n81#4:711\n73#5,7:721\n80#5:756\n74#5,6:757\n80#5:791\n84#5:797\n74#5,6:798\n80#5:832\n74#5,6:834\n80#5:868\n84#5:881\n84#5:886\n84#5:891\n78#6,11:728\n78#6,11:763\n91#6:796\n78#6,11:804\n78#6,11:840\n91#6:880\n91#6:885\n91#6:890\n456#7,8:739\n464#7,3:753\n456#7,8:774\n464#7,3:788\n467#7,3:793\n456#7,8:815\n464#7,3:829\n456#7,8:851\n464#7,3:865\n467#7,3:877\n467#7,3:882\n467#7,3:887\n3737#8,6:747\n3737#8,6:782\n3737#8,6:823\n3737#8,6:859\n154#9:792\n154#9:833\n154#9:873\n154#9:874\n154#9:876\n651#10:869\n1#11:870\n*S KotlinDebug\n*F\n+ 1 MenstrualSymptomStatActivity.kt\ncom/heytap/health/menstrual_period/ui/MenstrualSymptomStatActivity\n*L\n114#1:684,11\n115#1:695,11\n249#1:706\n251#1:707,2\n249#1:709\n140#1:712,2\n132#1:714\n132#1:715\n133#1:716,2\n132#1:718\n154#1:719,2\n199#1:871,2\n199#1:875\n128#1:710\n130#1:711\n165#1:721,7\n165#1:756\n166#1:757,6\n166#1:791\n166#1:797\n172#1:798,6\n172#1:832\n194#1:834,6\n194#1:868\n194#1:881\n172#1:886\n165#1:891\n165#1:728,11\n166#1:763,11\n166#1:796\n172#1:804,11\n194#1:840,11\n194#1:880\n172#1:885\n165#1:890\n165#1:739,8\n165#1:753,3\n166#1:774,8\n166#1:788,3\n166#1:793,3\n172#1:815,8\n172#1:829,3\n194#1:851,8\n194#1:865,3\n194#1:877,3\n172#1:882,3\n165#1:887,3\n165#1:747,6\n166#1:782,6\n172#1:823,6\n194#1:859,6\n167#1:792\n196#1:833\n201#1:873\n215#1:874\n217#1:876\n199#1:869\n199#1:870\n*E\n"})
/* loaded from: classes10.dex */
public final class MenstrualSymptomStatActivity extends BaseActivity {

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int l = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Lazy historyAnalysisViewModel;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Lazy symptomStatViewModel;

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00108\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/heytap/health/menstrual_period/ui/MenstrualSymptomStatActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/heytap/health/menstrual_period/data/SymptomType;", "type", "Lcom/heytap/health/menstrual_period/data/SymptomType$SymptomValueBase;", "valueBase", "", "b", "(Landroid/content/Context;Lcom/heytap/health/menstrual_period/data/SymptomType;Lcom/heytap/health/menstrual_period/data/SymptomType$SymptomValueBase;)V", "Landroid/content/Intent;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Lcom/heytap/health/menstrual_period/data/SymptomType;Lcom/heytap/health/menstrual_period/data/SymptomType$SymptomValueBase;)Landroid/content/Intent;", "", "KEY_SYMPTOM_TYPE", "Ljava/lang/String;", "KEY_SYMPTOM_VALUE_BASE", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.menstrual_period.ui.MenstrualSymptomStatActivity$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Intent a(@NotNull Context context, @NotNull SymptomType type, @NotNull SymptomType.SymptomValueBase valueBase) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(valueBase, "valueBase");
            Intent intent = new Intent(context, (Class<?>) MenstrualSymptomStatActivity.class);
            intent.putExtra("menstrual_key_symptom_type", type);
            intent.putExtra("menstrual_key_symptom_value_base", valueBase);
            return intent;
        }

        public final void b(@NotNull Context context, @NotNull SymptomType type, @NotNull SymptomType.SymptomValueBase valueBase) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(valueBase, "valueBase");
            context.startActivity(a(context, type, valueBase));
        }

        public Companion() {
        }
    }

    public MenstrualSymptomStatActivity() {
        final Function0 function0 = null;
        this.historyAnalysisViewModel = new ViewModelLazy(Reflection.getOrCreateKotlinClass(HistoryAnalysisViewModel.class), new Function0<ViewModelStore>() { // from class: com.heytap.health.menstrual_period.ui.MenstrualSymptomStatActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return this.getStore();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.heytap.health.menstrual_period.ui.MenstrualSymptomStatActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<CreationExtras>() { // from class: com.heytap.health.menstrual_period.ui.MenstrualSymptomStatActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function02 = function0;
                return (function02 == null || (creationExtras = (CreationExtras) function02.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : creationExtras;
            }
        });
        this.symptomStatViewModel = new ViewModelLazy(Reflection.getOrCreateKotlinClass(SymptomStatViewModel.class), new Function0<ViewModelStore>() { // from class: com.heytap.health.menstrual_period.ui.MenstrualSymptomStatActivity$special$$inlined$viewModels$default$5
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return this.getStore();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.heytap.health.menstrual_period.ui.MenstrualSymptomStatActivity$special$$inlined$viewModels$default$4
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<CreationExtras>() { // from class: com.heytap.health.menstrual_period.ui.MenstrualSymptomStatActivity$special$$inlined$viewModels$default$6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function02 = function0;
                return (function02 == null || (creationExtras = (CreationExtras) function02.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : creationExtras;
            }
        });
    }

    private final HistoryAnalysisViewModel pa() {
        return (HistoryAnalysisViewModel) this.historyAnalysisViewModel.getValue();
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit sa(MenstrualSymptomStatActivity menstrualSymptomStatActivity, SymptomType.SymptomValueBase symptomValueBase, Composer composer, int i) {
        String strJ;
        int i2;
        Object obj;
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1952304427, i, -1, "com.heytap.health.menstrual_period.ui.MenstrualSymptomStatActivity.onCreate.<anonymous> (MenstrualSymptomStatActivity.kt:127)");
            }
            State stateObserveAsState = LiveDataAdapterKt.observeAsState(menstrualSymptomStatActivity.pa().G(), CollectionsKt.emptyList(), composer, 48);
            State stateObserveAsState2 = LiveDataAdapterKt.observeAsState(menstrualSymptomStatActivity.qa().A(), CollectionsKt.emptyList(), composer, 48);
            List<Cycle> listUa = ua(stateObserveAsState);
            Intrinsics.checkNotNullExpressionValue(listUa, "onCreate$lambda$11$lambda$0(...)");
            ArrayList<Cycle> arrayList = new ArrayList();
            for (Object obj2 : listUa) {
                Cycle cycle = (Cycle) obj2;
                Iterator<T> it = va(stateObserveAsState2).iterator();
                while (true) {
                    obj = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (y45.m(y45.E((LocalDate) next, null, 1, null), cycle.getStartDate(), cycle.getEndDate())) {
                        obj = next;
                        break;
                    }
                }
                if (obj != null) {
                    arrayList.add(obj2);
                }
            }
            TreeMap treeMap = new TreeMap(Comparator.reverseOrder());
            for (Cycle cycle2 : arrayList) {
                String strI = y45.I(cycle2.getStartDate());
                if (treeMap.containsKey(strI)) {
                    Object obj3 = treeMap.get(strI);
                    Intrinsics.checkNotNull(obj3);
                    ((List) obj3).add(new Pair(cycle2, ta(menstrualSymptomStatActivity, cycle2, va(stateObserveAsState2))));
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(new Pair(cycle2, ta(menstrualSymptomStatActivity, cycle2, va(stateObserveAsState2))));
                    treeMap.put(strI, arrayList2);
                    Unit unit = Unit.INSTANCE;
                }
            }
            composer.startReplaceableGroup(-483455358);
            Modifier.Companion companion = Modifier.INSTANCE;
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Vertical top = arrangement.getTop();
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, companion2.getStart(), composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(companion);
            if (composer.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composer);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i3 = 0;
            Modifier modifierM202backgroundbw27NRU$default = BackgroundKt.m202backgroundbw27NRU$default(companion, ColorResources_androidKt.colorResource(R$color.menstrual_common_bg, composer, 0), null, 2, null);
            composer.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getStart(), composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM202backgroundbw27NRU$default);
            if (composer.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor2);
            } else {
                composer.useNode();
            }
            Composer composerM1583constructorimpl2 = Updater.m1583constructorimpl(composer);
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy2, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(40)), composer, 6);
            if (symptomValueBase == null || (strJ = w0h.j(symptomValueBase.getTextId())) == null) {
                strJ = "";
            }
            mqc.d(menstrualSymptomStatActivity, strJ, composer, 0);
            composer.endReplaceableGroup();
            composer.endNode();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            Modifier modifierVerticalScroll$default = ScrollKt.verticalScroll$default(companion, ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null);
            composer.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getStart(), composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor3 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierVerticalScroll$default);
            if (composer.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor3);
            } else {
                composer.useNode();
            }
            Composer composerM1583constructorimpl3 = Updater.m1583constructorimpl(composer);
            Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyColumnMeasurePolicy3, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            float f = 16;
            float f2 = 12;
            Modifier modifierM557paddingqDBjuR0 = PaddingKt.m557paddingqDBjuR0(companion, Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(28));
            composer.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getStart(), composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor4 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(modifierM557paddingqDBjuR0);
            if (composer.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor4);
            } else {
                composer.useNode();
            }
            Composer composerM1583constructorimpl4 = Updater.m1583constructorimpl(composer);
            Updater.m1590setimpl(composerM1583constructorimpl4, measurePolicyColumnMeasurePolicy4, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl4, currentCompositionLocalMap4, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                composerM1583constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                composerM1583constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
            }
            function3ModifierMaterializerOf4.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            a.J(menstrualSymptomStatActivity.qa(), symptomValueBase, composer, 0);
            composer.startReplaceGroup(-1294655827);
            for (Object obj4 : treeMap.entrySet()) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Map.Entry entry = (Map.Entry) obj4;
                String str = (String) entry.getKey();
                List list = (List) entry.getValue();
                if (i3 == 0) {
                    composer.startReplaceGroup(1087322198);
                    SpacerKt.Spacer(SizeKt.m589height3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(f)), composer, 6);
                    i2 = 6;
                    a.E(str, list, w0h.j(symptomValueBase.getTextId()), false, composer, 0, 8);
                    composer.endReplaceGroup();
                } else {
                    i2 = 6;
                    composer.startReplaceGroup(1087675350);
                    a.E(str, list, w0h.j(symptomValueBase.getTextId()), true, composer, ConfigPackage.FRAME_SIZE_4, 0);
                    composer.endReplaceGroup();
                }
                SpacerKt.Spacer(SizeKt.m589height3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(f2)), composer, i2);
                i3 = i4;
            }
            composer.endReplaceGroup();
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(f)), composer, 6);
            composer.endReplaceableGroup();
            composer.endNode();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            composer.endNode();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            composer.endNode();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Drawable[] ta(MenstrualSymptomStatActivity menstrualSymptomStatActivity, Cycle cycle, List<LocalDate> list) {
        int iE = y45.e(cycle.getStartDate(), cycle.getEndDate());
        Drawable[] drawableArr = new Drawable[iE];
        for (int i = 0; i < iE; i++) {
            drawableArr[i] = null;
        }
        for (LocalDate localDate : list) {
            if (y45.m(y45.E(localDate, null, 1, null), cycle.getStartDate(), cycle.getEndDate())) {
                drawableArr[y45.e(cycle.getStartDate(), y45.E(localDate, null, 1, null)) - 1] = AppCompatResources.getDrawable(menstrualSymptomStatActivity, R$drawable.menstrual_symptom_chart_mark);
            }
        }
        return drawableArr;
    }

    public static final List<Cycle> ua(State<? extends List<Cycle>> state) {
        return state.getValue();
    }

    public static final List<LocalDate> va(State<? extends List<LocalDate>> state) {
        return state.getValue();
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.oplus.aiunit.vision.v31
    public boolean isFullScreen() {
        return true;
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Serializable serializableExtra = getIntent().getSerializableExtra("menstrual_key_symptom_type");
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.heytap.health.menstrual_period.data.SymptomType");
        Serializable serializableExtra2 = getIntent().getSerializableExtra("menstrual_key_symptom_value_base");
        Intrinsics.checkNotNull(serializableExtra2, "null cannot be cast to non-null type com.heytap.health.menstrual_period.data.SymptomType.SymptomValueBase");
        final SymptomType.SymptomValueBase symptomValueBase = (SymptomType.SymptomValueBase) serializableExtra2;
        ra(symptomValueBase);
        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(1952304427, true, new Function2() { // from class: com.oplus.aiunit.vision.t0c
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return MenstrualSymptomStatActivity.sa(this.i, symptomValueBase, (Composer) obj, ((Integer) obj2).intValue());
            }
        }), 1, null);
    }

    public final SymptomStatViewModel qa() {
        return (SymptomStatViewModel) this.symptomStatViewModel.getValue();
    }

    public final void ra(SymptomType.SymptomValueBase valueBase) {
        LocalDate localDateMinusMonths = LocalDate.now().minusMonths(6L);
        Intrinsics.checkNotNullExpressionValue(localDateMinusMonths, "minusMonths(...)");
        long jV = y45.v(localDateMinusMonths);
        long jCurrentTimeMillis = System.currentTimeMillis();
        qa().y(jV, jCurrentTimeMillis, valueBase);
        qa().w(jV, jCurrentTimeMillis, valueBase);
        qa().x(valueBase);
        LocalDate localDateA = CycleDataHandler.INSTANCE.a();
        Intrinsics.checkNotNullExpressionValue(localDateA, "<get-EARLIEST_DAY>(...)");
        HistoryAnalysisViewModel.D(pa(), y45.v(localDateA), jCurrentTimeMillis, null, 4, null);
    }
}
