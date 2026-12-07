package com.heytap.sports.record.details;

import android.os.Bundle;
import android.view.View;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnRemeasuredModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewCompositionStrategy;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.watch.commonnotification.NTFCmdId;
import com.heytap.sports.R$color;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.heytap.sports.R$string;
import com.heytap.sports.record.details.SegmentDetailsActivity;
import com.heytap.sports.record.details.vm.SportRecordViewModel;
import com.heytap.sports.record.details.widget.SegmentTableColumnType;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.SegmentItem;
import com.oplus.aiunit.vision.eq3;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fwk;
import com.oplus.aiunit.vision.lxh;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0001-B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\u000b\u001a\u00020\n2$\u0010\t\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00070\u00050\u0004H\u0003¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u000e\u001a\u00020\n2\u001e\u0010\r\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00070\u0005H\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ7\u0010\u0014\u001a\u00020\n2\u0012\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00072\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0005H\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001f\u0010\u001dJ\u0019\u0010\"\u001a\u00020\n2\b\u0010!\u001a\u0004\u0018\u00010 H\u0014¢\u0006\u0004\b\"\u0010#R\u0016\u0010&\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010(\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010%R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u00060²\u0006\u001a\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u00058\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010/\u001a\u00020\u00068\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/heytap/sports/record/details/SegmentDetailsActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "Landroidx/compose/runtime/MutableState;", "", "", "", "Lcom/oplus/aiunit/vision/ryh;", "segmentState", "", "Ea", "(Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/Composer;I)V", "itemMap", "Na", "(Ljava/util/Map;Landroidx/compose/runtime/Composer;I)V", "itemList", "Lcom/heytap/sports/record/details/widget/SegmentTableColumnType;", "", "widthMap", "Qa", "(Ljava/util/List;Ljava/util/Map;Landroidx/compose/runtime/Composer;I)V", "index", "itemSize", "Landroidx/compose/ui/Alignment;", "Za", "(II)Landroidx/compose/ui/Alignment;", "", "allowViewSizeControl", "()Z", "isNeedSetPortrait", "isNeedSetLandscape", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Z", "isSegment", "j", "isMetric", "k", "Landroidx/compose/runtime/MutableState;", "segmentTypeState", CmcdData.STREAM_TYPE_LIVE, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "itemWidthMap", "lineWidth", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSegmentDetailsActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SegmentDetailsActivity.kt\ncom/heytap/sports/record/details/SegmentDetailsActivity\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 9 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 10 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 11 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 12 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 13 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 14 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,430:1\n1225#2,6:431\n1225#2,6:437\n1225#2,6:484\n1225#2,6:525\n1225#2,6:587\n1225#2,6:635\n1225#2,6:681\n1225#2,6:687\n1225#2,6:817\n1225#2,6:877\n1225#2,6:926\n154#3:443\n154#3:482\n174#3:483\n154#3:536\n154#3:537\n154#3:584\n154#3:585\n154#3:586\n154#3:593\n154#3:732\n154#3:768\n154#3:809\n154#3:810\n154#3:811\n154#3:934\n87#4,6:444\n93#4:478\n97#4:582\n87#4,6:641\n93#4:675\n97#4:680\n87#4,6:733\n93#4:767\n97#4:773\n87#4,6:774\n93#4:808\n97#4:816\n87#4,6:883\n93#4:917\n97#4:925\n78#5,11:450\n78#5,11:496\n91#5:534\n78#5,11:544\n91#5:576\n91#5:581\n78#5,11:600\n91#5:632\n78#5,11:647\n91#5:679\n78#5,11:703\n78#5,11:739\n91#5:772\n78#5,11:780\n91#5:815\n91#5:826\n78#5,11:840\n91#5:872\n78#5,11:889\n91#5:924\n456#6,8:461\n464#6,3:475\n456#6,8:507\n464#6,3:521\n467#6,3:531\n456#6,8:555\n464#6,3:569\n467#6,3:573\n467#6,3:578\n456#6,8:611\n464#6,3:625\n467#6,3:629\n456#6,8:658\n464#6,3:672\n467#6,3:676\n456#6,8:714\n464#6,3:728\n456#6,8:750\n464#6,3:764\n467#6,3:769\n456#6,8:791\n464#6,3:805\n467#6,3:812\n467#6,3:823\n456#6,8:851\n464#6,3:865\n467#6,3:869\n456#6,8:900\n464#6,3:914\n467#6,3:921\n3737#7,6:469\n3737#7,6:515\n3737#7,6:563\n3737#7,6:619\n3737#7,6:666\n3737#7,6:722\n3737#7,6:758\n3737#7,6:799\n3737#7,6:859\n3737#7,6:908\n1869#8,2:479\n1869#8:583\n1870#8:634\n774#8:693\n865#8,2:694\n1878#8,3:918\n77#9:481\n77#9:932\n68#10,6:490\n74#10:524\n78#10:535\n68#10,6:594\n74#10:628\n78#10:633\n74#11,6:538\n80#11:572\n84#11:577\n73#11,7:696\n80#11:731\n84#11:827\n73#11,7:833\n80#11:868\n84#11:873\n81#12:828\n107#12,2:829\n81#12:874\n107#12,2:875\n216#13,2:831\n1#14:933\n*S KotlinDebug\n*F\n+ 1 SegmentDetailsActivity.kt\ncom/heytap/sports/record/details/SegmentDetailsActivity\n*L\n138#1:431,6\n139#1:437,6\n168#1:484,6\n186#1:525,6\n222#1:587,6\n246#1:635,6\n266#1:681,6\n268#1:687,6\n427#1:817,6\n274#1:877,6\n299#1:926,6\n157#1:443\n165#1:482\n166#1:483\n199#1:536\n200#1:537\n217#1:584\n218#1:585\n219#1:586\n227#1:593\n397#1:732\n401#1:768\n411#1:809\n412#1:810\n420#1:811\n305#1:934\n154#1:444,6\n154#1:478\n154#1:582\n250#1:641,6\n250#1:675\n250#1:680\n394#1:733,6\n394#1:767\n394#1:773\n408#1:774,6\n408#1:808\n408#1:816\n271#1:883,6\n271#1:917\n271#1:925\n154#1:450,11\n171#1:496,11\n171#1:534\n197#1:544,11\n197#1:576\n154#1:581\n215#1:600,11\n215#1:632\n250#1:647,11\n250#1:679\n393#1:703,11\n394#1:739,11\n394#1:772\n408#1:780,11\n408#1:815\n393#1:826\n188#1:840,11\n188#1:872\n271#1:889,11\n271#1:924\n154#1:461,8\n154#1:475,3\n171#1:507,8\n171#1:521,3\n171#1:531,3\n197#1:555,8\n197#1:569,3\n197#1:573,3\n154#1:578,3\n215#1:611,8\n215#1:625,3\n215#1:629,3\n250#1:658,8\n250#1:672,3\n250#1:676,3\n393#1:714,8\n393#1:728,3\n394#1:750,8\n394#1:764,3\n394#1:769,3\n408#1:791,8\n408#1:805,3\n408#1:812,3\n393#1:823,3\n188#1:851,8\n188#1:865,3\n188#1:869,3\n271#1:900,8\n271#1:914,3\n271#1:921,3\n154#1:469,6\n171#1:515,6\n197#1:563,6\n215#1:619,6\n250#1:666,6\n393#1:722,6\n394#1:758,6\n408#1:799,6\n188#1:859,6\n271#1:908,6\n163#1:479,2\n212#1:583\n212#1:634\n333#1:693\n333#1:694,2\n277#1:918,3\n164#1:481\n304#1:932\n171#1:490,6\n171#1:524\n171#1:535\n215#1:594,6\n215#1:628\n215#1:633\n197#1:538,6\n197#1:572\n197#1:577\n393#1:696,7\n393#1:731\n393#1:827\n188#1:833,7\n188#1:868\n188#1:873\n168#1:828\n168#1:829,2\n246#1:874\n246#1:875,2\n177#1:831,2\n*E\n"})
/* loaded from: classes7.dex */
public final class SegmentDetailsActivity extends BaseActivity {
    public static final int m = 8;

