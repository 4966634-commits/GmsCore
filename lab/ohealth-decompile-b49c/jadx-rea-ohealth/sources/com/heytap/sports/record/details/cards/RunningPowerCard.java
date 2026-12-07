package com.heytap.sports.record.details.cards;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.livedata.LiveDataAdapterKt;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.lifecycle.LiveData;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.profileinstaller.ProfileVerifier;
import com.heytap.accessory.constant.Constants;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.RunExtra;
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.core.widget.charts.HealthLineChart;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.sport.SportChartDataUtils;
import com.heytap.sports.R$color;
import com.heytap.sports.R$drawable;
import com.heytap.sports.R$plurals;
import com.heytap.sports.R$string;
import com.heytap.sports.record.details.RecordDetailsInstructionActivity;
import com.heytap.sports.record.details.adapter.ChartUiKey;
import com.heytap.sports.record.details.cards.RunningPowerCard;
import com.heytap.sports.record.details.vm.SportChartDataViewModel;
import com.heytap.sports.record.details.vm.SportRecordViewModel;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.bfk;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.eq3;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.v1;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJS\u0010\u001d\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190\u00182\b\b\u0002\u0010\u001c\u001a\u00020\u001bH\u0007¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006$²\u0006\u000e\u0010\"\u001a\u0004\u0018\u00010!8\nX\u008a\u0084\u0002²\u0006\u0012\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00160\b8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/heytap/sports/record/details/cards/RunningPowerCard;", "Lcom/heytap/sports/record/details/cards/e0;", "<init>", "()V", "", "value", "S", "(F)F", "", "Lcom/heytap/sports/record/details/adapter/ChartUiKey;", "q", "()Ljava/util/List;", "Landroidx/compose/ui/platform/ComposeView;", "", "z", "(Landroidx/compose/ui/platform/ComposeView;)V", "", "titleStrId", "avgPower", "", "duration", "", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "list", "", "", Constants.EXTRA_PARAMS, "", "preview", "L", "(IIJLjava/util/List;Ljava/util/Map;ZLandroidx/compose/runtime/Composer;II)V", "t", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/databaseengine/model/OneTimeSport;", "record", "chartList", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRunningPowerCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RunningPowerCard.kt\ncom/heytap/sports/record/details/cards/RunningPowerCard\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,145:1\n81#2:146\n81#2:147\n1225#3,6:148\n1225#3,6:154\n1225#3,6:161\n1225#3,6:167\n1225#3,6:173\n77#4:160\n*S KotlinDebug\n*F\n+ 1 RunningPowerCard.kt\ncom/heytap/sports/record/details/cards/RunningPowerCard\n*L\n38#1:146\n39#1:147\n50#1:148,6\n81#1:154,6\n104#1:161,6\n110#1:167,6\n111#1:173,6\n96#1:160\n*E\n"})
/* loaded from: classes7.dex */
public final class RunningPowerCard extends e0 {
    public static final int u = 8;

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit M(int i, final Map map, boolean z, final int i2, int i3, float f, long j, List list, RunningPowerCard runningPowerCard, ColumnScope LayoutCardRoot, Composer composer, int i4) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(LayoutCardRoot, "$this$LayoutCardRoot");
        if ((i4 & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1914192992, i4, -1, "com.heytap.sports.record.details.cards.RunningPowerCard.LayoutCard.<anonymous> (RunningPowerCard.kt:80)");
            }
            boolean zChangedInstance = composer.changedInstance(map);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.sdh
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RunningPowerCard.P(map);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            SportCardComposeKt.h0(i, (Function0) objRememberedValue, composer, 0, 0);
            String strStringResource = StringResources_androidKt.stringResource(R$string.sports_running_power_card_avg_power, composer, 0);
            String strH = c3d.h(i2);
            String strC = eq3.c(R$plurals.sports_running_power_unit, i2, new Object[]{""}, composer, 0);
            int iM2113toArgb8_81llA = ColorKt.m2113toArgb8_81llA(ColorResources_androidKt.colorResource(R$color.sports_health_charts_pace, composer, 0));
            Drawable drawable = AppCompatResources.getDrawable((Context) composer.consume(AndroidCompositionLocals_androidKt.getLocalContext()), R$drawable.sports_health_charts_pace_fill);
            Intrinsics.checkNotNull(drawable);
            SportChartDataUtils sportChartDataUtils = SportChartDataUtils.a;
            float fU = sportChartDataUtils.u(j) * 60.0f;
            float fI = sportChartDataUtils.i(list);
            Object objRememberedValue2 = composer.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = new Function2() { // from class: com.oplus.aiunit.vision.tdh
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RunningPowerCard.N(((Float) obj).floatValue(), ((Float) obj2).floatValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            Function2 function2 = (Function2) objRememberedValue2;
            boolean zChangedInstance2 = composer.changedInstance(runningPowerCard);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue3 == companion.getEmpty()) {
                objRememberedValue3 = new RunningPowerCard$LayoutCard$1$3$1(runningPowerCard);
                composer.updateRememberedValue(objRememberedValue3);
            }
            Function1 function1 = (Function1) objRememberedValue3;
            boolean zChanged = composer.changed(i2);
            Object objRememberedValue4 = composer.rememberedValue();
            if (zChanged || objRememberedValue4 == companion.getEmpty()) {
                objRememberedValue4 = new Function1() { // from class: com.oplus.aiunit.vision.udh
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RunningPowerCard.O(i2, (HealthLineChart) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue4);
            }
            SportCardComposeKt.b0(z, strStringResource, strH, strC, "", "", "", iM2113toArgb8_81llA, drawable, false, i3, f, fU, fI, list, function2, function1, (Function1) objRememberedValue4, null, null, composer, 1794048, 196614, 786944);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final float[] N(float f, float f2) {
        float f3 = 10;
        float f4 = ((int) (f / f3)) * 10.0f;
        if (((int) f2) % 10 != 0) {
            f2 = ((float) Math.ceil(f2 / f3)) * 10.0f;
        }
        return new float[]{f4, f2};
    }

    public static final Unit O(int i, HealthLineChart it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SportCardComposeKt.B0(it, Float.valueOf(i));
        return Unit.INSTANCE;
    }

    public static final Unit P(Map map) {
        v1.a.a("/sports/RecordDetailInstructionActivity", map);
        return Unit.INSTANCE;
    }

    public static final Unit Q(RunningPowerCard runningPowerCard, int i, int i2, long j, List list, Map map, boolean z, int i3, int i4, Composer composer, int i5) {
        runningPowerCard.L(i, i2, j, list, map, z, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float S(float value) {
        if (value < 0.0f) {
            return 0.0f;
        }
        if (value > 1000.0f) {
            return 1000.0f;
        }
        return value;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit T(RunningPowerCard runningPowerCard, ComposeView composeView, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1067692428, i, -1, "com.heytap.sports.record.details.cards.RunningPowerCard.initCompose.<anonymous> (RunningPowerCard.kt:37)");
            }
            SportRecordViewModel mSportRecordViewModel = runningPowerCard.getMSportRecordViewModel();
            Intrinsics.checkNotNull(mSportRecordViewModel);
            State stateObserveAsState = LiveDataAdapterKt.observeAsState(mSportRecordViewModel.P(), composer, 0);
            SportChartDataViewModel viewModel = runningPowerCard.getViewModel();
            Intrinsics.checkNotNull(viewModel);
            LiveData<List<TimeStampedData>> liveDataZ = viewModel.Z();
            Intrinsics.checkNotNull(liveDataZ);
            State stateObserveAsState2 = LiveDataAdapterKt.observeAsState(liveDataZ, CollectionsKt.emptyList(), composer, 48);
            if (U(stateObserveAsState) == null || V(stateObserveAsState2).isEmpty()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                return Unit.INSTANCE;
            }
            OneTimeSport oneTimeSportU = U(stateObserveAsState);
            Intrinsics.checkNotNull(oneTimeSportU);
            SportMetaData sportMetaData = (SportMetaData) GsonUtil.a(oneTimeSportU.getMetaData(), SportMetaData.class);
            if (sportMetaData == null) {
                f2b.g("RunningPowerCard", "no metaData");
                sportMetaData = new SportMetaData();
            }
            RunExtra runExtra = (RunExtra) GsonUtil.a(sportMetaData.getRunExtra(), RunExtra.class);
            if (runExtra == null) {
                f2b.g("RunningPowerCard", "no runExtra");
                runExtra = new RunExtra(0, 0, 0, 0, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0, null, 0, 0, 0, 0, 0, 0, null, null, null, null, 0, 0, 0.0f, 0, 0, 0, 0, null, 0, 0, null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0L, 0L, 0, 0.0f, 0.0f, null, 0, 0, 0, 0, 0, 0, 0, null, null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, 0, 0, 0, 0, 0, 0, 0, 0, 0L, null, null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0L, 0, 0, 0, 0L, 0L, 0L, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0L, 0L, 0L, 0L, 0L, 0L, 0L, null, null, null, null, null, null, null, -1, -1, -1, -1, -1, 8388607, null);
            }
            int i2 = R$string.sports_running_power_card_title;
            List<TimeStampedData> listV = V(stateObserveAsState2);
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.pdh
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RunningPowerCard.W((TimeStampedData) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            f2b.c("RunningPowerCard", "list:" + CollectionsKt.joinToString$default(listV, null, null, null, 0, null, (Function1) objRememberedValue, 31, null));
            long totalTime = sportMetaData.getTotalTime() > 0 ? sportMetaData.getTotalTime() : 120000L;
            int avgPower = runExtra.getAvgPower();
            if (((TimeStampedData) CollectionsKt.last((List) V(stateObserveAsState2))).getTimestamp() > totalTime) {
                totalTime = ((TimeStampedData) CollectionsKt.last((List) V(stateObserveAsState2))).getTimestamp();
            }
            List<TimeStampedData> mutableList = CollectionsKt.toMutableList((Collection) V(stateObserveAsState2));
            RecordDetailsInstructionActivity.Companion companion = RecordDetailsInstructionActivity.INSTANCE;
            OneTimeSport oneTimeSportU2 = U(stateObserveAsState);
            Intrinsics.checkNotNull(oneTimeSportU2);
            runningPowerCard.L(i2, avgPower, totalTime, mutableList, bfk.i(oneTimeSportU2.getSportMode()) ? MapsKt.mapOf(TuplesKt.to("type", "ride_power")) : MapsKt.mapOf(TuplesKt.to("type", "running_power")), false, composer, 0, 32);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final OneTimeSport U(State<? extends OneTimeSport> state) {
        return state.getValue();
    }

    public static final List<TimeStampedData> V(State<? extends List<? extends TimeStampedData>> state) {
        return (List) state.getValue();
    }

    public static final CharSequence W(TimeStampedData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getTimestamp() + ":" + it.getY();
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L(final int i, final int i2, final long j, @NotNull final List<TimeStampedData> list, @NotNull final Map<String, String> params, boolean z, @Nullable Composer composer, final int i3, final int i4) {
        int i5;
        final int i6;
        boolean z2;
        final boolean z3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(params, "params");
        Composer composerStartRestartGroup = composer.startRestartGroup(23920487);
        if ((i3 & 6) == 0) {
            i5 = (composerStartRestartGroup.changed(i) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i6 = i2;
            i5 |= composerStartRestartGroup.changed(i6) ? 32 : 16;
        } else {
            i6 = i2;
        }
        if ((i3 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= composerStartRestartGroup.changed(j) ? 256 : 128;
        }
        if ((i3 & ConfigPackage.FRAME_SIZE_4) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(list) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(params) ? 16384 : 8192;
        }
        int i7 = i4 & 32;
        if (i7 == 0) {
            if ((196608 & i3) == 0) {
                z2 = z;
                i5 |= composerStartRestartGroup.changed(z2) ? 131072 : 65536;
            }
            if ((1572864 & i3) == 0) {
                i5 |= composerStartRestartGroup.changedInstance(this) ? 1048576 : 524288;
            }
            if ((599187 & i5) == 599186 || !composerStartRestartGroup.getSkipping()) {
                boolean z4 = i7 == 0 ? false : z2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(23920487, i5, -1, "com.heytap.sports.record.details.cards.RunningPowerCard.LayoutCard (RunningPowerCard.kt:75)");
                }
                final float unit = j / ((float) TimeUnit.SECOND.getUnit());
                final boolean z5 = z4;
                final int i8 = 100;
                SportCardComposeKt.X(ComposableLambdaKt.rememberComposableLambda(1914192992, true, new Function3() { // from class: com.oplus.aiunit.vision.qdh
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return RunningPowerCard.M(i, params, z5, i6, i8, unit, j, list, this, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z3 = z5;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                z3 = z2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.rdh
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RunningPowerCard.Q(this.i, i, i2, j, list, params, z3, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i5 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        z2 = z;
        if ((1572864 & i3) == 0) {
        }
        if ((599187 & i5) == 599186) {
            if (i7 == 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            final float unit2 = j / ((float) TimeUnit.SECOND.getUnit());
            final boolean z52 = z4;
            final int i82 = 100;
            SportCardComposeKt.X(ComposableLambdaKt.rememberComposableLambda(1914192992, true, new Function3() { // from class: com.oplus.aiunit.vision.qdh
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return RunningPowerCard.M(i, params, z52, i6, i82, unit2, j, list, this, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
            }
            z3 = z52;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    @Override // com.heytap.sports.record.details.cards.e0
    @NotNull
    public List<ChartUiKey> q() {
        return CollectionsKt.listOf(ChartUiKey.DILUTION_RUNNINGPOWER);
    }

    @Override // com.heytap.sports.record.details.cards.e0
    public void z(@NotNull final ComposeView composeView) {
        Intrinsics.checkNotNullParameter(composeView, "<this>");
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-1067692428, true, new Function2() { // from class: com.oplus.aiunit.vision.odh
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return RunningPowerCard.T(this.i, composeView, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
    }
}
