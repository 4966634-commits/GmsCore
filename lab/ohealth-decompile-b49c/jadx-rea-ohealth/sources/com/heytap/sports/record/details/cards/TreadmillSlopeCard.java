package com.heytap.sports.record.details.cards;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.camera.video.AudioStats;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.github.mikephil.charting.components.LimitLine;
import com.github.mikephil.charting.components.YAxis;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.RunExtra;
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.core.widget.charts.HealthLineChart;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.lib_chart.R$color;
import com.heytap.health.sport.SportChartDataUtils;
import com.heytap.sports.R$drawable;
import com.heytap.sports.R$string;
import com.heytap.sports.record.details.adapter.ChartUiKey;
import com.heytap.sports.record.details.cards.TreadmillSlopeCard;
import com.heytap.sports.record.details.cards.i0;
import com.heytap.sports.record.details.vm.SportChartDataViewModel;
import com.heytap.sports.record.details.vm.SportRecordViewModel;
import com.oplus.aiunit.vision.SlopeAxisConfig;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.yyk;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KFunction;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\r\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0014\u001a\u00020\u0006*\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u001aH\u0002¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R \u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0\u000f0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u001a0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010+R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\u001c0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010+R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u001c0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010+¨\u00063"}, d2 = {"Lcom/heytap/sports/record/details/cards/TreadmillSlopeCard;", "Lcom/heytap/sports/record/details/cards/e0;", "Lcom/heytap/databaseengine/model/OneTimeSport;", "oneTimeSport", "<init>", "(Lcom/heytap/databaseengine/model/OneTimeSport;)V", "", "N", "(Landroidx/compose/runtime/Composer;I)V", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "k", "(Landroid/content/Context;Landroid/view/View;)V", "", "Lcom/heytap/sports/record/details/adapter/ChartUiKey;", "q", "()Ljava/util/List;", "Landroidx/compose/ui/platform/ComposeView;", "z", "(Landroidx/compose/ui/platform/ComposeView;)V", "record", "", "Y", "(Lcom/heytap/databaseengine/model/OneTimeSport;)Z", "", "percent", "", ExifInterface.LONGITUDE_WEST, "(Ljava/lang/Float;)Ljava/lang/String;", "value", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "(F)F", "t", "Lcom/heytap/databaseengine/model/OneTimeSport;", "", "u", "J", "duration", "Landroidx/compose/runtime/MutableState;", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "v", "Landroidx/compose/runtime/MutableState;", "chartList", "w", "avgSlopeForLine", "x", "avgLabel", "y", "maxLabel", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTreadmillSlopeCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TreadmillSlopeCard.kt\ncom/heytap/sports/record/details/cards/TreadmillSlopeCard\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,209:1\n1225#2,6:210\n1225#2,6:216\n1225#2,6:224\n1225#2,6:230\n1225#2,6:236\n1225#2,6:242\n1#3:222\n77#4:223\n*S KotlinDebug\n*F\n+ 1 TreadmillSlopeCard.kt\ncom/heytap/sports/record/details/cards/TreadmillSlopeCard\n*L\n129#1:210,6\n130#1:216,6\n163#1:224,6\n179#1:230,6\n164#1:236,6\n186#1:242,6\n154#1:223\n*E\n"})
/* loaded from: classes7.dex */
public final class TreadmillSlopeCard extends e0 {

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final OneTimeSport oneTimeSport;

    /* renamed from: u, reason: from kotlin metadata */
    public long duration;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final MutableState<List<TimeStampedData>> chartList;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Float> avgSlopeForLine;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final MutableState<String> avgLabel;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final MutableState<String> maxLabel;