    /* renamed from: i, reason: from kotlin metadata */
    public boolean isSegment = true;

    /* renamed from: j, reason: from kotlin metadata */
    public boolean isMetric = true;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Integer> segmentTypeState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(-1, null, 2, null);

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

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    private final void Ea(final MutableState<Map<Integer, List<List<SegmentItem>>>> mutableState, Composer composer, final int i) {
        int i2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1717367808);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(mutableState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(this) ? 32 : 16;
        }
        if ((i2 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1717367808, i2, -1, "com.heytap.sports.record.details.SegmentDetailsActivity.ComposeContent (SegmentDetailsActivity.kt:136)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
                composerStartRestartGroup.updateRememberedValue(mutableState);
            }
            if (composerStartRestartGroup.rememberedValue() == companion.getEmpty()) {
                composerStartRestartGroup.updateRememberedValue(this.segmentTypeState);
            }
            if (this.segmentTypeState.getValue().intValue() == -1) {
                if (this.isSegment) {
                    int size = lxh.X().size();
                    int i3 = 0;
                    while (true) {
                        if (i3 < size) {
                            if (mutableState.getValue().get(lxh.X().get(i3)) != null && (!r9.isEmpty())) {
                                this.segmentTypeState.setValue(lxh.X().get(i3));
                                break;
                            }
                            i3++;
                        } else {
                            break;
                        }
                    }
                } else {
                    this.segmentTypeState.setValue(0);
                }
            }
            final List<List<SegmentItem>> list = mutableState.getValue().get(this.segmentTypeState.getValue());
            if (list == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                    return;
                } else {
                    function2 = new Function2() { // from class: com.oplus.aiunit.vision.hyh
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SegmentDetailsActivity.La(this.i, mutableState, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                }
            } else if (list.isEmpty() || ((List) CollectionsKt.first((List) list)).isEmpty()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                    return;
                } else {
                    function2 = new Function2() { // from class: com.oplus.aiunit.vision.iyh
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SegmentDetailsActivity.Ma(this.i, mutableState, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                }
            } else {
                float f = 24;
                Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m4370constructorimpl(f), 0.0f, Dp.m4370constructorimpl(f), 0.0f, 10, null);
                composerStartRestartGroup.startReplaceableGroup(693286680);
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composerStartRestartGroup, 0);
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
                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                final Ref.FloatRef floatRef = new Ref.FloatRef();
                final Ref.FloatRef floatRef2 = new Ref.FloatRef();
                final Map<SegmentTableColumnType, Float> mapW = lxh.W(list, composerStartRestartGroup, 0);
                Iterator<T> it = mapW.entrySet().iterator();
                while (it.hasNext()) {
                    floatRef.element += ((Number) ((Map.Entry) it.next()).getValue()).floatValue();
                }
                Density density = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
                final int i4 = 24;
                floatRef2.element = density.mo305toPx0680j_4(Dp.m4370constructorimpl(mapW.size() * 24));
                floatRef.element = density.mo305toPx0680j_4(Dp.m4370constructorimpl(floatRef.element));
                Unit unit = Unit.INSTANCE;
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                Composer.Companion companion3 = Composer.INSTANCE;
                if (objRememberedValue2 == companion3.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(mapW, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                final MutableState mutableState2 = (MutableState) objRememberedValue2;
                Modifier.Companion companion4 = Modifier.INSTANCE;
                Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, OnRemeasuredModifierKt.onSizeChanged(companion4, new Function1() { // from class: com.oplus.aiunit.vision.jyh
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SegmentDetailsActivity.Ha(floatRef, floatRef2, mapW, i4, mutableState2, (IntSize) obj);
                    }
                }), 1.0f, false, 2, null);
                composerStartRestartGroup.startReplaceableGroup(733328855);
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor2 = companion5.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierWeight$default);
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
                Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRememberBoxMeasurePolicy, companion5.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion5.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion5.getSetCompositeKeyHash();
                if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(companion4, 0.0f, 1, null);
                boolean zChangedInstance = composerStartRestartGroup.changedInstance(this) | composerStartRestartGroup.changedInstance(list);
                Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance || objRememberedValue3 == companion3.getEmpty()) {
                    objRememberedValue3 = new Function1() { // from class: com.oplus.aiunit.vision.kyh
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SegmentDetailsActivity.Ia(this.i, list, mutableState2, (LazyListScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                int i5 = i2;
                LazyDslKt.LazyRow(modifierFillMaxWidth$default, null, null, false, null, null, null, false, (Function1) objRememberedValue3, composerStartRestartGroup, 6, 254);
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                Iterator<T> it2 = lxh.X().iterator();
                int i6 = 0;
                while (it2.hasNext()) {
                    i6 += mutableState.getValue().get(Integer.valueOf(((Number) it2.next()).intValue())) == null ? 0 : 1;
                }
                if (!this.isSegment || i6 <= 1) {
                    composerStartRestartGroup.startReplaceGroup(-1941954658);
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1933318647);
                    Modifier modifierWrapContentHeight$default = SizeKt.wrapContentHeight$default(SizeKt.m608width3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m4370constructorimpl(f), 0.0f, 0.0f, Dp.m4370constructorimpl(20), 6, null), Dp.m4370constructorimpl(72)), null, false, 3, null);
                    Alignment.Companion companion6 = Alignment.INSTANCE;
                    Modifier modifierAlign = rowScopeInstance.align(modifierWrapContentHeight$default, companion6.getBottom());
                    composerStartRestartGroup.startReplaceableGroup(-483455358);
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), companion6.getStart(), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    ComposeUiNode.Companion companion7 = ComposeUiNode.INSTANCE;
                    Function0<ComposeUiNode> constructor3 = companion7.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierAlign);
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
                    Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyColumnMeasurePolicy, companion7.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion7.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion7.getSetCompositeKeyHash();
                    if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                        composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    }
                    function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    Na(mutableState.getValue(), composerStartRestartGroup, i5 & 112);
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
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
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
        composerStartRestartGroup.skipToGroupEnd();
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            function2 = new Function2() { // from class: com.oplus.aiunit.vision.lyh
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SegmentDetailsActivity.Ka(this.i, mutableState, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
    }

    public static final Map<SegmentTableColumnType, Float> Fa(MutableState<Map<SegmentTableColumnType, Float>> mutableState) {
        return mutableState.getValue();
    }

    public static final void Ga(MutableState<Map<SegmentTableColumnType, Float>> mutableState, Map<SegmentTableColumnType, Float> map) {
        mutableState.setValue(map);
    }

    public static final Unit Ha(Ref.FloatRef floatRef, Ref.FloatRef floatRef2, Map map, int i, MutableState mutableState, IntSize intSize) {
        float fM4540getWidthimpl = IntSize.m4540getWidthimpl(intSize.getPackedValue());
        float f = floatRef.element;
        float f2 = (fM4540getWidthimpl - f) - floatRef2.element;
        float f3 = f2 / f;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), Float.valueOf((f2 > 0.0f ? ((Number) entry.getValue()).floatValue() * (1.0f + f3) : ((Number) entry.getValue()).floatValue()) + i));
        }
        Ga(mutableState, linkedHashMap);
        return Unit.INSTANCE;
    }

    public static final Unit Ia(final SegmentDetailsActivity segmentDetailsActivity, final List list, final MutableState mutableState, LazyListScope LazyRow) {
        Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
        LazyListScope.item$default(LazyRow, null, null, ComposableLambdaKt.composableLambdaInstance(-1998886136, true, new Function3() { // from class: com.oplus.aiunit.vision.oyh
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return SegmentDetailsActivity.Ja(this.i, list, mutableState, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, null);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit Ja(SegmentDetailsActivity segmentDetailsActivity, List list, MutableState mutableState, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1998886136, i, -1, "com.heytap.sports.record.details.SegmentDetailsActivity.ComposeContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SegmentDetailsActivity.kt:187)");
            }
            composer.startReplaceableGroup(-483455358);
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            segmentDetailsActivity.Qa(list, Fa(mutableState), composer, 0);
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

    public static final Unit Ka(SegmentDetailsActivity segmentDetailsActivity, MutableState mutableState, int i, Composer composer, int i2) {
        segmentDetailsActivity.Ea(mutableState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit La(SegmentDetailsActivity segmentDetailsActivity, MutableState mutableState, int i, Composer composer, int i2) {
        segmentDetailsActivity.Ea(mutableState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit Ma(SegmentDetailsActivity segmentDetailsActivity, MutableState mutableState, int i, Composer composer, int i2) {
        segmentDetailsActivity.Ea(mutableState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    private final void Na(final Map<Integer, ? extends List<? extends List<SegmentItem>>> map, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-2056531138);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(map) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(this) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2056531138, i2, -1, "com.heytap.sports.record.details.SegmentDetailsActivity.SegmentButtonGroup (SegmentDetailsActivity.kt:210)");
            }
            Iterator<T> it = lxh.X().iterator();
            while (it.hasNext()) {
                final int iIntValue = ((Number) it.next()).intValue();
                if (map.get(Integer.valueOf(iIntValue)) != null) {
                    composerStartRestartGroup.startReplaceGroup(-1456237422);
                    boolean z = iIntValue == this.segmentTypeState.getValue().intValue();
                    Modifier.Companion companion = Modifier.INSTANCE;
                    float f = 30;
                    Modifier modifierM589height3ABfNKs = SizeKt.m589height3ABfNKs(SizeKt.m608width3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(8), 0.0f, 0.0f, 13, null), Dp.m4370constructorimpl(72)), Dp.m4370constructorimpl(f));
                    Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                    Composer.Companion companion2 = Composer.INSTANCE;
                    if (objRememberedValue == companion2.getEmpty()) {
                        objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objRememberedValue;
                    boolean zChangedInstance = composerStartRestartGroup.changedInstance(this) | composerStartRestartGroup.changed(iIntValue);
                    Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance || objRememberedValue2 == companion2.getEmpty()) {
                        objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.myh
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SegmentDetailsActivity.Oa(this.i, iIntValue);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    Modifier modifierM201backgroundbw27NRU = BackgroundKt.m201backgroundbw27NRU(ClickableKt.m234clickableO2vRcR0$default(modifierM589height3ABfNKs, mutableInteractionSource, null, false, null, null, (Function0) objRememberedValue2, 28, null), ColorResources_androidKt.colorResource(z ? R$color.sports_segment_type_button_selected : R$color.sports_segment_type_button_unselected, composerStartRestartGroup, 0), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f)));
                    composerStartRestartGroup.startReplaceableGroup(733328855);
                    Alignment.Companion companion3 = Alignment.INSTANCE;
                    MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion3.getTopStart(), false, composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                    Function0<ComposeUiNode> constructor = companion4.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM201backgroundbw27NRU);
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
                    Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion4.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion4.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion4.getSetCompositeKeyHash();
                    if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    Composer composer2 = composerStartRestartGroup;
                    TextKt.m1514Text4IGK_g(lxh.F0(eq3.d(composerStartRestartGroup, 0), iIntValue, this.isMetric), BoxScopeInstance.INSTANCE.align(companion, companion3.getCenter()), ColorResources_androidKt.colorResource(z ? R$color.sports_segment_type_button_selected_text : R$color.sports_segment_type_button_unselected_text, composerStartRestartGroup, 0), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ConfigPackage.FRAME_SIZE_4, 0, 131056);
                    composerStartRestartGroup = composer2;
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1465450436);
                }
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.nyh
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SegmentDetailsActivity.Pa(this.i, map, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit Oa(SegmentDetailsActivity segmentDetailsActivity, int i) {
        segmentDetailsActivity.segmentTypeState.setValue(Integer.valueOf(i));
        return Unit.INSTANCE;
    }

    public static final Unit Pa(SegmentDetailsActivity segmentDetailsActivity, Map map, int i, Composer composer, int i2) {
        segmentDetailsActivity.Na(map, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final int Ra(MutableState<Integer> mutableState) {
        return mutableState.getValue().intValue();
    }

    public static final void Sa(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    public static final int Ta(MutableState mutableState) {
        return Ra(mutableState);
    }

    public static final Unit Ua(final List list, final MutableState mutableState, final Map map, final SegmentDetailsActivity segmentDetailsActivity, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.items$default(LazyColumn, list.size(), null, null, ComposableLambdaKt.composableLambdaInstance(1429344987, true, new Function4() { // from class: com.oplus.aiunit.vision.dyh
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return SegmentDetailsActivity.Va(list, mutableState, map, segmentDetailsActivity, (LazyItemScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
            }
        }), 6, null);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit Va(List list, final MutableState mutableState, Map map, SegmentDetailsActivity segmentDetailsActivity, LazyItemScope items, int i, Composer composer, int i2) {
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(items, "$this$items");
        int i3 = (i2 & 48) == 0 ? i2 | (composer2.changed(i) ? 32 : 16) : i2;
        if ((i3 & NTFCmdId.CID_NTF_SYNC_NEED_ALL_ICON_VALUE) == 144 && composer2.getSkipping()) {
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1429344987, i3, -1, "com.heytap.sports.record.details.SegmentDetailsActivity.Table.<anonymous>.<anonymous>.<anonymous> (SegmentDetailsActivity.kt:269)");
            }
            List list2 = (List) list.get(i);
            Modifier modifierWrapContentWidth$default = SizeKt.wrapContentWidth$default(Modifier.INSTANCE, null, false, 3, null);
            Object objRememberedValue = composer2.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.eyh
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SegmentDetailsActivity.Wa(mutableState, (IntSize) obj);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue);
            }
            Modifier modifierOnSizeChanged = OnRemeasuredModifierKt.onSizeChanged(modifierWrapContentWidth$default, (Function1) objRememberedValue);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            composer2.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer2, 48);
            composer2.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierOnSizeChanged);
            if (composer2.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor);
            } else {
                composer2.useNode();
            }
            Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composer2);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer2)), composer2, 0);
            composer2.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            composer2.startReplaceGroup(-1042561859);
            int i4 = 0;
            for (Object obj : list2) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                SegmentItem segmentItem = (SegmentItem) obj;
                Object obj2 = map.get(segmentItem.getColumnType());
                Intrinsics.checkNotNull(obj2);
                float fFloatValue = ((Number) obj2).floatValue();
                String strInvoke = segmentItem.b().invoke(eq3.d(composer2, 0));
                if (segmentItem.getColumnType() == SegmentTableColumnType.AVG_PACE) {
                    composer2.startReplaceGroup(-182119993);
                    Composer composer3 = composer2;
                    lxh.P(rowScopeInstance, strInvoke, segmentItem.getIsBest(), (float) segmentItem.getValue(), -1.0f, fFloatValue, segmentDetailsActivity.Za(i4, list2.size()), composer3, 6);
                    composer2 = composer3;
                    composer2.endReplaceGroup();
                } else {
                    composer2.startReplaceGroup(-181668757);
                    lxh.U(rowScopeInstance, strInvoke, -1.0f, fFloatValue, segmentDetailsActivity.Za(i4, list2.size()), composer2, 6);
                    composer2.endReplaceGroup();
                }
                i4 = i5;
            }
            composer2.endReplaceGroup();
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            Object objRememberedValue2 = composer2.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.fyh
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Integer.valueOf(SegmentDetailsActivity.Xa(mutableState));
                    }
                };
                composer2.updateRememberedValue(objRememberedValue2);
            }
            lxh.L((Function0) objRememberedValue2, null, composer2, 6, 2);
            if (i == list.size() - 1) {
                composer2.startReplaceGroup(1312261119);
                BoxKt.Box(SizeKt.m589height3ABfNKs(SizeKt.m608width3ABfNKs(Modifier.INSTANCE, ((Density) composer2.consume(CompositionLocalsKt.getLocalDensity())).mo302toDpu2uoSUM(Ra(mutableState))), Dp.m4370constructorimpl(14)), composer2, 0);
            } else {
                composer2.startReplaceGroup(1299222023);
            }
            composer2.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit Wa(MutableState mutableState, IntSize intSize) {
        Sa(mutableState, IntSize.m4540getWidthimpl(intSize.getPackedValue()));
        return Unit.INSTANCE;
    }

    public static final int Xa(MutableState mutableState) {
        return Ra(mutableState);
    }

    public static final Unit Ya(SegmentDetailsActivity segmentDetailsActivity, List list, Map map, int i, Composer composer, int i2) {
        segmentDetailsActivity.Qa(list, map, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit ab(boolean z, String str, SegmentDetailsActivity segmentDetailsActivity, SportRecordViewModel sportRecordViewModel, OneTimeSport oneTimeSport) {
        if (oneTimeSport != null) {
            sportRecordViewModel.C(oneTimeSport);
            return Unit.INSTANCE;
        }
        f2b.g("SegmentDetailsActivity", "oneTimeSport == null isNewRecord:" + z + " invalid-record: " + str);
        segmentDetailsActivity.finish();
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit bb(SegmentDetailsActivity segmentDetailsActivity, SportRecordViewModel sportRecordViewModel, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1074695766, i, -1, "com.heytap.sports.record.details.SegmentDetailsActivity.onCreate.<anonymous>.<anonymous> (SegmentDetailsActivity.kt:130)");
            }
            segmentDetailsActivity.Ea(sportRecordViewModel.T(), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void Qa(final List<? extends List<SegmentItem>> list, final Map<SegmentTableColumnType, Float> map, Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-2100667176);
        int i2 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(list) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(map) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(this) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2100667176, i2, -1, "com.heytap.sports.record.details.SegmentDetailsActivity.Table (SegmentDetailsActivity.kt:244)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            Modifier modifierWrapContentWidth$default = SizeKt.wrapContentWidth$default(Modifier.INSTANCE, null, false, 3, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierWrapContentWidth$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            List list2 = (List) CollectionsKt.first((List) list);
            composerStartRestartGroup.startReplaceGroup(739648571);
            int i3 = 0;
            for (int size = list2.size(); i3 < size; size = size) {
                Float f = map.get(((SegmentItem) list2.get(i3)).getColumnType());
                Intrinsics.checkNotNull(f);
                float fFloatValue = f.floatValue();
                Integer num = lxh.E0().get(((SegmentItem) list2.get(i3)).getColumnType());
                Intrinsics.checkNotNull(num);
                Composer composer2 = composerStartRestartGroup;
                lxh.N(rowScopeInstance, StringResources_androidKt.stringResource(num.intValue(), composerStartRestartGroup, 0), -1.0f, fFloatValue, Za(i3, list2.size()), composer2, 6);
                i3++;
                composerStartRestartGroup = composer2;
                list2 = list2;
            }
            Composer composer3 = composerStartRestartGroup;
            composer3.endReplaceGroup();
            composer3.endReplaceableGroup();
            composer3.endNode();
            composer3.endReplaceableGroup();
            composer3.endReplaceableGroup();
            Object objRememberedValue2 = composer3.rememberedValue();
            Composer.Companion companion2 = Composer.INSTANCE;
            if (objRememberedValue2 == companion2.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.ayh
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Integer.valueOf(SegmentDetailsActivity.Ta(mutableState));
                    }
                };
                composer3.updateRememberedValue(objRememberedValue2);
            }
            lxh.L((Function0) objRememberedValue2, null, composer3, 6, 2);
            Modifier modifierWrapContentWidth$default2 = SizeKt.wrapContentWidth$default(Modifier.INSTANCE, null, false, 3, null);
            boolean zChangedInstance = composer3.changedInstance(list) | composer3.changedInstance(map) | composer3.changedInstance(this);
            Object objRememberedValue3 = composer3.rememberedValue();
            if (zChangedInstance || objRememberedValue3 == companion2.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.oplus.aiunit.vision.byh
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SegmentDetailsActivity.Ua(list, mutableState, map, this, (LazyListScope) obj);
                    }
                };
                composer3.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup = composer3;
            LazyDslKt.LazyColumn(modifierWrapContentWidth$default2, null, null, false, null, null, null, false, (Function1) objRememberedValue3, composerStartRestartGroup, 6, 254);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.cyh
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SegmentDetailsActivity.Ya(this.i, list, map, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final Alignment Za(int index, int itemSize) {
        return (index < 0 || index > itemSize / 3) ? ((itemSize * 2) / 3 > index || index > itemSize) ? Alignment.INSTANCE.getCenter() : Alignment.INSTANCE.getCenterEnd() : Alignment.INSTANCE.getCenterStart();
    }

    @Override // com.heytap.health.base.base.BaseViewSizeControl
    public boolean allowViewSizeControl() {
        return false;
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.oplus.aiunit.vision.u31
    public boolean isNeedSetLandscape() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.u31
    public boolean isNeedSetPortrait() {
        return false;
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        changeStatusBarStyle(this, getColor(R$color.sports_segment_details_act_background));
        this.isMetric = !fwk.L();
        this.isSegment = getIntent().getBooleanExtra("is_segment", true);
        setContentView(R$layout.sports_activity_segment_detail);
        initToolbar(this, (COUIToolbar) findViewById(R$id.include_toolbar), true);
        setTitle(this.isSegment ? R$string.sports_segment_card_title : R$string.sports_interval_training_card_title);
        final SportRecordViewModel sportRecordViewModel = (SportRecordViewModel) new ViewModelProvider(this).get(SportRecordViewModel.class);
        final boolean booleanExtra = getIntent().getBooleanExtra("EXTRA_KEY_RECORD_IS_NEW", false);
        OneTimeSport oneTimeSport = (OneTimeSport) getIntent().getParcelableExtra("new_default_record");
        final String stringExtra = getIntent().getStringExtra("EXTRA_KEY_RECORD_SPORT");
        sportRecordViewModel.V(booleanExtra, stringExtra, oneTimeSport).observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.zxh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SegmentDetailsActivity.ab(booleanExtra, stringExtra, this, sportRecordViewModel, (OneTimeSport) obj);
            }
        }));
        ComposeView composeView = (ComposeView) findViewById(R$id.sports_content);
        composeView.setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed.INSTANCE);
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(1074695766, true, new Function2() { // from class: com.oplus.aiunit.vision.gyh
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SegmentDetailsActivity.bb(this.i, sportRecordViewModel, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
    }
}
