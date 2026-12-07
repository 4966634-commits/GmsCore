package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.profileinstaller.ProfileVerifier;
import com.heytap.databaseengine.model.AssessmentRecord;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.cardiovascular.bean.QuickCheckupTargetCardType;
import com.heytap.health.cardiovascular.model.TempCrossAnalysis;
import com.heytap.health.cardiovascular.model.UserBodyInfo;
import com.heytap.health.cardiovascular.model.WristTemperatureInfo;
import com.heytap.health.cardiovascular.ui.QuicklyCheckupNoRiskDetailActivity;
import com.heytap.health.cardiovascular.ui.quicklycheckdetail.QuicklyCheckupTargetCardComposeKt;
import com.heytap.health.cardiovascular.util.b;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.y4h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aD\u0010\f\u001a\u0013\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\n0\u0006¢\u0006\u0002\b\u000b0\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\f\u0010\r\u001aA\u0010\u0014\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00042\b\b\u0002\u0010\u0013\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Landroid/app/Activity;", "activity", "Lcom/heytap/databaseengine/model/AssessmentRecord;", "data", "", "canJumpToOtherPage", "Lkotlin/Function0;", "", "ecgIdProvider", "", "", "Landroidx/compose/runtime/Composable;", "n", "(Landroid/app/Activity;Lcom/heytap/databaseengine/model/AssessmentRecord;ZLkotlin/jvm/functions/Function0;)Ljava/util/List;", "Landroid/content/Context;", "context", "Lcom/heytap/health/cardiovascular/bean/QuickCheckupTargetCardType;", "cardType", "isValid", "ecgDataId", "k", "(Landroid/content/Context;ZLcom/heytap/health/cardiovascular/bean/QuickCheckupTargetCardType;Lcom/heytap/databaseengine/model/AssessmentRecord;ZLjava/lang/String;Landroidx/compose/runtime/Composer;II)V", "cardiovascular_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQuicklyCheckCardList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuicklyCheckCardList.kt\ncom/heytap/health/cardiovascular/ui/quicklycheckdetail/QuicklyCheckCardListKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,168:1\n774#2:169\n865#2,2:170\n1878#2,3:172\n774#2:175\n865#2,2:176\n774#2:178\n865#2,2:179\n774#2:181\n865#2,2:182\n1056#2:184\n1869#2,2:185\n774#2:187\n865#2,2:188\n1056#2:190\n1869#2,2:191\n1869#2,2:196\n3829#3:193\n4344#3,2:194\n154#4:198\n154#4:199\n154#4:206\n1225#5,6:200\n*S KotlinDebug\n*F\n+ 1 QuicklyCheckCardList.kt\ncom/heytap/health/cardiovascular/ui/quicklycheckdetail/QuicklyCheckCardListKt\n*L\n42#1:169\n42#1:170,2\n42#1:172,3\n60#1:175\n60#1:176,2\n62#1:178\n62#1:179,2\n62#1:181\n62#1:182,2\n96#1:184\n96#1:185,2\n113#1:187\n113#1:188,2\n113#1:190\n113#1:191,2\n121#1:196,2\n121#1:193\n121#1:194,2\n166#1:198\n55#1:199\n69#1:206\n65#1:200,6\n*E\n"})
/* loaded from: classes8.dex */
public final class o8f {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[QuickCheckupTargetCardType.values().length];
            try {
                iArr[QuickCheckupTargetCardType.Vascular.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[QuickCheckupTargetCardType.Ecg.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[QuickCheckupTargetCardType.HeartRate.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[QuickCheckupTargetCardType.Stress.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[QuickCheckupTargetCardType.BloodOxygen.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[QuickCheckupTargetCardType.WristTemp.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[QuickCheckupTargetCardType.Sleep.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 QuicklyCheckCardList.kt\ncom/heytap/health/cardiovascular/ui/quicklycheckdetail/QuicklyCheckCardListKt\n*L\n1#1,328:1\n96#2:329\n*E\n"})
    public static final class b<T> implements Comparator {
        public final /* synthetic */ QuickCheckupTargetCardType[] i;

        public b(QuickCheckupTargetCardType[] quickCheckupTargetCardTypeArr) {
            this.i = quickCheckupTargetCardTypeArr;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Integer.valueOf(ArraysKt.indexOf(this.i, (QuickCheckupTargetCardType) t)), Integer.valueOf(ArraysKt.indexOf(this.i, (QuickCheckupTargetCardType) t2)));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 QuicklyCheckCardList.kt\ncom/heytap/health/cardiovascular/ui/quicklycheckdetail/QuicklyCheckCardListKt\n*L\n1#1,328:1\n113#2:329\n*E\n"})
    public static final class c<T> implements Comparator {
        public final /* synthetic */ QuickCheckupTargetCardType[] i;

        public c(QuickCheckupTargetCardType[] quickCheckupTargetCardTypeArr) {
            this.i = quickCheckupTargetCardTypeArr;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Integer.valueOf(ArraysKt.indexOf(this.i, (QuickCheckupTargetCardType) t)), Integer.valueOf(ArraysKt.indexOf(this.i, (QuickCheckupTargetCardType) t2)));
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void k(@NotNull final Context context, final boolean z, @NotNull final QuickCheckupTargetCardType cardType, @NotNull final AssessmentRecord data, final boolean z2, @Nullable String str, @Nullable Composer composer, final int i, final int i2) {
        int i3;
        final String str2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        Object obj;
        String string;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        Intrinsics.checkNotNullParameter(data, "data");
        Composer composerStartRestartGroup = composer.startRestartGroup(1844428786);
        if ((i & 48) == 0) {
            i3 = (composerStartRestartGroup.changed(z) ? 32 : 16) | i;
        } else {
            i3 = i;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changed(cardType.ordinal()) ? 256 : 128;
        }
        if ((i & ConfigPackage.FRAME_SIZE_4) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(data) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= composerStartRestartGroup.changed(z2) ? 16384 : 8192;
        }
        int i4 = i2 & 32;
        if (i4 != 0) {
            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if ((196608 & i) == 0) {
            i3 |= composerStartRestartGroup.changed(str) ? 131072 : 65536;
        }
        if ((74897 & i3) == 74896 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            str2 = str;
        } else {
            str2 = i4 != 0 ? "" : str;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1844428786, i3, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetail.addTargetCard (QuicklyCheckCardList.kt:143)");
            }
            switch (a.$EnumSwitchMapping$0[cardType.ordinal()]) {
                case 1:
                    composerStartRestartGroup.startReplaceGroup(1861604509);
                    Float pwv = data.getPwv();
                    Intrinsics.checkNotNullExpressionValue(pwv, "getPwv(...)");
                    float fFloatValue = pwv.floatValue();
                    Integer degreeVascularElasticity = data.getDegreeVascularElasticity();
                    Intrinsics.checkNotNullExpressionValue(degreeVascularElasticity, "getDegreeVascularElasticity(...)");
                    QuicklyCheckupTargetCardComposeKt.Y(fFloatValue, degreeVascularElasticity.intValue(), null, composerStartRestartGroup, RendererCapabilities.DECODER_SUPPORT_MASK);
                    composerStartRestartGroup.endReplaceGroup();
                    break;
                case 2:
                    composerStartRestartGroup.startReplaceGroup(1861736104);
                    if (!com.heytap.health.cardiovascular.util.b.INSTANCE.o(data)) {
                        int i5 = i3;
                        Integer ecgDiagnosisResults = data.getEcgDiagnosisResults();
                        Intrinsics.checkNotNullExpressionValue(ecgDiagnosisResults, "getEcgDiagnosisResults(...)");
                        QuicklyCheckupTargetCardComposeKt.C(str2, ecgDiagnosisResults.intValue(), z, composerStartRestartGroup, ((i5 << 3) & 896) | ((i5 >> 15) & 14));
                        composerStartRestartGroup.endReplaceGroup();
                        break;
                    } else {
                        composerStartRestartGroup.endReplaceGroup();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            function2 = new Function2() { // from class: com.oplus.aiunit.vision.m8f
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj2, Object obj3) {
                                    return o8f.l(context, z, cardType, data, z2, str2, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                                }
                            };
                            scopeUpdateScopeEndRestartGroup.updateScope(function2);
                        }
                        return;
                    }
                case 3:
                    composerStartRestartGroup.startReplaceGroup(-1325406545);
                    Integer heartRate = data.getHeartRate();
                    Intrinsics.checkNotNullExpressionValue(heartRate, "getHeartRate(...)");
                    QuicklyCheckupTargetCardComposeKt.G(heartRate.intValue(), composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                    break;
                case 4:
                    composerStartRestartGroup.startReplaceGroup(-1325404071);
                    Integer stress = data.getStress();
                    Intrinsics.checkNotNullExpressionValue(stress, "getStress(...)");
                    int iIntValue = stress.intValue();
                    Map mapF = GsonUtil.f(data.getExtra());
                    QuicklyCheckupTargetCardComposeKt.V(iIntValue, (mapF == null || (obj = mapF.get("hrvRecentTime")) == null || (string = obj.toString()) == null || (intOrNull = StringsKt.toIntOrNull(string)) == null) ? 0 : intOrNull.intValue(), composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                    break;
                case 5:
                    composerStartRestartGroup.startReplaceGroup(-1325399220);
                    Integer spo2 = data.getSpo2();
                    Intrinsics.checkNotNullExpressionValue(spo2, "getSpo2(...)");
                    QuicklyCheckupTargetCardComposeKt.x(spo2.intValue(), composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                    break;
                case 6:
                    composerStartRestartGroup.startReplaceGroup(-1325396721);
                    QuicklyCheckupTargetCardComposeKt.b0((WristTemperatureInfo) com.heytap.health.cardiovascular.util.b.INSTANCE.u(data.getWristTemperatureInfo(), WristTemperatureInfo.class), z2, composerStartRestartGroup, (i3 >> 9) & 112);
                    composerStartRestartGroup.endReplaceGroup();
                    break;
                case 7:
                    composerStartRestartGroup.startReplaceGroup(-1325391382);
                    QuicklyCheckupTargetCardComposeKt.P(data, z2, composerStartRestartGroup, (i3 >> 9) & 126);
                    composerStartRestartGroup.endReplaceGroup();
                    break;
                default:
                    composerStartRestartGroup.startReplaceGroup(-1325422686);
                    composerStartRestartGroup.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
            }
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(12)), composerStartRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            function2 = new Function2() { // from class: com.oplus.aiunit.vision.n8f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return o8f.m(context, z, cardType, data, z2, str2, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                }
            };
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
    }

    public static final Unit l(Context context, boolean z, QuickCheckupTargetCardType quickCheckupTargetCardType, AssessmentRecord assessmentRecord, boolean z2, String str, int i, int i2, Composer composer, int i3) {
        k(context, z, quickCheckupTargetCardType, assessmentRecord, z2, str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final Unit m(Context context, boolean z, QuickCheckupTargetCardType quickCheckupTargetCardType, AssessmentRecord assessmentRecord, boolean z2, String str, int i, int i2, Composer composer, int i3) {
        k(context, z, quickCheckupTargetCardType, assessmentRecord, z2, str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    @NotNull
    public static final List<Function2<Composer, Integer, Unit>> n(@NotNull final Activity activity, @NotNull final AssessmentRecord assessmentRecord, final boolean z, @NotNull final Function0<String> function0) {
        final Activity activity2 = activity;
        final AssessmentRecord data = assessmentRecord;
        final boolean z2 = z;
        Intrinsics.checkNotNullParameter(activity2, "activity");
        Intrinsics.checkNotNullParameter(data, "data");
        final Function0<String> ecgIdProvider = function0;
        Intrinsics.checkNotNullParameter(ecgIdProvider, "ecgIdProvider");
        f2b.o("build60sDetailComposeCardList", "build60sDetailComposeCardList() ");
        ArrayList arrayList = new ArrayList();
        arrayList.add(bo3.a.f());
        List<y4h> listI = com.heytap.health.cardiovascular.util.b.INSTANCE.i(data);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listI) {
            if (((y4h) obj).getIsRisk()) {
                arrayList2.add(obj);
            }
        }
        int i = 0;
        for (Object obj2 : arrayList2) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            final y4h y4hVar = (y4h) obj2;
            arrayList.add(ComposableLambdaKt.composableLambdaInstance(184318289, true, new Function2() { // from class: com.oplus.aiunit.vision.e8f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return o8f.s(y4hVar, data, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }));
            i = i2;
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : listI) {
            if (!((y4h) obj3).getIsRisk()) {
                arrayList3.add(obj3);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj4 : arrayList3) {
            Integer state = ((y4h) obj4).getState();
            if (state != null && state.intValue() == 0) {
                arrayList4.add(obj4);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        for (Object obj5 : arrayList3) {
            Integer state2 = ((y4h) obj5).getState();
            if (state2 == null || state2.intValue() != 0) {
                arrayList5.add(obj5);
            }
        }
        final List listPlus = CollectionsKt.plus((Collection) arrayList4, (Iterable) arrayList5);
        if (!arrayList3.isEmpty()) {
            arrayList.add(ComposableLambdaKt.composableLambdaInstance(1939079805, true, new Function2() { // from class: com.oplus.aiunit.vision.f8f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj6, Object obj7) {
                    return o8f.u(activity2, data, listPlus, z2, (Composer) obj6, ((Integer) obj7).intValue());
                }
            }));
        }
        arrayList.add(bo3.a.e());
        QuickCheckupTargetCardType[] quickCheckupTargetCardTypeArr = {QuickCheckupTargetCardType.Ecg, QuickCheckupTargetCardType.Vascular, QuickCheckupTargetCardType.HeartRate, QuickCheckupTargetCardType.BloodOxygen, QuickCheckupTargetCardType.Stress, QuickCheckupTargetCardType.WristTemp, QuickCheckupTargetCardType.Sleep};
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        b.Companion companion = com.heytap.health.cardiovascular.util.b.INSTANCE;
        String focusMeasurementItems = data.getFocusMeasurementItems();
        Intrinsics.checkNotNullExpressionValue(focusMeasurementItems, "getFocusMeasurementItems(...)");
        List listW = b.Companion.w(companion, focusMeasurementItems, false, 2, null);
        String validMeasurementItems = data.getValidMeasurementItems();
        Intrinsics.checkNotNullExpressionValue(validMeasurementItems, "getValidMeasurementItems(...)");
        final List listW2 = b.Companion.w(companion, validMeasurementItems, false, 2, null);
        boolean zS = companion.s(data);
        for (final QuickCheckupTargetCardType quickCheckupTargetCardType : CollectionsKt.sortedWith(listW, new b(quickCheckupTargetCardTypeArr))) {
            arrayList.add(ComposableLambdaKt.composableLambdaInstance(-1824429964, true, new Function2() { // from class: com.oplus.aiunit.vision.g8f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj6, Object obj7) {
                    return o8f.o(activity2, z2, quickCheckupTargetCardType, data, listW2, ecgIdProvider, (Composer) obj6, ((Integer) obj7).intValue());
                }
            }));
            linkedHashSet.add(quickCheckupTargetCardType);
            ecgIdProvider = function0;
        }
        if (zS) {
            QuickCheckupTargetCardType quickCheckupTargetCardType2 = QuickCheckupTargetCardType.Sleep;
            if (!linkedHashSet.contains(quickCheckupTargetCardType2)) {
                arrayList.add(ComposableLambdaKt.composableLambdaInstance(2070535910, true, new Function2() { // from class: com.oplus.aiunit.vision.h8f
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj6, Object obj7) {
                        return o8f.p(activity2, z2, data, listW2, (Composer) obj6, ((Integer) obj7).intValue());
                    }
                }));
                linkedHashSet.add(quickCheckupTargetCardType2);
            }
        }
        ArrayList arrayList6 = new ArrayList();
        for (Object obj6 : listW2) {
            if (!linkedHashSet.contains((QuickCheckupTargetCardType) obj6)) {
                arrayList6.add(obj6);
            }
        }
        for (final QuickCheckupTargetCardType quickCheckupTargetCardType3 : CollectionsKt.sortedWith(arrayList6, new c(quickCheckupTargetCardTypeArr))) {
            arrayList.add(ComposableLambdaKt.composableLambdaInstance(1700111133, true, new Function2() { // from class: com.oplus.aiunit.vision.i8f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj7, Object obj8) {
                    return o8f.q(activity2, z2, quickCheckupTargetCardType3, data, listW2, function0, (Composer) obj7, ((Integer) obj8).intValue());
                }
            }));
            linkedHashSet.add(quickCheckupTargetCardType3);
            activity2 = activity;
            data = assessmentRecord;
            z2 = z;
        }
        ArrayList<QuickCheckupTargetCardType> arrayList7 = new ArrayList();
        for (int i3 = 0; i3 < 7; i3++) {
            QuickCheckupTargetCardType quickCheckupTargetCardType4 = quickCheckupTargetCardTypeArr[i3];
            if (!linkedHashSet.contains(quickCheckupTargetCardType4)) {
                arrayList7.add(quickCheckupTargetCardType4);
            }
        }
        for (final QuickCheckupTargetCardType quickCheckupTargetCardType5 : arrayList7) {
            if (quickCheckupTargetCardType5 == QuickCheckupTargetCardType.WristTemp || quickCheckupTargetCardType5 == QuickCheckupTargetCardType.Sleep) {
                arrayList.add(ComposableLambdaKt.composableLambdaInstance(-1013044841, true, new Function2() { // from class: com.oplus.aiunit.vision.j8f
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj7, Object obj8) {
                        return o8f.r(activity, z, quickCheckupTargetCardType5, assessmentRecord, listW2, (Composer) obj7, ((Integer) obj8).intValue());
                    }
                }));
                linkedHashSet.add(quickCheckupTargetCardType5);
            }
        }
        f2b.c("QuicklyCheckupDetailActivity", "haveAddType = " + CollectionsKt.toList(linkedHashSet));
        oy2 oy2Var = oy2.a;
        String validMeasurementItems2 = assessmentRecord.getValidMeasurementItems();
        Intrinsics.checkNotNullExpressionValue(validMeasurementItems2, "getValidMeasurementItems(...)");
        final String strB = oy2Var.b(activity, validMeasurementItems2, com.heytap.health.cardiovascular.util.b.INSTANCE.o(assessmentRecord), true);
        if (strB.length() > 0) {
            arrayList.add(ComposableLambdaKt.composableLambdaInstance(1386305605, true, new Function2() { // from class: com.oplus.aiunit.vision.k8f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj7, Object obj8) {
                    return o8f.t(strB, (Composer) obj7, ((Integer) obj8).intValue());
                }
            }));
        }
        arrayList.add(bo3.a.d());
        return arrayList;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit o(Activity activity, boolean z, QuickCheckupTargetCardType quickCheckupTargetCardType, AssessmentRecord assessmentRecord, List list, Function0 function0, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1824429964, i, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetail.build60sDetailComposeCardList.<anonymous>.<anonymous> (QuicklyCheckCardList.kt:97)");
            }
            k(activity, z, quickCheckupTargetCardType, assessmentRecord, list.contains(quickCheckupTargetCardType), (String) function0.invoke(), composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit p(Activity activity, boolean z, AssessmentRecord assessmentRecord, List list, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2070535910, i, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetail.build60sDetailComposeCardList.<anonymous> (QuicklyCheckCardList.kt:106)");
            }
            QuickCheckupTargetCardType quickCheckupTargetCardType = QuickCheckupTargetCardType.Sleep;
            k(activity, z, quickCheckupTargetCardType, assessmentRecord, list.contains(quickCheckupTargetCardType), "", composer, 196992, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit q(Activity activity, boolean z, QuickCheckupTargetCardType quickCheckupTargetCardType, AssessmentRecord assessmentRecord, List list, Function0 function0, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1700111133, i, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetail.build60sDetailComposeCardList.<anonymous>.<anonymous> (QuicklyCheckCardList.kt:114)");
            }
            k(activity, z, quickCheckupTargetCardType, assessmentRecord, list.contains(quickCheckupTargetCardType), (String) function0.invoke(), composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit r(Activity activity, boolean z, QuickCheckupTargetCardType quickCheckupTargetCardType, AssessmentRecord assessmentRecord, List list, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1013044841, i, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetail.build60sDetailComposeCardList.<anonymous>.<anonymous> (QuicklyCheckCardList.kt:124)");
            }
            k(activity, z, quickCheckupTargetCardType, assessmentRecord, list.contains(quickCheckupTargetCardType), "", composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit s(y4h y4hVar, AssessmentRecord assessmentRecord, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(184318289, i, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetail.build60sDetailComposeCardList.<anonymous>.<anonymous> (QuicklyCheckCardList.kt:43)");
            }
            if (y4hVar instanceof y4h.a) {
                composer.startReplaceGroup(1036219145);
                Integer ecgDiagnosisResults = assessmentRecord.getEcgDiagnosisResults();
                Intrinsics.checkNotNullExpressionValue(ecgDiagnosisResults, "getEcgDiagnosisResults(...)");
                kdf.x(ecgDiagnosisResults.intValue(), assessmentRecord.getHeartRate(), composer, 0);
                composer.endReplaceGroup();
            } else {
                if (y4hVar instanceof y4h.c) {
                    composer.startReplaceGroup(1036222643);
                    Float pwv = assessmentRecord.getPwv();
                    Intrinsics.checkNotNullExpressionValue(pwv, "getPwv(...)");
                    float fFloatValue = pwv.floatValue();
                    Integer state = y4hVar.getState();
                    int iIntValue = state != null ? state.intValue() : 0;
                    UserBodyInfo userBodyInfo = (UserBodyInfo) com.heytap.health.cardiovascular.util.b.INSTANCE.u(assessmentRecord.getUserBodyInfo(), UserBodyInfo.class);
                    kdf.T(fFloatValue, iIntValue, userBodyInfo != null ? userBodyInfo.getAge() : null, composer, 0);
                    composer.endReplaceGroup();
                } else if (y4hVar instanceof y4h.d) {
                    composer.startReplaceGroup(1036230309);
                    TempCrossAnalysis analysis = ((y4h.d) y4hVar).getAnalysis();
                    kdf.X(analysis != null ? analysis.getAnalysisResult() : null, composer, 0);
                    composer.endReplaceGroup();
                } else {
                    if (!(y4hVar instanceof y4h.b)) {
                        composer.startReplaceGroup(1036217637);
                        composer.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    composer.startReplaceGroup(1036233619);
                    y4h.b bVar = (y4h.b) y4hVar;
                    kdf.H(bVar.getWeekSnoreAnalysis(), bVar.getSingleOsa(), composer, 0);
                    composer.endReplaceGroup();
                }
            }
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(12)), composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit t(String str, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1386305605, i, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetail.build60sDetailComposeCardList.<anonymous> (QuicklyCheckCardList.kt:135)");
            }
            QuicklyCheckupTargetCardComposeKt.J(str, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit u(final Activity activity, final AssessmentRecord assessmentRecord, List list, boolean z, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1939079805, i, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetail.build60sDetailComposeCardList.<anonymous> (QuicklyCheckCardList.kt:64)");
            }
            boolean zChangedInstance = composer.changedInstance(activity) | composer.changedInstance(assessmentRecord);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.l8f
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return o8f.v(activity, assessmentRecord, ((Integer) obj).intValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            Function1 function1 = (Function1) objRememberedValue;
            if (!z) {
                function1 = null;
            }
            kdf.B(list, function1, composer, 0);
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(12)), composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit v(Activity activity, AssessmentRecord assessmentRecord, int i) {
        QuicklyCheckupNoRiskDetailActivity.INSTANCE.a(activity, assessmentRecord, i);
        return Unit.INSTANCE;
    }
}
