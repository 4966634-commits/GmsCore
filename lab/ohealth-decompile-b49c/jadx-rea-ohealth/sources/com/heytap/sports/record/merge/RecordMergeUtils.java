package com.heytap.sports.record.merge;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.RunExtra;
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.databaseengine.model.TrackMetadataStat;
import com.heytap.health.core.widget.charts.RecordCombinedLineChart;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.xim;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ!\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u0004\u0018\u00010\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J-\u0010\u0019\u001a\u00020\u00182\b\u0010\u0013\u001a\u0004\u0018\u00010\u000f2\n\u0010\u0016\u001a\u00060\u0014j\u0002`\u00152\u0006\u0010\u0017\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ5\u0010\u001e\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u000f2\n\u0010\u001c\u001a\u00060\u0014j\u0002`\u00152\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ+\u0010\"\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010!2\b\u0010 \u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\"\u0010#J!\u0010'\u001a\u00020\u00182\u0006\u0010%\u001a\u00020$2\b\u0010&\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lcom/heytap/sports/record/merge/RecordMergeUtils;", "", "<init>", "()V", "", "Lcom/heytap/databaseengine/model/TrackMetadataStat;", "srcList", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)Z", "", "Lcom/heytap/databaseengine/model/OneTimeSport;", "e", "(Ljava/util/List;)Lcom/heytap/databaseengine/model/OneTimeSport;", "list", "", "c", "(Ljava/util/List;)Ljava/lang/String;", "g", "gpsData", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "gpsBuilder", "isLast", "", "d", "(Ljava/lang/String;Ljava/lang/StringBuilder;Z)V", "srcData", "dataBuilder", "key", "b", "(Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/lang/String;Z)V", "data", "", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;)Ljava/util/Map;", "Lcom/heytap/databaseengine/model/RunExtra;", "runExtra", "skiDetailStr", "f", "(Lcom/heytap/databaseengine/model/RunExtra;Ljava/lang/String;)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecordMergeUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecordMergeUtils.kt\ncom/heytap/sports/record/merge/RecordMergeUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,305:1\n1011#2,2:306\n1869#2,2:308\n1011#2,2:310\n*S KotlinDebug\n*F\n+ 1 RecordMergeUtils.kt\ncom/heytap/sports/record/merge/RecordMergeUtils\n*L\n44#1:306,2\n70#1:308,2\n80#1:310,2\n*E\n"})
/* loaded from: classes7.dex */
public final class RecordMergeUtils {

