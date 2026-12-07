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
import com.heytap.sports.record.details.cards.StrokeSpeedDetails2Card;
import com.heytap.sports.record.details.vm.SportChartDataViewModel;
import com.heytap.sports.record.details.vm.SportRecordViewModel;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.i2l;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.xql;
import com.oplus.aiunit.vision.xyk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J#\u0010\u0015\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0017H\u0016¢\u0006\u0004\b\u001c\u0010\u001aJ\u0013\u0010\u001e\u001a\u00020\u0004*\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u0007H\u0003¢\u0006\u0004\b!\u0010\"R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R \u00102\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002000\u00170/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u00101¨\u00063"}, d2 = {"Lcom/heytap/sports/record/details/cards/StrokeSpeedDetails2Card;", "Lcom/heytap/sports/record/details/cards/e0;", "<init>", "()V", "", "P", "(Landroidx/compose/runtime/Composer;I)V", "", "avgStr", "bestStr", "Y", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "", "value", "d0", "(F)F", "h0", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "k", "(Landroid/content/Context;Landroid/view/View;)V", "", "Lcom/heytap/sports/record/details/adapter/ChartUiKey;", "q", "()Ljava/util/List;", "Lcom/heytap/sporthealth/blib/weiget/share/vb/DataType;", "w", "Landroidx/compose/ui/platform/ComposeView;", "z", "(Landroidx/compose/ui/platform/ComposeView;)V", "minuteUnit", "S", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "Lcom/heytap/databaseengine/model/OneTimeSport;", "t", "Lcom/heytap/databaseengine/model/OneTimeSport;", "oneTimeSport", "", "u", "J", "duration", "Lcom/heytap/databaseengine/model/RunExtra;", "v", "Lcom/heytap/databaseengine/model/RunExtra;", "runExtra", "Landroidx/compose/runtime/MutableState;", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "Landroidx/compose/runtime/MutableState;", "chartList", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStrokeSpeedDetails2Card.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StrokeSpeedDetails2Card.kt\ncom/heytap/sports/record/details/cards/StrokeSpeedDetails2Card\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,201:1\n1225#2,6:202\n1225#2,6:249\n1225#2,6:255\n1225#2,6:261\n1225#2,6:267\n1225#2,6:273\n1225#2,6:314\n1225#2,6:325\n1225#2,6:331\n87#3,6:208\n93#3:242\n97#3:247\n78#4,11:214\n91#4:246\n78#4,11:285\n91#4:323\n78#4,11:343\n91#4:375\n456#5,8:225\n464#5,3:239\n467#5,3:243\n456#5,8:296\n464#5,3:310\n467#5,3:320\n456#5,8:354\n464#5,3:368\n467#5,3:372\n3737#6,6:233\n3737#6,6:304\n3737#6,6:362\n77#7:248\n68#8,6:279\n74#8:313\n78#8:324\n74#9,6:337\n80#9:371\n84#9:376\n*S KotlinDebug\n*F\n+ 1 StrokeSpeedDetails2Card.kt\ncom/heytap/sports/record/details/cards/StrokeSpeedDetails2Card\n*L\n100#1:202,6\n161#1:249,6\n162#1:255,6\n163#1:261,6\n169#1:267,6\n174#1:273,6\n111#1:314,6\n121#1:325,6\n123#1:331,6\n132#1:208,6\n132#1:242\n132#1:247\n132#1:214,11\n132#1:246\n106#1:285,11\n106#1:323\n116#1:343,11\n116#1:375\n132#1:225,8\n132#1:239,3\n132#1:243,3\n106#1:296,8\n106#1:310,3\n106#1:320,3\n116#1:354,8\n116#1:368,3\n116#1:372,3\n132#1:233,6\n106#1:304,6\n116#1:362,6\n152#1:248\n106#1:279,6\n106#1:313\n106#1:324\n116#1:337,6\n116#1:371\n116#1:376\n*E\n"})
/* loaded from: classes7.dex */
public final class StrokeSpeedDetails2Card extends e0 {

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public OneTimeSport oneTimeSport = new OneTimeSport();