    public TreadmillSlopeCard(@NotNull OneTimeSport oneTimeSport) {
        Intrinsics.checkNotNullParameter(oneTimeSport, "oneTimeSport");
        this.oneTimeSport = oneTimeSport;
        this.duration = 120000L;
        this.chartList = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
        this.avgSlopeForLine = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Float.valueOf(Float.NaN), null, 2, null);
        this.avgLabel = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("--", null, 2, null);
        this.maxLabel = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("--", null, 2, null);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    private final void N(Composer composer, final int i) {
        int i2;
        final TreadmillSlopeCard treadmillSlopeCard;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1336816531);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            treadmillSlopeCard = this;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1336816531, i2, -1, "com.heytap.sports.record.details.cards.TreadmillSlopeCard.LayoutCard (TreadmillSlopeCard.kt:126)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new SlopeAxisConfig(0.0f, 0.0f, false, 7, null), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            if (composerStartRestartGroup.rememberedValue() == companion.getEmpty()) {
                composerStartRestartGroup.updateRememberedValue(this.chartList);
            }
            if (this.chartList.getValue().isEmpty()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.gvn
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TreadmillSlopeCard.T(this.i, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            final List mutableList = CollectionsKt.toMutableList((Collection) this.chartList.getValue());
            final long timestamp = (mutableList.isEmpty() || ((TimeStampedData) CollectionsKt.last(mutableList)).getTimestamp() <= this.duration) ? this.duration : ((TimeStampedData) CollectionsKt.last(mutableList)).getTimestamp();
            final Float fValueOf = Float.isNaN(this.avgSlopeForLine.getValue().floatValue()) ? null : Float.valueOf(V(this.avgSlopeForLine.getValue().floatValue()));
            final int i3 = 100;
            treadmillSlopeCard = this;
            SportCardComposeKt.X(ComposableLambdaKt.rememberComposableLambda(700921190, true, new Function3() { // from class: com.oplus.aiunit.vision.hvn
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return TreadmillSlopeCard.O(this.i, timestamp, i3, mutableList, fValueOf, mutableState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.ivn
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TreadmillSlopeCard.S(this.i, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit O(TreadmillSlopeCard treadmillSlopeCard, long j, int i, List list, final Float f, final MutableState mutableState, ColumnScope LayoutCardRoot, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(LayoutCardRoot, "$this$LayoutCardRoot");
        if ((i2 & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(700921190, i2, -1, "com.heytap.sports.record.details.cards.TreadmillSlopeCard.LayoutCard.<anonymous> (TreadmillSlopeCard.kt:143)");
            }
            SportCardComposeKt.h0(R$string.sports_treadmill_slope_title, null, composer, 0, 2);
            String strStringResource = StringResources_androidKt.stringResource(R$string.sports_treadmill_slope_avg, composer, 0);
            String value = treadmillSlopeCard.avgLabel.getValue();
            int i3 = R$string.sports_running_record_percent_synbol;
            String strStringResource2 = StringResources_androidKt.stringResource(i3, composer, 0);
            String strStringResource3 = StringResources_androidKt.stringResource(R$string.sports_treadmill_slope_max, composer, 0);
            String value2 = treadmillSlopeCard.maxLabel.getValue();
            String strStringResource4 = StringResources_androidKt.stringResource(i3, composer, 0);
            Drawable drawable = AppCompatResources.getDrawable((Context) composer.consume(AndroidCompositionLocals_androidKt.getLocalContext()), R$drawable.sports_health_charts_treadmill_slope_fill);
            Intrinsics.checkNotNull(drawable);
            float unit = j / ((float) TimeUnit.SECOND.getUnit());
            float fU = SportChartDataUtils.a.u(j) * 60.0f;
            float f2 = treadmillSlopeCard.duration;
            boolean zChangedInstance = composer.changedInstance(treadmillSlopeCard);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new TreadmillSlopeCard$LayoutCard$3$1$1(treadmillSlopeCard);
                composer.updateRememberedValue(objRememberedValue);
            }
            KFunction kFunction = (KFunction) objRememberedValue;
            Object objRememberedValue2 = composer.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = new Function2() { // from class: com.oplus.aiunit.vision.jvn
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TreadmillSlopeCard.P(mutableState, ((Float) obj).floatValue(), ((Float) obj2).floatValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            Function2 function2 = (Function2) objRememberedValue2;
            Function1 function1 = (Function1) kFunction;
            boolean zChanged = composer.changed(f);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChanged || objRememberedValue3 == companion.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.oplus.aiunit.vision.kvn
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TreadmillSlopeCard.Q(mutableState, f, (HealthLineChart) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            Function1 function12 = (Function1) objRememberedValue3;
            Object objRememberedValue4 = composer.rememberedValue();
            if (objRememberedValue4 == companion.getEmpty()) {
                objRememberedValue4 = new Function2() { // from class: com.oplus.aiunit.vision.lvn
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TreadmillSlopeCard.R(((Integer) obj).intValue(), ((Double) obj2).doubleValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue4);
            }
            SportCardComposeKt.b0(false, strStringResource, value, strStringResource2, strStringResource3, value2, strStringResource4, -14758451, drawable, false, i, unit, fU, f2, list, function2, function1, function12, null, (Function2) objRememberedValue4, composer, 805306368, 805502982, 262145);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final float[] P(MutableState mutableState, float f, float f2) {
        SlopeAxisConfig slopeAxisConfigB = i0.b(f, f2);
        mutableState.setValue(slopeAxisConfigB);
        return new float[]{slopeAxisConfigB.getMin(), slopeAxisConfigB.getMax()};
    }

    public static final Unit Q(MutableState mutableState, Float f, HealthLineChart chart) {
        Intrinsics.checkNotNullParameter(chart, "chart");
        if (((SlopeAxisConfig) mutableState.getValue()).getDrawZeroAuxLine()) {
            YAxis axisRight = chart.getAxisRight();
            LimitLine limitLine = new LimitLine(0.0f, "0");
            limitLine.setLineColor(ContextCompat.getColor(chart.getContext(), R$color.lib_core_charts_grid_line));
            limitLine.setTextColor(chart.getAxisRight().getTextColor());
            limitLine.setLabelPosition(LimitLine.LimitLabelPosition.RIGHT_TOP);
            axisRight.addLimitLine(limitLine);
        }
        SportCardComposeKt.B0(chart, f);
        return Unit.INSTANCE;
    }

    public static final String R(int i, double d) {
        int i2 = (int) d;
        if (d - i2 == AudioStats.AUDIO_AMPLITUDE_NONE) {
            return String.valueOf(c3d.h(i2));
        }
        String strM = yyk.m(d);
        Intrinsics.checkNotNull(strM);
        return strM;
    }

    public static final Unit S(TreadmillSlopeCard treadmillSlopeCard, int i, Composer composer, int i2) {
        treadmillSlopeCard.N(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit T(TreadmillSlopeCard treadmillSlopeCard, int i, Composer composer, int i2) {
        treadmillSlopeCard.N(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit X(TreadmillSlopeCard treadmillSlopeCard, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-641883500, i, -1, "com.heytap.sports.record.details.cards.TreadmillSlopeCard.initCompose.<anonymous> (TreadmillSlopeCard.kt:123)");
            }
            treadmillSlopeCard.N(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit Z(TreadmillSlopeCard treadmillSlopeCard, OneTimeSport oneTimeSport) {
        Integer maxTreadmillSlopePct10;
        Integer avgSlopeGradePct10;
        if (oneTimeSport == null) {
            return Unit.INSTANCE;
        }
        SportMetaData sportMetaData = (SportMetaData) GsonUtil.a(oneTimeSport.getMetaData(), SportMetaData.class);
        if (sportMetaData == null) {
            f2b.g("TreadmillSlopeCard", "no metaData");
            return Unit.INSTANCE;
        }
        if (sportMetaData.getTotalTime() > 0) {
            treadmillSlopeCard.duration = sportMetaData.getTotalTime();
        }
        RunExtra runExtra = (RunExtra) GsonUtil.a(sportMetaData.getRunExtra(), RunExtra.class);
        Float fValueOf = null;
        Float fValueOf2 = (runExtra == null || (avgSlopeGradePct10 = runExtra.getAvgSlopeGradePct10()) == null) ? null : Float.valueOf(avgSlopeGradePct10.intValue() / 10.0f);
        if (runExtra != null && (maxTreadmillSlopePct10 = runExtra.getMaxTreadmillSlopePct10()) != null) {
            fValueOf = Float.valueOf(maxTreadmillSlopePct10.intValue() / 10.0f);
        }
        treadmillSlopeCard.avgLabel.setValue(treadmillSlopeCard.W(fValueOf2));
        treadmillSlopeCard.maxLabel.setValue(treadmillSlopeCard.W(fValueOf));
        treadmillSlopeCard.avgSlopeForLine.setValue(Float.valueOf(fValueOf2 != null ? fValueOf2.floatValue() : Float.NaN));
        return Unit.INSTANCE;
    }

    public static final Unit a0(TreadmillSlopeCard treadmillSlopeCard, List list) {
        f2b.o("TreadmillSlopeCard", "treadmill-slope-line:" + (list != null ? Integer.valueOf(list.size()) : null));
        List list2 = list;
        treadmillSlopeCard.chartList.setValue((list2 == null || list2.isEmpty()) ? CollectionsKt.emptyList() : CollectionsKt.toList(list));
        return Unit.INSTANCE;
    }

    public final float V(float value) {
        return RangesKt.coerceIn(value, -10.0f, 40.0f);
    }

    public final String W(Float percent) {
        return percent == null ? "--" : c3d.h((int) Math.rint(percent.floatValue()));
    }

    public final boolean Y(OneTimeSport record) {
        RunExtra runExtra;
        SportMetaData sportMetaData = (SportMetaData) GsonUtil.a(record.getMetaData(), SportMetaData.class);
        return (sportMetaData == null || (runExtra = (RunExtra) GsonUtil.a(sportMetaData.getRunExtra(), RunExtra.class)) == null || runExtra.getSupportTreadmillSlope() != 1) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.heytap.sports.record.details.cards.e0, com.heytap.health.base.view.recyclercard.a
    public void k(@Nullable Context context, @Nullable View cardView) {
        LiveData<List<TimeStampedData>> liveDataJ0;
        MutableLiveData<OneTimeSport> mutableLiveDataP;
        super.k(context, cardView);
        LifecycleOwner lifecycleOwner = (LifecycleOwner) context;
        if (lifecycleOwner != null) {
            SportRecordViewModel mSportRecordViewModel = getMSportRecordViewModel();
            if (mSportRecordViewModel != null && (mutableLiveDataP = mSportRecordViewModel.P()) != null) {
                mutableLiveDataP.observe(lifecycleOwner, new i0.a(new Function1() { // from class: com.oplus.aiunit.vision.evn
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TreadmillSlopeCard.Z(this.i, (OneTimeSport) obj);
                    }
                }));
            }
            SportChartDataViewModel viewModel = getViewModel();
            if (viewModel == null || (liveDataJ0 = viewModel.j0()) == null) {
                return;
            }
            liveDataJ0.observe(lifecycleOwner, new i0.a(new Function1() { // from class: com.oplus.aiunit.vision.fvn
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return TreadmillSlopeCard.a0(this.i, (List) obj);
                }
            }));
        }
    }

    @Override // com.heytap.sports.record.details.cards.e0
    @NotNull
    public List<ChartUiKey> q() {
        return Y(this.oneTimeSport) ? CollectionsKt.listOf(ChartUiKey.DILUTION_TREADMILL_SLOPE) : CollectionsKt.emptyList();
    }

    @Override // com.heytap.sports.record.details.cards.e0
    public void z(@NotNull ComposeView composeView) {
        Intrinsics.checkNotNullParameter(composeView, "<this>");
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-641883500, true, new Function2() { // from class: com.oplus.aiunit.vision.dvn
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return TreadmillSlopeCard.X(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
    }
}
