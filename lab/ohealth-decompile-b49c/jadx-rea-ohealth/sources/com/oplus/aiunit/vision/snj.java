package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.snore.SnoreFeature;
import com.heytap.databaseengine.model.snore.SnoreOsaModel;
import com.heytap.databaseengine.model.snore.SnoreOsaSummarize;
import com.heytap.databaseengine.model.snore.SnoreRecordTimeInterval;
import com.heytap.health.sleep.formula.SnoreParameterBean;
import com.heytap.health.sleep.formula.formula.OsaSnoreBean;
import com.heytap.health.sleep.formula.formula.OsaSnoreInfoBean;
import com.heytap.health.sleep.formula.formula.OsaSnoreModelInfoBean;
import com.heytap.health.sleep.formula.formula.OsaSnoreModelSummaryBean;
import com.heytap.health.sleep.formula.formula.OsaSnoreMultiFragBean;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 &2\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JG\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u000eH\u0002¢\u0006\u0004\b!\u0010\"R'\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00180#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0016\u0010*\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010)R\u0016\u0010+\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010)R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020,0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010-¨\u0006/"}, d2 = {"Lcom/oplus/aiunit/vision/snj;", "", "<init>", "()V", "", "sleepStartDayTime", "sleepEndDayTime", "", "Lcom/heytap/databaseengine/model/snore/SnoreFeature;", "snoreFeatureList", "Lcom/heytap/databaseengine/model/snore/SnoreOsaModel;", "snoreOsaModelList", "Lcom/heytap/databaseengine/model/snore/SnoreOsaSummarize;", "snoreOsaSummarizeList", "Lcom/heytap/health/sleep/formula/SnoreParameterBean;", "c", "(JJLjava/util/List;Ljava/util/List;Ljava/util/List;)Lcom/heytap/health/sleep/formula/SnoreParameterBean;", "b", "()Lcom/heytap/health/sleep/formula/SnoreParameterBean;", "recordStartTimestamp", "recordEndTimestamp", "", "d", "(JJ)Ljava/lang/String;", "Lcom/oplus/aiunit/vision/ird;", "f", "(JJ)Lcom/oplus/aiunit/vision/ird;", "startTime", "endTime", "", "g", "(JJ)V", "snoreParameterBean", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/heytap/health/sleep/formula/SnoreParameterBean;)V", "Ljava/util/HashMap;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlin/Lazy;", "e", "()Ljava/util/HashMap;", "snoreFeatureMap", "J", "firstSnoreTime", "lastSnoreTime", "Lcom/heytap/databaseengine/model/snore/SnoreRecordTimeInterval;", "Ljava/util/List;", "snoreRecordTimeList", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnoreInputTransform.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnoreInputTransform.kt\ncom/heytap/health/sleep/snore/arithmetic/model/SnoreInputTransform\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,263:1\n1011#2,2:264\n1011#2,2:266\n1011#2,2:268\n1869#2,2:270\n1869#2,2:272\n1869#2,2:274\n1869#2,2:276\n1011#2,2:282\n1011#2,2:284\n37#3:278\n36#3,3:279\n*S KotlinDebug\n*F\n+ 1 SnoreInputTransform.kt\ncom/heytap/health/sleep/snore/arithmetic/model/SnoreInputTransform\n*L\n66#1:264,2\n67#1:266,2\n68#1:268,2\n71#1:270,2\n91#1:272,2\n119#1:274,2\n128#1:276,2\n194#1:282,2\n206#1:284,2\n179#1:278\n179#1:279,3\n*E\n"})
/* loaded from: classes11.dex */
public final class snj {
    public static final int f = 8;

    /* renamed from: b, reason: from kotlin metadata */
    public long firstSnoreTime;

