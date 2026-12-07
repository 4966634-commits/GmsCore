package com.heytap.health.cardiovascular.ui;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.lifecycle.Observer;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.AssessmentRecord;
import com.heytap.databaseengine.model.ECGRecord;
import com.heytap.health.cardiovascular.bean.QuicklyCheckupV2CardType;
import com.oplus.aiunit.vision.bif;
import com.oplus.aiunit.vision.djf;
import com.oplus.aiunit.vision.ohf;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a^\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\f0\b¢\u0006\u0002\b\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u000e\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\b¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/heytap/databaseengine/model/AssessmentRecord;", "data", "Lcom/heytap/health/cardiovascular/bean/QuicklyCheckupV2CardType;", "cardType", "", "canJumpToOtherPage", "Landroidx/compose/runtime/MutableState;", "expendState", "Lkotlin/Function0;", "Lcom/heytap/databaseengine/model/ECGRecord;", "ecgDataProvider", "snoreEnableProvider", "", "Landroidx/compose/runtime/Composable;", TtmlNode.TAG_P, "(Lcom/heytap/databaseengine/model/AssessmentRecord;Lcom/heytap/health/cardiovascular/bean/QuicklyCheckupV2CardType;ZLandroidx/compose/runtime/MutableState;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Lkotlin/jvm/functions/Function2;", "cardiovascular_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class c {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[QuicklyCheckupV2CardType.values().length];
            try {
                iArr[QuicklyCheckupV2CardType.ECG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[QuicklyCheckupV2CardType.HEART_RATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[QuicklyCheckupV2CardType.REST_HEART_RATE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[QuicklyCheckupV2CardType.BLOOD_OXYGEN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[QuicklyCheckupV2CardType.VASCULAR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[QuicklyCheckupV2CardType.VASCULAR_AGE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[QuicklyCheckupV2CardType.BLOOD_PRESSURE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[QuicklyCheckupV2CardType.SLEEP_SCORE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[QuicklyCheckupV2CardType.SLEEP_RECOVERY.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[QuicklyCheckupV2CardType.SLEEP_SNORE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[QuicklyCheckupV2CardType.SLEEP_BASE_HEART_RATE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[QuicklyCheckupV2CardType.WRIST_TEMPERATURE.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[QuicklyCheckupV2CardType.HRV.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[QuicklyCheckupV2CardType.WEEK_HRV.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[QuicklyCheckupV2CardType.HRV_FOCUS_ACTION.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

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
    public static final Unit A(AssessmentRecord assessmentRecord, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2096599842, i, -1, "com.heytap.health.cardiovascular.ui.get60sV2DetailCardCompose.<anonymous> (QuicklyCheckupDetailV2Activity.kt:444)");
            }
            ohf.o0(assessmentRecord, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @Composable
    public static final Unit B(AssessmentRecord assessmentRecord, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1503111171, i, -1, "com.heytap.health.cardiovascular.ui.get60sV2DetailCardCompose.<anonymous> (QuicklyCheckupDetailV2Activity.kt:450)");
            }
            ohf.N(assessmentRecord, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit C(AssessmentRecord assessmentRecord, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-909622500, i, -1, "com.heytap.health.cardiovascular.ui.get60sV2DetailCardCompose.<anonymous> (QuicklyCheckupDetailV2Activity.kt:457)");
            }
            djf.N(assessmentRecord, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @Composable
    public static final Unit D(AssessmentRecord assessmentRecord, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-316133829, i, -1, "com.heytap.health.cardiovascular.ui.get60sV2DetailCardCompose.<anonymous> (QuicklyCheckupDetailV2Activity.kt:465)");
            }
            djf.K(assessmentRecord, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit E(AssessmentRecord assessmentRecord, Function0 function0, boolean z, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(277354842, i, -1, "com.heytap.health.cardiovascular.ui.get60sV2DetailCardCompose.<anonymous> (QuicklyCheckupDetailV2Activity.kt:472)");
            }
            djf.U(assessmentRecord, (Boolean) function0.invoke(), z, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public static final Function2<Composer, Integer, Unit> p(@NotNull final AssessmentRecord data, @NotNull QuicklyCheckupV2CardType cardType, final boolean z, @NotNull final MutableState<Boolean> expendState, @NotNull final Function0<? extends ECGRecord> ecgDataProvider, @NotNull final Function0<Boolean> snoreEnableProvider) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        Intrinsics.checkNotNullParameter(expendState, "expendState");
        Intrinsics.checkNotNullParameter(ecgDataProvider, "ecgDataProvider");
        Intrinsics.checkNotNullParameter(snoreEnableProvider, "snoreEnableProvider");
        switch (a.$EnumSwitchMapping$0[cardType.ordinal()]) {
            case 1:
                return ComposableLambdaKt.composableLambdaInstance(-1526405127, true, new Function2() { // from class: com.oplus.aiunit.vision.ebf
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return com.heytap.health.cardiovascular.ui.c.q(ecgDataProvider, data, z, expendState, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            case 2:
                return ComposableLambdaKt.composableLambdaInstance(-175587230, true, new Function2() { // from class: com.oplus.aiunit.vision.pbf
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return com.heytap.health.cardiovascular.ui.c.r(data, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            case 3:
                return ComposableLambdaKt.composableLambdaInstance(417901441, true, new Function2() { // from class: com.oplus.aiunit.vision.qbf
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return com.heytap.health.cardiovascular.ui.c.x(data, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            case 4:
                return ComposableLambdaKt.composableLambdaInstance(1011390112, true, new Function2() { // from class: com.oplus.aiunit.vision.rbf
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return com.heytap.health.cardiovascular.ui.c.y(data, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            case 5:
                return ComposableLambdaKt.composableLambdaInstance(1604878783, true, new Function2() { // from class: com.oplus.aiunit.vision.sbf
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return com.heytap.health.cardiovascular.ui.c.z(data, z, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            case 6:
                return ComposableLambdaKt.composableLambdaInstance(-2096599842, true, new Function2() { // from class: com.oplus.aiunit.vision.fbf
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return com.heytap.health.cardiovascular.ui.c.A(data, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            case 7:
                return ComposableLambdaKt.composableLambdaInstance(-1503111171, true, new Function2() { // from class: com.oplus.aiunit.vision.gbf
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return com.heytap.health.cardiovascular.ui.c.B(data, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            case 8:
                return ComposableLambdaKt.composableLambdaInstance(-909622500, true, new Function2() { // from class: com.oplus.aiunit.vision.hbf
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return com.heytap.health.cardiovascular.ui.c.C(data, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            case 9:
                return ComposableLambdaKt.composableLambdaInstance(-316133829, true, new Function2() { // from class: com.oplus.aiunit.vision.ibf
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return com.heytap.health.cardiovascular.ui.c.D(data, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            case 10:
                return ComposableLambdaKt.composableLambdaInstance(277354842, true, new Function2() { // from class: com.oplus.aiunit.vision.jbf
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return com.heytap.health.cardiovascular.ui.c.E(data, snoreEnableProvider, z, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            case 11:
                return ComposableLambdaKt.composableLambdaInstance(-1884027298, true, new Function2() { // from class: com.oplus.aiunit.vision.kbf
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return com.heytap.health.cardiovascular.ui.c.s(data, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            case 12:
                return ComposableLambdaKt.composableLambdaInstance(-1290538627, true, new Function2() { // from class: com.oplus.aiunit.vision.lbf
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return com.heytap.health.cardiovascular.ui.c.t(data, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            case 13:
                return ComposableLambdaKt.composableLambdaInstance(-697049956, true, new Function2() { // from class: com.oplus.aiunit.vision.mbf
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return com.heytap.health.cardiovascular.ui.c.u(data, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            case 14:
                return ComposableLambdaKt.composableLambdaInstance(-103561285, true, new Function2() { // from class: com.oplus.aiunit.vision.nbf
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return com.heytap.health.cardiovascular.ui.c.v(data, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            case 15:
                return ComposableLambdaKt.composableLambdaInstance(489927386, true, new Function2() { // from class: com.oplus.aiunit.vision.obf
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return com.heytap.health.cardiovascular.ui.c.w(data, z, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit q(Function0 function0, AssessmentRecord assessmentRecord, boolean z, MutableState mutableState, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1526405127, i, -1, "com.heytap.health.cardiovascular.ui.get60sV2DetailCardCompose.<anonymous> (QuicklyCheckupDetailV2Activity.kt:425)");
            }
            ohf.P(function0, assessmentRecord, z, mutableState, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit r(AssessmentRecord assessmentRecord, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-175587230, i, -1, "com.heytap.health.cardiovascular.ui.get60sV2DetailCardCompose.<anonymous> (QuicklyCheckupDetailV2Activity.kt:428)");
            }
            ohf.d0(assessmentRecord, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit s(AssessmentRecord assessmentRecord, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1884027298, i, -1, "com.heytap.health.cardiovascular.ui.get60sV2DetailCardCompose.<anonymous> (QuicklyCheckupDetailV2Activity.kt:479)");
            }
            djf.B(assessmentRecord, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit t(AssessmentRecord assessmentRecord, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1290538627, i, -1, "com.heytap.health.cardiovascular.ui.get60sV2DetailCardCompose.<anonymous> (QuicklyCheckupDetailV2Activity.kt:486)");
            }
            djf.e0(assessmentRecord, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit u(AssessmentRecord assessmentRecord, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-697049956, i, -1, "com.heytap.health.cardiovascular.ui.get60sV2DetailCardCompose.<anonymous> (QuicklyCheckupDetailV2Activity.kt:493)");
            }
            bif.r(assessmentRecord, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit v(AssessmentRecord assessmentRecord, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-103561285, i, -1, "com.heytap.health.cardiovascular.ui.get60sV2DetailCardCompose.<anonymous> (QuicklyCheckupDetailV2Activity.kt:500)");
            }
            bif.u(assessmentRecord, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit w(AssessmentRecord assessmentRecord, boolean z, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(489927386, i, -1, "com.heytap.health.cardiovascular.ui.get60sV2DetailCardCompose.<anonymous> (QuicklyCheckupDetailV2Activity.kt:507)");
            }
            bif.l(assessmentRecord, z, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit x(AssessmentRecord assessmentRecord, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(417901441, i, -1, "com.heytap.health.cardiovascular.ui.get60sV2DetailCardCompose.<anonymous> (QuicklyCheckupDetailV2Activity.kt:434)");
            }
            ohf.g0(assessmentRecord, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit y(AssessmentRecord assessmentRecord, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1011390112, i, -1, "com.heytap.health.cardiovascular.ui.get60sV2DetailCardCompose.<anonymous> (QuicklyCheckupDetailV2Activity.kt:438)");
            }
            ohf.J(assessmentRecord, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit z(AssessmentRecord assessmentRecord, boolean z, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1604878783, i, -1, "com.heytap.health.cardiovascular.ui.get60sV2DetailCardCompose.<anonymous> (QuicklyCheckupDetailV2Activity.kt:441)");
            }
            ohf.r0(assessmentRecord, false, z, composer, 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
