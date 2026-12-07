package com.heytap.health.cardiovascular.util;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.AssessmentRecord;
import com.heytap.health.base.router.TemperatureUnit;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.cardiovascular.R$string;
import com.heytap.health.cardiovascular.bean.QuickCheckupTargetCardType;
import com.heytap.health.cardiovascular.model.DataType;
import com.heytap.health.cardiovascular.model.MultipleSignsAnalysis;
import com.heytap.health.cardiovascular.model.ScoreAnalysis;
import com.heytap.health.cardiovascular.model.SignsData;
import com.heytap.health.cardiovascular.model.SingleOsaInfo;
import com.heytap.health.cardiovascular.model.SingleSleepInfo;
import com.heytap.health.cardiovascular.model.SnoreAnalysis;
import com.heytap.health.cardiovascular.model.SnoreResult;
import com.heytap.health.cardiovascular.model.TempCrossAnalysis;
import com.heytap.health.cardiovascular.model.WristTemperatureInfo;
import com.heytap.health.health.insight.DevSignsData;
import com.heytap.health.health.insight.DevSingleSigns;
import com.heytap.health.health.insight.SignsDataContent;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.oy2;
import com.oplus.aiunit.vision.r1o;
import com.oplus.aiunit.vision.y4h;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/heytap/health/cardiovascular/util/b;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ%\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00062\u0006\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020!2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\"\u0010#J#\u0010'\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00100&2\u0006\u0010%\u001a\u00020$H\u0007¢\u0006\u0004\b'\u0010(J\u0019\u0010,\u001a\u0004\u0018\u00010+2\u0006\u0010*\u001a\u00020)H\u0007¢\u0006\u0004\b,\u0010-J\u0019\u0010/\u001a\u0004\u0018\u00010+2\u0006\u0010.\u001a\u00020)H\u0007¢\u0006\u0004\b/\u0010-J3\u00104\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u00100*\u00020\u00012\b\u00101\u001a\u0004\u0018\u00010\f2\f\u00103\u001a\b\u0012\u0004\u0012\u00028\u000002H\u0007¢\u0006\u0004\b4\u00105J!\u00107\u001a\u00020$2\u0006\u00101\u001a\u00020$2\b\b\u0002\u00106\u001a\u00020\u0010H\u0007¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u0010H\u0007¢\u0006\u0004\b9\u0010:J\u0017\u0010<\u001a\u00020\f2\u0006\u0010;\u001a\u00020\fH\u0007¢\u0006\u0004\b<\u0010=J'\u0010@\u001a\u00020\f2\u0006\u0010;\u001a\u00020\f2\u0006\u0010>\u001a\u00020\f2\u0006\u0010?\u001a\u00020\fH\u0007¢\u0006\u0004\b@\u0010AJ\u0017\u0010B\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\bB\u0010\u0017J\u0017\u0010C\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\bC\u0010\u0017J\u0017\u0010D\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\bD\u0010\u0017J\u0017\u0010E\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\bE\u0010\u0017R\u0014\u0010F\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\bF\u0010G¨\u0006H"}, d2 = {"Lcom/heytap/health/cardiovascular/util/b$a;", "", "<init>", "()V", "Lcom/heytap/databaseengine/model/AssessmentRecord;", "record", "", "Lcom/oplus/aiunit/vision/y4h;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/heytap/databaseengine/model/AssessmentRecord;)Ljava/util/List;", "Landroid/content/Context;", "context", "", "j", "(Landroid/content/Context;Lcom/heytap/databaseengine/model/AssessmentRecord;)Ljava/util/List;", "str", "", "revert", "Lcom/heytap/health/cardiovascular/bean/QuickCheckupTargetCardType;", "v", "(Ljava/lang/String;Z)Ljava/util/List;", "data", CmcdData.STREAMING_FORMAT_SS, "(Lcom/heytap/databaseengine/model/AssessmentRecord;)Z", "Lcom/oplus/aiunit/vision/y4h$a;", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/heytap/databaseengine/model/AssessmentRecord;)Lcom/oplus/aiunit/vision/y4h$a;", "Lcom/oplus/aiunit/vision/y4h$c;", CmcdData.STREAM_TYPE_LIVE, "(Lcom/heytap/databaseengine/model/AssessmentRecord;)Lcom/oplus/aiunit/vision/y4h$c;", "Lcom/oplus/aiunit/vision/y4h$d;", "n", "(Lcom/heytap/databaseengine/model/AssessmentRecord;)Lcom/oplus/aiunit/vision/y4h$d;", "Lcom/oplus/aiunit/vision/y4h$b;", "k", "(Lcom/heytap/databaseengine/model/AssessmentRecord;)Lcom/oplus/aiunit/vision/y4h$b;", "", "originValue", "Lkotlin/Pair;", CmcdData.OBJECT_TYPE_MANIFEST, "(F)Lkotlin/Pair;", "Lcom/heytap/health/cardiovascular/model/MultipleSignsAnalysis;", "signsAnalysis", "Lcom/heytap/health/health/insight/DevSignsData;", "d", "(Lcom/heytap/health/cardiovascular/model/MultipleSignsAnalysis;)Lcom/heytap/health/health/insight/DevSignsData;", "crossData", "b", ExifInterface.GPS_DIRECTION_TRUE, "value", "Ljava/lang/Class;", "clazz", "u", "(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", "isFrom0", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(FZ)F", "t", "()Z", "text", "f", "(Ljava/lang/String;)Ljava/lang/String;", "cusTag", "transResult", "g", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "o", TtmlNode.TAG_P, "q", "r", "TAG", "Ljava/lang/String;", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nQuicklyCheckupDataUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuicklyCheckupDataUtil.kt\ncom/heytap/health/cardiovascular/util/QuicklyCheckupDataUtil$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,649:1\n774#2:650\n865#2,2:651\n1563#2:654\n1634#2,3:655\n1617#2,9:658\n1869#2:667\n1870#2:669\n1626#2:670\n774#2:671\n865#2,2:672\n1563#2:674\n1634#2,3:675\n295#2,2:678\n295#2,2:680\n1563#2:682\n1634#2,3:683\n1563#2:686\n1634#2,3:687\n1563#2:690\n1634#2,3:691\n1563#2:694\n1634#2,3:695\n1563#2:698\n1634#2,3:699\n1563#2:702\n1634#2,3:703\n1563#2:706\n1634#2,3:707\n1563#2:710\n1634#2,3:711\n1563#2:714\n1634#2,3:715\n1563#2:718\n1634#2,3:719\n295#2,2:722\n295#2,2:724\n1563#2:726\n1634#2,3:727\n1563#2:730\n1634#2,3:731\n1563#2:734\n1634#2,3:735\n1563#2:738\n1634#2,3:739\n1563#2:742\n1634#2,3:743\n1563#2:746\n1634#2,3:747\n1563#2:750\n1634#2,3:751\n1563#2:754\n1634#2,3:755\n1563#2:758\n1634#2,3:759\n1#3:653\n1#3:668\n*S KotlinDebug\n*F\n+ 1 QuicklyCheckupDataUtil.kt\ncom/heytap/health/cardiovascular/util/QuicklyCheckupDataUtil$Companion\n*L\n64#1:650\n64#1:651,2\n171#1:654\n171#1:655,3\n198#1:658,9\n198#1:667\n198#1:669\n198#1:670\n201#1:671\n201#1:672,2\n377#1:674\n377#1:675,3\n387#1:678,2\n392#1:680,2\n415#1:682\n415#1:683,3\n416#1:686\n416#1:687,3\n417#1:690\n417#1:691,3\n418#1:694\n418#1:695,3\n426#1:698\n426#1:699,3\n427#1:702\n427#1:703,3\n428#1:706\n428#1:707,3\n429#1:710\n429#1:711,3\n444#1:714\n444#1:715,3\n471#1:718\n471#1:719,3\n483#1:722,2\n489#1:724,2\n511#1:726\n511#1:727,3\n512#1:730\n512#1:731,3\n513#1:734\n513#1:735,3\n514#1:738\n514#1:739,3\n522#1:742\n522#1:743,3\n523#1:746\n523#1:747,3\n524#1:750\n524#1:751,3\n525#1:754\n525#1:755,3\n538#1:758\n538#1:759,3\n198#1:668\n*E\n"})
    /* renamed from: com.heytap.health.cardiovascular.util.b$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final boolean c(List<Long> list) {
            for (int i = 1; i < list.size(); i++) {
                if (list.get(i).longValue() - list.get(i - 1).longValue() < 0) {
                    return false;
                }
            }
            return true;
        }

        public static final boolean e(List<Long> list) {
            for (int i = 1; i < list.size(); i++) {
                if (list.get(i).longValue() - list.get(i - 1).longValue() < 0) {
                    return false;
                }
            }
            return true;
        }

        public static /* synthetic */ List w(Companion companion, String str, boolean z, int i, Object obj) {
            if ((i & 2) != 0) {
                z = false;
            }
            return companion.v(str, z);
        }

        @JvmStatic
        public final float a(float value, boolean isFrom0) {
            r1o r1oVar = r1o.a;
            Context contextA = jf8.a();
            Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
            return r1oVar.f(contextA) == TemperatureUnit.FAHRENHEIT ? isFrom0 ? new BigDecimal(String.valueOf((value * 1.8f) + 32.0f)).setScale(1, RoundingMode.DOWN).floatValue() : new BigDecimal(String.valueOf(value * 1.8f)).setScale(1, RoundingMode.DOWN).floatValue() : value;
        }

        /* JADX WARN: Removed duplicated region for block: B:77:0x014f  */
        /* JADX WARN: Removed duplicated region for block: B:94:0x0176  */
        /* JADX WARN: Removed duplicated region for block: B:96:0x0179  */
        /* JADX WARN: Removed duplicated region for block: B:97:0x017b  */
        @JvmStatic
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final DevSignsData b(@NotNull MultipleSignsAnalysis crossData) {
            ArrayList arrayList;
            Object next;
            Object next2;
            boolean z;
            boolean z2;
            List listEmptyList;
            List listEmptyList2;
            List listEmptyList3;
            List listEmptyList4;
            List listEmptyList5;
            List listEmptyList6;
            List listEmptyList7;
            List listEmptyList8;
            List listEmptyList9;
            boolean z3;
            Intrinsics.checkNotNullParameter(crossData, "crossData");
            List<SignsData> details = crossData.getDetails();
            if (details == null || details.isEmpty()) {
                f2b.g("QuicklyCheckupDataUtil", "error: details is null or empty");
                return null;
            }
            List<Long> timeList = ((SignsData) CollectionsKt.first((List) crossData.getDetails())).getTimeList();
            if (timeList != null) {
                List<Long> list = timeList;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(Long.valueOf(((Number) it.next()).longValue() * 1000));
                }
            } else {
                arrayList = null;
            }
            boolean zC = c(arrayList == null ? CollectionsKt.emptyList() : arrayList);
            if ((arrayList != null ? arrayList.size() : 0) < 2) {
                f2b.g("QuicklyCheckupDataUtil", "timeList error:" + (arrayList != null ? Integer.valueOf(arrayList.size()) : null));
                return null;
            }
            if (!zC) {
                f2b.g("QuicklyCheckupDataUtil", "isDataRight timeList is not sorted");
                return null;
            }
            Iterator<T> it2 = crossData.getDetails().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                Integer type = ((SignsData) next).getType();
                if (type != null && type.intValue() == DataType.SCORE.getType()) {
                    break;
                }
            }
            SignsData signsData = (SignsData) next;
            if (signsData == null) {
                f2b.g("QuicklyCheckupDataUtil", "isDataRight has no scoreData data, " + crossData);
                return null;
            }
            Iterator<T> it3 = crossData.getDetails().iterator();
            while (true) {
                if (!it3.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it3.next();
                if (!Intrinsics.areEqual(((SignsData) next2).getType(), signsData.getType())) {
                    break;
                }
            }
            SignsData signsData2 = (SignsData) next2;
            if (signsData2 == null) {
                f2b.g("QuicklyCheckupDataUtil", "isDataRight has no inSleepData data, " + crossData);
                return null;
            }
            int size = arrayList != null ? arrayList.size() : 0;
            List<Long> values = signsData.getValues();
            if (values != null && values.size() == size) {
                List<Integer> baselines = signsData.getBaselines();
                if (baselines != null && baselines.size() == size) {
                    z = true;
                }
            } else {
                z = false;
            }
            if (z) {
                List<Long> values2 = signsData2.getValues();
                if (values2 != null && values2.size() == size) {
                    List<Integer> baselines2 = signsData2.getBaselines();
                    if (baselines2 != null && baselines2.size() == size) {
                        z3 = true;
                    }
                    if (!z3) {
                    }
                } else {
                    z3 = false;
                    if (!z3) {
                        z2 = true;
                    }
                }
            } else {
                z2 = false;
            }
            if (!z2) {
                f2b.g("QuicklyCheckupDataUtil", "isDataRight size error:" + crossData);
                return null;
            }
            Integer type2 = signsData.getType();
            Intrinsics.checkNotNull(type2);
            int iIntValue = type2.intValue();
            List<Long> values3 = signsData.getValues();
            if (values3 != null) {
                List<Long> list2 = values3;
                listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it4 = list2.iterator();
                while (it4.hasNext()) {
                    listEmptyList.add(String.valueOf(((Number) it4.next()).longValue()));
                }
            } else {
                listEmptyList = CollectionsKt.emptyList();
            }
            List list3 = listEmptyList;
            List<Integer> baselines3 = signsData.getBaselines();
            if (baselines3 != null) {
                List<Integer> list4 = baselines3;
                listEmptyList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
                Iterator<T> it5 = list4.iterator();
                while (it5.hasNext()) {
                    listEmptyList2.add(String.valueOf(((Number) it5.next()).intValue() / 100.0f));
                }
            } else {
                listEmptyList2 = CollectionsKt.emptyList();
            }
            List list5 = listEmptyList2;
            List<Integer> safeUpperLimit = signsData.getSafeUpperLimit();
            if (safeUpperLimit != null) {
                List<Integer> list6 = safeUpperLimit;
                listEmptyList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list6, 10));
                Iterator<T> it6 = list6.iterator();
                while (it6.hasNext()) {
                    listEmptyList3.add(String.valueOf(((Number) it6.next()).intValue()));
                }
            } else {
                listEmptyList3 = CollectionsKt.emptyList();
            }
            List list7 = listEmptyList3;
            List<Integer> safeLowerLimit = signsData.getSafeLowerLimit();
            if (safeLowerLimit != null) {
                List<Integer> list8 = safeLowerLimit;
                listEmptyList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list8, 10));
                Iterator<T> it7 = list8.iterator();
                while (it7.hasNext()) {
                    listEmptyList4.add(String.valueOf(((Number) it7.next()).intValue()));
                }
            } else {
                listEmptyList4 = CollectionsKt.emptyList();
            }
            List list9 = listEmptyList4;
            Integer totalDays = signsData.getTotalDays();
            int iIntValue2 = totalDays != null ? totalDays.intValue() : 1;
            Integer currentDays = signsData.getCurrentDays();
            DevSingleSigns devSingleSigns = new DevSingleSigns(iIntValue, "", "", "", "", list3, list5, list7, list9, iIntValue2, currentDays != null ? currentDays.intValue() : 0);
            Integer type3 = signsData2.getType();
            Intrinsics.checkNotNull(type3);
            int iIntValue3 = type3.intValue();
            List<Long> values4 = signsData2.getValues();
            if (values4 != null) {
                List<Long> list10 = values4;
                listEmptyList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list10, 10));
                Iterator<T> it8 = list10.iterator();
                while (it8.hasNext()) {
                    listEmptyList5.add(String.valueOf(((Number) it8.next()).longValue() * 1000));
                }
            } else {
                listEmptyList5 = CollectionsKt.emptyList();
            }
            List list11 = listEmptyList5;
            List<Integer> baselines4 = signsData2.getBaselines();
            if (baselines4 != null) {
                List<Integer> list12 = baselines4;
                listEmptyList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list12, 10));
                Iterator<T> it9 = list12.iterator();
                while (it9.hasNext()) {
                    listEmptyList6.add(String.valueOf(((Number) it9.next()).intValue()));
                }
            } else {
                listEmptyList6 = CollectionsKt.emptyList();
            }
            List list13 = listEmptyList6;
            List<Integer> safeUpperLimit2 = signsData2.getSafeUpperLimit();
            if (safeUpperLimit2 != null) {
                List<Integer> list14 = safeUpperLimit2;
                listEmptyList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list14, 10));
                Iterator<T> it10 = list14.iterator();
                while (it10.hasNext()) {
                    listEmptyList7.add(String.valueOf(((Number) it10.next()).intValue()));
                }
            } else {
                listEmptyList7 = CollectionsKt.emptyList();
            }
            List list15 = listEmptyList7;
            List<Integer> safeLowerLimit2 = signsData2.getSafeLowerLimit();
            if (safeLowerLimit2 != null) {
                List<Integer> list16 = safeLowerLimit2;
                listEmptyList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list16, 10));
                Iterator<T> it11 = list16.iterator();
                while (it11.hasNext()) {
                    listEmptyList8.add(String.valueOf(((Number) it11.next()).intValue()));
                }
            } else {
                listEmptyList8 = CollectionsKt.emptyList();
            }
            List list17 = listEmptyList8;
            Integer totalDays2 = signsData2.getTotalDays();
            int iIntValue4 = totalDays2 != null ? totalDays2.intValue() : 1;
            Integer currentDays2 = signsData2.getCurrentDays();
            DevSingleSigns devSingleSigns2 = new DevSingleSigns(iIntValue3, "", "", "", "", list11, list13, list15, list17, iIntValue4, currentDays2 != null ? currentDays2.intValue() : 0);
            Long timestamp = crossData.getTimestamp();
            long jLongValue = timestamp != null ? timestamp.longValue() : 0L;
            Integer type4 = crossData.getType();
            int iIntValue5 = type4 != null ? type4.intValue() : 0;
            Integer status = crossData.getStatus();
            int iIntValue6 = status != null ? status.intValue() : 0;
            String code = crossData.getCode();
            if (code == null) {
                code = "";
            }
            String str = code;
            if (arrayList != null) {
                listEmptyList9 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it12 = arrayList.iterator();
                while (it12.hasNext()) {
                    listEmptyList9.add(String.valueOf(((Number) it12.next()).longValue()));
                }
            } else {
                listEmptyList9 = CollectionsKt.emptyList();
            }
            return new DevSignsData(jLongValue, iIntValue5, iIntValue6, str, "", "", "", "", "", "", new SignsDataContent(listEmptyList9, CollectionsKt.listOf((Object[]) new DevSingleSigns[]{devSingleSigns, devSingleSigns2}), null, 4, null), null, null, null, 12288, null);
        }

        /* JADX WARN: Removed duplicated region for block: B:107:0x017b  */
        /* JADX WARN: Removed duplicated region for block: B:109:0x017e  */
        /* JADX WARN: Removed duplicated region for block: B:110:0x0180  */
        /* JADX WARN: Removed duplicated region for block: B:83:0x0143  */
        @JvmStatic
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final DevSignsData d(@NotNull MultipleSignsAnalysis signsAnalysis) {
            ArrayList arrayList;
            Object next;
            Object next2;
            boolean z;
            boolean z2;
            List listEmptyList;
            List listEmptyList2;
            List listEmptyList3;
            List listEmptyList4;
            List listEmptyList5;
            List listEmptyList6;
            List listEmptyList7;
            List listEmptyList8;
            boolean z3;
            List<Long> timeList;
            Intrinsics.checkNotNullParameter(signsAnalysis, "signsAnalysis");
            List<SignsData> details = signsAnalysis.getDetails();
            if (details == null || details.isEmpty()) {
                f2b.g("QuicklyCheckupDataUtil", "error: details is null or empty");
                return null;
            }
            SignsData signsData = (SignsData) CollectionsKt.firstOrNull((List) signsAnalysis.getDetails());
            if (signsData == null || (timeList = signsData.getTimeList()) == null) {
                arrayList = null;
            } else {
                List<Long> list = timeList;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(Long.valueOf(((Number) it.next()).longValue() * 1000));
                }
            }
            boolean zE = e(arrayList == null ? CollectionsKt.emptyList() : arrayList);
            if ((arrayList != null ? arrayList.size() : 0) < 2) {
                f2b.g("QuicklyCheckupDataUtil", "timeList error:" + (arrayList != null ? Integer.valueOf(arrayList.size()) : null));
                return null;
            }
            if (!zE) {
                f2b.g("QuicklyCheckupDataUtil", "isDataRight timeList is not sorted");
                return null;
            }
            Iterator<T> it2 = signsAnalysis.getDetails().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                Integer type = ((SignsData) next).getType();
                if (type != null && type.intValue() == DataType.SLEEP_HR.getType()) {
                    break;
                }
            }
            SignsData signsData2 = (SignsData) next;
            if (signsData2 == null) {
                f2b.g("QuicklyCheckupDataUtil", "isDataRight has no heartRate data");
                return null;
            }
            Iterator<T> it3 = signsAnalysis.getDetails().iterator();
            while (true) {
                if (!it3.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it3.next();
                if (!Intrinsics.areEqual(((SignsData) next2).getType(), signsData2.getType())) {
                    break;
                }
            }
            SignsData signsData3 = (SignsData) next2;
            if (signsData3 == null) {
                f2b.g("QuicklyCheckupDataUtil", "isDataRight has no wristData data");
                return null;
            }
            Intrinsics.checkNotNull(arrayList);
            int size = arrayList.size();
            List<Long> values = signsData2.getValues();
            if (values != null && values.size() == size) {
                List<Integer> baselines = signsData2.getBaselines();
                if (baselines != null && baselines.size() == size) {
                    List<Integer> safeUpperLimit = signsData2.getSafeUpperLimit();
                    if (safeUpperLimit != null && safeUpperLimit.size() == size) {
                        z = true;
                    }
                }
            } else {
                z = false;
            }
            if (z) {
                List<Long> values2 = signsData3.getValues();
                if (values2 != null && values2.size() == size) {
                    List<Integer> baselines2 = signsData3.getBaselines();
                    if (baselines2 != null && baselines2.size() == size) {
                        List<Integer> safeUpperLimit2 = signsData3.getSafeUpperLimit();
                        if (safeUpperLimit2 != null && safeUpperLimit2.size() == size) {
                            z3 = true;
                        }
                        if (!z3) {
                        }
                    }
                } else {
                    z3 = false;
                    if (!z3) {
                        z2 = true;
                    }
                }
            } else {
                z2 = false;
            }
            if (!z2) {
                f2b.g("QuicklyCheckupDataUtil", "isDataRight size error:" + signsData2);
                return null;
            }
            Integer type2 = signsData2.getType();
            Intrinsics.checkNotNull(type2);
            int iIntValue = type2.intValue();
            List<Long> values3 = signsData2.getValues();
            if (values3 != null) {
                List<Long> list2 = values3;
                listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it4 = list2.iterator();
                while (it4.hasNext()) {
                    listEmptyList.add(String.valueOf(((Number) it4.next()).longValue()));
                }
            } else {
                listEmptyList = CollectionsKt.emptyList();
            }
            List list3 = listEmptyList;
            List<Integer> baselines3 = signsData2.getBaselines();
            if (baselines3 != null) {
                List<Integer> list4 = baselines3;
                listEmptyList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
                Iterator<T> it5 = list4.iterator();
                while (it5.hasNext()) {
                    listEmptyList2.add(String.valueOf(((Number) it5.next()).intValue() / 100.0f));
                }
            } else {
                listEmptyList2 = CollectionsKt.emptyList();
            }
            List list5 = listEmptyList2;
            List<Integer> safeUpperLimit3 = signsData2.getSafeUpperLimit();
            if (safeUpperLimit3 != null) {
                List<Integer> list6 = safeUpperLimit3;
                listEmptyList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list6, 10));
                Iterator<T> it6 = list6.iterator();
                while (it6.hasNext()) {
                    listEmptyList3.add(String.valueOf(((Number) it6.next()).intValue()));
                }
            } else {
                listEmptyList3 = CollectionsKt.emptyList();
            }
            List list7 = listEmptyList3;
            List<Integer> safeLowerLimit = signsData2.getSafeLowerLimit();
            if (safeLowerLimit != null) {
                List<Integer> list8 = safeLowerLimit;
                listEmptyList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list8, 10));
                Iterator<T> it7 = list8.iterator();
                while (it7.hasNext()) {
                    listEmptyList4.add(String.valueOf(((Number) it7.next()).intValue()));
                }
            } else {
                listEmptyList4 = CollectionsKt.emptyList();
            }
            List list9 = listEmptyList4;
            Integer totalDays = signsData2.getTotalDays();
            int iIntValue2 = totalDays != null ? totalDays.intValue() : 1;
            Integer currentDays = signsData2.getCurrentDays();
            DevSingleSigns devSingleSigns = new DevSingleSigns(iIntValue, "", "", "", "", list3, list5, list7, list9, iIntValue2, currentDays != null ? currentDays.intValue() : 0);
            Integer type3 = signsData3.getType();
            Intrinsics.checkNotNull(type3);
            int iIntValue3 = type3.intValue();
            List<Long> values4 = signsData3.getValues();
            if (values4 != null) {
                List<Long> list10 = values4;
                listEmptyList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list10, 10));
                Iterator<T> it8 = list10.iterator();
                while (it8.hasNext()) {
                    listEmptyList5.add(String.valueOf(((Number) it8.next()).longValue() / 100.0f));
                }
            } else {
                listEmptyList5 = CollectionsKt.emptyList();
            }
            List list11 = listEmptyList5;
            List<Integer> baselines4 = signsData3.getBaselines();
            if (baselines4 != null) {
                List<Integer> list12 = baselines4;
                listEmptyList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list12, 10));
                Iterator<T> it9 = list12.iterator();
                while (it9.hasNext()) {
                    listEmptyList6.add(String.valueOf(((Number) it9.next()).intValue() / 100.0f));
                }
            } else {
                listEmptyList6 = CollectionsKt.emptyList();
            }
            List list13 = listEmptyList6;
            List<Integer> safeUpperLimit4 = signsData3.getSafeUpperLimit();
            if (safeUpperLimit4 != null) {
                List<Integer> list14 = safeUpperLimit4;
                listEmptyList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list14, 10));
                Iterator<T> it10 = list14.iterator();
                while (it10.hasNext()) {
                    listEmptyList7.add(String.valueOf(((Number) it10.next()).intValue() / 100.0f));
                }
            } else {
                listEmptyList7 = CollectionsKt.emptyList();
            }
            List list15 = listEmptyList7;
            List<Integer> safeLowerLimit2 = signsData3.getSafeLowerLimit();
            if (safeLowerLimit2 != null) {
                List<Integer> list16 = safeLowerLimit2;
                listEmptyList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list16, 10));
                Iterator<T> it11 = list16.iterator();
                while (it11.hasNext()) {
                    listEmptyList8.add(String.valueOf(((Number) it11.next()).intValue() / 100.0f));
                }
            } else {
                listEmptyList8 = CollectionsKt.emptyList();
            }
            List list17 = listEmptyList8;
            Integer totalDays2 = signsData3.getTotalDays();
            int iIntValue4 = totalDays2 != null ? totalDays2.intValue() : 1;
            Integer currentDays2 = signsData3.getCurrentDays();
            DevSingleSigns devSingleSigns2 = new DevSingleSigns(iIntValue3, "", "", "", "", list11, list13, list15, list17, iIntValue4, currentDays2 != null ? currentDays2.intValue() : 0);
            Long timestamp = signsAnalysis.getTimestamp();
            long jLongValue = timestamp != null ? timestamp.longValue() : 0L;
            Integer type4 = signsAnalysis.getType();
            int iIntValue5 = type4 != null ? type4.intValue() : 0;
            Integer status = signsAnalysis.getStatus();
            int iIntValue6 = status != null ? status.intValue() : 0;
            String code = signsAnalysis.getCode();
            if (code == null) {
                code = "";
            }
            String str = code;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it12 = arrayList.iterator();
            while (it12.hasNext()) {
                arrayList2.add(String.valueOf(((Number) it12.next()).longValue()));
            }
            return new DevSignsData(jLongValue, iIntValue5, iIntValue6, str, "", "", "", "", "", "", new SignsDataContent(arrayList2, CollectionsKt.listOf((Object[]) new DevSingleSigns[]{devSingleSigns, devSingleSigns2}), null, 4, null), null, null, null, 12288, null);
        }

        @JvmStatic
        @NotNull
        public final String f(@NotNull String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            r1o r1oVar = r1o.a;
            Context contextA = jf8.a();
            Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
            return r1oVar.f(contextA) == TemperatureUnit.FAHRENHEIT ? StringsKt.replace$default(text, "℃", "℉", false, 4, (Object) null) : text;
        }

        @JvmStatic
        @NotNull
        public final String g(@NotNull String text, @NotNull String cusTag, @NotNull String transResult) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(cusTag, "cusTag");
            Intrinsics.checkNotNullParameter(transResult, "transResult");
            r1o r1oVar = r1o.a;
            Context contextA = jf8.a();
            Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
            return r1oVar.f(contextA) == TemperatureUnit.FAHRENHEIT ? StringsKt.replace$default(text, cusTag, transResult, false, 4, (Object) null) : text;
        }

        @JvmStatic
        @NotNull
        public final y4h.a h(@NotNull AssessmentRecord record) {
            Intrinsics.checkNotNullParameter(record, "record");
            QuickCheckupTargetCardType quickCheckupTargetCardType = QuickCheckupTargetCardType.Ecg;
            if (SetsKt.setOf((Object[]) new Integer[]{1, 2, 3, 4, 5, 6, 7, 8}).contains(record.getEcgDiagnosisResults())) {
                Integer ecgDiagnosisResults = record.getEcgDiagnosisResults();
                Intrinsics.checkNotNullExpressionValue(ecgDiagnosisResults, "getEcgDiagnosisResults(...)");
                return new y4h.a(true, ecgDiagnosisResults.intValue());
            }
            String validMeasurementItems = record.getValidMeasurementItems();
            Intrinsics.checkNotNullExpressionValue(validMeasurementItems, "getValidMeasurementItems(...)");
            Integer ecgDiagnosisResults2 = w(this, validMeasurementItems, false, 2, null).contains(quickCheckupTargetCardType) ? 0 : record.getEcgDiagnosisResults();
            Intrinsics.checkNotNull(ecgDiagnosisResults2);
            return new y4h.a(false, ecgDiagnosisResults2.intValue());
        }

        @JvmStatic
        @NotNull
        public final List<y4h> i(@NotNull AssessmentRecord record) {
            Intrinsics.checkNotNullParameter(record, "record");
            ArrayList arrayList = new ArrayList();
            if (!b.INSTANCE.o(record)) {
                arrayList.add(h(record));
            }
            arrayList.add(l(record));
            if (CardiovascularUtil.a.i()) {
                arrayList.add(n(record));
            }
            arrayList.add(k(record));
            return CollectionsKt.toList(arrayList);
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0040  */
        /* JADX WARN: Removed duplicated region for block: B:66:0x0111  */
        @JvmStatic
        @NotNull
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final List<String> j(@NotNull Context context, @NotNull AssessmentRecord record) {
            String string;
            SingleSleepInfo singleSleepInfo;
            Integer state;
            WristTemperatureInfo wristTemperatureInfo;
            Integer osaLevel;
            List<SnoreResult> details;
            Integer totalOsaResult;
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(record, "record");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            ArrayList arrayList = new ArrayList();
            if (!o(record) && h(record).getIsRisk()) {
                arrayList.add(Integer.valueOf(R$string.health_cardiovascular_60s_cardio_risk_item));
            }
            y4h.c cVarL = l(record);
            if (cVarL.getIsRisk()) {
                if (cVarL.getState() != null) {
                    if (cVarL.getState().intValue() >= 2) {
                        numValueOf = Integer.valueOf(R$string.health_cardiovascular_60s_vascular_high_risk_item);
                    } else {
                        Integer state2 = cVarL.getState();
                        numValueOf = (state2 != null && state2.intValue() == 1) ? Integer.valueOf(R$string.health_cardiovascular_60s_vascular_low_risk_item) : null;
                    }
                    if (numValueOf != null) {
                        arrayList.add(Integer.valueOf(numValueOf.intValue()));
                    }
                }
            }
            if (CardiovascularUtil.a.i() && n(record).getIsRisk()) {
                arrayList.add(Integer.valueOf(R$string.health_cardiovascular_60s_wrist_temp_risk_item));
            }
            y4h.b bVarK = k(record);
            if (bVarK.getIsRisk()) {
                SnoreAnalysis weekSnoreAnalysis = bVarK.getWeekSnoreAnalysis();
                if (((weekSnoreAnalysis == null || (totalOsaResult = weekSnoreAnalysis.getTotalOsaResult()) == null) ? -1 : totalOsaResult.intValue()) <= 0) {
                    SingleOsaInfo singleOsa = bVarK.getSingleOsa();
                    if (((singleOsa == null || (osaLevel = singleOsa.getOsaLevel()) == null) ? -1 : osaLevel.intValue()) > 0) {
                        SingleOsaInfo singleOsa2 = bVarK.getSingleOsa();
                        Integer osaLevel2 = singleOsa2 != null ? singleOsa2.getOsaLevel() : null;
                        Integer numValueOf2 = (osaLevel2 != null && osaLevel2.intValue() == 1) ? Integer.valueOf(R$string.health_cardiovascular_60s_sleep_snore_low_risk_item) : (osaLevel2 != null && osaLevel2.intValue() == 2) ? Integer.valueOf(R$string.health_cardiovascular_60s_sleep_snore_middle_risk_item) : (osaLevel2 != null && osaLevel2.intValue() == 3) ? Integer.valueOf(R$string.health_cardiovascular_60s_sleep_snore_high_risk_item) : null;
                        if (numValueOf2 != null) {
                            arrayList.add(Integer.valueOf(numValueOf2.intValue()));
                        }
                    }
                } else {
                    SnoreAnalysis weekSnoreAnalysis2 = bVarK.getWeekSnoreAnalysis();
                    if ((weekSnoreAnalysis2 == null || (details = weekSnoreAnalysis2.getDetails()) == null || !(details.isEmpty() ^ true)) ? false : true) {
                        Integer totalOsaResult2 = bVarK.getWeekSnoreAnalysis().getTotalOsaResult();
                        Integer numValueOf3 = (totalOsaResult2 != null && totalOsaResult2.intValue() == 1) ? Integer.valueOf(R$string.health_cardiovascular_60s_osa_low_risk_item) : (totalOsaResult2 != null && totalOsaResult2.intValue() == 2) ? Integer.valueOf(R$string.health_cardiovascular_60s_osa_middle_risk_item) : (totalOsaResult2 != null && totalOsaResult2.intValue() == 3) ? Integer.valueOf(R$string.health_cardiovascular_60s_osa_high_risk_item) : null;
                        if (numValueOf3 != null) {
                            arrayList.add(Integer.valueOf(numValueOf3.intValue()));
                        }
                    }
                }
            }
            String focusMeasurementItems = record.getFocusMeasurementItems();
            Intrinsics.checkNotNullExpressionValue(focusMeasurementItems, "getFocusMeasurementItems(...)");
            List listW = w(this, focusMeasurementItems, false, 2, null);
            if (listW.contains(QuickCheckupTargetCardType.HeartRate)) {
                if (record.getHeartRate().intValue() <= 50) {
                    arrayList.add(Integer.valueOf(R$string.health_cardiovascular_60s_heart_rate_low_risk_item));
                } else if (record.getHeartRate().intValue() >= 100) {
                    arrayList.add(Integer.valueOf(R$string.health_cardiovascular_60s_heart_rate_high_risk_item));
                }
            }
            if (listW.contains(QuickCheckupTargetCardType.Ecg)) {
                Integer ecgDiagnosisResults = record.getEcgDiagnosisResults();
                if (ecgDiagnosisResults != null && ecgDiagnosisResults.intValue() == 1) {
                    arrayList.add(Integer.valueOf(R$string.health_cardiovascular_60s_ecg_af_risk_item));
                } else if (ecgDiagnosisResults != null && ecgDiagnosisResults.intValue() == 8) {
                    arrayList.add(Integer.valueOf(R$string.health_cardiovascular_60s_ecg_inconclusive_risk_item));
                }
            }
            if (listW.contains(QuickCheckupTargetCardType.BloodOxygen) && record.getSpo2().intValue() < 95) {
                arrayList.add(Integer.valueOf(R$string.health_cardiovascular_60s_spo2_risk_item));
            }
            if (listW.contains(QuickCheckupTargetCardType.WristTemp) && (wristTemperatureInfo = (WristTemperatureInfo) u(record.getWristTemperatureInfo(), WristTemperatureInfo.class)) != null && wristTemperatureInfo.getWristTempValue() != null) {
                Companion companion = b.INSTANCE;
                Pair<Float, Boolean> pairM = companion.m(wristTemperatureInfo.getWristTempValue().floatValue());
                float fFloatValue = pairM.component1().floatValue();
                if (pairM.component2().booleanValue()) {
                    int i = fFloatValue > 0.0f ? R$string.health_cardiovascular_60s_wrist_over1 : R$string.health_cardiovascular_60s_wrist_less1;
                    arrayList.add(Integer.valueOf(i));
                    linkedHashMap.put(Integer.valueOf(i), String.valueOf(companion.a(Math.abs(fFloatValue), false)));
                }
            }
            if (listW.contains(QuickCheckupTargetCardType.Sleep) && (singleSleepInfo = (SingleSleepInfo) u(record.getSingleSleepInfo(), SingleSleepInfo.class)) != null && (state = singleSleepInfo.getState()) != null && state.intValue() == 0) {
                Integer sleepScore = singleSleepInfo.getSleepScore();
                if ((sleepScore != null ? sleepScore.intValue() : -1) > 0) {
                    Integer sleepScore2 = singleSleepInfo.getSleepScore();
                    if ((sleepScore2 != null ? sleepScore2.intValue() : -1) < 60) {
                        arrayList.add(Integer.valueOf(R$string.health_cardiovascular_60s_sleep_risk_item));
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                if (linkedHashMap.get(Integer.valueOf(iIntValue)) != null) {
                    Companion companion2 = b.INSTANCE;
                    String string2 = context.getString(iIntValue, linkedHashMap.get(Integer.valueOf(iIntValue)));
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    string = companion2.f(string2);
                } else {
                    string = context.getString(iIntValue);
                    Intrinsics.checkNotNull(string);
                }
                arrayList2.add(string);
            }
            return arrayList2;
        }

        @JvmStatic
        @NotNull
        public final y4h.b k(@NotNull AssessmentRecord record) {
            Integer osaLevel;
            List<SnoreResult> details;
            Integer totalOsaResult;
            Intrinsics.checkNotNullParameter(record, "record");
            SnoreAnalysis snoreAnalysis = (SnoreAnalysis) u(record.getSnoreAnalysis(), SnoreAnalysis.class);
            int iIntValue = -1;
            if (((snoreAnalysis == null || (totalOsaResult = snoreAnalysis.getTotalOsaResult()) == null) ? -1 : totalOsaResult.intValue()) > 0) {
                if ((snoreAnalysis == null || (details = snoreAnalysis.getDetails()) == null || !(details.isEmpty() ^ true)) ? false : true) {
                    f2b.b("isSleepSnoreRisk() true totalOsaResult=" + snoreAnalysis.getTotalOsaResult());
                    return new y4h.b(true, snoreAnalysis.getTotalOsaResult(), snoreAnalysis, null);
                }
            }
            SingleOsaInfo singleOsaInfo = (SingleOsaInfo) u(record.getSingleOsaInfo(), SingleOsaInfo.class);
            if (singleOsaInfo != null && (osaLevel = singleOsaInfo.getOsaLevel()) != null) {
                iIntValue = osaLevel.intValue();
            }
            if (iIntValue <= 0) {
                return new y4h.b(false, singleOsaInfo != null ? singleOsaInfo.getState() : null, null, null);
            }
            f2b.b("isSleepSnoreRisk() true osaLevel=" + (singleOsaInfo != null ? singleOsaInfo.getOsaLevel() : null));
            return new y4h.b(true, singleOsaInfo != null ? singleOsaInfo.getOsaLevel() : null, null, singleOsaInfo);
        }

        @JvmStatic
        @NotNull
        public final y4h.c l(@NotNull AssessmentRecord record) {
            Intrinsics.checkNotNullParameter(record, "record");
            QuickCheckupTargetCardType quickCheckupTargetCardType = QuickCheckupTargetCardType.Vascular;
            int i = (record.getPwv().floatValue() < 8.5f || record.getPwv().floatValue() >= 10.0f) ? record.getPwv().floatValue() >= 10.0f ? 2 : 0 : 1;
            if (i > 0) {
                return new y4h.c(true, Integer.valueOf(i));
            }
            String validMeasurementItems = record.getValidMeasurementItems();
            Intrinsics.checkNotNullExpressionValue(validMeasurementItems, "getValidMeasurementItems(...)");
            return new y4h.c(false, w(this, validMeasurementItems, false, 2, null).contains(quickCheckupTargetCardType) ? 0 : null);
        }

        @JvmStatic
        @NotNull
        public final Pair<Float, Boolean> m(float originValue) {
            float fFloatValue = new BigDecimal(String.valueOf(originValue)).setScale(1, RoundingMode.HALF_UP).floatValue();
            return TuplesKt.to(Float.valueOf(fFloatValue), Boolean.valueOf(Math.abs(fFloatValue) > 1.0f));
        }

        @JvmStatic
        @NotNull
        public final y4h.d n(@NotNull AssessmentRecord record) {
            Integer state;
            Integer state2;
            MultipleSignsAnalysis analysisResult;
            List<SignsData> details;
            Integer status;
            MultipleSignsAnalysis analysisResult2;
            Integer status2;
            Intrinsics.checkNotNullParameter(record, "record");
            TempCrossAnalysis tempCrossAnalysis = (TempCrossAnalysis) u(record.getTempCrossAnalysis(), TempCrossAnalysis.class);
            WristTemperatureInfo wristTemperatureInfo = (WristTemperatureInfo) u(record.getWristTemperatureInfo(), WristTemperatureInfo.class);
            boolean z = (tempCrossAnalysis == null || (analysisResult2 = tempCrossAnalysis.getAnalysisResult()) == null || (((status2 = analysisResult2.getStatus()) == null || status2.intValue() != 0) && !Intrinsics.areEqual(analysisResult2.getCode(), "feverUnBase"))) ? false : true;
            Integer state3 = null;
            if (tempCrossAnalysis != null && (state2 = tempCrossAnalysis.getState()) != null && state2.intValue() == 0 && !z && (analysisResult = tempCrossAnalysis.getAnalysisResult()) != null) {
                Long timestamp = analysisResult.getTimestamp();
                if ((timestamp != null ? timestamp.longValue() : 0L) > 0 && (details = analysisResult.getDetails()) != null && (!details.isEmpty()) && (((status = analysisResult.getStatus()) == null || status.intValue() != 5) && !Intrinsics.areEqual(analysisResult.getCode(), "feverHealth"))) {
                    return new y4h.d(true, 1, tempCrossAnalysis, null);
                }
            }
            if (tempCrossAnalysis != null && (state = tempCrossAnalysis.getState()) != null && state.intValue() == 0) {
                state3 = Integer.valueOf(z ? -1 : 0);
            } else if (tempCrossAnalysis != null) {
                state3 = tempCrossAnalysis.getState();
            }
            return new y4h.d(false, state3, tempCrossAnalysis, wristTemperatureInfo);
        }

        @JvmStatic
        public final boolean o(@NotNull AssessmentRecord record) {
            Intrinsics.checkNotNullParameter(record, "record");
            f2b.c(oy2.a.d(), "record.extra = " + record.getExtra());
            Map mapF = GsonUtil.f(record.getExtra());
            Object obj = mapF != null ? mapF.get("disableEcg") : null;
            Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        }

        @JvmStatic
        public final boolean p(@NotNull AssessmentRecord record) {
            Intrinsics.checkNotNullParameter(record, "record");
            f2b.c(oy2.a.d(), "record.extra = " + record.getExtra());
            Map mapF = GsonUtil.f(record.getExtra());
            Object obj = mapF != null ? mapF.get("disableOsa") : null;
            Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        }

        @JvmStatic
        public final boolean q(@NotNull AssessmentRecord record) {
            Intrinsics.checkNotNullParameter(record, "record");
            f2b.c(oy2.a.d(), "record.extra = " + record.getExtra());
            Map mapF = GsonUtil.f(record.getExtra());
            Object obj = mapF != null ? mapF.get("disablePwv") : null;
            Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        }

        @JvmStatic
        public final boolean r(@NotNull AssessmentRecord record) {
            Intrinsics.checkNotNullParameter(record, "record");
            f2b.c(oy2.a.d(), "record.extra = " + record.getExtra());
            Map mapF = GsonUtil.f(record.getExtra());
            Object obj = mapF != null ? mapF.get("ecgUninstalled") : null;
            Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0031  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0050  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final boolean s(@NotNull AssessmentRecord data) {
            boolean z;
            boolean z2;
            Intrinsics.checkNotNullParameter(data, "data");
            boolean zI = CardiovascularUtil.a.i();
            MultipleSignsAnalysis multipleSignsAnalysis = (MultipleSignsAnalysis) u(data.getSleepCrossAnalysis(), MultipleSignsAnalysis.class);
            if (!zI || multipleSignsAnalysis == null) {
                z = false;
            } else {
                Long timestamp = multipleSignsAnalysis.getTimestamp();
                if ((timestamp != null ? timestamp.longValue() : 0L) > 0) {
                    z = true;
                }
            }
            ScoreAnalysis scoreAnalysis = (ScoreAnalysis) u(data.getScoreAnalysis(), ScoreAnalysis.class);
            if (scoreAnalysis == null) {
                z2 = false;
            } else {
                Integer curAvgScore = scoreAnalysis.getCurAvgScore();
                if ((curAvgScore != null ? curAvgScore.intValue() : 0) > 0) {
                    z2 = true;
                }
            }
            return z || z2;
        }

        @JvmStatic
        public final boolean t() {
            r1o r1oVar = r1o.a;
            Context contextA = jf8.a();
            Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
            return r1oVar.f(contextA) == TemperatureUnit.FAHRENHEIT;
        }

        @JvmStatic
        @Nullable
        public final <T> T u(@Nullable String value, @NotNull Class<T> clazz) {
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            if (value == null) {
                return null;
            }
            try {
                return (T) nk8.a(value, clazz);
            } catch (Exception unused) {
                return null;
            }
        }

        @JvmStatic
        @NotNull
        public final List<QuickCheckupTargetCardType> v(@NotNull String str, boolean revert) {
            Intrinsics.checkNotNullParameter(str, "str");
            LinkedHashMap linkedHashMapLinkedMapOf = MapsKt.linkedMapOf(TuplesKt.to("5", QuickCheckupTargetCardType.Ecg), TuplesKt.to("3", QuickCheckupTargetCardType.Vascular), TuplesKt.to("4", QuickCheckupTargetCardType.HeartRate), TuplesKt.to("1", QuickCheckupTargetCardType.BloodOxygen), TuplesKt.to("2", QuickCheckupTargetCardType.Stress), TuplesKt.to("6", QuickCheckupTargetCardType.WristTemp), TuplesKt.to("7", QuickCheckupTargetCardType.Sleep));
            List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{Consistents.CONTACT_DOS}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList();
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                QuickCheckupTargetCardType quickCheckupTargetCardType = (QuickCheckupTargetCardType) linkedHashMapLinkedMapOf.get(StringsKt.trim((CharSequence) it.next()).toString());
                if (quickCheckupTargetCardType != null) {
                    arrayList.add(quickCheckupTargetCardType);
                }
            }
            Collection collectionValues = linkedHashMapLinkedMapOf.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : collectionValues) {
                QuickCheckupTargetCardType quickCheckupTargetCardType2 = (QuickCheckupTargetCardType) obj;
                if (revert ? !arrayList.contains(quickCheckupTargetCardType2) : arrayList.contains(quickCheckupTargetCardType2)) {
                    arrayList2.add(obj);
                }
            }
            return arrayList2;
        }

        public Companion() {
        }
    }
}
