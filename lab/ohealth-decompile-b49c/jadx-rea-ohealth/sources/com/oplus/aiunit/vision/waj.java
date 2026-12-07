package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.SleepIndex;
import com.heytap.health.healthbase.util.HealthFrgType;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\n\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0010\u001a\u00020\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u000bJ#\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\u00042\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u000eR\u001b\u0010\u0019\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/waj;", "", "<init>", "()V", "", "Lcom/heytap/databaseengine/model/SleepIndex;", "sleepIndexList", "Lcom/heytap/health/healthbase/util/HealthFrgType;", "type", "Lcom/oplus/aiunit/vision/ea9;", "b", "(Ljava/util/List;Lcom/heytap/health/healthbase/util/HealthFrgType;)Lcom/oplus/aiunit/vision/ea9;", "Lcom/oplus/aiunit/vision/da9;", "f", "(Ljava/util/List;)Ljava/util/List;", "dayWarnList", "d", "Lcom/oplus/aiunit/vision/fa9;", "labelList", "e", "Lcom/oplus/aiunit/vision/w5j;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlin/Lazy;", "c", "()Lcom/oplus/aiunit/vision/w5j;", "sleepIndexAlgorithm", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSleepSameTransform.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepSameTransform.kt\ncom/heytap/health/sleep/model/SleepSameTransform\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,176:1\n1869#2,2:177\n1869#2,2:179\n1869#2,2:181\n1021#2,2:183\n1021#2,2:185\n1011#2,2:187\n1869#2,2:189\n*S KotlinDebug\n*F\n+ 1 SleepSameTransform.kt\ncom/heytap/health/sleep/model/SleepSameTransform\n*L\n55#1:177,2\n98#1:179,2\n112#1:181,2\n141#1:183,2\n142#1:185,2\n143#1:187,2\n156#1:189,2\n*E\n"})
/* loaded from: classes11.dex */
public final class waj {
    public static final int c = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Lazy sleepIndexAlgorithm = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.vaj
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return waj.g();
        }
    });

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 SleepSameTransform.kt\ncom/heytap/health/sleep/model/SleepSameTransform\n*L\n1#1,328:1\n143#2:329\n*E\n"})
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Integer.valueOf(((HeartRateWarnLabelBean) t).getLabelId()), Integer.valueOf(((HeartRateWarnLabelBean) t2).getLabelId()));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 SleepSameTransform.kt\ncom/heytap/health/sleep/model/SleepSameTransform\n*L\n1#1,328:1\n141#2:329\n*E\n"})
    public static final class c<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((HeartRateWarnDayBean) t2).getTimestamp()), Long.valueOf(((HeartRateWarnDayBean) t).getTimestamp()));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 SleepSameTransform.kt\ncom/heytap/health/sleep/model/SleepSameTransform\n*L\n1#1,328:1\n142#2:329\n*E\n"})
    public static final class d<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((HeartRateWarnDayBean) t2).getTimestamp()), Long.valueOf(((HeartRateWarnDayBean) t).getTimestamp()));
        }
    }

    public static final w5j g() {
        return new w5j();
    }

    @NotNull
    public final ea9 b(@NotNull List<SleepIndex> sleepIndexList, @NotNull HealthFrgType type) {
        Intrinsics.checkNotNullParameter(sleepIndexList, "sleepIndexList");
        Intrinsics.checkNotNullParameter(type, "type");
        return sleepIndexList.isEmpty() ? new ea9() : d(f(c().b(sleepIndexList)), type);
    }

    public final w5j c() {
        return (w5j) this.sleepIndexAlgorithm.getValue();
    }

    public final ea9 d(List<HeartRateWarnDayBean> dayWarnList, HealthFrgType type) {
        ea9 ea9Var = new ea9();
        if (!dayWarnList.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            List<HeartRateWarnDayBean> list = dayWarnList;
            int warningCount = 0;
            for (HeartRateWarnDayBean heartRateWarnDayBean : list) {
                warningCount += heartRateWarnDayBean.getWarningCount();
                arrayList.addAll(heartRateWarnDayBean.a());
            }
            ea9Var.a().addAll(dayWarnList);
            ea9Var.b().addAll(e(arrayList));
            ea9Var.h(warningCount);
            if (type == HealthFrgType.YEAR) {
                HashMap map = new HashMap();
                for (HeartRateWarnDayBean heartRateWarnDayBean2 : list) {
                    long jL = wv8.a.l(heartRateWarnDayBean2.getTimestamp());
                    if (map.containsKey(Long.valueOf(jL))) {
                        HeartRateWarnDayBean heartRateWarnDayBean3 = (HeartRateWarnDayBean) map.get(Long.valueOf(jL));
                        if (heartRateWarnDayBean3 != null) {
                            heartRateWarnDayBean3.f(heartRateWarnDayBean3.getWarningCount() + heartRateWarnDayBean2.getWarningCount());
                            heartRateWarnDayBean3.a().addAll(heartRateWarnDayBean2.a());
                            map.put(Long.valueOf(jL), heartRateWarnDayBean3);
                        }
                    } else {
                        HeartRateWarnDayBean heartRateWarnDayBean4 = new HeartRateWarnDayBean();
                        heartRateWarnDayBean4.e(jL);
                        heartRateWarnDayBean4.f(heartRateWarnDayBean2.getWarningCount());
                        heartRateWarnDayBean4.a().addAll(heartRateWarnDayBean2.a());
                        map.put(Long.valueOf(jL), heartRateWarnDayBean4);
                    }
                }
                for (Map.Entry entry : map.entrySet()) {
                    long jLongValue = ((Number) entry.getKey()).longValue();
                    HeartRateWarnDayBean heartRateWarnDayBean5 = (HeartRateWarnDayBean) entry.getValue();
                    heartRateWarnDayBean5.d(e(heartRateWarnDayBean5.a()));
                    f2b.o("SleepSameTransform", "merge year data:" + jLongValue + " ,label size:" + heartRateWarnDayBean5.a().size());
                    ea9Var.c().add(heartRateWarnDayBean5);
                }
            }
            List<HeartRateWarnDayBean> listA = ea9Var.a();
            if (listA.size() > 1) {
                CollectionsKt.sortWith(listA, new c());
            }
            List<HeartRateWarnDayBean> listC = ea9Var.c();
            if (listC.size() > 1) {
                CollectionsKt.sortWith(listC, new d());
            }
            List<HeartRateWarnLabelBean> listB = ea9Var.b();
            if (listB.size() > 1) {
                CollectionsKt.sortWith(listB, new b());
            }
        }
        return ea9Var;
    }

    public final List<HeartRateWarnLabelBean> e(List<HeartRateWarnLabelBean> labelList) {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        for (HeartRateWarnLabelBean heartRateWarnLabelBean : labelList) {
            f2b.o("SleepSameTransform", "mergeLabelList day warn item:" + heartRateWarnLabelBean);
            if (map.containsKey(Integer.valueOf(heartRateWarnLabelBean.getLabelId()))) {
                Integer num = (Integer) map.get(Integer.valueOf(heartRateWarnLabelBean.getLabelId()));
                Integer numValueOf = Integer.valueOf(heartRateWarnLabelBean.getLabelId());
                Intrinsics.checkNotNull(num);
                map.put(numValueOf, Integer.valueOf(num.intValue() + 1));
            } else {
                map.put(Integer.valueOf(heartRateWarnLabelBean.getLabelId()), 1);
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            int iIntValue2 = ((Number) entry.getValue()).intValue();
            HeartRateWarnLabelBean heartRateWarnLabelBean2 = new HeartRateWarnLabelBean();
            heartRateWarnLabelBean2.d(iIntValue);
            heartRateWarnLabelBean2.c(iIntValue2);
            arrayList.add(heartRateWarnLabelBean2);
        }
        f2b.o("SleepSameTransform", "mergeLabelList result:" + arrayList);
        return arrayList;
    }

    public final List<HeartRateWarnDayBean> f(List<SleepIndex> sleepIndexList) {
        ArrayList arrayList = new ArrayList();
        int size = sleepIndexList.size();
        for (int i = 0; i < size; i++) {
            SleepIndex sleepIndex = sleepIndexList.get(i);
            String heartRateWarningLabel = sleepIndex.getHeartRateWarningLabel();
            if (!TextUtils.isEmpty(heartRateWarningLabel) || sleepIndex.getHasHeartRateWarning() == 1) {
                ArrayList arrayList2 = new ArrayList();
                if (!TextUtils.isEmpty(heartRateWarningLabel)) {
                    Intrinsics.checkNotNull(heartRateWarningLabel);
                    for (String str : StringsKt.split$default((CharSequence) heartRateWarningLabel, new String[]{Consistents.CONTACT_DOS}, false, 0, 6, (Object) null)) {
                        try {
                            HeartRateWarnLabelBean heartRateWarnLabelBean = new HeartRateWarnLabelBean();
                            heartRateWarnLabelBean.d(Integer.parseInt(str));
                            heartRateWarnLabelBean.c(1);
                            arrayList2.add(heartRateWarnLabelBean);
                        } catch (Exception e) {
                            f2b.g("SleepSameTransform", "processDayLabel error:" + e.getMessage());
                        }
                    }
                }
                HeartRateWarnDayBean heartRateWarnDayBean = new HeartRateWarnDayBean();
                heartRateWarnDayBean.d(arrayList2);
                heartRateWarnDayBean.e(sleepIndex.getDataTimestamp());
                heartRateWarnDayBean.f(sleepIndex.getHasHeartRateWarning() != 1 ? 0 : 1);
                arrayList.add(heartRateWarnDayBean);
            }
        }
        return arrayList;
    }
}
