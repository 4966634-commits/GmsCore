package com.heytap.sports.record.details.running;

import android.content.Context;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.livedata.LiveDataAdapterKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.RunExtra;
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.core.widget.charts.RecordCombinedLineChart;
import com.heytap.sports.R$color;
import com.heytap.sports.R$string;
import com.heytap.sports.record.details.running.RunningPostureActivityKt;
import com.heytap.sports.record.details.vm.SportChartDataViewModel;
import com.heytap.sports.record.details.vm.SportRecordViewModel;
import com.oplus.aiunit.vision.dv0;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.pqc;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007²\u0006\u000e\u0010\u0006\u001a\u0004\u0018\u00010\u00058\nX\u008a\u0084\u0002"}, d2 = {"Lcom/heytap/health/base/base/BaseActivity;", "context", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/heytap/health/base/base/BaseActivity;Landroidx/compose/runtime/Composer;I)V", "Lcom/heytap/databaseengine/model/OneTimeSport;", "oneTimeSport", "sport_impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRunningPostureActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RunningPostureActivity.kt\ncom/heytap/sports/record/details/running/RunningPostureActivityKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 9 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 10 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 11 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,171:1\n1225#2,6:172\n1225#2,6:214\n1225#2,6:229\n154#3:178\n154#3:228\n74#4,6:179\n80#4:213\n84#4:239\n78#5,11:185\n91#5:238\n456#6,8:196\n464#6,3:210\n467#6,3:235\n3737#7,6:204\n11258#8:220\n11593#8,3:221\n774#9:224\n865#9,2:225\n1#10:227\n81#11:240\n*S KotlinDebug\n*F\n+ 1 RunningPostureActivity.kt\ncom/heytap/sports/record/details/running/RunningPostureActivityKt\n*L\n88#1:172,6\n99#1:214,6\n148#1:229,6\n98#1:178\n147#1:228\n98#1:179,6\n98#1:213\n98#1:239\n98#1:185,11\n98#1:238\n98#1:196,8\n98#1:210,3\n98#1:235,3\n98#1:204,6\n127#1:220\n127#1:221,3\n135#1:224\n135#1:225,2\n115#1:240\n*E\n"})
/* loaded from: classes7.dex */
public final class RunningPostureActivityKt {
    /* JADX WARN: Multi-variable type inference failed */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void i(BaseActivity baseActivity, Composer composer, final int i) {
        String runExtra;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        final BaseActivity baseActivity2 = baseActivity;
        Composer composerStartRestartGroup = composer.startRestartGroup(-537913291);
        int i2 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(baseActivity2) ? 4 : 2) | i : i;
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-537913291, i2, -1, "com.heytap.sports.record.details.running.TabsAndContent (RunningPostureActivity.kt:81)");
            }
            SportRecordViewModel sportRecordViewModel = (SportRecordViewModel) new ViewModelProvider(baseActivity2).get(SportRecordViewModel.class);
            SportChartDataViewModel sportChartDataViewModel = (SportChartDataViewModel) new ViewModelProvider(baseActivity2).get(SportChartDataViewModel.class);
            final int[] intArrayExtra = baseActivity2.getIntent().getIntArrayExtra("intent_key_page_index_list");
            if (intArrayExtra == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    function2 = new Function2() { // from class: com.oplus.aiunit.vision.cch
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return RunningPostureActivityKt.j(baseActivity2, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                    scopeUpdateScopeEndRestartGroup.updateScope(function2);
                }
                return;
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.dch
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RunningPostureActivityKt.r(((Integer) obj).intValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            f2b.c("RunningPostureActivity", "pageIndexList:" + ArraysKt.joinToString$default(intArrayExtra, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) objRememberedValue, 31, (Object) null));
            final List listListOf = CollectionsKt.listOf((Object[]) new String[]{StringResources_androidKt.stringResource(R$string.sports_running_posture_leftright_touchdown_balance, composerStartRestartGroup, 0), StringResources_androidKt.stringResource(R$string.sports_running_posture_touchdown_time, composerStartRestartGroup, 0), StringResources_androidKt.stringResource(R$string.sports_running_posture_vertical_amplitude_card_title, composerStartRestartGroup, 0), StringResources_androidKt.stringResource(R$string.sports_running_posture_vertical_stride_ratio, composerStartRestartGroup, 0)});
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            final int intExtra = baseActivity2.getIntent().getIntExtra("intent_key_page_index", 0);
            float f = 16;
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m4370constructorimpl(f), 0.0f, Dp.m4370constructorimpl(f), 0.0f, 10, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.ech
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RunningPostureActivityKt.n((Context) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            AndroidView_androidKt.AndroidView((Function1) objRememberedValue2, null, new Function1() { // from class: com.oplus.aiunit.vision.fch
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RunningPostureActivityKt.o(objectRef, (TabLayout) obj);
                }
            }, composerStartRestartGroup, 6, 2);
            State stateObserveAsState = LiveDataAdapterKt.observeAsState(sportRecordViewModel.P(), null, composerStartRestartGroup, 48);
            f2b.c("RunningPostureActivity", "oneTimeSport " + p(stateObserveAsState));
            if (p(stateObserveAsState) != null) {
                composerStartRestartGroup.startReplaceGroup(-81719932);
                final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                final Ref.LongRef longRef = new Ref.LongRef();
                OneTimeSport oneTimeSportP = p(stateObserveAsState);
                Intrinsics.checkNotNull(oneTimeSportP);
                SportMetaData sportMetaData = (SportMetaData) GsonUtil.a(oneTimeSportP.getMetaData(), SportMetaData.class);
                objectRef2.element = (sportMetaData == null || (runExtra = sportMetaData.getRunExtra()) == null) ? 0 : (RunExtra) GsonUtil.a(runExtra, RunExtra.class);
                longRef.element = sportMetaData != null ? sportMetaData.getTotalTime() : 60000L;
                f2b.c("RunningPostureActivity", "start queryChart list");
                ArrayList arrayList = new ArrayList(intArrayExtra.length);
                int length = intArrayExtra.length;
                for (int i3 = 0; i3 < length; i3++) {
                    int i4 = intArrayExtra[i3];
                    arrayList.add(i4 == PAGER.TOUCHDOWN_BALANCE.getIndex() ? "stanceBalance" : i4 == PAGER.TOUCHDOWN_TIME.getIndex() ? "stanceTime" : i4 == PAGER.VERTICAL_AMPLITUDE.getIndex() ? "verticalOscillation" : i4 == PAGER.VERTICAL_STRIDE_RATIO.getIndex() ? "verticalRatio" : "");
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : arrayList) {
                    if (((String) obj).length() > 0) {
                        arrayList2.add(obj);
                    }
                }
                OneTimeSport oneTimeSportP2 = p(stateObserveAsState);
                Intrinsics.checkNotNull(oneTimeSportP2);
                String data = oneTimeSportP2.getData();
                OneTimeSport oneTimeSportP3 = p(stateObserveAsState);
                Intrinsics.checkNotNull(oneTimeSportP3);
                long startTimestamp = oneTimeSportP3.getStartTimestamp();
                RunExtra runExtra2 = (RunExtra) objectRef2.element;
                int avgRunningSpeed = runExtra2 != null ? runExtra2.getAvgRunningSpeed() : 0;
                List<String> mutableList = CollectionsKt.toMutableList((Collection) arrayList2);
                mutableList.add(RecordCombinedLineChart.KEY_PACE);
                Unit unit = Unit.INSTANCE;
                sportChartDataViewModel.p0(data, startTimestamp, avgRunningSpeed, mutableList);
                Modifier modifierM558paddingqDBjuR0$default2 = PaddingKt.m558paddingqDBjuR0$default(dv0.c(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null)), 0.0f, 0.0f, 0.0f, Dp.m4370constructorimpl(f), 7, null);
                Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function1() { // from class: com.oplus.aiunit.vision.gch
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return RunningPostureActivityKt.k((Context) obj2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                baseActivity2 = baseActivity;
                AndroidView_androidKt.AndroidView((Function1) objRememberedValue3, modifierM558paddingqDBjuR0$default2, new Function1() { // from class: com.oplus.aiunit.vision.hch
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return RunningPostureActivityKt.l(baseActivity2, intArrayExtra, longRef, objectRef2, objectRef, intExtra, listListOf, (ViewPager2) obj2);
                    }
                }, composerStartRestartGroup, 6, 0);
            } else {
                baseActivity2 = baseActivity;
                composerStartRestartGroup.startReplaceGroup(-87079677);
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            function2 = new Function2() { // from class: com.oplus.aiunit.vision.ich
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return RunningPostureActivityKt.q(baseActivity2, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            };
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
    }

    public static final Unit j(BaseActivity baseActivity, int i, Composer composer, int i2) {
        i(baseActivity, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final ViewPager2 k(Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new ViewPager2(it);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit l(BaseActivity baseActivity, final int[] iArr, Ref.LongRef longRef, Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, int i, final List list, ViewPager2 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.setAdapter(new RunningPosturePagerAdapter(baseActivity, iArr, longRef.element, (RunExtra) objectRef.element));
        T t = objectRef2.element;
        Intrinsics.checkNotNull(t);
        new TabLayoutMediator((TabLayout) t, it, new TabLayoutMediator.TabConfigurationStrategy() { // from class: com.oplus.aiunit.vision.jch
            @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
            public final void onConfigureTab(TabLayout.Tab tab, int i2) {
                RunningPostureActivityKt.m(list, iArr, tab, i2);
            }
        }).attach();
        if (i != -1) {
            it.setCurrentItem(i, false);
        }
        it.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.heytap.sports.record.details.running.RunningPostureActivityKt$TabsAndContent$2$8$2
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int position) {
                int i2 = iArr[position];
                Integer num = i2 == PAGER.TOUCHDOWN_BALANCE.getIndex() ? 1 : i2 == PAGER.TOUCHDOWN_TIME.getIndex() ? 2 : i2 == PAGER.VERTICAL_AMPLITUDE.getIndex() ? 3 : i2 == PAGER.VERTICAL_STRIDE_RATIO.getIndex() ? 4 : null;
                if (num != null) {
                    pqc.a().c("moduleid", Integer.valueOf(num.intValue()));
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static final void m(List list, int[] iArr, TabLayout.Tab tab, int i) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        tab.setText((CharSequence) list.get(iArr[i]));
    }

    public static final TabLayout n(Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        TabLayout tabLayout = new TabLayout(it);
        tabLayout.setForceDarkAllowed(false);
        return tabLayout;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit o(Ref.ObjectRef objectRef, TabLayout it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.setBackgroundColor(0);
        it.setTabMode(0);
        objectRef.element = it;
        it.setTabRippleColor(null);
        it.setTabIndicatorFullWidth(false);
        it.setSelectedTabIndicatorColor(it.getContext().getColor(R$color.sports_record_tab_indicator));
        it.setTabTextColors(it.getContext().getColor(R$color.sports_record_tab_unselected), it.getContext().getColor(R$color.sports_record_tab_selected));
        return Unit.INSTANCE;
    }

    public static final OneTimeSport p(State<? extends OneTimeSport> state) {
        return state.getValue();
    }

    public static final Unit q(BaseActivity baseActivity, int i, Composer composer, int i2) {
        i(baseActivity, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final CharSequence r(int i) {
        return String.valueOf(i);
    }
}