    /* renamed from: u, reason: from kotlin metadata */
    public long duration = 120000;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public RunExtra runExtra = new RunExtra(0, 0, 0, 0, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0, null, 0, 0, 0, 0, 0, 0, null, null, null, null, 0, 0, 0.0f, 0, 0, 0, 0, null, 0, 0, null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0.0f, null, 0, 0, 0, 0, 0, 0, 0, null, null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, 0, 0, 0, null, null, null, null, null, null, null, -1, -1, -1, -1, -1, 8388607, null);

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final MutableState<List<TimeStampedData>> chartList = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    private final void P(Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(33485828);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(33485828, i2, -1, "com.heytap.sports.record.details.cards.StrokeSpeedDetails2Card.ComposeContent (StrokeSpeedDetails2Card.kt:98)");
            }
            if (composerStartRestartGroup.rememberedValue() == Composer.INSTANCE.getEmpty()) {
                composerStartRestartGroup.updateRememberedValue(this.chartList);
            }
            boolean zIsEmpty = this.chartList.getValue().isEmpty();
            final String strH = c3d.h(this.runExtra.getAvgStrokeSpeed());
            final String strH2 = c3d.h(this.runExtra.getBestStrokeSpeed());
            if (zIsEmpty) {
                composerStartRestartGroup.startReplaceGroup(1139875646);
            } else {
                composerStartRestartGroup.startReplaceGroup(1144199712);
                SportCardComposeKt.X(ComposableLambdaKt.rememberComposableLambda(-1940442664, true, new Function3() { // from class: com.oplus.aiunit.vision.pql
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return StrokeSpeedDetails2Card.Q(this.i, strH, strH2, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.qql
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return StrokeSpeedDetails2Card.R(this.i, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit Q(StrokeSpeedDetails2Card strokeSpeedDetails2Card, String str, String str2, ColumnScope LayoutCardRoot, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(LayoutCardRoot, "$this$LayoutCardRoot");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1940442664, i, -1, "com.heytap.sports.record.details.cards.StrokeSpeedDetails2Card.ComposeContent.<anonymous> (StrokeSpeedDetails2Card.kt:105)");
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
            boolean zChangedInstance = composer.changedInstance(strokeSpeedDetails2Card);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new StrokeSpeedDetails2Card$ComposeContent$2$1$1$1(strokeSpeedDetails2Card);
                composer.updateRememberedValue(objRememberedValue);
            }
            SportCardComposeKt.y0((Function0) objRememberedValue, composer, 0);
            SportCardComposeKt.h0(R$string.sports_record_swim_stroke_speed_card_title, null, composer, 0, 2);
            composer.endReplaceableGroup();
            composer.endNode();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            strokeSpeedDetails2Card.Y(str, str2, composer, 0);
            Modifier modifierWrapContentHeight$default2 = SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), null, false, 3, null);
            boolean zChangedInstance2 = composer.changedInstance(strokeSpeedDetails2Card);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new StrokeSpeedDetails2Card$ComposeContent$2$2$1(strokeSpeedDetails2Card);
                composer.updateRememberedValue(objRememberedValue2);
            }
            KFunction kFunction = (KFunction) objRememberedValue2;
            Object objRememberedValue3 = composer.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = InteractionSourceKt.MutableInteractionSource();
                composer.updateRememberedValue(objRememberedValue3);
            }
            Modifier modifierM234clickableO2vRcR0$default = ClickableKt.m234clickableO2vRcR0$default(modifierWrapContentHeight$default2, (MutableInteractionSource) objRememberedValue3, null, false, null, null, (Function0) kFunction, 28, null);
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
            strokeSpeedDetails2Card.S(StringResources_androidKt.stringResource(R$string.sports_minute, composer, 0), composer, 0);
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

    public static final Unit R(StrokeSpeedDetails2Card strokeSpeedDetails2Card, int i, Composer composer, int i2) {
        strokeSpeedDetails2Card.P(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit T(StrokeSpeedDetails2Card strokeSpeedDetails2Card, HealthLineChart it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SportCardComposeKt.B0(it, Float.valueOf(strokeSpeedDetails2Card.runExtra.getAvgStrokeSpeed()));
        return Unit.INSTANCE;
    }

    public static final float[] U(float f, float f2) {
        float f3 = 10;
        float f4 = ((int) (f / f3)) * 10.0f;
        if (((int) f2) % 10 != 0) {
            f2 = ((float) Math.ceil(f2 / f3)) * 10.0f;
        }
        return new float[]{f4, f2};
    }

    public static final String V(String str, int i, double d, double d2) {
        int i2 = (int) ((d * d2) / 60000);
        if (i != 0) {
            return c3d.h(i2);
        }
        return c3d.h(i2) + str;
    }

    public static final String W(int i, double d) {
        int i2 = (int) d;
        if (i2 == d) {
            return c3d.h(i2);
        }
        double d2 = 10;
        String str = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(Math.floor(d * d2) / d2)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static final Unit X(StrokeSpeedDetails2Card strokeSpeedDetails2Card, String str, int i, Composer composer, int i2) {
        strokeSpeedDetails2Card.S(str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    private final void Y(String str, String str2, Composer composer, final int i) {
        int i2;
        final String str3;
        final String str4;
        Composer composerStartRestartGroup = composer.startRestartGroup(-150626791);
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
                ComposerKt.traceEventStart(-150626791, i3, -1, "com.heytap.sports.record.details.cards.StrokeSpeedDetails2Card.StatisticsItem (StrokeSpeedDetails2Card.kt:131)");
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
            SportCardComposeKt.O(rowScopeInstance, StringResources_androidKt.stringResource(R$string.sports_swim_stroke_speed_card_avg, composerStartRestartGroup, 0), str, "", null, composerStartRestartGroup, 3078 | ((i3 << 6) & 896), 8);
            str3 = str;
            str4 = str2;
            SportCardComposeKt.O(rowScopeInstance, StringResources_androidKt.stringResource(R$string.sports_swim_stroke_speed_card_best, composerStartRestartGroup, 0), str4, "", null, composerStartRestartGroup, 3078 | ((i3 << 3) & 896), 8);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.nql
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return StrokeSpeedDetails2Card.Z(this.i, str3, str4, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit Z(StrokeSpeedDetails2Card strokeSpeedDetails2Card, String str, String str2, int i, Composer composer, int i2) {
        strokeSpeedDetails2Card.Y(str, str2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float d0(float value) {
        if (value > 200.0f) {
            return 200.0f;
        }
        if (value < 0.0f) {
            return 0.0f;
        }
        return value;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit e0(StrokeSpeedDetails2Card strokeSpeedDetails2Card, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-692900040, i, -1, "com.heytap.sports.record.details.cards.StrokeSpeedDetails2Card.initCompose.<anonymous> (StrokeSpeedDetails2Card.kt:95)");
            }
            strokeSpeedDetails2Card.P(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit f0(final StrokeSpeedDetails2Card strokeSpeedDetails2Card, LifecycleOwner lifecycleOwner, OneTimeSport oneTimeSport) {
        LiveData<List<TimeStampedData>> liveDataG0;
        if (oneTimeSport == null) {
            return Unit.INSTANCE;
        }
        strokeSpeedDetails2Card.oneTimeSport = oneTimeSport;
        SportMetaData sportMetaData = (SportMetaData) nk8.a(oneTimeSport.getMetaData(), SportMetaData.class);
        if (sportMetaData != null) {
            RunExtra runExtra = (RunExtra) nk8.a(sportMetaData.getRunExtra(), RunExtra.class);
            if (runExtra != null) {
                strokeSpeedDetails2Card.runExtra = runExtra;
            }
            if (sportMetaData.getTotalTime() > 0) {
                strokeSpeedDetails2Card.duration = sportMetaData.getTotalTime();
            }
        } else {
            f2b.g("StrokeSpeedDetails2Card", "no metaData");
        }
        SportChartDataViewModel viewModel = strokeSpeedDetails2Card.getViewModel();
        if (viewModel != null && (liveDataG0 = viewModel.g0()) != null) {
            liveDataG0.observe(lifecycleOwner, new xql(new Function1() { // from class: com.oplus.aiunit.vision.rql
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return StrokeSpeedDetails2Card.g0(this.i, (List) obj);
                }
            }));
        }
        return Unit.INSTANCE;
    }

    public static final Unit g0(StrokeSpeedDetails2Card strokeSpeedDetails2Card, List list) {
        f2b.o("StrokeSpeedDetails2Card", "chart-list:" + (list != null ? Integer.valueOf(list.size()) : null));
        BuildersKt__Builders_commonKt.launch$default(strokeSpeedDetails2Card.r(), null, null, new StrokeSpeedDetails2Card$renderView$1$1$2$1(list, strokeSpeedDetails2Card, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h0() {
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
            companion.b(mContext, clientDataId, RecordCombinedLineChart.KEY_STROKE_FREQ, arrayList);
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void S(final String str, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1636018706);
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
                ComposerKt.traceEventStart(-1636018706, i2, -1, "com.heytap.sports.record.details.cards.StrokeSpeedDetails2Card.LineChart (StrokeSpeedDetails2Card.kt:141)");
            }
            List<? extends TimeStampedData> mutableList = CollectionsKt.toMutableList((Collection) this.chartList.getValue());
            long timestamp = (mutableList.isEmpty() || ((TimeStampedData) CollectionsKt.last((List) mutableList)).getTimestamp() <= this.duration) ? this.duration : ((TimeStampedData) CollectionsKt.last((List) mutableList)).getTimestamp();
            int iM2113toArgb8_81llA = ColorKt.m2113toArgb8_81llA(ColorResources_androidKt.colorResource(R$color.sports_health_charts_stroke_speed2, composerStartRestartGroup, 0));
            Drawable drawable = AppCompatResources.getDrawable((Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext()), R$drawable.sports_health_charts_stroke_speed2_fill);
            Intrinsics.checkNotNull(drawable);
            float unit = timestamp / ((float) TimeUnit.SECOND.getUnit());
            SportChartDataUtils sportChartDataUtils = SportChartDataUtils.a;
            float fU = sportChartDataUtils.u(timestamp) * 60.0f;
            float fI = sportChartDataUtils.i(mutableList);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(this);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new StrokeSpeedDetails2Card$LineChart$1$1(this);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function1 function1 = (Function1) objRememberedValue;
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(this);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.sql
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return StrokeSpeedDetails2Card.T(this.i, (HealthLineChart) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            Function1 function12 = (Function1) objRememberedValue2;
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            if (objRememberedValue3 == companion.getEmpty()) {
                objRememberedValue3 = new Function2() { // from class: com.oplus.aiunit.vision.tql
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return StrokeSpeedDetails2Card.U(((Float) obj).floatValue(), ((Float) obj2).floatValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            Function2 function2 = (Function2) objRememberedValue3;
            boolean z = (i2 & 14) == 4;
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue4 == companion.getEmpty()) {
                objRememberedValue4 = new Function3() { // from class: com.oplus.aiunit.vision.uql
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return StrokeSpeedDetails2Card.V(str, ((Integer) obj).intValue(), ((Double) obj2).doubleValue(), ((Double) obj3).doubleValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            Function3 function3 = (Function3) objRememberedValue4;
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == companion.getEmpty()) {
                objRememberedValue5 = new Function2() { // from class: com.oplus.aiunit.vision.vql
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return StrokeSpeedDetails2Card.W(((Integer) obj).intValue(), ((Double) obj2).doubleValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            composer2 = composerStartRestartGroup;
            SportCardComposeKt.j0(false, iM2113toArgb8_81llA, drawable, false, 100, unit, fU, fI, mutableList, null, null, function1, function12, function2, function3, (Function2) objRememberedValue5, composer2, 27648, 199680, 1537);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.wql
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return StrokeSpeedDetails2Card.X(this.i, str, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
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
        mutableLiveDataP.observe(lifecycleOwner, new xql(new Function1() { // from class: com.oplus.aiunit.vision.mql
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StrokeSpeedDetails2Card.f0(this.i, lifecycleOwner, (OneTimeSport) obj);
            }
        }));
    }

    @Override // com.heytap.sports.record.details.cards.e0
    @NotNull
    public List<ChartUiKey> q() {
        return CollectionsKt.listOf(ChartUiKey.DILUTION_STROKE_SPEED);
    }

    @Override // com.heytap.sports.record.details.cards.e0
    @NotNull
    public List<DataType> w() {
        String strJ = w0h.j(R$string.sports_swim_stroke_speed_card_best);
        String strF = xyk.f(this.runExtra.getBestStrokeSpeed());
        Intrinsics.checkNotNullExpressionValue(strF, "transformSpeed(...)");
        return CollectionsKt.listOf(new DataType(strJ, false, false, "", strF, 6, null));
    }

    @Override // com.heytap.sports.record.details.cards.e0
    public void z(@NotNull ComposeView composeView) {
        Intrinsics.checkNotNullParameter(composeView, "<this>");
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-692900040, true, new Function2() { // from class: com.oplus.aiunit.vision.oql
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return StrokeSpeedDetails2Card.e0(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
    }
}