    @NotNull
    public static final RecordMergeUtils a = new RecordMergeUtils();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 RecordMergeUtils.kt\ncom/heytap/sports/record/merge/RecordMergeUtils\n*L\n1#1,328:1\n45#2:329\n*E\n"})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            TrackMetadataStat trackMetadataStat = (TrackMetadataStat) t;
            TrackMetadataStat trackMetadataStat2 = (TrackMetadataStat) t2;
            return ComparisonsKt.compareValues(trackMetadataStat != null ? Long.valueOf(trackMetadataStat.getStartTimestamp()) : null, trackMetadataStat2 != null ? Long.valueOf(trackMetadataStat2.getStartTimestamp()) : null);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 RecordMergeUtils.kt\ncom/heytap/sports/record/merge/RecordMergeUtils\n*L\n1#1,328:1\n81#2:329\n*E\n"})
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((OneTimeSport) t).getStartTimestamp()), Long.valueOf(((OneTimeSport) t2).getStartTimestamp()));
        }
    }

    public final boolean a(@Nullable List<? extends TrackMetadataStat> srcList) {
        if (srcList == null || srcList.size() < 2) {
            f2b.o("RecordMergeUtils", "src list:size=" + (srcList != null ? Integer.valueOf(srcList.size()) : null));
            return true;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(srcList);
        TypeIntrinsics.asMutableCollection(arrayList).removeAll(SetsKt.setOf((Object) null));
        if (arrayList.size() < 2) {
            f2b.o("RecordMergeUtils", "after remove:size=" + arrayList.size());
            return true;
        }
        if (arrayList.size() > 1) {
            CollectionsKt.sortWith(arrayList, new a());
        }
        int size = arrayList.size() - 1;
        for (int i = 1; i < size; i++) {
            int i2 = i - 1;
            Object obj = arrayList.get(i2);
            Intrinsics.checkNotNull(obj);
            long endTimestamp = ((TrackMetadataStat) obj).getEndTimestamp();
            Object obj2 = arrayList.get(i);
            Intrinsics.checkNotNull(obj2);
            if (endTimestamp > ((TrackMetadataStat) obj2).getStartTimestamp()) {
                Object obj3 = arrayList.get(i2);
                Intrinsics.checkNotNull(obj3);
                long endTimestamp2 = ((TrackMetadataStat) obj3).getEndTimestamp();
                Object obj4 = arrayList.get(i);
                Intrinsics.checkNotNull(obj4);
                f2b.o("RecordMergeUtils", "time overlap(" + i + ") " + endTimestamp2 + " " + ((TrackMetadataStat) obj4).getStartTimestamp());
                return false;
            }
        }
        return true;
    }

    public final void b(String srcData, StringBuilder dataBuilder, String key, boolean isLast) throws NumberFormatException {
        List listSplit$default;
        int i;
        f2b.o("RecordMergeUtils", "chartData:" + (srcData != null ? Integer.valueOf(srcData.length()) : null));
        if (srcData == null || (listSplit$default = StringsKt.split$default((CharSequence) srcData, new String[]{Consistents.CONTACT_DOS}, false, 0, 6, (Object) null)) == null) {
            return;
        }
        int i2 = 0;
        try {
            i = Integer.parseInt((String) listSplit$default.get(0));
        } catch (NumberFormatException unused) {
            f2b.o("RecordMergeUtils", "parse chart dataInterval NumberFormatException");
            i = 0;
        }
        if (1 > i || i >= listSplit$default.size()) {
            return;
        }
        List listSubList = listSplit$default.subList(i + 1, listSplit$default.size());
        int iIndexOf = listSplit$default.indexOf("time") - 1;
        int iIndexOf2 = listSplit$default.indexOf(key) - 1;
        String str = "";
        while (true) {
            String str2 = "0";
            if (i2 > listSubList.size() - i) {
                break;
            }
            str = iIndexOf >= 0 ? (String) listSubList.get(i2 - iIndexOf) : "0";
            dataBuilder.append(str);
            dataBuilder.append(Consistents.CONTACT_DOS);
            if (iIndexOf2 >= 0) {
                str2 = (String) listSubList.get(i2 + iIndexOf2);
            }
            dataBuilder.append(str2);
            dataBuilder.append(Consistents.CONTACT_DOS);
            i2 += i;
        }
        if (i2 <= 0 || isLast) {
            return;
        }
        dataBuilder.append(str + "1");
        dataBuilder.append(Consistents.CONTACT_DOS);
        dataBuilder.append("0");
        dataBuilder.append(Consistents.CONTACT_DOS);
    }

    public final String c(List<OneTimeSport> list) throws NumberFormatException {
        List<OneTimeSport> list2 = list;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        StringBuilder sb4 = new StringBuilder();
        StringBuilder sb5 = new StringBuilder();
        int size = list2.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            boolean z = i == list2.size() + (-1);
            Map<String, String> mapH = h(list2.get(i).getData());
            if (mapH != null) {
                RecordMergeUtils recordMergeUtils = a;
                recordMergeUtils.d(mapH.get("gps"), sb, z);
                recordMergeUtils.b(mapH.get(RecordCombinedLineChart.KEY_HEART_RATE), sb2, RecordCombinedLineChart.KEY_HEART_RATE, z);
                recordMergeUtils.b(mapH.get(RecordCombinedLineChart.KEY_PACE), sb3, RecordCombinedLineChart.KEY_PACE, z);
                recordMergeUtils.b(mapH.get("elevation"), sb4, "elevation", z);
                recordMergeUtils.b(mapH.get("state"), sb5, "state", z);
            }
            i++;
            list2 = list;
        }
        if (sb.length() > 0) {
            sb.delete(sb.length() - 1, sb.length());
            linkedHashMap.put("gps", "5,time,Lat,Long,state,speed," + ((Object) sb));
            f2b.c("RecordMergeUtils", "new gps:" + linkedHashMap.get("gps"));
        }
        if (sb2.length() > 0) {
            sb2.delete(sb2.length() - 1, sb2.length());
            linkedHashMap.put(RecordCombinedLineChart.KEY_HEART_RATE, "2,time,heartRate," + ((Object) sb2));
        }
        if (sb3.length() > 0) {
            sb3.delete(sb3.length() - 1, sb3.length());
            linkedHashMap.put(RecordCombinedLineChart.KEY_PACE, "2,time,pace," + ((Object) sb3));
        }
        if (sb4.length() > 0) {
            sb4.delete(sb4.length() - 1, sb4.length());
            linkedHashMap.put("elevation", "2,time,elevation," + ((Object) sb4));
        }
        if (sb5.length() > 0) {
            sb5.delete(sb5.length() - 1, sb5.length());
            linkedHashMap.put("state", "2,time,state," + ((Object) sb5));
        }
        if (linkedHashMap.isEmpty()) {
            return null;
        }
        return nk8.g(linkedHashMap);
    }

    public final void d(String gpsData, StringBuilder gpsBuilder, boolean isLast) throws NumberFormatException {
        List listSplit$default;
        int i;
        f2b.o("RecordMergeUtils", "gpsData:" + (gpsData != null ? Integer.valueOf(gpsData.length()) : null));
        if (gpsData == null || (listSplit$default = StringsKt.split$default((CharSequence) gpsData, new String[]{Consistents.CONTACT_DOS}, false, 0, 6, (Object) null)) == null) {
            return;
        }
        try {
            i = Integer.parseInt((String) listSplit$default.get(0));
        } catch (NumberFormatException unused) {
            f2b.o("RecordMergeUtils", "parse gps dataInterval NumberFormatException");
            i = 0;
        }
        if (1 > i || i >= listSplit$default.size()) {
            return;
        }
        List listSubList = listSplit$default.subList(i + 1, listSplit$default.size());
        int iIndexOf = listSplit$default.indexOf("time") - 1;
        int iIndexOf2 = listSplit$default.indexOf("Lat") - 1;
        int iIndexOf3 = listSplit$default.indexOf("Long") - 1;
        int iIndexOf4 = listSplit$default.indexOf("state") - 1;
        int iIndexOf5 = listSplit$default.indexOf(RecordCombinedLineChart.KEY_SPEED) - 1;
        f2b.c("RecordMergeUtils", "mergeGps dataInterval:" + i + ":timeIndex:" + iIndexOf + ",latIndex:" + iIndexOf2 + ",longIndex:" + iIndexOf3 + ",stateIndex:" + iIndexOf4 + ",speedIndex:" + iIndexOf5);
        String str = "";
        String str2 = "";
        String str3 = str2;
        int i2 = 0;
        String str4 = str3;
        while (i2 <= listSubList.size() - i) {
            String str5 = "0";
            String str6 = iIndexOf >= 0 ? (String) listSubList.get(i2 + iIndexOf) : "0";
            String str7 = iIndexOf2 >= 0 ? (String) listSubList.get(i2 + iIndexOf2) : "0";
            String str8 = iIndexOf3 >= 0 ? (String) listSubList.get(i2 + iIndexOf3) : "0";
            String str9 = iIndexOf4 >= 0 ? (String) listSubList.get(i2 + iIndexOf4) : "1";
            if (iIndexOf5 >= 0) {
                str5 = (String) listSubList.get(i2 + iIndexOf5);
            }
            gpsBuilder.append(str6 + Consistents.CONTACT_DOS + str7 + Consistents.CONTACT_DOS + str8 + Consistents.CONTACT_DOS + str9 + Consistents.CONTACT_DOS + str5 + Consistents.CONTACT_DOS);
            i2 += i;
            String str10 = str8;
            str3 = str5;
            str = str6;
            str4 = str7;
            str2 = str10;
        }
        if (i2 <= 0 || isLast) {
            return;
        }
        gpsBuilder.append(str + "1," + str4 + Consistents.CONTACT_DOS + str2 + ",1," + str3 + Consistents.CONTACT_DOS);
    }

    @Nullable
    public final OneTimeSport e(@Nullable List<OneTimeSport> srcList) {
        List<OneTimeSport> list = srcList;
        if (list == null || list.isEmpty()) {
            f2b.o("RecordMergeUtils", "mergeSki src list null or empty");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (OneTimeSport oneTimeSport : srcList) {
            if (oneTimeSport != null) {
                arrayList.add(oneTimeSport);
            }
        }
        if (arrayList.isEmpty()) {
            f2b.o("RecordMergeUtils", "mergeSki list null or empty");
            return null;
        }
        OneTimeSport oneTimeSport2 = new OneTimeSport();
        if (arrayList.size() > 1) {
            CollectionsKt.sortWith(arrayList, new b());
        }
        oneTimeSport2.setSsoid(((OneTimeSport) arrayList.get(0)).getSsoid());
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        oneTimeSport2.setClientDataId(StringsKt.replace$default(string, "-", "", false, 4, (Object) null));
        oneTimeSport2.setDeviceUniqueId(xim.k());
        oneTimeSport2.setDeviceType("merge");
        oneTimeSport2.setSportMode(((OneTimeSport) arrayList.get(0)).getSportMode());
        oneTimeSport2.setStartTimestamp(((OneTimeSport) arrayList.get(0)).getStartTimestamp());
        oneTimeSport2.setEndTimestamp(((OneTimeSport) arrayList.get(arrayList.size() - 1)).getEndTimestamp());
        RecordMergeUtils recordMergeUtils = a;
        oneTimeSport2.setData(recordMergeUtils.c(arrayList));
        oneTimeSport2.setVersion(((OneTimeSport) arrayList.get(0)).getVersion());
        oneTimeSport2.setMetaData(recordMergeUtils.g(arrayList));
        oneTimeSport2.setSyncStatus(0);
        oneTimeSport2.setTimezone(h55.s(null));
        return oneTimeSport2;
    }

    public final void f(RunExtra runExtra, String skiDetailStr) {
        if (skiDetailStr == null) {
            return;
        }
        String skiDetail = runExtra.getSkiDetail();
        if (skiDetail == null || skiDetail.length() == 0) {
            runExtra.setSkiDetail(skiDetailStr);
        } else {
            runExtra.setSkiDetail(runExtra.getSkiDetail() + "|" + skiDetailStr);
        }
        String skiDetail2 = runExtra.getSkiDetail();
        if (skiDetail2 != null) {
            StringsKt.replace$default(skiDetail2, "||", "|", false, 4, (Object) null);
        }
    }

    public final String g(List<OneTimeSport> list) {
        SportMetaData sportMetaData = new SportMetaData();
        RunExtra runExtra = new RunExtra(0, 0, 0, 0, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0, null, 0, 0, 0, 0, 0, 0, null, null, null, null, 0, 0, 0.0f, 0, 0, 0, 0, null, 0, 0, null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0L, 0L, 0, 0.0f, 0.0f, null, 0, 0, 0, 0, 0, 0, 0, null, null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, 0, 0, 0, 0, 0, 0, 0, 0, 0L, null, null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0L, 0, 0, 0, 0L, 0L, 0L, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0L, 0L, 0L, 0L, 0L, 0L, 0L, null, null, null, null, null, null, null, -1, -1, -1, -1, -1, 8388607, null);
        int size = list.size();
        long avgHeartRate = 0;
        for (int i = 0; i < size; i++) {
            SportMetaData sportMetaData2 = (SportMetaData) nk8.a(list.get(i).getMetaData(), SportMetaData.class);
            if (sportMetaData2 != null) {
                sportMetaData.setTotalDistance(sportMetaData.getTotalDistance() + sportMetaData2.getTotalDistance());
                f2b.c("RecordMergeUtils", "newMetaData.totalDistance:" + sportMetaData.getTotalDistance() + "-" + sportMetaData2.getTotalDistance());
                sportMetaData.setBestPace((sportMetaData.getBestPace() <= 0 || sportMetaData2.getBestPace() <= 0) ? Math.max(sportMetaData.getBestPace(), sportMetaData2.getBestPace()) : Math.min(sportMetaData.getBestPace(), sportMetaData2.getBestPace()));
                f2b.c("RecordMergeUtils", "newMetaData.bestPace:" + sportMetaData.getBestPace() + "-" + sportMetaData2.getBestPace());
                sportMetaData.setTotalTime(sportMetaData.getTotalTime() + sportMetaData2.getTotalTime());
                sportMetaData.setTotalCalories(sportMetaData.getTotalCalories() + sportMetaData2.getTotalCalories());
                avgHeartRate += ((long) sportMetaData2.getAvgHeartRate()) * sportMetaData2.getTotalTime();
                RunExtra runExtra2 = (RunExtra) nk8.a(sportMetaData2.getRunExtra(), RunExtra.class);
                if (runExtra2 != null) {
                    runExtra.setSkiDuration(runExtra.getSkiDuration() + runExtra2.getSkiDuration());
                    f2b.c("RecordMergeUtils", "newRunExtra.skiDuration:" + runExtra.getSkiDuration() + "-" + runExtra2.getSkiDuration());
                    runExtra.setLap(runExtra.getLap() + runExtra2.getLap());
                    runExtra.setAdh(Math.max(runExtra.getAdh(), runExtra2.getAdh()));
                    runExtra.setElevation(Math.max(runExtra.getElevation(), runExtra2.getElevation()));
                    runExtra.setMaxInclination((runExtra.getMaxInclination() <= 0.0f || runExtra2.getMaxInclination() <= 0.0f) ? Math.max(runExtra.getMaxInclination(), runExtra2.getMaxInclination()) : Math.min(runExtra.getMaxInclination(), runExtra2.getMaxInclination()));
                    a.f(runExtra, runExtra2.getSkiDetail());
                }
            }
        }
        sportMetaData.setRunExtra(nk8.g(runExtra));
        int totalDistance = sportMetaData.getTotalDistance();
        sportMetaData.setAvgPace(totalDistance == 0 ? 0 : (runExtra.getSkiDuration() * 1000) / totalDistance);
        sportMetaData.setAvgHeartRate(sportMetaData.getTotalTime() > 0 ? (int) (avgHeartRate / sportMetaData.getTotalTime()) : 0);
        return nk8.g(sportMetaData);
    }

    public final Map<String, String> h(String data) {
        if (data != null && data.length() != 0) {
            try {
                return (Map) new Gson().fromJson(data, new TypeToken<Map<String, ? extends String>>() { // from class: com.heytap.sports.record.merge.RecordMergeUtils$parseData$1
                }.getType());
            } catch (Exception e) {
                f2b.g("RecordMergeUtils", "parseData Exception :" + e.getMessage());
            }
        }
        return null;
    }
}
