package com.heytap.health.sport;

import android.text.TextUtils;
import android.util.Pair;
import androidx.camera.video.AudioStats;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.heytap.accessory.constant.Constants;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.TrackMetaData;
import com.heytap.health.core.widget.charts.HealthLineChart;
import com.heytap.health.core.widget.charts.RecordCombinedLineChart;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.utils.SlicePageUtil;
import com.heytap.health.sport.SportChartDataUtils;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.SportChartOriginData;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fw8;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlinx.coroutines.BuildersKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u0010\u001a\u00020\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u0010\u0010\u0011J\u0085\u0001\u0010 \u001a\u00020\u001e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u00142A\u0010\u001c\u001a=\u0012\u0004\u0012\u00020\u0012\u00123\u00121\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0017\u0012!\u0012\u001f\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00180\u00160\b2\u001e\u0010\u001f\u001a\u001a\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0004\u0012\u00020\u001e0\u001dH\u0086@¢\u0006\u0004\b \u0010!J\u0082\u0001\u0010)\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010(2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\u00172\u0006\u0010#\u001a\u00020\u00172\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020$0\f2\u0014\b\u0002\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u00182\b\b\u0002\u0010&\u001a\u00020\u00172%\b\u0002\u0010'\u001a\u001f\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0018¢\u0006\u0004\b)\u0010*J%\u0010,\u001a\b\u0012\u0004\u0012\u00020$0\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010+\u001a\u00020\u0012¢\u0006\u0004\b,\u0010-J:\u0010/\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0\f0\b2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00120\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0086@¢\u0006\u0004\b/\u00100J=\u00102\u001a\b\u0012\u0004\u0012\u00020$0\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010+\u001a\u00020\u00122\u0016\b\u0002\u00101\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0012\u0018\u00010\b¢\u0006\u0004\b2\u00103J\u0015\u00105\u001a\u00020\u000f2\u0006\u00104\u001a\u00020\u0014¢\u0006\u0004\b5\u00106J\u001d\u00109\u001a\u00020\u000f2\u0006\u00108\u001a\u0002072\u0006\u00104\u001a\u00020\u0014¢\u0006\u0004\b9\u0010:J5\u0010;\u001a \u0012\u0004\u0012\u00020\t\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\f0\b0\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b;\u0010<J\u001f\u0010@\u001a\u00020\t2\u0006\u0010=\u001a\u00020\t2\b\b\u0002\u0010?\u001a\u00020>¢\u0006\u0004\b@\u0010AJ#\u0010B\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\bB\u0010<¨\u0006C"}, d2 = {"Lcom/heytap/health/sport/SportChartDataUtils;", "", "<init>", "()V", "Lcom/heytap/databaseengine/model/OneTimeSport;", "oneTimeSport", "Lcom/heytap/databaseengine/model/TrackMetaData;", "metaData", "", "", CmcdData.STREAM_TYPE_LIVE, "(Lcom/heytap/databaseengine/model/OneTimeSport;Lcom/heytap/databaseengine/model/TrackMetaData;)Ljava/util/Map;", "", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "list", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/util/List;)F", "", "data", "", "sportStartTime", "Lkotlin/Triple;", "", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "value", Constants.EXTRA_PARAMS, "Lkotlin/Function2;", "", "callback", "j", "(Ljava/lang/String;JLjava/util/Map;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "useZero", "minMaxUseZero", "Lcom/oplus/aiunit/vision/q5k;", "getInterval", "diluteUseAvg", "format", "", "f", "(JZZLjava/util/List;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;)Ljava/util/List;", "type", "t", "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;", "typeList", CmcdData.STREAMING_FORMAT_SS, "(Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dataMap", "q", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Ljava/util/List;", "duration", "u", "(J)F", "Lcom/heytap/health/core/widget/charts/HealthLineChart;", "lineChart", "v", "(Lcom/heytap/health/core/widget/charts/HealthLineChart;J)F", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/String;)Ljava/util/Map;", "listSize", "", "groupCount", "w", "(ID)I", "y", "sport_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportChartDataUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportChartDataUtils.kt\ncom/heytap/health/sport/SportChartDataUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,484:1\n739#2,9:485\n1563#2:494\n1634#2,3:495\n1869#2,2:498\n1869#2,2:500\n1869#2,2:503\n1869#2,2:505\n1011#2,2:507\n739#2,9:509\n739#2,9:518\n1878#2,3:527\n1#3:502\n*S KotlinDebug\n*F\n+ 1 SportChartDataUtils.kt\ncom/heytap/health/sport/SportChartDataUtils\n*L\n71#1:485,9\n155#1:494\n155#1:495,3\n158#1:498,2\n187#1:500,2\n242#1:503,2\n274#1:505,2\n288#1:507,2\n357#1:509,9\n416#1:518,9\n446#1:527,3\n*E\n"})
/* loaded from: classes11.dex */
public final class SportChartDataUtils {

    @NotNull
    public static final SportChartDataUtils a = new SportChartDataUtils();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 SportChartDataUtils.kt\ncom/heytap/health/sport/SportChartDataUtils\n*L\n1#1,328:1\n288#2:329\n*E\n"})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((TimeStampedData) t).getTimestamp()), Long.valueOf(((TimeStampedData) t2).getTimestamp()));
        }
    }

    public static /* synthetic */ List g(SportChartDataUtils sportChartDataUtils, long j, boolean z, boolean z2, List list, Function1 function1, boolean z3, Function1 function12, int i, Object obj) {
        return sportChartDataUtils.f(j, z, z2, list, (i & 16) != 0 ? new Function1() { // from class: com.oplus.aiunit.vision.j5k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return Integer.valueOf(SportChartDataUtils.h(((Integer) obj2).intValue()));
            }
        } : function1, (i & 32) != 0 ? true : z3, (i & 64) != 0 ? null : function12);
    }

    public static final int h(int i) {
        return x(a, i, AudioStats.AUDIO_AMPLITUDE_NONE, 2, null);
    }

    public static final CharSequence k(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static final CharSequence n(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static final CharSequence o(Map.Entry segData) {
        Intrinsics.checkNotNullParameter(segData, "segData");
        return segData.getKey() + "->(" + CollectionsKt.joinToString$default(((Map) segData.getValue()).entrySet(), null, null, null, 0, null, new Function1() { // from class: com.oplus.aiunit.vision.k5k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SportChartDataUtils.p((Map.Entry) obj);
            }
        }, 31, null) + ")";
    }

    public static final CharSequence p(Map.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getKey() + "->(" + ((List) it.getValue()).size() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List r(SportChartDataUtils sportChartDataUtils, String str, String str2, Map map, int i, Object obj) {
        if ((i & 4) != 0) {
            map = null;
        }
        return sportChartDataUtils.q(str, str2, map);
    }

    public static /* synthetic */ int x(SportChartDataUtils sportChartDataUtils, int i, double d, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            d = 240.0d;
        }
        return sportChartDataUtils.w(i, d);
    }

    @Nullable
    public final List<TimeStampedData> f(long sportStartTime, boolean useZero, boolean minMaxUseZero, @NotNull List<SportChartOriginData> list, @NotNull Function1<? super Integer, Integer> getInterval, boolean diluteUseAvg, @Nullable Function1<? super Float, Float> format) {
        TimeStampedData timeStampedData;
        TimeStampedData timeStampedData2;
        TimeStampedData timeStampedData3;
        ArrayList arrayList;
        long j;
        int i;
        ArrayList arrayList2;
        int i2;
        long j2;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(getInterval, "getInterval");
        ArrayList arrayList3 = new ArrayList();
        long timestamp = 0;
        long timestamp2 = 0;
        Long lValueOf = null;
        for (SportChartOriginData sportChartOriginData : list) {
            if (sportChartOriginData.getState() == 0) {
                if (lValueOf != null) {
                    timestamp2 += sportChartOriginData.getTimestamp() - lValueOf.longValue();
                    lValueOf = null;
                }
                arrayList3.add(SportChartOriginData.b(sportChartOriginData, sportChartOriginData.getTimestamp() - timestamp2, 0.0f, 0, 6, null));
            } else if (lValueOf == null) {
                lValueOf = Long.valueOf(sportChartOriginData.getTimestamp());
            }
        }
        if (arrayList3.isEmpty()) {
            return null;
        }
        ArrayList<TimeStampedData> arrayList4 = new ArrayList();
        int iIntValue = getInterval.invoke(Integer.valueOf(arrayList3.size())).intValue();
        f2b.o("SportChartDataUtils", "interval(" + arrayList3.size() + ")=" + iIntValue + " useZero=" + useZero);
        if (sportStartTime <= ((SportChartOriginData) CollectionsKt.first((List) arrayList3)).getTimestamp()) {
            timestamp = sportStartTime;
        } else if (((SportChartOriginData) CollectionsKt.first((List) arrayList3)).getTimestamp() > SlicePageUtil.CHART_DETAILS_START_TIME) {
            timestamp = ((SportChartOriginData) CollectionsKt.first((List) arrayList3)).getTimestamp();
        }
        int size = arrayList3.size() - 1;
        if (iIntValue <= 0) {
            throw new IllegalArgumentException("Step must be positive, was: " + iIntValue + ".");
        }
        int i3 = 0;
        int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(0, size, iIntValue);
        if (progressionLastElement >= 0) {
            int i4 = 0;
            timeStampedData2 = null;
            timeStampedData3 = null;
            while (true) {
                int i5 = i4 + iIntValue;
                List<SportChartOriginData> listSubList = arrayList3.subList(i4, RangesKt.coerceAtMost(i5, arrayList3.size()));
                if (listSubList.isEmpty()) {
                    arrayList = arrayList3;
                    j = timestamp;
                    timeStampedData = null;
                } else if (diluteUseAvg) {
                    arrayList = arrayList3;
                    j = timestamp;
                    timeStampedData = null;
                    TimeStampedData timeStampedData4 = new TimeStampedData();
                    timeStampedData4.setTimestamp(((SportChartOriginData) listSubList.get(0)).getTimestamp() - j);
                    int i6 = 0;
                    for (SportChartOriginData sportChartOriginData2 : listSubList) {
                        float data = sportChartOriginData2.getData();
                        if (format != null) {
                            data = format.invoke(Float.valueOf(data)).floatValue();
                        }
                        if (useZero || sportChartOriginData2.getData() != 0.0f) {
                            timeStampedData4.setY(timeStampedData4.getY() + data);
                            i6++;
                            if (minMaxUseZero || data != 0.0f) {
                                if (timeStampedData3 == null || data > timeStampedData3.getY()) {
                                    i = i6;
                                    timeStampedData3 = new TimeStampedData(sportChartOriginData2.getTimestamp() - j, data);
                                } else {
                                    i = i6;
                                }
                                if (timeStampedData2 == null || data < timeStampedData2.getY()) {
                                    i6 = i;
                                    timeStampedData2 = new TimeStampedData(sportChartOriginData2.getTimestamp() - j, data);
                                } else {
                                    i6 = i;
                                }
                            }
                        }
                    }
                    if (i6 > 0) {
                        timeStampedData4.setY(timeStampedData4.getY() / i6);
                        arrayList4.add(timeStampedData4);
                    }
                } else {
                    timeStampedData = null;
                    int size2 = listSubList.size();
                    TimeStampedData timeStampedData5 = null;
                    while (i3 < size2) {
                        float fFloatValue = format != null ? format.invoke(Float.valueOf(((SportChartOriginData) listSubList.get(i3)).getData())).floatValue() : ((SportChartOriginData) listSubList.get(i3)).getData();
                        if (useZero || ((SportChartOriginData) listSubList.get(i3)).getData() != 0.0f) {
                            arrayList2 = arrayList3;
                            if (timeStampedData5 == null) {
                                i2 = size2;
                                j2 = timestamp;
                                TimeStampedData timeStampedData6 = new TimeStampedData(((SportChartOriginData) listSubList.get(0)).getTimestamp() - j2, fFloatValue);
                                arrayList4.add(timeStampedData6);
                                timeStampedData5 = timeStampedData6;
                            } else {
                                i2 = size2;
                                j2 = timestamp;
                            }
                            if (minMaxUseZero || fFloatValue != 0.0f) {
                                if (timeStampedData3 == null || fFloatValue > timeStampedData3.getY()) {
                                    timeStampedData3 = new TimeStampedData(((SportChartOriginData) listSubList.get(i3)).getTimestamp() - j2, fFloatValue);
                                }
                                if (timeStampedData2 == null || fFloatValue < timeStampedData2.getY()) {
                                    timeStampedData2 = new TimeStampedData(((SportChartOriginData) listSubList.get(i3)).getTimestamp() - j2, fFloatValue);
                                }
                            }
                        } else {
                            arrayList2 = arrayList3;
                            i2 = size2;
                            j2 = timestamp;
                        }
                        i3++;
                        size2 = i2;
                        timestamp = j2;
                        arrayList3 = arrayList2;
                    }
                    arrayList = arrayList3;
                    j = timestamp;
                }
                if (i4 == progressionLastElement) {
                    break;
                }
                timestamp = j;
                i4 = i5;
                arrayList3 = arrayList;
                i3 = 0;
            }
        } else {
            timeStampedData = null;
            timeStampedData2 = null;
            timeStampedData3 = null;
        }
        f2b.c("SportChartDataUtils", "minData:" + (timeStampedData2 != null ? Long.valueOf(timeStampedData2.getTimestamp()) : timeStampedData) + ":" + (timeStampedData2 != null ? Float.valueOf(timeStampedData2.getY()) : timeStampedData) + "/maxData:" + (timeStampedData3 != null ? Long.valueOf(timeStampedData3.getTimestamp()) : timeStampedData) + ":" + (timeStampedData3 != null ? Float.valueOf(timeStampedData3.getY()) : timeStampedData));
        TimeStampedData timeStampedData7 = (TimeStampedData) CollectionsKt.firstOrNull((List) arrayList4);
        if (timeStampedData7 != null) {
            f2b.c("SportChartDataUtils", "newList.firs:" + timeStampedData7.getTimestamp() + ":" + timeStampedData7.getY());
        }
        if (!arrayList4.isEmpty()) {
            for (TimeStampedData timeStampedData8 : arrayList4) {
                if (timeStampedData2 != null && timeStampedData8.getTimestamp() == timeStampedData2.getTimestamp()) {
                    timeStampedData8.setY(timeStampedData2.getY());
                    timeStampedData2 = timeStampedData;
                }
                if (timeStampedData3 != null && timeStampedData8.getTimestamp() == timeStampedData3.getTimestamp()) {
                    timeStampedData8.setY(timeStampedData3.getY());
                    timeStampedData3 = timeStampedData;
                }
            }
            if (timeStampedData2 != null) {
                arrayList4.add(timeStampedData2);
            }
            if (timeStampedData3 != null) {
                arrayList4.add(timeStampedData3);
            }
        }
        if (arrayList4.size() > 1) {
            CollectionsKt.sortWith(arrayList4, new a());
        }
        return arrayList4;
    }

    public final float i(@NotNull List<? extends TimeStampedData> list) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(list, "list");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = list.size();
        int iIntValue2 = 0;
        long j = 1;
        for (int i = 1; i < size; i++) {
            long timestamp = (list.get(i).getTimestamp() - list.get(i - 1).getTimestamp()) / 1000;
            Long lValueOf = Long.valueOf(timestamp);
            if (linkedHashMap.containsKey(Long.valueOf(timestamp))) {
                Object obj = linkedHashMap.get(Long.valueOf(timestamp));
                Intrinsics.checkNotNull(obj);
                iIntValue = ((Number) obj).intValue() + 1;
            } else {
                iIntValue = 1;
            }
            linkedHashMap.put(lValueOf, Integer.valueOf(iIntValue));
            Object obj2 = linkedHashMap.get(Long.valueOf(timestamp));
            Intrinsics.checkNotNull(obj2);
            if (((Number) obj2).intValue() > iIntValue2) {
                Object obj3 = linkedHashMap.get(Long.valueOf(timestamp));
                Intrinsics.checkNotNull(obj3);
                iIntValue2 = ((Number) obj3).intValue();
                j = timestamp;
            }
        }
        return (j * 2) + 0.1f;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(@Nullable String str, long j, @NotNull Map<String, ? extends Triple<String, Boolean, ? extends Function1<? super Float, Float>>> map, @NotNull Function2<? super String, ? super List<? extends TimeStampedData>, Unit> function2, @NotNull Continuation<? super Unit> continuation) throws NumberFormatException {
        SportChartDataUtils$getDilutionData4ChartV2$1 sportChartDataUtils$getDilutionData4ChartV2$1;
        Map<String, ? extends Triple<String, Boolean, ? extends Function1<? super Float, Float>>> map2;
        long j2;
        Object obj;
        Function2<? super String, ? super List<? extends TimeStampedData>, Unit> function22;
        if (continuation instanceof SportChartDataUtils$getDilutionData4ChartV2$1) {
            sportChartDataUtils$getDilutionData4ChartV2$1 = (SportChartDataUtils$getDilutionData4ChartV2$1) continuation;
            int i = sportChartDataUtils$getDilutionData4ChartV2$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                sportChartDataUtils$getDilutionData4ChartV2$1.label = i - Integer.MIN_VALUE;
            } else {
                sportChartDataUtils$getDilutionData4ChartV2$1 = new SportChartDataUtils$getDilutionData4ChartV2$1(this, continuation);
            }
        }
        Object obj2 = sportChartDataUtils$getDilutionData4ChartV2$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = sportChartDataUtils$getDilutionData4ChartV2$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            Set<Map.Entry<String, ? extends Triple<String, Boolean, ? extends Function1<? super Float, Float>>>> setEntrySet = map.entrySet();
            List<String> arrayList = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(setEntrySet, 10));
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                arrayList.add((String) ((Triple) ((Map.Entry) it.next()).getValue()).getFirst());
            }
            f2b.o("SportChartDataUtils", "getDilutionData4ChartV2: typeList->" + CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, new Function1() { // from class: com.oplus.aiunit.vision.g5k
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    return SportChartDataUtils.k((String) obj3);
                }
            }, 31, null));
            sportChartDataUtils$getDilutionData4ChartV2$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            map2 = map;
            sportChartDataUtils$getDilutionData4ChartV2$1.L$1 = map2;
            sportChartDataUtils$getDilutionData4ChartV2$1.L$2 = function2;
            sportChartDataUtils$getDilutionData4ChartV2$1.L$3 = SpillingKt.nullOutSpilledVariable(arrayList);
            j2 = j;
            sportChartDataUtils$getDilutionData4ChartV2$1.J$0 = j2;
            sportChartDataUtils$getDilutionData4ChartV2$1.label = 1;
            Object objS = s(arrayList, str, sportChartDataUtils$getDilutionData4ChartV2$1);
            if (objS == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objS;
            function22 = function2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j3 = sportChartDataUtils$getDilutionData4ChartV2$1.J$0;
            function22 = (Function2) sportChartDataUtils$getDilutionData4ChartV2$1.L$2;
            Map<String, ? extends Triple<String, Boolean, ? extends Function1<? super Float, Float>>> map3 = (Map) sportChartDataUtils$getDilutionData4ChartV2$1.L$1;
            ResultKt.throwOnFailure(obj2);
            obj = obj2;
            j2 = j3;
            map2 = map3;
        }
        Map map4 = (Map) obj;
        Iterator<T> it2 = map2.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            Object key = entry.getKey();
            List list = (List) map4.get(((Triple) entry.getValue()).getFirst());
            f2b.o("SportChartDataUtils", key + " list-size=" + (list != null ? Boxing.boxInt(list.size()) : null));
            SportChartDataUtils sportChartDataUtils = a;
            boolean zBooleanValue = ((Boolean) ((Triple) entry.getValue()).getSecond()).booleanValue();
            boolean z = ((Boolean) ((Triple) entry.getValue()).getSecond()).booleanValue() && Intrinsics.areEqual(((Triple) entry.getValue()).getFirst(), "elevation");
            List listEmptyList = (List) map4.get(((Triple) entry.getValue()).getFirst());
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            List listG = g(sportChartDataUtils, j2, zBooleanValue, z, listEmptyList, null, false, (Function1) ((Triple) entry.getValue()).getThird(), 48, null);
            if (listG != null) {
                function22.invoke(entry.getKey(), listG);
            }
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final Map<Integer, Integer> l(@NotNull OneTimeSport oneTimeSport, @NotNull TrackMetaData metaData) throws NumberFormatException {
        List listEmptyList;
        long jLongValue;
        Intrinsics.checkNotNullParameter(oneTimeSport, "oneTimeSport");
        Intrinsics.checkNotNullParameter(metaData, "metaData");
        String data = oneTimeSport.getData();
        if (TextUtils.isEmpty(data)) {
            return new HashMap();
        }
        if (data == null) {
            data = "";
        }
        String str = y(data).get(RecordCombinedLineChart.KEY_STEP_CADENCE);
        if (str == null || str.length() == 0) {
            return new HashMap();
        }
        float modifiedTotalDistance = metaData.getModifiedTotalDistance() / metaData.getTotalSteps();
        List<String> listSplit = new Regex(Consistents.CONTACT_DOS).split(str, 0);
        if (listSplit.isEmpty()) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
            while (listIterator.hasPrevious()) {
                if (listIterator.previous().length() != 0) {
                    listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                    break;
                }
            }
            listEmptyList = CollectionsKt.emptyList();
        }
        if (listEmptyList.isEmpty()) {
            return new HashMap();
        }
        int i = Integer.parseInt((String) listEmptyList.get(0));
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = i + 1; i2 < listEmptyList.size() - 1; i2 += i) {
            arrayList.add(new Pair(Long.valueOf(Long.parseLong((String) listEmptyList.get(i2))), Float.valueOf(Float.parseFloat((String) listEmptyList.get(i2 + 1)) * modifiedTotalDistance)));
        }
        int size = arrayList.size();
        float fFloatValue = 0.0f;
        long j = 0;
        for (int i3 = 0; i3 < size; i3++) {
            Object second = ((Pair) arrayList.get(i3)).second;
            Intrinsics.checkNotNullExpressionValue(second, "second");
            fFloatValue += ((Number) second).floatValue();
            if (i3 == 0) {
                Object obj = ((Pair) arrayList.get(i3)).first;
                Intrinsics.checkNotNull(obj);
                jLongValue = ((Number) obj).longValue();
            } else {
                long jLongValue2 = ((Number) ((Pair) arrayList.get(i3)).first).longValue();
                Object first = ((Pair) arrayList.get(i3 - 1)).first;
                Intrinsics.checkNotNullExpressionValue(first, "first");
                jLongValue = jLongValue2 - ((Number) first).longValue();
            }
            j += jLongValue;
            if (fFloatValue >= 1000.0f) {
                fFloatValue -= 1000.0f;
                Object second2 = ((Pair) arrayList.get(i3)).second;
                Intrinsics.checkNotNullExpressionValue(second2, "second");
                long jFloatValue = (long) ((fFloatValue / ((Number) second2).floatValue()) * jLongValue);
                arrayList2.add(Integer.valueOf(((int) (j - jFloatValue)) / 1000));
                j = jFloatValue;
            } else if (i3 == arrayList.size() - 1) {
                arrayList2.add(Integer.valueOf(((int) ((1000.0f / fFloatValue) * j)) / 1000));
            }
        }
        HashMap map = new HashMap();
        int size2 = arrayList2.size();
        for (int i4 = 0; i4 < size2; i4++) {
            map.put(Integer.valueOf(i4), arrayList2.get(i4));
        }
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x022f A[LOOP:1: B:35:0x013e->B:68:0x022f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0237 A[EDGE_INSN: B:89:0x0237->B:69:0x0237 BREAK  A[LOOP:1: B:35:0x013e->B:68:0x022f], SYNTHETIC] */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Map<Integer, Map<String, List<Integer>>> m(@Nullable String data) throws NumberFormatException {
        List listEmptyList;
        String str;
        int i;
        if (data == null) {
            return MapsKt.emptyMap();
        }
        String str2 = y(data).get("seg");
        if (str2 != null) {
            int i2 = 0;
            List<String> listSplit = new Regex(Consistents.CONTACT_DOS).split(str2, 0);
            if (listSplit != null) {
                if (listSplit.isEmpty()) {
                    listEmptyList = CollectionsKt.emptyList();
                    if (listEmptyList != null) {
                    }
                } else {
                    ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                    while (listIterator.hasPrevious()) {
                        if (listIterator.previous().length() != 0) {
                            listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                            break;
                        }
                    }
                    listEmptyList = CollectionsKt.emptyList();
                    if (listEmptyList != null) {
                        if (listEmptyList.isEmpty()) {
                            return MapsKt.emptyMap();
                        }
                        int size = listEmptyList.size();
                        StringBuilder sb = new StringBuilder();
                        sb.append("getSegmentDetails");
                        sb.append(": strArr.size(");
                        sb.append(size);
                        String str3 = ")";
                        sb.append(")");
                        f2b.o("SportChartDataUtils", sb.toString());
                        try {
                            int i3 = Integer.parseInt((String) listEmptyList.get(0));
                            List listSubList = listEmptyList.subList(1, listEmptyList.size());
                            f2b.o("SportChartDataUtils", "getSegmentDetails: interval(" + i3 + "), strArr.size(" + listSubList.size() + ")");
                            int iIndexOf = listSubList.indexOf("segType");
                            if (iIndexOf < 0) {
                                f2b.g("SportChartDataUtils", "getSegmentDetails: lost key:segType! index(" + iIndexOf + ")");
                                return MapsKt.emptyMap();
                            }
                            List listSubList2 = listSubList.subList(0, i3);
                            List listSubList3 = listSubList.subList(i3, listSubList.size());
                            f2b.o("SportChartDataUtils", "getSegmentDetails: strArr.size(" + listSubList3.size() + "),key:" + CollectionsKt.joinToString$default(listSubList2, null, null, null, 0, null, new Function1() { // from class: com.oplus.aiunit.vision.h5k
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SportChartDataUtils.n((String) obj);
                                }
                            }, 31, null));
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            int size2 = listSubList3.size() + (-1);
                            if (i3 <= 0) {
                                throw new IllegalArgumentException("Step must be positive, was: " + i3 + ".");
                            }
                            int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(0, size2, i3);
                            if (progressionLastElement >= 0) {
                                int i4 = 0;
                                while (true) {
                                    int i5 = i4 + i3;
                                    List listSubList4 = listSubList3.subList(i4, i5);
                                    f2b.o("SportChartDataUtils", "getSegmentDetails: groupData.size(" + listSubList4.size() + str3);
                                    try {
                                        int i6 = Integer.parseInt((String) listSubList4.get(iIndexOf));
                                        if (linkedHashMap.get(Integer.valueOf(i6)) == null) {
                                            linkedHashMap.put(Integer.valueOf(i6), new LinkedHashMap());
                                        }
                                        int i7 = i2;
                                        for (Object obj : listSubList2) {
                                            int i8 = i7 + 1;
                                            if (i7 < 0) {
                                                CollectionsKt.throwIndexOverflow();
                                            }
                                            String str4 = (String) obj;
                                            if (i7 != iIndexOf) {
                                                str = str3;
                                                try {
                                                    Object obj2 = linkedHashMap.get(Integer.valueOf(i6));
                                                    Intrinsics.checkNotNull(obj2);
                                                    if (((Map) obj2).get(str4) == null) {
                                                        Object obj3 = linkedHashMap.get(Integer.valueOf(i6));
                                                        Intrinsics.checkNotNull(obj3);
                                                        i = iIndexOf;
                                                        try {
                                                            ((Map) obj3).put(str4, new ArrayList());
                                                        } catch (Exception e) {
                                                            e = e;
                                                            f2b.g("SportChartDataUtils", "subTag: strArr foreach exception:" + e.getMessage());
                                                            if (i4 == progressionLastElement) {
                                                            }
                                                        }
                                                    } else {
                                                        i = iIndexOf;
                                                    }
                                                    Object obj4 = linkedHashMap.get(Integer.valueOf(i6));
                                                    Intrinsics.checkNotNull(obj4);
                                                    Object obj5 = ((Map) obj4).get(str4);
                                                    Intrinsics.checkNotNull(obj5);
                                                    ((List) obj5).add(Integer.valueOf(Integer.parseInt((String) listSubList4.get(i7))));
                                                } catch (Exception e2) {
                                                    e = e2;
                                                    i = iIndexOf;
                                                    f2b.g("SportChartDataUtils", "subTag: strArr foreach exception:" + e.getMessage());
                                                    if (i4 == progressionLastElement) {
                                                    }
                                                }
                                            } else {
                                                str = str3;
                                                i = iIndexOf;
                                            }
                                            str3 = str;
                                            iIndexOf = i;
                                            i7 = i8;
                                        }
                                        str = str3;
                                        i = iIndexOf;
                                    } catch (Exception e3) {
                                        e = e3;
                                        str = str3;
                                    }
                                    if (i4 == progressionLastElement) {
                                        break;
                                    }
                                    str3 = str;
                                    i4 = i5;
                                    iIndexOf = i;
                                    i2 = 0;
                                }
                            }
                            f2b.o("SportChartDataUtils", "getSegmentDetails: map:" + CollectionsKt.joinToString$default(linkedHashMap.entrySet(), null, null, null, 0, null, new Function1() { // from class: com.oplus.aiunit.vision.i5k
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj6) {
                                    return SportChartDataUtils.o((Map.Entry) obj6);
                                }
                            }, 31, null));
                            return linkedHashMap;
                        } catch (Exception e4) {
                            f2b.g("SportChartDataUtils", "getSegmentDetails: interval parse exception:" + e4.getMessage());
                            return MapsKt.emptyMap();
                        }
                    }
                }
            }
        }
        return MapsKt.emptyMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0039 A[PHI: r11
  0x0039: PHI (r11v4 java.lang.String) = (r11v3 java.lang.String), (r11v14 java.lang.String) binds: [B:15:0x0035, B:8:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<SportChartOriginData> q(@Nullable String data, @NotNull String type, @Nullable Map<String, String> dataMap) throws NumberFormatException {
        String str;
        List listEmptyList;
        int i;
        Intrinsics.checkNotNullParameter(type, "type");
        ArrayList arrayList = new ArrayList();
        if (dataMap != null && !dataMap.isEmpty()) {
            str = dataMap.get(type);
            if (str != null) {
            }
            return arrayList;
        }
        if (data != null && data.length() != 0 && (str = y(data).get(type)) != null) {
            List<String> listSplit = new Regex(Consistents.CONTACT_DOS).split(str, 0);
            if (!listSplit.isEmpty()) {
                ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                while (listIterator.hasPrevious()) {
                    if (listIterator.previous().length() != 0) {
                        listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                        break;
                    }
                }
            }
            listEmptyList = CollectionsKt.emptyList();
            if (!listEmptyList.isEmpty()) {
                try {
                    int i2 = Integer.parseInt((String) listEmptyList.get(0));
                    if (i2 > 0 && listEmptyList.size() != (i = i2 + 1)) {
                        for (int i3 = i; i3 <= listEmptyList.size() - i2; i3 += i2) {
                            try {
                                arrayList.add(new SportChartOriginData(Long.parseLong((String) listEmptyList.get(i3)), Float.parseFloat((String) listEmptyList.get(i3 + 1)), 0, 4, null));
                            } catch (Exception e) {
                                f2b.g("SportChartDataUtils", "getSportChartOriginData(for) NumberFormatException:" + e.getMessage() + "; type = " + type);
                            }
                        }
                    }
                } catch (NumberFormatException e2) {
                    f2b.g("SportChartDataUtils", "getSportChartOriginData NumberFormatException:" + e2.getMessage() + "; type = " + type);
                    return arrayList;
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s(@NotNull List<String> list, @Nullable String str, @NotNull Continuation<? super Map<String, ? extends List<SportChartOriginData>>> continuation) throws NumberFormatException {
        SportChartDataUtils$getSportChartOriginDataWithPause$1 sportChartDataUtils$getSportChartOriginDataWithPause$1;
        if (continuation instanceof SportChartDataUtils$getSportChartOriginDataWithPause$1) {
            sportChartDataUtils$getSportChartOriginDataWithPause$1 = (SportChartDataUtils$getSportChartOriginDataWithPause$1) continuation;
            int i = sportChartDataUtils$getSportChartOriginDataWithPause$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                sportChartDataUtils$getSportChartOriginDataWithPause$1.label = i - Integer.MIN_VALUE;
            } else {
                sportChartDataUtils$getSportChartOriginDataWithPause$1 = new SportChartDataUtils$getSportChartOriginDataWithPause$1(this, continuation);
            }
        }
        SportChartDataUtils$getSportChartOriginDataWithPause$1 sportChartDataUtils$getSportChartOriginDataWithPause$12 = sportChartDataUtils$getSportChartOriginDataWithPause$1;
        Object obj = sportChartDataUtils$getSportChartOriginDataWithPause$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = sportChartDataUtils$getSportChartOriginDataWithPause$12.label;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Map map = (Map) sportChartDataUtils$getSportChartOriginDataWithPause$12.L$2;
            ResultKt.throwOnFailure(obj);
            return map;
        }
        ResultKt.throwOnFailure(obj);
        f2b.o("SportChartDataUtils", "getSportChartOriginDataWithPause typeList:" + CollectionsKt.joinToString$default(list, null, null, null, 0, null, null, 63, null));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str != null && str.length() != 0) {
            Map<String, String> mapY = y(str);
            List<SportChartOriginData> listQ = q(str, "state", mapY);
            CoroutineContext coroutineContextB = fw8.a.b("ChartUtils");
            SportChartDataUtils$getSportChartOriginDataWithPause$2 sportChartDataUtils$getSportChartOriginDataWithPause$2 = new SportChartDataUtils$getSportChartOriginDataWithPause$2(mapY, list, str, listQ, linkedHashMap, null);
            sportChartDataUtils$getSportChartOriginDataWithPause$12.L$0 = SpillingKt.nullOutSpilledVariable(list);
            sportChartDataUtils$getSportChartOriginDataWithPause$12.L$1 = SpillingKt.nullOutSpilledVariable(str);
            sportChartDataUtils$getSportChartOriginDataWithPause$12.L$2 = linkedHashMap;
            sportChartDataUtils$getSportChartOriginDataWithPause$12.L$3 = SpillingKt.nullOutSpilledVariable(mapY);
            sportChartDataUtils$getSportChartOriginDataWithPause$12.L$4 = SpillingKt.nullOutSpilledVariable(listQ);
            sportChartDataUtils$getSportChartOriginDataWithPause$12.label = 1;
            if (BuildersKt.withContext(coroutineContextB, sportChartDataUtils$getSportChartOriginDataWithPause$2, sportChartDataUtils$getSportChartOriginDataWithPause$12) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return linkedHashMap;
    }

    @NotNull
    public final List<SportChartOriginData> t(@Nullable String data, @NotNull String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        List<SportChartOriginData> listR = r(this, data, type, null, 4, null);
        List listR2 = r(this, data, "state", null, 4, null);
        int size = listR.size();
        for (int i = 0; i < size; i++) {
            if (i < listR2.size() && ((SportChartOriginData) listR2.get(i)).getData() == 1.0f) {
                listR.get(i).g(1);
            }
        }
        return listR;
    }

    public final float u(long duration) {
        if (duration / 60000.0f < 25.0f) {
            return (float) Math.ceil(r2 / 5);
        }
        return ((float) Math.ceil((r2 / 5) / r3)) * 10;
    }

    public final float v(@NotNull HealthLineChart lineChart, long duration) {
        Intrinsics.checkNotNullParameter(lineChart, "lineChart");
        return (float) (duration / lineChart.getXAxisTimeUnit().getUnit());
    }

    public final int w(int listSize, double groupCount) {
        double dCeil = Math.ceil(listSize / groupCount);
        int iLog = (int) MathKt.log(dCeil, 2.0d);
        while (true) {
            double d = iLog;
            if (Math.pow(2.0d, d) >= dCeil) {
                return (int) Math.pow(2.0d, d);
            }
            iLog++;
        }
    }

    public final Map<String, String> y(String data) {
        try {
            Object objFromJson = new Gson().fromJson(data, new TypeToken<Map<String, ? extends String>>() { // from class: com.heytap.health.sport.SportChartDataUtils$parseData$1
            }.getType());
            Intrinsics.checkNotNull(objFromJson);
            return (Map) objFromJson;
        } catch (Exception e) {
            f2b.g("SportChartDataUtils", "parseData Exception :" + e.getMessage());
            return new HashMap();
        }
    }
}
