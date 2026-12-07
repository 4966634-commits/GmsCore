package com.heytap.sports.record.details.cards;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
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
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.RunExtra;
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.health.base.view.recyclercard.RecyclerCardController;
import com.heytap.health.core.widget.charts.HealthLineChart;
import com.heytap.health.core.widget.charts.RecordCombinedLineChart;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.sport.SportChartDataUtils;
import com.heytap.sporthealth.blib.weiget.share.vb.DataType;
import com.heytap.sports.R$color;
import com.heytap.sports.R$drawable;
import com.heytap.sports.R$string;
import com.heytap.sports.record.details.RecordDetailsActivity;
import com.heytap.sports.record.details.adapter.ChartUiKey;
import com.heytap.sports.record.details.cards.PaceSwimCard;
import com.heytap.sports.record.details.vm.SportChartDataViewModel;
import com.heytap.sports.record.details.vm.SportRecordViewModel;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fwk;
import com.oplus.aiunit.vision.i2l;
import com.oplus.aiunit.vision.n3e;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.yyk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0003J#\u0010\u001c\u001a\u00020\u00042\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u001eH\u0016¢\u0006\u0004\b#\u0010!J\u0013\u0010%\u001a\u00020\u0004*\u00020$H\u0016¢\u0006\u0004\b%\u0010&R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00105\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u00104R \u0010:\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002070\u001e068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109¨\u0006;"}, d2 = {"Lcom/heytap/sports/record/details/cards/PaceSwimCard;", "Lcom/heytap/sports/record/details/cards/e0;", "<init>", "()V", "", "Q", "(Landroidx/compose/runtime/Composer;I)V", "", "avgStr", "bestStr", "a0", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "minuteUnit", "U", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "", RecordCombinedLineChart.KEY_PACE, "h0", "(I)Ljava/lang/String;", "", "value", "f0", "(F)F", "k0", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "k", "(Landroid/content/Context;Landroid/view/View;)V", "", "Lcom/heytap/sports/record/details/adapter/ChartUiKey;", "q", "()Ljava/util/List;", "Lcom/heytap/sporthealth/blib/weiget/share/vb/DataType;", "w", "Landroidx/compose/ui/platform/ComposeView;", "z", "(Landroidx/compose/ui/platform/ComposeView;)V", "Lcom/heytap/databaseengine/model/OneTimeSport;", "t", "Lcom/heytap/databaseengine/model/OneTimeSport;", "oneTimeSport", "Lcom/heytap/databaseengine/model/SportMetaData;", "u", "Lcom/heytap/databaseengine/model/SportMetaData;", "mTrackMetaData", "", "v", "J", "duration", "Lcom/heytap/databaseengine/model/RunExtra;", "Lcom/heytap/databaseengine/model/RunExtra;", "runExtra", "Landroidx/compose/runtime/MutableState;", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "x", "Landroidx/compose/runtime/MutableState;", "chartList", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPaceSwimCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaceSwimCard.kt\ncom/heytap/sports/record/details/cards/PaceSwimCard\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,253:1\n1225#2,6:254\n1225#2,6:301\n1225#2,6:307\n1225#2,6:313\n1225#2,6:319\n1225#2,6:325\n1225#2,6:366\n1225#2,6:372\n1225#2,6:383\n1225#2,6:389\n87#3,6:260\n93#3:294\n97#3:299\n78#4,11:266\n91#4:298\n78#4,11:337\n91#4:381\n78#4,11:401\n91#4:433\n456#5,8:277\n464#5,3:291\n467#5,3:295\n456#5,8:348\n464#5,3:362\n467#5,3:378\n456#5,8:412\n464#5,3:426\n467#5,3:430\n3737#6,6:285\n3737#6,6:356\n3737#6,6:420\n77#7:300\n68#8,6:331\n74#8:365\n78#8:382\n74#9,6:395\n80#9:429\n84#9:434\n*S KotlinDebug\n*F\n+ 1 PaceSwimCard.kt\ncom/heytap/sports/record/details/cards/PaceSwimCard\n*L\n109#1:254,6\n199#1:301,6\n200#1:307,6\n201#1:313,6\n212#1:319,6\n217#1:325,6\n138#1:366,6\n139#1:372,6\n159#1:383,6\n161#1:389,6\n170#1:260,6\n170#1:294\n170#1:299\n170#1:266,11\n170#1:298\n133#1:337,11\n133#1:381\n154#1:401,11\n154#1:433\n170#1:277,8\n170#1:291,3\n170#1:295,3\n133#1:348,8\n133#1:362,3\n133#1:378,3\n154#1:412,8\n154#1:426,3\n154#1:430,3\n170#1:285,6\n133#1:356,6\n154#1:420,6\n190#1:300\n133#1:331,6\n133#1:365\n133#1:382\n154#1:395,6\n154#1:429\n154#1:434\n*E\n"})
/* loaded from: classes7.dex */
public final class PaceSwimCard extends e0 {

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public OneTimeSport oneTimeSport = new OneTimeSport();

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public SportMetaData mTrackMetaData = new SportMetaData();