    /* renamed from: c, reason: from kotlin metadata */
    public long lastSnoreTime;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Lazy snoreFeatureMap = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.rnj
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return snj.i();
        }
    });

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final List<SnoreRecordTimeInterval> snoreRecordTimeList = new ArrayList();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 SnoreInputTransform.kt\ncom/heytap/health/sleep/snore/arithmetic/model/SnoreInputTransform\n*L\n1#1,328:1\n194#2:329\n*E\n"})
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((OsaSnoreBean) t).recordStartUnix), Long.valueOf(((OsaSnoreBean) t2).recordStartUnix));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 SnoreInputTransform.kt\ncom/heytap/health/sleep/snore/arithmetic/model/SnoreInputTransform\n*L\n1#1,328:1\n206#2:329\n*E\n"})
    public static final class c<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((SnoreRecordTimeInterval) t).getStartTime()), Long.valueOf(((SnoreRecordTimeInterval) t2).getStartTime()));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 SnoreInputTransform.kt\ncom/heytap/health/sleep/snore/arithmetic/model/SnoreInputTransform\n*L\n1#1,328:1\n66#2:329\n*E\n"})
    public static final class d<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(((SnoreFeature) t).getRecordStartTimestamp(), ((SnoreFeature) t2).getRecordStartTimestamp());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 SnoreInputTransform.kt\ncom/heytap/health/sleep/snore/arithmetic/model/SnoreInputTransform\n*L\n1#1,328:1\n67#2:329\n*E\n"})
    public static final class e<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((SnoreOsaModel) t).getRecordStartTimestamp()), Long.valueOf(((SnoreOsaModel) t2).getRecordStartTimestamp()));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 SnoreInputTransform.kt\ncom/heytap/health/sleep/snore/arithmetic/model/SnoreInputTransform\n*L\n1#1,328:1\n68#2:329\n*E\n"})
    public static final class f<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((SnoreOsaSummarize) t).getRecordStartTimestamp()), Long.valueOf(((SnoreOsaSummarize) t2).getRecordStartTimestamp()));
        }
    }

    public static final HashMap i() {
        return new HashMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final SnoreParameterBean b() {
        OsaSnoreMultiFragBean osaSnoreMultiFragBean;
        int i;
        if (e().size() > 0) {
            ArrayList arrayList = new ArrayList();
            Iterator<ird> it = e().values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ird next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                ird irdVar = next;
                List<OsaSnoreInfoBean> list = irdVar.a;
                int size = list.size();
                OsaSnoreInfoBean[] osaSnoreInfoBeanArr = new OsaSnoreInfoBean[size];
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    osaSnoreInfoBeanArr[i2] = list.get(i2);
                }
                List<OsaSnoreModelInfoBean> list2 = irdVar.b;
                Intrinsics.checkNotNull(list2);
                OsaSnoreModelInfoBean[] osaSnoreModelInfoBeanArr = (OsaSnoreModelInfoBean[]) list2.toArray(new OsaSnoreModelInfoBean[0]);
                OsaSnoreBean osaSnoreBean = new OsaSnoreBean();
                osaSnoreBean.recordStartUnix = irdVar.recordStartUnix;
                osaSnoreBean.recordFileLen = irdVar.recordFileLen;
                osaSnoreBean.snoreDataBuf = osaSnoreInfoBeanArr;
                osaSnoreBean.snoreDataLen = size;
                osaSnoreBean.snoreOsaModelBuf = osaSnoreModelInfoBeanArr;
                osaSnoreBean.snoreOsaModelLen = osaSnoreModelInfoBeanArr.length;
                osaSnoreBean.snoreModelSummary = irdVar.snoreModelSummary;
                arrayList.add(osaSnoreBean);
            }
            if (arrayList.size() > 1) {
                CollectionsKt.sortWith(arrayList, new b());
            }
            int size3 = arrayList.size();
            OsaSnoreBean[] osaSnoreBeanArr = new OsaSnoreBean[size3];
            int size4 = arrayList.size();
            for (i = 0; i < size4; i++) {
                osaSnoreBeanArr[i] = arrayList.get(i);
            }
            osaSnoreMultiFragBean = new OsaSnoreMultiFragBean();
            osaSnoreMultiFragBean.osaSnoreBeans = osaSnoreBeanArr;
            osaSnoreMultiFragBean.snoreFragNum = (byte) size3;
        } else {
            osaSnoreMultiFragBean = null;
        }
        List<SnoreRecordTimeInterval> list3 = this.snoreRecordTimeList;
        if (list3.size() > 1) {
            CollectionsKt.sortWith(list3, new c());
        }
        SnoreParameterBean snoreParameterBean = new SnoreParameterBean();
        snoreParameterBean.setFirstSnoreTimestamp(this.firstSnoreTime);
        snoreParameterBean.setLastSnoreTimestamp(this.lastSnoreTime);
        snoreParameterBean.setFragBean(osaSnoreMultiFragBean);
        snoreParameterBean.getRecordTimeList().addAll(this.snoreRecordTimeList);
        return snoreParameterBean;
    }

    @NotNull
    public final SnoreParameterBean c(long sleepStartDayTime, long sleepEndDayTime, @NotNull List<SnoreFeature> snoreFeatureList, @NotNull List<SnoreOsaModel> snoreOsaModelList, @NotNull List<SnoreOsaSummarize> snoreOsaSummarizeList) {
        Intrinsics.checkNotNullParameter(snoreFeatureList, "snoreFeatureList");
        Intrinsics.checkNotNullParameter(snoreOsaModelList, "snoreOsaModelList");
        Intrinsics.checkNotNullParameter(snoreOsaSummarizeList, "snoreOsaSummarizeList");
        e().clear();
        this.firstSnoreTime = 0L;
        this.lastSnoreTime = 0L;
        this.snoreRecordTimeList.clear();
        if (snoreFeatureList.size() > 1) {
            CollectionsKt.sortWith(snoreFeatureList, new d());
        }
        if (snoreOsaModelList.size() > 1) {
            CollectionsKt.sortWith(snoreOsaModelList, new e());
        }
        if (snoreOsaSummarizeList.size() > 1) {
            CollectionsKt.sortWith(snoreOsaSummarizeList, new f());
        }
        for (SnoreFeature snoreFeature : snoreFeatureList) {
            Long recordStartTimestamp = snoreFeature.getRecordStartTimestamp();
            Intrinsics.checkNotNullExpressionValue(recordStartTimestamp, "getRecordStartTimestamp(...)");
            long jLongValue = recordStartTimestamp.longValue();
            Long recordEndTimestamp = snoreFeature.getRecordEndTimestamp();
            Intrinsics.checkNotNullExpressionValue(recordEndTimestamp, "getRecordEndTimestamp(...)");
            ird irdVarF = f(jLongValue, recordEndTimestamp.longValue());
            List<OsaSnoreInfoBean> list = irdVarF.a;
            OsaSnoreInfoBean osaSnoreInfoBean = new OsaSnoreInfoBean();
            long snoreStartTimestamp = snoreFeature.getSnoreStartTimestamp();
            Long recordStartTimestamp2 = snoreFeature.getRecordStartTimestamp();
            Intrinsics.checkNotNullExpressionValue(recordStartTimestamp2, "getRecordStartTimestamp(...)");
            osaSnoreInfoBean.snoreStartTimeMs = (int) (snoreStartTimestamp - recordStartTimestamp2.longValue());
            long snoreEndTimestamp = snoreFeature.getSnoreEndTimestamp();
            Long recordStartTimestamp3 = snoreFeature.getRecordStartTimestamp();
            Intrinsics.checkNotNullExpressionValue(recordStartTimestamp3, "getRecordStartTimestamp(...)");
            osaSnoreInfoBean.snoreEndTimeMs = (int) (snoreEndTimestamp - recordStartTimestamp3.longValue());
            List<Float> features = snoreFeature.getFeatures();
            Intrinsics.checkNotNullExpressionValue(features, "getFeatures(...)");
            osaSnoreInfoBean.features = CollectionsKt.toFloatArray(features);
            list.add(osaSnoreInfoBean);
            if (irdVarF.recordStartUnix <= 0) {
                irdVarF.recordStartUnix = snoreFeature.getRecordStartTimestamp().longValue() / 1000;
                long jLongValue2 = snoreFeature.getRecordEndTimestamp().longValue();
                Long recordStartTimestamp4 = snoreFeature.getRecordStartTimestamp();
                Intrinsics.checkNotNullExpressionValue(recordStartTimestamp4, "getRecordStartTimestamp(...)");
                irdVarF.recordFileLen = (int) ((jLongValue2 - recordStartTimestamp4.longValue()) / 1000);
            }
            g(snoreFeature.getSnoreStartTimestamp(), snoreFeature.getSnoreEndTimestamp());
        }
        for (SnoreOsaModel snoreOsaModel : snoreOsaModelList) {
            ird irdVarF2 = f(snoreOsaModel.getRecordStartTimestamp(), snoreOsaModel.getRecordEndTimestamp());
            List<OsaSnoreModelInfoBean> list2 = irdVarF2.b;
            OsaSnoreModelInfoBean osaSnoreModelInfoBean = new OsaSnoreModelInfoBean();
            osaSnoreModelInfoBean.totalSignalLen = snoreOsaModel.getTotalSignalLen();
            osaSnoreModelInfoBean.curFrameSnoreNum = snoreOsaModel.getCurFrameSnoreNum();
            osaSnoreModelInfoBean.lastFrameSnoreNum = snoreOsaModel.getLastFrameSnoreNum();
            List<Float> features2 = snoreOsaModel.getFeatures();
            if (features2 != null) {
                osaSnoreModelInfoBean.osaModelFeature = CollectionsKt.toFloatArray(features2);
            }
            list2.add(osaSnoreModelInfoBean);
            if (irdVarF2.recordStartUnix <= 0) {
                irdVarF2.recordStartUnix = snoreOsaModel.getRecordStartTimestamp() / 1000;
                irdVarF2.recordFileLen = (int) ((snoreOsaModel.getRecordEndTimestamp() - snoreOsaModel.getRecordStartTimestamp()) / 1000);
            }
            g(snoreOsaModel.getDataCreatedTimestamp(), snoreOsaModel.getDataCreatedTimestamp());
        }
        ArrayList<SnoreOsaSummarize> arrayList = new ArrayList();
        for (SnoreOsaSummarize snoreOsaSummarize : snoreOsaSummarizeList) {
            long recordStartTimestamp5 = snoreOsaSummarize.getRecordStartTimestamp();
            if (sleepStartDayTime > recordStartTimestamp5 || recordStartTimestamp5 >= sleepEndDayTime) {
                long recordEndTimestamp2 = snoreOsaSummarize.getRecordEndTimestamp();
                if (sleepStartDayTime <= recordEndTimestamp2 && recordEndTimestamp2 < sleepEndDayTime) {
                    arrayList.add(snoreOsaSummarize);
                }
            } else {
                arrayList.add(snoreOsaSummarize);
            }
        }
        for (SnoreOsaSummarize snoreOsaSummarize2 : arrayList) {
            f2b.o("SnoreInputTransform", "snoreOsaSummarize recordTimestamp:" + snoreOsaSummarize2.getRecordStartTimestamp() + " ,:" + snoreOsaSummarize2.getRecordEndTimestamp());
            ird irdVarF3 = f(snoreOsaSummarize2.getRecordStartTimestamp(), snoreOsaSummarize2.getRecordEndTimestamp());
            OsaSnoreModelSummaryBean osaSnoreModelSummaryBean = new OsaSnoreModelSummaryBean();
            osaSnoreModelSummaryBean.AI = snoreOsaSummarize2.getAi();
            osaSnoreModelSummaryBean.REI = snoreOsaSummarize2.getRei();
            osaSnoreModelSummaryBean.snoreNum = snoreOsaSummarize2.getSnoreNum();
            osaSnoreModelSummaryBean.validSignalLen = snoreOsaSummarize2.getValidSignalLen();
            osaSnoreModelSummaryBean.snoreFreq = snoreOsaSummarize2.getSnoreFreq();
            osaSnoreModelSummaryBean.totalSignalLen = snoreOsaSummarize2.getTotalSignalLen();
            osaSnoreModelSummaryBean.meanRespRate = snoreOsaSummarize2.getMeanRespRate();
            List<Float> snoreFeats = snoreOsaSummarize2.getSnoreFeats();
            if (snoreFeats != null) {
                osaSnoreModelSummaryBean.snoreFeatsSummary = CollectionsKt.toFloatArray(snoreFeats);
            }
            osaSnoreModelSummaryBean.silencedRatio = snoreOsaSummarize2.getSilencedRatio() / 10.0f;
            osaSnoreModelSummaryBean.silencedTime = snoreOsaSummarize2.getSilencedTime();
            osaSnoreModelSummaryBean.audioStates = snoreOsaSummarize2.getAudioStates();
            irdVarF3.snoreModelSummary = osaSnoreModelSummaryBean;
            if (irdVarF3.recordStartUnix <= 0) {
                irdVarF3.recordStartUnix = snoreOsaSummarize2.getRecordStartTimestamp() / 1000;
                irdVarF3.recordFileLen = (int) ((snoreOsaSummarize2.getRecordEndTimestamp() - snoreOsaSummarize2.getRecordStartTimestamp()) / 1000);
            }
            g(snoreOsaSummarize2.getDataCreatedTimestamp(), snoreOsaSummarize2.getDataCreatedTimestamp());
        }
        SnoreParameterBean snoreParameterBeanB = b();
        h(snoreParameterBeanB);
        return snoreParameterBeanB;
    }

    public final String d(long recordStartTimestamp, long recordEndTimestamp) {
        return recordStartTimestamp + "_" + recordEndTimestamp;
    }

    public final HashMap<String, ird> e() {
        return (HashMap) this.snoreFeatureMap.getValue();
    }

    public final ird f(long recordStartTimestamp, long recordEndTimestamp) {
        String strD = d(recordStartTimestamp, recordEndTimestamp);
        ird irdVar = e().containsKey(strD) ? e().get(strD) : null;
        if (irdVar != null) {
            return irdVar;
        }
        ird irdVar2 = new ird();
        irdVar2.a = new ArrayList();
        irdVar2.b = new ArrayList();
        e().put(strD, irdVar2);
        List<SnoreRecordTimeInterval> list = this.snoreRecordTimeList;
        SnoreRecordTimeInterval snoreRecordTimeInterval = new SnoreRecordTimeInterval();
        snoreRecordTimeInterval.setStartTime(recordStartTimestamp);
        snoreRecordTimeInterval.setEndTime(recordEndTimestamp);
        list.add(snoreRecordTimeInterval);
        return irdVar2;
    }

    public final void g(long startTime, long endTime) {
        if (startTime > 0) {
            long j = this.firstSnoreTime;
            if (j <= 0 || j > startTime) {
                this.firstSnoreTime = startTime;
            }
        }
        if (endTime <= 0 || this.lastSnoreTime >= endTime) {
            return;
        }
        this.lastSnoreTime = endTime;
    }

    public final void h(SnoreParameterBean snoreParameterBean) {
        f2b.o("SnoreInputTransform", "snore is empty:" + snoreParameterBean.isEmpty());
        OsaSnoreMultiFragBean fragBean = snoreParameterBean.getFragBean();
        if (fragBean != null) {
            f2b.o("SnoreInputTransform", "snoreFeature data number:" + ((int) fragBean.snoreFragNum));
            byte b2 = fragBean.snoreFragNum;
            for (int i = 0; i < b2; i++) {
                OsaSnoreBean osaSnoreBean = fragBean.osaSnoreBeans[i];
                f2b.o("SnoreInputTransform", "recordStartTime:" + osaSnoreBean.recordStartUnix + " /durationTime:" + osaSnoreBean.recordFileLen + " second / snoreDataLen:" + osaSnoreBean.snoreDataLen);
            }
        }
    }
}
