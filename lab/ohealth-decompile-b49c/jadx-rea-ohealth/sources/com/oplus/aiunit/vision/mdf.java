package com.oplus.aiunit.vision;

import android.content.res.Resources;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.AssessmentRecord;
import com.heytap.health.cardiovascular.bean.QuickCheckupTargetCardType;
import com.heytap.health.cardiovascular.model.CardioHistoryInfo;
import com.heytap.health.cardiovascular.model.HrvFocusBehaviorItem;
import com.heytap.health.cardiovascular.model.HrvInfo;
import com.heytap.health.cardiovascular.model.SingleOsaInfo;
import com.heytap.health.cardiovascular.model.SingleSleepInfo;
import com.heytap.health.cardiovascular.model.TempCrossAnalysis;
import com.heytap.health.cardiovascular.model.TimeToIntValueInfoWithBaseLine;
import com.heytap.health.cardiovascular.model.VascularAgeInfo;
import com.heytap.health.cardiovascular.model.WristTemperatureInfo;
import com.heytap.health.cardiovascular.util.QuicklyCheckupV2DateUtil;
import com.heytap.health.cardiovascular.util.b;
import com.oplus.aiunit.vision.mdf;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u000f\u0014\u0015\u0016\u000f\u0017\u0018\u0012\u0019\u001a\u001b\u001c\u001d\u001e\u001f BS\b\u0004\u0012H\u0010\f\u001aD\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0015\u0012\u0013\u0018\u00010\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\t0\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0010RY\u0010\f\u001aD\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0015\u0012\u0013\u0018\u00010\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\t0\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\u0082\u0001\u000f!\"#$%&'()*+,-./¨\u00060"}, d2 = {"Lcom/oplus/aiunit/vision/mdf;", "", "Lkotlin/Function2;", "Lcom/heytap/databaseengine/model/AssessmentRecord;", "Lkotlin/ParameterName;", "name", "assessment", "Landroid/content/res/Resources;", "resources", "Lkotlin/Pair;", "", "", "isRisk2StringBlock", "<init>", "(Lkotlin/jvm/functions/Function2;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/databaseengine/model/AssessmentRecord;)Ljava/lang/Boolean;", "Lkotlin/jvm/functions/Function2;", "b", "()Lkotlin/jvm/functions/Function2;", "d", "e", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.OBJECT_TYPE_MANIFEST, "n", "k", "c", CmcdData.STREAM_TYPE_LIVE, "j", "o", "g", CmcdData.STREAMING_FORMAT_HLS, "f", "Lcom/oplus/aiunit/vision/mdf$a;", "Lcom/oplus/aiunit/vision/mdf$b;", "Lcom/oplus/aiunit/vision/mdf$c;", "Lcom/oplus/aiunit/vision/mdf$d;", "Lcom/oplus/aiunit/vision/mdf$e;", "Lcom/oplus/aiunit/vision/mdf$f;", "Lcom/oplus/aiunit/vision/mdf$g;", "Lcom/oplus/aiunit/vision/mdf$h;", "Lcom/oplus/aiunit/vision/mdf$i;", "Lcom/oplus/aiunit/vision/mdf$j;", "Lcom/oplus/aiunit/vision/mdf$k;", "Lcom/oplus/aiunit/vision/mdf$l;", "Lcom/oplus/aiunit/vision/mdf$m;", "Lcom/oplus/aiunit/vision/mdf$n;", "Lcom/oplus/aiunit/vision/mdf$o;", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public abstract class mdf {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function2<AssessmentRecord, Resources, Pair<Boolean, String>> isRisk2StringBlock;

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/mdf$a;", "Lcom/oplus/aiunit/vision/mdf;", "<init>", "()V", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends mdf {

        @NotNull
        public static final a b = new a();

        public a() {
            super(new Function2() { // from class: com.oplus.aiunit.vision.ldf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return mdf.a.d((AssessmentRecord) obj, (Resources) obj2);
                }
            }, null);
        }

        public static final Pair d(AssessmentRecord data, Resources resources) throws Resources.NotFoundException {
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(data, "data");
            Integer spo2 = data.getSpo2();
            b.Companion companion = com.heytap.health.cardiovascular.util.b.INSTANCE;
            String validMeasurementItems = data.getValidMeasurementItems();
            Intrinsics.checkNotNullExpressionValue(validMeasurementItems, "getValidMeasurementItems(...)");
            String string = null;
            if (!b.Companion.w(companion, validMeasurementItems, false, 2, null).contains(QuickCheckupTargetCardType.BloodOxygen) || spo2 == null) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(spo2.intValue() < 90);
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE) && resources != null) {
                string = resources.getString(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_blood_oxygen_risk_low);
            }
            return TuplesKt.to(boolValueOf, string);
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/mdf$b;", "Lcom/oplus/aiunit/vision/mdf;", "<init>", "()V", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends mdf {

        @NotNull
        public static final b b = new b();

        public b() {
            super(new Function2() { // from class: com.oplus.aiunit.vision.ndf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return mdf.b.d((AssessmentRecord) obj, (Resources) obj2);
                }
            }, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Pair d(AssessmentRecord data, Resources resources) {
            Intrinsics.checkNotNullParameter(data, "data");
            return TuplesKt.to(null, null);
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/mdf$c;", "Lcom/oplus/aiunit/vision/mdf;", "<init>", "()V", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends mdf {

        @NotNull
        public static final c b = new c();

        public c() {
            super(new Function2() { // from class: com.oplus.aiunit.vision.odf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return mdf.c.d((AssessmentRecord) obj, (Resources) obj2);
                }
            }, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Pair d(AssessmentRecord data, Resources resources) {
            Intrinsics.checkNotNullParameter(data, "data");
            return TuplesKt.to(null, null);
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/mdf$d;", "Lcom/oplus/aiunit/vision/mdf;", "<init>", "()V", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d extends mdf {

        @NotNull
        public static final d b = new d();

        public d() {
            super(new Function2() { // from class: com.oplus.aiunit.vision.pdf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return mdf.d.d((AssessmentRecord) obj, (Resources) obj2);
                }
            }, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Pair d(AssessmentRecord data, Resources resources) {
            Object obj;
            Intrinsics.checkNotNullParameter(data, "data");
            b.Companion companion = com.heytap.health.cardiovascular.util.b.INSTANCE;
            String validMeasurementItems = data.getValidMeasurementItems();
            Intrinsics.checkNotNullExpressionValue(validMeasurementItems, "getValidMeasurementItems(...)");
            if (b.Companion.w(companion, validMeasurementItems, false, 2, null).contains(QuickCheckupTargetCardType.Ecg)) {
                Object string = resources != null ? resources.getString(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_ecg_risk_item, resources != null ? resources.getString(oy2.a.a(data.getEcgDiagnosisResults())) : null) : null;
                objValueOf = Boolean.valueOf(SetsKt.setOf((Object[]) new Integer[]{1, 2, 3, 4, 5, 6, 7, 8}).contains(data.getEcgDiagnosisResults()));
                obj = string;
            } else {
                obj = null;
            }
            return TuplesKt.to(objValueOf, obj);
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/mdf$e;", "Lcom/oplus/aiunit/vision/mdf;", "<init>", "()V", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class e extends mdf {

        @NotNull
        public static final e b = new e();

        public e() {
            super(new Function2() { // from class: com.oplus.aiunit.vision.qdf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return mdf.e.d((AssessmentRecord) obj, (Resources) obj2);
                }
            }, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Pair d(AssessmentRecord data, Resources resources) throws Resources.NotFoundException {
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(data, "data");
            Integer heartRate = data.getHeartRate();
            b.Companion companion = com.heytap.health.cardiovascular.util.b.INSTANCE;
            String validMeasurementItems = data.getValidMeasurementItems();
            Intrinsics.checkNotNullExpressionValue(validMeasurementItems, "getValidMeasurementItems(...)");
            String string = null;
            if (!b.Companion.w(companion, validMeasurementItems, false, 2, null).contains(QuickCheckupTargetCardType.HeartRate) || heartRate == null) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(heartRate.intValue() <= 50 || heartRate.intValue() >= 100);
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                Intrinsics.checkNotNull(heartRate);
                if (heartRate.intValue() <= 50) {
                    if (resources != null) {
                        string = resources.getString(com.heytap.health.cardiovascular.R$string.health_cardiovascular_ecg_arr_hr_low);
                    }
                } else if (resources != null) {
                    string = resources.getString(com.heytap.health.cardiovascular.R$string.health_cardiovascular_ecg_arr_hr_high);
                }
            }
            return TuplesKt.to(boolValueOf, string);
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/mdf$f;", "Lcom/oplus/aiunit/vision/mdf;", "<init>", "()V", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nQuicklyCheckupV2CardType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuicklyCheckupV2CardType.kt\ncom/heytap/health/cardiovascular/bean/QuicklyCheckupRiskFun$HrvFocusAction\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,440:1\n1617#2,9:441\n1869#2:450\n1870#2:453\n1626#2:454\n1#3:451\n1#3:452\n37#4:455\n36#4,3:456\n37#4:459\n36#4,3:460\n37#4:463\n36#4,3:464\n37#4:467\n36#4,3:468\n37#4:471\n36#4,3:472\n*S KotlinDebug\n*F\n+ 1 QuicklyCheckupV2CardType.kt\ncom/heytap/health/cardiovascular/bean/QuicklyCheckupRiskFun$HrvFocusAction\n*L\n415#1:441,9\n415#1:450\n415#1:453\n415#1:454\n415#1:452\n423#1:455\n423#1:456,3\n424#1:459\n424#1:460,3\n425#1:463\n425#1:464,3\n426#1:467\n426#1:468,3\n427#1:471\n427#1:472,3\n*E\n"})
    public static final class f extends mdf {

        @NotNull
        public static final f b = new f();

        public f() {
            super(new Function2() { // from class: com.oplus.aiunit.vision.rdf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return mdf.f.d((AssessmentRecord) obj, (Resources) obj2);
                }
            }, null);
        }

        public static final Pair d(AssessmentRecord data, Resources resources) throws Resources.NotFoundException {
            String strE;
            List<HrvFocusBehaviorItem> hrvFocusBehaviorList;
            Intrinsics.checkNotNullParameter(data, "data");
            HrvInfo hrvInfo = (HrvInfo) com.heytap.health.cardiovascular.util.b.INSTANCE.u(data.getHrvInfo(), HrvInfo.class);
            boolean z = (hrvInfo == null || (hrvFocusBehaviorList = hrvInfo.getHrvFocusBehaviorList()) == null) ? false : !hrvFocusBehaviorList.isEmpty();
            String string = null;
            if (z && resources != null) {
                Intrinsics.checkNotNull(hrvInfo);
                List<HrvFocusBehaviorItem> hrvFocusBehaviorList2 = hrvInfo.getHrvFocusBehaviorList();
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = hrvFocusBehaviorList2.iterator();
                while (it.hasNext()) {
                    Integer numH = QuicklyCheckupV2DateUtil.INSTANCE.h(Integer.valueOf(((HrvFocusBehaviorItem) it.next()).getBehaviorType()));
                    String string2 = numH != null ? resources.getString(numH.intValue()) : null;
                    if (string2 != null) {
                        arrayList.add(string2);
                    }
                }
                int size = arrayList.size();
                if (size == 1) {
                    int i = com.heytap.health.cardiovascular.R$string.health_cardiovascular_dunhao1;
                    String[] strArr = (String[]) arrayList.toArray(new String[0]);
                    strE = e(resources, i, Arrays.copyOf(strArr, strArr.length));
                } else if (size == 2) {
                    int i2 = com.heytap.health.cardiovascular.R$string.health_cardiovascular_dunhao2;
                    String[] strArr2 = (String[]) arrayList.toArray(new String[0]);
                    strE = e(resources, i2, Arrays.copyOf(strArr2, strArr2.length));
                } else if (size == 3) {
                    int i3 = com.heytap.health.cardiovascular.R$string.health_cardiovascular_dunhao3;
                    String[] strArr3 = (String[]) arrayList.toArray(new String[0]);
                    strE = e(resources, i3, Arrays.copyOf(strArr3, strArr3.length));
                } else if (size == 4) {
                    int i4 = com.heytap.health.cardiovascular.R$string.health_cardiovascular_dunhao4;
                    String[] strArr4 = (String[]) arrayList.toArray(new String[0]);
                    strE = e(resources, i4, Arrays.copyOf(strArr4, strArr4.length));
                } else if (size != 5) {
                    strE = "";
                } else {
                    int i5 = com.heytap.health.cardiovascular.R$string.health_cardiovascular_dunhao5;
                    String[] strArr5 = (String[]) arrayList.toArray(new String[0]);
                    strE = e(resources, i5, Arrays.copyOf(strArr5, strArr5.length));
                }
                string = resources.getString(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_hrv_focus_action_risk_item, strE);
            }
            return TuplesKt.to(Boolean.valueOf(z), string);
        }

        public static final String e(Resources resources, int i, Object... objArr) throws Resources.NotFoundException {
            String string = resources.getString(i, Arrays.copyOf(objArr, objArr.length));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/mdf$g;", "Lcom/oplus/aiunit/vision/mdf;", "<init>", "()V", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class g extends mdf {

        @NotNull
        public static final g b = new g();

        public g() {
            super(new Function2() { // from class: com.oplus.aiunit.vision.sdf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return mdf.g.d((AssessmentRecord) obj, (Resources) obj2);
                }
            }, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Pair d(AssessmentRecord data, Resources resources) {
            Intrinsics.checkNotNullParameter(data, "data");
            HrvInfo hrvInfo = (HrvInfo) com.heytap.health.cardiovascular.util.b.INSTANCE.u(data.getHrvInfo(), HrvInfo.class);
            return TuplesKt.to((hrvInfo != null ? hrvInfo.getHrvState() : 0) > 0 ? Boolean.FALSE : null, null);
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/mdf$h;", "Lcom/oplus/aiunit/vision/mdf;", "<init>", "()V", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class h extends mdf {

        @NotNull
        public static final h b = new h();

        public h() {
            super(new Function2() { // from class: com.oplus.aiunit.vision.tdf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return mdf.h.d((AssessmentRecord) obj, (Resources) obj2);
                }
            }, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Pair d(AssessmentRecord data, Resources resources) {
            Intrinsics.checkNotNullParameter(data, "data");
            HrvInfo hrvInfo = (HrvInfo) com.heytap.health.cardiovascular.util.b.INSTANCE.u(data.getHrvInfo(), HrvInfo.class);
            return TuplesKt.to((hrvInfo != null ? hrvInfo.getHrvWeekState() : 0) > 0 ? Boolean.FALSE : null, null);
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/mdf$i;", "Lcom/oplus/aiunit/vision/mdf;", "<init>", "()V", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class i extends mdf {

        @NotNull
        public static final i b = new i();

        public i() {
            super(new Function2() { // from class: com.oplus.aiunit.vision.udf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return mdf.i.d((AssessmentRecord) obj, (Resources) obj2);
                }
            }, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0047  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static final Pair d(AssessmentRecord data, Resources resources) throws Resources.NotFoundException {
            Object obj;
            Intrinsics.checkNotNullParameter(data, "data");
            CardioHistoryInfo cardioHistoryInfo = (CardioHistoryInfo) com.heytap.health.cardiovascular.util.b.INSTANCE.u(data.getCardioHistoryInfo(), CardioHistoryInfo.class);
            Object string = null;
            List<TimeToIntValueInfoWithBaseLine> restHeartRateHistoryList = cardioHistoryInfo != null ? cardioHistoryInfo.getRestHeartRateHistoryList() : null;
            TimeToIntValueInfoWithBaseLine timeToIntValueInfoWithBaseLine = restHeartRateHistoryList != null ? (TimeToIntValueInfoWithBaseLine) CollectionsKt.lastOrNull((List) restHeartRateHistoryList) : null;
            if (timeToIntValueInfoWithBaseLine == null || timeToIntValueInfoWithBaseLine.getValue() <= 0) {
                obj = null;
            } else if (timeToIntValueInfoWithBaseLine.getHighLine() > 0) {
                int lowLine = timeToIntValueInfoWithBaseLine.getLowLine();
                int highLine = timeToIntValueInfoWithBaseLine.getHighLine();
                int value = timeToIntValueInfoWithBaseLine.getValue();
                boolean z = lowLine > value || value > highLine;
                Object objValueOf = Boolean.valueOf(z);
                if (Intrinsics.areEqual(objValueOf, Boolean.TRUE)) {
                    if (timeToIntValueInfoWithBaseLine.getValue() < timeToIntValueInfoWithBaseLine.getLowLine()) {
                        if (resources != null) {
                            string = resources.getString(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_rest_heart_rate_low);
                        }
                    } else if (resources != null) {
                        string = resources.getString(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_rest_heart_rate_high);
                    }
                }
                obj = string;
                string = objValueOf;
            }
            return TuplesKt.to(string, obj);
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/mdf$j;", "Lcom/oplus/aiunit/vision/mdf;", "<init>", "()V", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class j extends mdf {

        @NotNull
        public static final j b = new j();

        public j() {
            super(new Function2() { // from class: com.oplus.aiunit.vision.vdf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return mdf.j.d((AssessmentRecord) obj, (Resources) obj2);
                }
            }, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Pair d(AssessmentRecord data, Resources resources) throws Resources.NotFoundException {
            LinkedHashMap<Integer, QuicklyCheckupV2DateUtil.Companion.SleepHrChartBar> linkedHashMapA;
            Collection<QuicklyCheckupV2DateUtil.Companion.SleepHrChartBar> collectionValues;
            Intrinsics.checkNotNullParameter(data, "data");
            b.Companion companion = com.heytap.health.cardiovascular.util.b.INSTANCE;
            TempCrossAnalysis tempCrossAnalysis = (TempCrossAnalysis) companion.u(data.getTempCrossAnalysis(), TempCrossAnalysis.class);
            CardioHistoryInfo cardioHistoryInfo = (CardioHistoryInfo) companion.u(data.getCardioHistoryInfo(), CardioHistoryInfo.class);
            String string = null;
            List<TimeToIntValueInfoWithBaseLine> sleepHeartRateHistoryList = cardioHistoryInfo != null ? cardioHistoryInfo.getSleepHeartRateHistoryList() : null;
            QuicklyCheckupV2DateUtil.Companion companion2 = QuicklyCheckupV2DateUtil.INSTANCE;
            if (sleepHeartRateHistoryList == null) {
                sleepHeartRateHistoryList = CollectionsKt.emptyList();
            }
            QuicklyCheckupV2DateUtil.Companion.SleepHrChartInfo sleepHrChartInfoL = companion2.l(tempCrossAnalysis, sleepHeartRateHistoryList);
            QuicklyCheckupV2DateUtil.Companion.SleepHrChartBar sleepHrChartBar = (sleepHrChartInfoL == null || (linkedHashMapA = sleepHrChartInfoL.a()) == null || (collectionValues = linkedHashMapA.values()) == null) ? null : (QuicklyCheckupV2DateUtil.Companion.SleepHrChartBar) CollectionsKt.lastOrNull(collectionValues);
            f2b.c("SleepBaseHr", "lastSleepInfo = " + sleepHrChartBar);
            Boolean boolValueOf = (sleepHrChartBar == null || sleepHrChartBar.getHrValue() <= 0 || sleepHrChartBar == null) ? null : Boolean.valueOf(sleepHrChartBar.getIsRisk());
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE) && resources != null) {
                string = resources.getString(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_sleep_base_hr_risk_item);
            }
            return TuplesKt.to(boolValueOf, string);
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/mdf$k;", "Lcom/oplus/aiunit/vision/mdf;", "<init>", "()V", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class k extends mdf {

        @NotNull
        public static final k b = new k();

        public k() {
            super(new Function2() { // from class: com.oplus.aiunit.vision.wdf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return mdf.k.d((AssessmentRecord) obj, (Resources) obj2);
                }
            }, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Pair d(AssessmentRecord data, Resources resources) throws Resources.NotFoundException {
            Boolean boolValueOf;
            Integer state;
            Integer sleepScore;
            Intrinsics.checkNotNullParameter(data, "data");
            b.Companion companion = com.heytap.health.cardiovascular.util.b.INSTANCE;
            String validMeasurementItems = data.getValidMeasurementItems();
            Intrinsics.checkNotNullExpressionValue(validMeasurementItems, "getValidMeasurementItems(...)");
            boolean z = false;
            String string = null;
            boolean zContains = b.Companion.w(companion, validMeasurementItems, false, 2, null).contains(QuickCheckupTargetCardType.Sleep);
            SingleSleepInfo singleSleepInfo = (SingleSleepInfo) companion.u(data.getSingleSleepInfo(), SingleSleepInfo.class);
            int iIntValue = (singleSleepInfo == null || (sleepScore = singleSleepInfo.getSleepScore()) == null) ? -1 : sleepScore.intValue();
            if (!zContains || singleSleepInfo == null || (state = singleSleepInfo.getState()) == null || state.intValue() != 0) {
                boolValueOf = null;
            } else {
                if (iIntValue != -1 && iIntValue < 60) {
                    z = true;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE) && resources != null) {
                string = resources.getString(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_sleep_score_risk_item);
            }
            return TuplesKt.to(boolValueOf, string);
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/mdf$l;", "Lcom/oplus/aiunit/vision/mdf;", "<init>", "()V", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class l extends mdf {

        @NotNull
        public static final l b = new l();

        public l() {
            super(new Function2() { // from class: com.oplus.aiunit.vision.xdf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return mdf.l.d((AssessmentRecord) obj, (Resources) obj2);
                }
            }, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static final Pair d(AssessmentRecord data, Resources resources) throws Resources.NotFoundException {
            boolean z;
            Boolean boolValueOf;
            Integer osaLevel;
            Integer state;
            Intrinsics.checkNotNullParameter(data, "data");
            SingleOsaInfo singleOsaInfo = (SingleOsaInfo) com.heytap.health.cardiovascular.util.b.INSTANCE.u(data.getSingleOsaInfo(), SingleOsaInfo.class);
            int iIntValue = -1;
            if (singleOsaInfo == null || (state = singleOsaInfo.getState()) == null || state.intValue() != 0) {
                z = false;
            } else {
                Integer osaLevel2 = singleOsaInfo.getOsaLevel();
                if ((osaLevel2 != null ? osaLevel2.intValue() : -1) >= 0) {
                    z = true;
                }
            }
            String string = null;
            if (z) {
                if (singleOsaInfo != null && (osaLevel = singleOsaInfo.getOsaLevel()) != null) {
                    iIntValue = osaLevel.intValue();
                }
                boolValueOf = Boolean.valueOf(iIntValue > 0);
            } else {
                boolValueOf = null;
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE) && resources != null) {
                string = resources.getString(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_sleep_snore_desc_title);
            }
            return TuplesKt.to(boolValueOf, string);
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/mdf$m;", "Lcom/oplus/aiunit/vision/mdf;", "<init>", "()V", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class m extends mdf {

        @NotNull
        public static final m b = new m();

        public m() {
            super(new Function2() { // from class: com.oplus.aiunit.vision.ydf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return mdf.m.d((AssessmentRecord) obj, (Resources) obj2);
                }
            }, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Pair d(AssessmentRecord data, Resources resources) throws Resources.NotFoundException {
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(data, "data");
            Float pwv = data.getPwv();
            b.Companion companion = com.heytap.health.cardiovascular.util.b.INSTANCE;
            String validMeasurementItems = data.getValidMeasurementItems();
            Intrinsics.checkNotNullExpressionValue(validMeasurementItems, "getValidMeasurementItems(...)");
            String string = null;
            if (!b.Companion.w(companion, validMeasurementItems, false, 2, null).contains(QuickCheckupTargetCardType.Vascular) || pwv == null) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(pwv.floatValue() >= 8.5f);
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                Intrinsics.checkNotNull(pwv);
                if (pwv.floatValue() >= 10.0f) {
                    if (resources != null) {
                        string = resources.getString(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_vascular_high_risk_item);
                    }
                } else if (resources != null) {
                    string = resources.getString(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_vascular_low_risk_item);
                }
            }
            return TuplesKt.to(boolValueOf, string);
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/mdf$n;", "Lcom/oplus/aiunit/vision/mdf;", "<init>", "()V", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class n extends mdf {

        @NotNull
        public static final n b = new n();

        public n() {
            super(new Function2() { // from class: com.oplus.aiunit.vision.zdf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return mdf.n.d((AssessmentRecord) obj, (Resources) obj2);
                }
            }, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Pair d(AssessmentRecord data, Resources resources) {
            Boolean boolValueOf;
            Integer compareSameAge;
            Integer compareSameAge2;
            Intrinsics.checkNotNullParameter(data, "data");
            VascularAgeInfo vascularAgeInfo = (VascularAgeInfo) com.heytap.health.cardiovascular.util.b.INSTANCE.u(data.getVascularAgeInfo(), VascularAgeInfo.class);
            if (vascularAgeInfo == null || ((compareSameAge = vascularAgeInfo.getCompareSameAge()) != null && compareSameAge.intValue() == 0)) {
                boolValueOf = null;
            } else {
                boolean z = false;
                if (vascularAgeInfo != null && (compareSameAge2 = vascularAgeInfo.getCompareSameAge()) != null && compareSameAge2.intValue() == 2) {
                    z = true;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            Intrinsics.areEqual(boolValueOf, Boolean.TRUE);
            return TuplesKt.to(boolValueOf, null);
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/mdf$o;", "Lcom/oplus/aiunit/vision/mdf;", "<init>", "()V", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class o extends mdf {

        @NotNull
        public static final o b = new o();

        public o() {
            super(new Function2() { // from class: com.oplus.aiunit.vision.aef
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return mdf.o.d((AssessmentRecord) obj, (Resources) obj2);
                }
            }, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Pair d(AssessmentRecord data, Resources resources) throws Resources.NotFoundException {
            Boolean second;
            Float first;
            String string;
            Integer state;
            Intrinsics.checkNotNullParameter(data, "data");
            b.Companion companion = com.heytap.health.cardiovascular.util.b.INSTANCE;
            String validMeasurementItems = data.getValidMeasurementItems();
            Intrinsics.checkNotNullExpressionValue(validMeasurementItems, "getValidMeasurementItems(...)");
            boolean z = false;
            String string2 = null;
            boolean zContains = b.Companion.w(companion, validMeasurementItems, false, 2, null).contains(QuickCheckupTargetCardType.WristTemp);
            WristTemperatureInfo wristTemperatureInfo = (WristTemperatureInfo) companion.u(data.getWristTemperatureInfo(), WristTemperatureInfo.class);
            if (zContains && wristTemperatureInfo != null && (state = wristTemperatureInfo.getState()) != null && state.intValue() == 0 && wristTemperatureInfo.getWristTempValue() != null) {
                z = true;
            }
            if (z) {
                Intrinsics.checkNotNull(wristTemperatureInfo);
                Float wristTempValue = wristTemperatureInfo.getWristTempValue();
                Intrinsics.checkNotNull(wristTempValue);
                Pair<Float, Boolean> pairM = companion.m(wristTempValue.floatValue());
                first = pairM.getFirst();
                second = pairM.getSecond();
            } else {
                second = null;
                first = null;
            }
            if (Intrinsics.areEqual(second, Boolean.TRUE)) {
                String str = "";
                String str2 = (first == null || first.floatValue() <= 0.0f) ? "" : "+";
                if (resources != null) {
                    int i = com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_sleep_wrist_temp_risk_item;
                    if (first != null && (string = first.toString()) != null) {
                        str = string;
                    }
                    string2 = resources.getString(i, str2 + str);
                }
            }
            return TuplesKt.to(second, string2);
        }
    }

    public /* synthetic */ mdf(Function2 function2, DefaultConstructorMarker defaultConstructorMarker) {
        this(function2);
    }

    @Nullable
    public final Boolean a(@NotNull AssessmentRecord assessment) {
        Intrinsics.checkNotNullParameter(assessment, "assessment");
        return this.isRisk2StringBlock.invoke(assessment, null).getFirst();
    }

    @NotNull
    public final Function2<AssessmentRecord, Resources, Pair<Boolean, String>> b() {
        return this.isRisk2StringBlock;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public mdf(Function2<? super AssessmentRecord, ? super Resources, Pair<Boolean, String>> function2) {
        this.isRisk2StringBlock = function2;
    }
}