    /* renamed from: v, reason: from kotlin metadata */
    public long duration = 120000;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public RunExtra runExtra = new RunExtra(0, 0, 0, 0, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0, null, 0, 0, 0, 0, 0, 0, null, null, null, null, 0, 0, 0.0f, 0, 0, 0, 0, null, 0, 0, null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0.0f, null, 0, 0, 0, 0, 0, 0, 0, null, null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, 0, 0, 0, null, null, null, null, null, null, null, -1, -1, -1, -1, -1, 8388607, null);

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final MutableState<List<TimeStampedData>> chartList = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    private final void Q(Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1888142496);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1888142496, i2, -1, "com.heytap.sports.record.details.cards.PaceSwimCard.ComposeContent (PaceSwimCard.kt:107)");
            }
            if (composerStartRestartGroup.rememberedValue() == Composer.INSTANCE.getEmpty()) {
                composerStartRestartGroup.updateRememberedValue(this.chartList);
            }
            boolean zIsEmpty = this.chartList.getValue().isEmpty();
            final String strG = yyk.g(fwk.I(809 == this.oneTimeSport.getSportMode() ? this.runExtra.getAvgPace() * 10 : this.mTrackMetaData.getAvgPace()));
            int bestPace = 809 == this.oneTimeSport.getSportMode() ? this.runExtra.getBestPace() * 10 : this.mTrackMetaData.getBestPace();
            final String strG2 = bestPace == 0 ? "--'--\"" : yyk.g(fwk.I(bestPace));
            if (zIsEmpty) {
                composerStartRestartGroup.startReplaceGroup(-1538088990);
            } else {
                composerStartRestartGroup.startReplaceGroup(-1532592876);
                SportCardComposeKt.X(ComposableLambdaKt.rememberComposableLambda(-1467541132, true, new Function3() { // from class: com.oplus.aiunit.vision.g3e
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return PaceSwimCard.R(this.i, strG, strG2, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 6);
            }
            composerStartRestartGroup.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.h3e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PaceSwimCard.T(this.i, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit R(PaceSwimCard paceSwimCard, String str, String str2, ColumnScope LayoutCardRoot, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(LayoutCardRoot, "$this$LayoutCardRoot");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1467541132, i, -1, "com.heytap.sports.record.details.cards.PaceSwimCard.ComposeContent.<anonymous> (PaceSwimCard.kt:132)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierWrapContentHeight$default = SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), null, false, 3, null);
            composer.startReplaceableGroup(733328855);
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion2.getTopStart(), false, composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierWrapContentHeight$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            boolean zChangedInstance = composer.changedInstance(paceSwimCard);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new PaceSwimCard$ComposeContent$2$1$1$1(paceSwimCard);
                composer.updateRememberedValue(objRememberedValue);
            }
            SportCardComposeKt.y0((Function0) objRememberedValue, composer, 0);
            int i2 = R$string.sports_pace;
            Object objRememberedValue2 = composer.rememberedValue();
            Composer.Companion companion4 = Composer.INSTANCE;
            if (objRememberedValue2 == companion4.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.i3e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PaceSwimCard.S();
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            SportCardComposeKt.h0(i2, (Function0) objRememberedValue2, composer, 48, 0);
            composer.endReplaceableGroup();
            composer.endNode();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            Intrinsics.checkNotNull(str);
            Intrinsics.checkNotNull(str2);
            paceSwimCard.a0(str, str2, composer, 0);
            Modifier modifierWrapContentHeight$default2 = SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), null, false, 3, null);
            boolean zChangedInstance2 = composer.changedInstance(paceSwimCard);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue3 == companion4.getEmpty()) {
                objRememberedValue3 = new PaceSwimCard$ComposeContent$2$2$1(paceSwimCard);
                composer.updateRememberedValue(objRememberedValue3);
            }
            KFunction kFunction = (KFunction) objRememberedValue3;
            Object objRememberedValue4 = composer.rememberedValue();
            if (objRememberedValue4 == companion4.getEmpty()) {
                objRememberedValue4 = InteractionSourceKt.MutableInteractionSource();
                composer.updateRememberedValue(objRememberedValue4);
            }
            Modifier modifierM234clickableO2vRcR0$default = ClickableKt.m234clickableO2vRcR0$default(modifierWrapContentHeight$default2, (MutableInteractionSource) objRememberedValue4, null, false, null, null, (Function0) kFunction, 28, null);
            composer.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), companion2.getStart(), composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM234clickableO2vRcR0$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            paceSwimCard.U(StringResources_androidKt.stringResource(R$string.sports_minute, composer, 0), composer, 0);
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

    public static final Unit S() {
        pqc.a().a("moduleid", 10).c("position1", 1);
        u1.c().a("/sports/RecordDetailInstructionActivity").withString("type", RecordCombinedLineChart.KEY_PACE).navigation();
        return Unit.INSTANCE;
    }

    public static final Unit T(PaceSwimCard paceSwimCard, int i, Composer composer, int i2) {
        paceSwimCard.Q(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    private final void U(final String str, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(88525373);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(this) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(88525373, i2, -1, "com.heytap.sports.record.details.cards.PaceSwimCard.PaceLineChart (PaceSwimCard.kt:179)");
            }
            List<? extends TimeStampedData> mutableList = CollectionsKt.toMutableList((Collection) this.chartList.getValue());
            long timestamp = (mutableList.isEmpty() || ((TimeStampedData) CollectionsKt.last((List) mutableList)).getTimestamp() <= this.duration) ? this.duration : ((TimeStampedData) CollectionsKt.last((List) mutableList)).getTimestamp();
            int iM2113toArgb8_81llA = ColorKt.m2113toArgb8_81llA(ColorResources_androidKt.colorResource(R$color.sports_health_charts_pace, composerStartRestartGroup, 0));
            Drawable drawable = AppCompatResources.getDrawable((Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext()), R$drawable.sports_health_charts_pace_fill);
            Intrinsics.checkNotNull(drawable);
            float unit = timestamp / ((float) TimeUnit.SECOND.getUnit());
            SportChartDataUtils sportChartDataUtils = SportChartDataUtils.a;
            float fU = sportChartDataUtils.u(timestamp) * 60.0f;
            float fI = sportChartDataUtils.i(mutableList);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(this);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new PaceSwimCard$PaceLineChart$1$1(this);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function1 function1 = (Function1) objRememberedValue;
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(this);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.k3e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PaceSwimCard.V(this.i, (HealthLineChart) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            Function1 function12 = (Function1) objRememberedValue2;
            boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(this);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function2() { // from class: com.oplus.aiunit.vision.l3e
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PaceSwimCard.W(this.i, ((Float) obj).floatValue(), ((Float) obj2).floatValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            Function2 function2 = (Function2) objRememberedValue3;
            boolean z = (i2 & 14) == 4;
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function3() { // from class: com.oplus.aiunit.vision.m3e
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return PaceSwimCard.X(str, ((Integer) obj).intValue(), ((Double) obj2).doubleValue(), ((Double) obj3).doubleValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            Function3 function3 = (Function3) objRememberedValue4;
            boolean zChangedInstance4 = composerStartRestartGroup.changedInstance(this);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance4 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function2() { // from class: com.oplus.aiunit.vision.c3e
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PaceSwimCard.Y(this.i, ((Integer) obj).intValue(), ((Double) obj2).doubleValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            composer2 = composerStartRestartGroup;
            SportCardComposeKt.j0(false, iM2113toArgb8_81llA, drawable, false, 100, unit, fU, fI, mutableList, null, null, function1, function12, function2, function3, (Function2) objRememberedValue5, composer2, 27648, 0, 1537);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.d3e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PaceSwimCard.Z(this.i, str, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit V(PaceSwimCard paceSwimCard, HealthLineChart it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SportCardComposeKt.B0(it, Float.valueOf(paceSwimCard.mTrackMetaData.getAvgPace() * (-1.0f)));
        return Unit.INSTANCE;
    }

    public static final float[] W(PaceSwimCard paceSwimCard, float f, float f2) {
        float f3 = 60;
        return new float[]{paceSwimCard.f0((((int) Math.floor(f / f3)) - 1) * 60.0f), paceSwimCard.f0((((int) Math.ceil(f2 / f3)) + 1) * 60.0f)};
    }

    public static final String X(String str, int i, double d, double d2) {
        int i2 = (int) ((d * d2) / 60000);
        if (i != 0) {
            return String.valueOf(i2);
        }
        return i2 + str;
    }

    public static final String Y(PaceSwimCard paceSwimCard, int i, double d) {
        return paceSwimCard.h0((int) ((-1) * d));
    }

    public static final Unit Z(PaceSwimCard paceSwimCard, String str, int i, Composer composer, int i2) {
        paceSwimCard.U(str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    private final void a0(String str, String str2, Composer composer, final int i) {
        int i2;
        final String str3;
        final String str4;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1906037643);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(str2) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            str3 = str;
            str4 = str2;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1906037643, i3, -1, "com.heytap.sports.record.details.cards.PaceSwimCard.StatisticsItem (PaceSwimCard.kt:169)");
            }
            Modifier modifierWrapContentHeight$default = SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, 3, null);
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierWrapContentHeight$default);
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
            SportCardComposeKt.O(rowScopeInstance, StringResources_androidKt.stringResource(R$string.sports_swim_avg_pace, composerStartRestartGroup, 0), str, "", null, composerStartRestartGroup, 3078 | ((i3 << 6) & 896), 8);
            str3 = str;
            str4 = str2;
            SportCardComposeKt.O(rowScopeInstance, StringResources_androidKt.stringResource(R$string.sports_swim_best_pace, composerStartRestartGroup, 0), str4, "", null, composerStartRestartGroup, 3078 | ((i3 << 3) & 896), 8);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.j3e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PaceSwimCard.b0(this.i, str3, str4, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit b0(PaceSwimCard paceSwimCard, String str, String str2, int i, Composer composer, int i2) {
        paceSwimCard.a0(str, str2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float f0(float value) {
        if (fwk.L()) {
            int i = ((int) value) * (-1);
            if (i > 540) {
                return -540.0f;
            }
            if (i < 35) {
                return -35.0f;
            }
        } else {
            int i2 = ((int) value) * (-1);
            if (i2 > 600) {
                return -600.0f;
            }
            if (i2 < 40) {
                return -40.0f;
            }
        }
        return value;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit g0(PaceSwimCard paceSwimCard, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1358651092, i, -1, "com.heytap.sports.record.details.cards.PaceSwimCard.initCompose.<anonymous> (PaceSwimCard.kt:104)");
            }
            paceSwimCard.Q(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private final String h0(int pace) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.getDefault(), "%d'%02d\"", Arrays.copyOf(new Object[]{Integer.valueOf(pace / 60), Integer.valueOf(pace % 60)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static final Unit i0(final PaceSwimCard paceSwimCard, LifecycleOwner lifecycleOwner, OneTimeSport oneTimeSport) {
        LiveData<List<TimeStampedData>> liveDataT;
        if (oneTimeSport == null) {
            return Unit.INSTANCE;
        }
        paceSwimCard.oneTimeSport = oneTimeSport;
        SportMetaData sportMetaData = (SportMetaData) nk8.a(oneTimeSport.getMetaData(), SportMetaData.class);
        if (sportMetaData != null) {
            paceSwimCard.mTrackMetaData = sportMetaData;
            if (sportMetaData.getTotalTime() > 0) {
                paceSwimCard.duration = sportMetaData.getTotalTime();
            }
        } else {
            f2b.g("PaceSwimCard", "no metaData");
        }
        RunExtra runExtra = (RunExtra) nk8.a(paceSwimCard.mTrackMetaData.getRunExtra(), RunExtra.class);
        if (runExtra != null) {
            paceSwimCard.runExtra = runExtra;
        }
        SportChartDataViewModel viewModel = paceSwimCard.getViewModel();
        if (viewModel != null && (liveDataT = viewModel.T()) != null) {
            liveDataT.observe(lifecycleOwner, new n3e(new Function1() { // from class: com.oplus.aiunit.vision.f3e
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PaceSwimCard.j0(this.i, (List) obj);
                }
            }));
        }
        return Unit.INSTANCE;
    }

    public static final Unit j0(PaceSwimCard paceSwimCard, List list) {
        BuildersKt__Builders_commonKt.launch$default(paceSwimCard.r(), null, null, new PaceSwimCard$renderView$1$1$3$1(list, paceSwimCard, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k0() {
        List<com.heytap.health.base.view.recyclercard.a> arrayList;
        Context mContext = getMContext();
        if (mContext != null) {
            i2l.Companion companion = i2l.INSTANCE;
            String clientDataId = this.oneTimeSport.getClientDataId();
            Context mContext2 = getMContext();
            Intrinsics.checkNotNull(mContext2, "null cannot be cast to non-null type com.heytap.sports.record.details.RecordDetailsActivity");
            RecyclerCardController cardController = ((RecordDetailsActivity) mContext2).getCardController();
            if (cardController == null || (arrayList = cardController.k()) == null) {
                arrayList = new ArrayList<>();
            }
            companion.b(mContext, clientDataId, RecordCombinedLineChart.KEY_100M_PACE, arrayList);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.heytap.sports.record.details.cards.e0, com.heytap.health.base.view.recyclercard.a
    public void k(@Nullable Context context, @Nullable View cardView) {
        SportRecordViewModel mSportRecordViewModel;
        MutableLiveData<OneTimeSport> mutableLiveDataP;
        super.k(context, cardView);
        final LifecycleOwner lifecycleOwner = (LifecycleOwner) context;
        if (lifecycleOwner == null || (mSportRecordViewModel = getMSportRecordViewModel()) == null || (mutableLiveDataP = mSportRecordViewModel.P()) == null) {
            return;
        }
        mutableLiveDataP.observe(lifecycleOwner, new n3e(new Function1() { // from class: com.oplus.aiunit.vision.b3e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PaceSwimCard.i0(this.i, lifecycleOwner, (OneTimeSport) obj);
            }
        }));
    }

    @Override // com.heytap.sports.record.details.cards.e0
    @NotNull
    public List<ChartUiKey> q() {
        return CollectionsKt.listOf(ChartUiKey.DILUTION_SWIM_PACE);
    }

    @Override // com.heytap.sports.record.details.cards.e0
    @NotNull
    public List<DataType> w() {
        String strJ = w0h.j(R$string.sports_swim_best_pace);
        String strG = yyk.g(this.mTrackMetaData.getBestPace());
        Intrinsics.checkNotNullExpressionValue(strG, "formatSwimPace(...)");
        return CollectionsKt.listOf(new DataType(strJ, false, false, "", strG, 6, null));
    }

    @Override // com.heytap.sports.record.details.cards.e0
    public void z(@NotNull ComposeView composeView) {
        Intrinsics.checkNotNullParameter(composeView, "<this>");
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(1358651092, true, new Function2() { // from class: com.oplus.aiunit.vision.e3e
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return PaceSwimCard.g0(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
    }
}
