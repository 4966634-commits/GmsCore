package com.heytap.sports.record.details.cards;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Pair;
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
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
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
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.alibaba.android.arouter.facade.Postcard;
import com.github.mikephil.charting.model.GradientColor;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.RunExtra;
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.healtharchives.DBIndicatorStat;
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
import com.heytap.sports.record.details.cards.HeartRateCard;
import com.heytap.sports.record.details.vm.SportChartDataViewModel;
import com.heytap.sports.record.details.vm.SportRecordViewModel;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.i2l;
import com.oplus.aiunit.vision.ib9;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.wyk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 32\u00020\u0001:\u0001LB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0010\u0010\u0006J\u000f\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u0017\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015JA\u0010\u001c\u001a,\u0012 \u0012\u001e\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u00120\u0012\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u00120\u00120\u0019\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ[\u0010$\u001a*\u0012 \u0012\u001e\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u00120\u0012\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u00120\u00120\u0019\u0012\u0004\u0012\u00020\u001b0#2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u001e2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b$\u0010%J#\u0010*\u001a\u00020\u00042\b\u0010'\u001a\u0004\u0018\u00010&2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b*\u0010+J\u0015\u0010.\u001a\b\u0012\u0004\u0012\u00020-0,H\u0016¢\u0006\u0004\b.\u0010/J\u0015\u00101\u001a\b\u0012\u0004\u0012\u0002000,H\u0016¢\u0006\u0004\b1\u0010/J\u0013\u00103\u001a\u00020\u0004*\u000202H\u0016¢\u0006\u0004\b3\u00104R\u0016\u00108\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010<\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010@\u001a\u00020=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010C\u001a\u00020A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010BR\u0016\u0010F\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER \u0010K\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020H0,0G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010J¨\u0006M"}, d2 = {"Lcom/heytap/sports/record/details/cards/HeartRateCard;", "Lcom/heytap/sports/record/details/cards/e0;", "<init>", "()V", "", "R", "(Landroidx/compose/runtime/Composer;I)V", "", "avgHr", "highestHr", DBIndicatorStat.UNIT, "d0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "minuteUnit", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "b0", "r0", "", "value", "k0", "(F)F", "", "isFill", "", "Landroid/util/Pair;", "kotlin.jvm.PlatformType", "Lcom/github/mikephil/charting/model/GradientColor;", "n0", "(Z)Ljava/util/Map;", "", "bottom", "top", "bottomColor", "topColor", "Lkotlin/Pair;", "l0", "(IIILjava/lang/Integer;)Lkotlin/Pair;", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "k", "(Landroid/content/Context;Landroid/view/View;)V", "", "Lcom/heytap/sporthealth/blib/weiget/share/vb/DataType;", "w", "()Ljava/util/List;", "Lcom/heytap/sports/record/details/adapter/ChartUiKey;", "q", "Landroidx/compose/ui/platform/ComposeView;", "z", "(Landroidx/compose/ui/platform/ComposeView;)V", "Lcom/heytap/databaseengine/model/OneTimeSport;", "t", "Lcom/heytap/databaseengine/model/OneTimeSport;", "oneTimeSport", "Lcom/heytap/databaseengine/model/SportMetaData;", "u", "Lcom/heytap/databaseengine/model/SportMetaData;", "metaData", "", "v", "J", "duration", "Lcom/heytap/databaseengine/model/RunExtra;", "Lcom/heytap/databaseengine/model/RunExtra;", "runExtra", "x", UserInfo.SEX_FEMALE, "maxHr", "Landroidx/compose/runtime/MutableState;", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "y", "Landroidx/compose/runtime/MutableState;", "chartList", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHeartRateCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeartRateCard.kt\ncom/heytap/sports/record/details/cards/HeartRateCard\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 10 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 11 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,425:1\n1225#2,6:426\n1225#2,6:473\n1225#2,6:479\n1225#2,6:485\n1225#2,6:491\n1225#2,6:497\n1225#2,6:583\n1225#2,6:589\n1225#2,6:600\n1225#2,6:606\n87#3,6:432\n93#3:466\n97#3:471\n87#3,6:505\n93#3:539\n97#3:545\n78#4,11:438\n91#4:470\n78#4,11:511\n91#4:544\n78#4,11:554\n91#4:598\n78#4,11:618\n91#4:650\n456#5,8:449\n464#5,3:463\n467#5,3:467\n456#5,8:522\n464#5,3:536\n467#5,3:541\n456#5,8:565\n464#5,3:579\n467#5,3:595\n456#5,8:629\n464#5,3:643\n467#5,3:647\n3737#6,6:457\n3737#6,6:530\n3737#6,6:573\n3737#6,6:637\n77#7:472\n154#8:503\n154#8:504\n154#8:540\n154#8:546\n154#8:652\n1#9:547\n68#10,6:548\n74#10:582\n78#10:599\n74#11,6:612\n80#11:646\n84#11:651\n*S KotlinDebug\n*F\n+ 1 HeartRateCard.kt\ncom/heytap/sports/record/details/cards/HeartRateCard\n*L\n134#1:426,6\n238#1:473,6\n239#1:479,6\n240#1:485,6\n248#1:491,6\n253#1:497,6\n147#1:583,6\n148#1:589,6\n181#1:600,6\n183#1:606,6\n199#1:432,6\n199#1:466\n199#1:471\n279#1:505,6\n279#1:539\n279#1:545\n199#1:438,11\n199#1:470\n279#1:511,11\n279#1:544\n142#1:554,11\n142#1:598\n177#1:618,11\n177#1:650\n199#1:449,8\n199#1:463,3\n199#1:467,3\n279#1:522,8\n279#1:536,3\n279#1:541,3\n142#1:565,8\n142#1:579,3\n142#1:595,3\n177#1:629,8\n177#1:643,3\n177#1:647,3\n199#1:457,6\n279#1:530,6\n142#1:573,6\n177#1:637,6\n227#1:472\n276#1:503\n282#1:504\n293#1:540\n336#1:546\n191#1:652\n142#1:548,6\n142#1:582\n142#1:599\n177#1:612,6\n177#1:646\n177#1:651\n*E\n"})
/* loaded from: classes7.dex */
public final class HeartRateCard extends e0 {

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public OneTimeSport oneTimeSport = new OneTimeSport();

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public SportMetaData metaData = new SportMetaData();

    /* renamed from: v, reason: from kotlin metadata */
    public long duration = 120000;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public RunExtra runExtra = new RunExtra(0, 0, 0, 0, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0, null, 0, 0, 0, 0, 0, 0, null, null, null, null, 0, 0, 0.0f, 0, 0, 0, 0, null, 0, 0, null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0.0f, null, 0, 0, 0, 0, 0, 0, 0, null, null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, 0, 0, 0, null, null, null, null, null, null, null, -1, -1, -1, -1, -1, 8388607, null);

    /* renamed from: x, reason: from kotlin metadata */
    public float maxHr = 40.0f;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final MutableState<List<TimeStampedData>> chartList = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new ArrayList(), null, 2, null);
    public static final int A = 8;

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
    private final void R(Composer composer, final int i) {
        int i2;
        Integer fatMode;
        final HeartRateCard heartRateCard;
        Composer composerStartRestartGroup = composer.startRestartGroup(484982262);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            heartRateCard = this;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(484982262, i2, -1, "com.heytap.sports.record.details.cards.HeartRateCard.ComposeContent (HeartRateCard.kt:132)");
            }
            if (composerStartRestartGroup.rememberedValue() == Composer.INSTANCE.getEmpty()) {
                composerStartRestartGroup.updateRememberedValue(this.chartList);
            }
            final String strStringResource = StringResources_androidKt.stringResource(R$string.sports_running_avg_hr_unit, composerStartRestartGroup, 0);
            final String strH = c3d.h((int) k0(this.metaData.getAvgHeartRate()));
            final String strH2 = c3d.h((int) k0(this.maxHr));
            boolean zIsEmpty = this.chartList.getValue().isEmpty();
            final boolean z = !zIsEmpty;
            List<Integer> hrZone = this.runExtra.getHrZone();
            final boolean z2 = !(hrZone == null || hrZone.isEmpty()) || ((fatMode = this.runExtra.getFatMode()) != null && fatMode.intValue() == 1);
            if (!zIsEmpty || z2) {
                composerStartRestartGroup.startReplaceGroup(-162857725);
                heartRateCard = this;
                SportCardComposeKt.X(ComposableLambdaKt.rememberComposableLambda(1193455050, true, new Function3() { // from class: com.oplus.aiunit.vision.p29
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return HeartRateCard.S(z, heartRateCard, strH, strH2, strStringResource, z2, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 6);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-168985588);
                composerStartRestartGroup.endReplaceGroup();
                heartRateCard = this;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.q29
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HeartRateCard.U(this.i, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit S(boolean z, final HeartRateCard heartRateCard, String str, String str2, String str3, boolean z2, ColumnScope LayoutCardRoot, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(LayoutCardRoot, "$this$LayoutCardRoot");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1193455050, i, -1, "com.heytap.sports.record.details.cards.HeartRateCard.ComposeContent.<anonymous> (HeartRateCard.kt:141)");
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
            if (z) {
                composer.startReplaceGroup(-524578832);
                boolean zChangedInstance = composer.changedInstance(heartRateCard);
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new HeartRateCard$ComposeContent$2$1$1$1(heartRateCard);
                    composer.updateRememberedValue(objRememberedValue);
                }
                SportCardComposeKt.y0((Function0) objRememberedValue, composer, 0);
            } else {
                composer.startReplaceGroup(911653970);
            }
            composer.endReplaceGroup();
            int i2 = R$string.sports_heart_rate_cart_title;
            boolean zChangedInstance2 = composer.changedInstance(heartRateCard);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.s29
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return HeartRateCard.T(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            SportCardComposeKt.h0(i2, (Function0) objRememberedValue2, composer, 0, 0);
            composer.endReplaceableGroup();
            composer.endNode();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            if (z) {
                composer.startReplaceGroup(481748523);
                heartRateCard.d0(str, str2, str3, composer, 0);
                Modifier modifierWrapContentHeight$default2 = SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), null, false, 3, null);
                boolean zChangedInstance3 = composer.changedInstance(heartRateCard);
                Object objRememberedValue3 = composer.rememberedValue();
                if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new HeartRateCard$ComposeContent$2$2$1(heartRateCard);
                    composer.updateRememberedValue(objRememberedValue3);
                }
                KFunction kFunction = (KFunction) objRememberedValue3;
                Object objRememberedValue4 = composer.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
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
                heartRateCard.V(StringResources_androidKt.stringResource(R$string.sports_minute, composer, 0), composer, 0);
                composer.endReplaceableGroup();
                composer.endNode();
                composer.endReplaceableGroup();
                composer.endReplaceableGroup();
            } else {
                composer.startReplaceGroup(474037304);
            }
            composer.endReplaceGroup();
            if (z2) {
                composer.startReplaceGroup(482374723);
                BoxKt.Box(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(8)), composer, 6);
                heartRateCard.b0(composer, 0);
            } else {
                composer.startReplaceGroup(474037304);
            }
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit T(HeartRateCard heartRateCard) {
        pqc.a().a("moduleid", 12).c("position1", 1);
        Postcard postcardWithInt = u1.c().a("/sports/RecordDetailInstructionActivity").withInt("sportMode", heartRateCard.oneTimeSport.getSportMode()).withString("type", "heart_rate").withInt("interval_hr_version", heartRateCard.runExtra.getHrSectionType());
        Integer fatMode = heartRateCard.runExtra.getFatMode();
        postcardWithInt.withInt("heart_rate_fat_mode", fatMode != null ? fatMode.intValue() : 0).navigation();
        return Unit.INSTANCE;
    }

    public static final Unit U(HeartRateCard heartRateCard, int i, Composer composer, int i2) {
        heartRateCard.R(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    private final void V(final String str, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-218020566);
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
                ComposerKt.traceEventStart(-218020566, i2, -1, "com.heytap.sports.record.details.cards.HeartRateCard.HeartRateLineChart (HeartRateCard.kt:216)");
            }
            List<? extends TimeStampedData> mutableList = CollectionsKt.toMutableList((Collection) this.chartList.getValue());
            long timestamp = (mutableList.isEmpty() || ((TimeStampedData) CollectionsKt.last((List) mutableList)).getTimestamp() <= this.duration) ? this.duration : ((TimeStampedData) CollectionsKt.last((List) mutableList)).getTimestamp();
            int iM2113toArgb8_81llA = ColorKt.m2113toArgb8_81llA(ColorResources_androidKt.colorResource(R$color.sports_health_charts_red, composerStartRestartGroup, 0));
            Drawable drawable = AppCompatResources.getDrawable((Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext()), R$drawable.sports_health_charts_orange_fill);
            Intrinsics.checkNotNull(drawable);
            float unit = timestamp / ((float) TimeUnit.SECOND.getUnit());
            SportChartDataUtils sportChartDataUtils = SportChartDataUtils.a;
            float fU = sportChartDataUtils.u(timestamp) * 60.0f;
            float fI = sportChartDataUtils.i(mutableList);
            Map<Pair<Float, Float>, GradientColor> mapN0 = n0(false);
            Map<Pair<Float, Float>, GradientColor> mapN02 = n0(true);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(this);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new HeartRateCard$HeartRateLineChart$1$1(this);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function1 function1 = (Function1) objRememberedValue;
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(this);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.v29
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HeartRateCard.W(this.i, (HealthLineChart) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            Function1 function12 = (Function1) objRememberedValue2;
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            if (objRememberedValue3 == companion.getEmpty()) {
                objRememberedValue3 = new Function2() { // from class: com.oplus.aiunit.vision.w29
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return HeartRateCard.X(((Float) obj).floatValue(), ((Float) obj2).floatValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            Function2 function2 = (Function2) objRememberedValue3;
            boolean z = (i2 & 14) == 4;
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue4 == companion.getEmpty()) {
                objRememberedValue4 = new Function3() { // from class: com.oplus.aiunit.vision.l29
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return HeartRateCard.Y(str, ((Integer) obj).intValue(), ((Double) obj2).doubleValue(), ((Double) obj3).doubleValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            Function3 function3 = (Function3) objRememberedValue4;
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == companion.getEmpty()) {
                objRememberedValue5 = new Function2() { // from class: com.oplus.aiunit.vision.m29
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return HeartRateCard.Z(((Integer) obj).intValue(), ((Double) obj2).doubleValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            composer2 = composerStartRestartGroup;
            SportCardComposeKt.j0(false, iM2113toArgb8_81llA, drawable, false, 100, unit, fU, fI, mutableList, mapN0, mapN02, function1, function12, function2, function3, (Function2) objRememberedValue5, composer2, 27648, 199680, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.n29
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HeartRateCard.a0(this.i, str, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit W(HeartRateCard heartRateCard, HealthLineChart it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SportCardComposeKt.B0(it, Float.valueOf(heartRateCard.metaData.getAvgHeartRate()));
        return Unit.INSTANCE;
    }

    public static final float[] X(float f, float f2) {
        float f3 = 200.0f;
        if (f2 > 200.0f) {
            f3 = 220.0f;
        } else if (f2 <= 160.0f) {
            f3 = 100.0f;
            if (f2 > 100.0f) {
                f3 = 160.0f;
            }
        }
        return new float[]{40.0f, f3};
    }

    public static final String Y(String str, int i, double d, double d2) {
        int i2 = (int) ((d * d2) / 60000);
        if (i != 0) {
            return String.valueOf(i2);
        }
        return i2 + str;
    }

    public static final String Z(int i, double d) {
        return c3d.h((int) d);
    }

    public static final Unit a0(HeartRateCard heartRateCard, String str, int i, Composer composer, int i2) {
        heartRateCard.V(str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit c0(HeartRateCard heartRateCard, int i, Composer composer, int i2) {
        heartRateCard.b0(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit e0(HeartRateCard heartRateCard, String str, String str2, String str3, int i, Composer composer, int i2) {
        heartRateCard.d0(str, str2, str3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float k0(float value) {
        return Math.min(Math.max(value, 40.0f), 220.0f);
    }

    public static /* synthetic */ kotlin.Pair m0(HeartRateCard heartRateCard, int i, int i2, int i3, Integer num, int i4, Object obj) {
        if ((i4 & 8) != 0) {
            num = null;
        }
        return heartRateCard.l0(i, i2, i3, num);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit o0(HeartRateCard heartRateCard, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1550116054, i, -1, "com.heytap.sports.record.details.cards.HeartRateCard.initCompose.<anonymous> (HeartRateCard.kt:123)");
            }
            heartRateCard.R(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit p0(final HeartRateCard heartRateCard, LifecycleOwner lifecycleOwner, OneTimeSport oneTimeSport) {
        LiveData<List<TimeStampedData>> liveDataQ;
        if (oneTimeSport == null) {
            return Unit.INSTANCE;
        }
        heartRateCard.oneTimeSport = oneTimeSport;
        SportMetaData sportMetaData = (SportMetaData) nk8.a(oneTimeSport.getMetaData(), SportMetaData.class);
        if (sportMetaData != null) {
            heartRateCard.metaData = sportMetaData;
            if (sportMetaData.getTotalTime() > 0) {
                heartRateCard.duration = sportMetaData.getTotalTime();
            }
        }
        RunExtra runExtra = (RunExtra) nk8.a(heartRateCard.metaData.getRunExtra(), RunExtra.class);
        if (runExtra != null) {
            heartRateCard.runExtra = runExtra;
        }
        SportChartDataViewModel viewModel = heartRateCard.getViewModel();
        if (viewModel != null && (liveDataQ = viewModel.Q()) != null) {
            liveDataQ.observe(lifecycleOwner, new b(new Function1() { // from class: com.oplus.aiunit.vision.r29
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HeartRateCard.q0(this.i, (List) obj);
                }
            }));
        }
        return Unit.INSTANCE;
    }

    public static final Unit q0(HeartRateCard heartRateCard, List list) {
        heartRateCard.s().add(BuildersKt__Builders_commonKt.launch$default(heartRateCard.r(), null, null, new HeartRateCard$renderView$1$1$3$1(list, heartRateCard, null), 3, null));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void b0(Composer composer, final int i) {
        int i2;
        String str;
        final HeartRateCard heartRateCard = this;
        Composer composerStartRestartGroup = composer.startRestartGroup(218043783);
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changedInstance(heartRateCard) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(218043783, i2, -1, "com.heytap.sports.record.details.cards.HeartRateCard.HeartRateZonesBar (HeartRateCard.kt:257)");
            }
            Integer fatMode = heartRateCard.runExtra.getFatMode();
            if (fatMode != null && fatMode.intValue() == 1) {
                composerStartRestartGroup.startReplaceGroup(1751987691);
                SportCardComposeKt.h0(R$string.sports_heart_rate_fat_max_zone_title, null, composerStartRestartGroup, 0, 2);
                ib9 ib9Var = new ib9();
                Long belowBestFatDuration = heartRateCard.runExtra.getBelowBestFatDuration();
                Integer numValueOf = Integer.valueOf(belowBestFatDuration != null ? RangesKt.coerceAtLeast((int) belowBestFatDuration.longValue(), 0) : 0);
                Integer numValueOf2 = Integer.valueOf(RangesKt.coerceAtLeast(heartRateCard.runExtra.getBestFatBurningDuration(), 0));
                Long aboveBestFatDuration = heartRateCard.runExtra.getAboveBestFatDuration();
                List<Integer> listMutableListOf = CollectionsKt.mutableListOf(numValueOf, numValueOf2, Integer.valueOf(aboveBestFatDuration != null ? RangesKt.coerceAtLeast((int) aboveBestFatDuration.longValue(), 0) : 0));
                Integer fatBurningHrmLower = heartRateCard.runExtra.getFatBurningHrmLower();
                List<Integer> listMutableListOf2 = CollectionsKt.mutableListOf(Integer.valueOf(fatBurningHrmLower != null ? fatBurningHrmLower.intValue() : 0), Integer.valueOf(heartRateCard.runExtra.getFatBurningHrmMin()), Integer.valueOf(heartRateCard.runExtra.getFatBurningHrmMax()));
                if (CollectionsKt.sumOfInt(listMutableListOf2) <= 0) {
                    listMutableListOf2 = new ArrayList<>();
                }
                Modifier.Companion companion = Modifier.INSTANCE;
                float f = 16;
                ib9Var.j(listMutableListOf, listMutableListOf2, SizeKt.wrapContentHeight$default(PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f), 0.0f, 8, null), null, false, 3, null), composerStartRestartGroup, 0);
                Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(14), Dp.m4370constructorimpl(f), 0.0f, 8, null);
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                composerStartRestartGroup.startReplaceableGroup(693286680);
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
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
                TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.sports_fat_max, composerStartRestartGroup, 0), (Modifier) null, 0L, TextUnitKt.getSp(14), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(Brush.Companion.m2010linearGradientmHitzGk$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorKt.Color(4294624823L)), Color.m2049boximpl(ColorKt.Color(4294940928L))}), 0L, 0L, 0, 14, (Object) null), 0.0f, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 33554430, (DefaultConstructorMarker) null), composerStartRestartGroup, 199680, 1572864, 65494);
                SpacerKt.Spacer(SizeKt.m608width3ABfNKs(companion, Dp.m4370constructorimpl(4)), composerStartRestartGroup, 6);
                String strStringResource = StringResources_androidKt.stringResource(R$string.sports_fat_max_zone_hr, composerStartRestartGroup, 0);
                FontFamily fontFamilyE = wyk.e(0, 1, null);
                long sp = TextUnitKt.getSp(14);
                int i3 = com.heytap.health.base.R$color.lib_base_black_90alpha;
                TextKt.m1514Text4IGK_g(strStringResource, (Modifier) null, ColorResources_androidKt.colorResource(i3, composerStartRestartGroup, 0), sp, (FontStyle) null, (FontWeight) null, fontFamilyE, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 0, 130994);
                Long fatMaxDuration = this.runExtra.getFatMaxDuration();
                int iLongValue = fatMaxDuration != null ? (int) fatMaxDuration.longValue() : 0;
                if (iLongValue >= 3600) {
                    str = String.format("%02d:%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(iLongValue / 3600), Integer.valueOf((iLongValue % 3600) / 60), Integer.valueOf(iLongValue % 60)}, 3));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                } else {
                    str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(iLongValue / 60), Integer.valueOf(iLongValue % 60)}, 2));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                }
                SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance, companion, 1.0f, false, 2, null), composerStartRestartGroup, 0);
                heartRateCard = this;
                TextKt.m1514Text4IGK_g(str, (Modifier) null, ColorResources_androidKt.colorResource(i3, composerStartRestartGroup, 0), TextUnitKt.getSp(16), (FontStyle) null, (FontWeight) null, wyk.c(0, 1, null), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 0, 130994);
                composerStartRestartGroup = composerStartRestartGroup;
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(1754404358);
                ib9 ib9Var2 = new ib9();
                int sportMode = heartRateCard.oneTimeSport.getSportMode();
                int hrSectionType = heartRateCard.runExtra.getHrSectionType();
                List<Integer> hrZone = heartRateCard.runExtra.getHrZone();
                if (hrZone == null) {
                    hrZone = CollectionsKt.emptyList();
                }
                List<Integer> list = hrZone;
                RunExtra runExtra = heartRateCard.runExtra;
                List<Integer> listListOf = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(runExtra.getWarnUpHrmLower()), Integer.valueOf(runExtra.getWarnUpHrmUpper()), Integer.valueOf(runExtra.getReducingFatHrmUpper()), Integer.valueOf(runExtra.getStaminaHrmUpper()), Integer.valueOf(runExtra.getAerobicHrmUpper())});
                if (CollectionsKt.sumOfInt(listListOf) <= 0) {
                    listListOf = CollectionsKt.emptyList();
                }
                float f2 = 16;
                ib9Var2.g(sportMode, hrSectionType, list, listListOf, 0, true, PaddingKt.m558paddingqDBjuR0$default(SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, 3, null), Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f2), 0.0f, 8, null), false, composerStartRestartGroup, 12779520, 16);
                composerStartRestartGroup = composerStartRestartGroup;
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.u29
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HeartRateCard.c0(this.i, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void d0(final String str, final String str2, final String str3, Composer composer, final int i) {
        int i2;
        String str4;
        Composer composerStartRestartGroup = composer.startRestartGroup(1349464792);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            str4 = str2;
            i2 |= composerStartRestartGroup.changed(str4) ? 32 : 16;
        } else {
            str4 = str2;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changed(str3) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1349464792, i2, -1, "com.heytap.sports.record.details.cards.HeartRateCard.StatisticsItem (HeartRateCard.kt:198)");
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
            int i3 = ((i2 << 6) & 896) | 6;
            int i4 = i2 << 3;
            int i5 = i4 & 7168;
            SportCardComposeKt.O(rowScopeInstance, StringResources_androidKt.stringResource(R$string.sports_running_avg_hr_sub, composerStartRestartGroup, 0), str, str3, null, composerStartRestartGroup, i3 | i5, 8);
            SportCardComposeKt.O(rowScopeInstance, StringResources_androidKt.stringResource(R$string.sports_running_highest_hr, composerStartRestartGroup, 0), str4, str3, null, composerStartRestartGroup, (i4 & 896) | 6 | i5, 8);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.t29
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HeartRateCard.e0(this.i, str, str2, str3, i, (Composer) obj, ((Integer) obj2).intValue());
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
        mutableLiveDataP.observe(lifecycleOwner, new b(new Function1() { // from class: com.oplus.aiunit.vision.o29
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HeartRateCard.p0(this.i, lifecycleOwner, (OneTimeSport) obj);
            }
        }));
    }

    public final kotlin.Pair<Pair<Float, Float>, GradientColor> l0(int bottom, int top, int bottomColor, Integer topColor) {
        return TuplesKt.to(new Pair(Float.valueOf(top), Float.valueOf(bottom)), new GradientColor(topColor != null ? topColor.intValue() : bottomColor, bottomColor));
    }

    public final Map<Pair<Float, Float>, GradientColor> n0(boolean isFill) {
        List listListOf;
        RunExtra runExtra = this.runExtra;
        Integer fatMode = runExtra.getFatMode();
        if (fatMode != null && fatMode.intValue() == 1) {
            Integer fatBurningHrmLower = runExtra.getFatBurningHrmLower();
            listListOf = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(fatBurningHrmLower != null ? fatBurningHrmLower.intValue() : 0), Integer.valueOf(runExtra.getFatBurningHrmMin()), Integer.valueOf(runExtra.getFatBurningHrmMax())});
        } else {
            listListOf = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(runExtra.getWarnUpHrmLower()), Integer.valueOf(runExtra.getWarnUpHrmUpper()), Integer.valueOf(runExtra.getReducingFatHrmUpper()), Integer.valueOf(runExtra.getStaminaHrmUpper()), Integer.valueOf(runExtra.getAerobicHrmUpper())});
        }
        List list = listListOf;
        if (CollectionsKt.sumOfInt(list) <= 0) {
            return null;
        }
        Integer fatMode2 = runExtra.getFatMode();
        if (fatMode2 != null && fatMode2.intValue() == 1) {
            return MapsKt.mapOf(l0(0, ((Number) list.get(1)).intValue(), SportCardComposeKt.D0(4294624823L, isFill ? 0L : 100L), Integer.valueOf(SportCardComposeKt.D0(4294624823L, isFill ? 10L : 100L))), m0(this, ((Number) list.get(1)).intValue(), ((Number) list.get(2)).intValue(), SportCardComposeKt.D0(4294940928L, isFill ? 0L : 100L), null, 8, null), m0(this, ((Number) list.get(2)).intValue(), 220, SportCardComposeKt.D0(4294928184L, isFill ? 0L : 100L), null, 8, null));
        }
        return MapsKt.mapOf(l0(0, ((Number) list.get(1)).intValue(), SportCardComposeKt.D0(4280652008L, isFill ? 0L : 100L), Integer.valueOf(SportCardComposeKt.D0(4280652008L, isFill ? 10L : 100L))), m0(this, ((Number) list.get(1)).intValue(), ((Number) list.get(2)).intValue(), SportCardComposeKt.D0(4281721553L, isFill ? 10L : 100L), null, 8, null), m0(this, ((Number) list.get(2)).intValue(), ((Number) list.get(3)).intValue(), SportCardComposeKt.D0(4287686688L, isFill ? 10L : 100L), null, 8, null), m0(this, ((Number) list.get(3)).intValue(), ((Number) list.get(4)).intValue(), SportCardComposeKt.D0(4294931712L, isFill ? 10L : 100L), null, 8, null), m0(this, ((Number) list.get(4)).intValue(), Math.max(this.runExtra.getLimitHrmUpper(), 220), SportCardComposeKt.D0(4294914904L, isFill ? 10L : 100L), null, 8, null));
    }

    @Override // com.heytap.sports.record.details.cards.e0
    @NotNull
    public List<ChartUiKey> q() {
        return CollectionsKt.listOf(ChartUiKey.DILUTION_HEART_RATE);
    }

    public final void r0() {
        List<com.heytap.health.base.view.recyclercard.a> arrayList;
        Context mContext = getMContext();
        if (mContext != null) {
            pqc.a().a("moduleid", 12).c("position1", 3);
            i2l.Companion companion = i2l.INSTANCE;
            String clientDataId = this.oneTimeSport.getClientDataId();
            Context mContext2 = getMContext();
            Intrinsics.checkNotNull(mContext2, "null cannot be cast to non-null type com.heytap.sports.record.details.RecordDetailsActivity");
            RecyclerCardController cardController = ((RecordDetailsActivity) mContext2).getCardController();
            if (cardController == null || (arrayList = cardController.k()) == null) {
                arrayList = new ArrayList<>();
            }
            companion.b(mContext, clientDataId, RecordCombinedLineChart.KEY_HEART_RATE, arrayList);
        }
    }

    @Override // com.heytap.sports.record.details.cards.e0
    @NotNull
    public List<DataType> w() {
        return !this.chartList.getValue().isEmpty() ? CollectionsKt.listOf(new DataType(w0h.j(R$string.sports_running_highest_hr), false, false, w0h.j(R$string.sports_running_avg_hr_unit), c3d.h((int) k0(this.maxHr)), 6, null)) : CollectionsKt.emptyList();
    }

    @Override // com.heytap.sports.record.details.cards.e0
    public void z(@NotNull ComposeView composeView) {
        Intrinsics.checkNotNullParameter(composeView, "<this>");
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-1550116054, true, new Function2() { // from class: com.oplus.aiunit.vision.j29
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return HeartRateCard.o0(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
    }
}
