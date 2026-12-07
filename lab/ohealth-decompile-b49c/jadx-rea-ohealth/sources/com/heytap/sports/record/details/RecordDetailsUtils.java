package com.heytap.sports.record.details;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.core.widget.charts.HealthLineChart;
import com.heytap.health.core.widget.charts.RecordCombinedLineChart;
import com.heytap.health.core.widget.charts.data.RecordCombinedData;
import com.heytap.health.core.widget.charts.data.RecordMsgData;
import com.heytap.health.core.widget.charts.data.RecordTimeStampedData;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.sport.SportChartDataUtils;
import com.heytap.sports.R$plurals;
import com.heytap.sports.R$string;
import com.heytap.sports.record.details.RecordDetailsUtils;
import com.oplus.aiunit.vision.SportChartOriginData;
import com.oplus.aiunit.vision.d3d;
import com.oplus.aiunit.vision.fwk;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.yyk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/sports/record/details/RecordDetailsUtils;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Companion", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class RecordDetailsUtils {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ6\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0010\u001a\u00020\u000f2\u0016\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0011j\b\u0012\u0004\u0012\u00020\u0006`\u0012H\u0086@¢\u0006\u0004\b\u0016\u0010\u0017J9\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u00142\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00062\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00150\u001b2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b \u0010!J1\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00142\u0006\u0010\u001a\u001a\u00020\u00062\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00150\u001b2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\"\u0010#J;\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00142\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010$\u001a\u00020\u00062\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0\u001b2\u0006\u0010'\u001a\u00020\u001dH\u0002¢\u0006\u0004\b(\u0010!J3\u0010-\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020\u00062\u0006\u0010*\u001a\u00020)2\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060+H\u0002¢\u0006\u0004\b-\u0010.J/\u0010/\u001a\u0004\u0018\u00010\u001f2\u0006\u0010$\u001a\u00020\u00062\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0\u001b2\u0006\u0010'\u001a\u00020\u001dH\u0002¢\u0006\u0004\b/\u00100J;\u00103\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020\u00062\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060+2\u0006\u00101\u001a\u00020\u00042\u0006\u00102\u001a\u00020\u0004H\u0002¢\u0006\u0004\b3\u00104JS\u0010=\u001a\u0004\u0018\u00010\u00152\u0006\u0010$\u001a\u00020\u00062\u0006\u00105\u001a\u00020\u000b2\u0006\u00107\u001a\u0002062\u0006\u00108\u001a\u00020\u00062\f\u0010:\u001a\b\u0012\u0004\u0012\u0002090\u001b2\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040;H\u0002¢\u0006\u0004\b=\u0010>J#\u0010A\u001a\u00020\u0006*\u00020\u00062\u0006\u0010?\u001a\u00020\u00062\u0006\u0010@\u001a\u00020\u0006H\u0002¢\u0006\u0004\bA\u0010BR\u0014\u0010C\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bC\u0010D¨\u0006E"}, d2 = {"Lcom/heytap/sports/record/details/RecordDetailsUtils$Companion;", "", "<init>", "()V", "", "time", "", CmcdData.STREAM_TYPE_LIVE, "(F)Ljava/lang/String;", "Lcom/heytap/health/core/widget/charts/HealthLineChart;", "lineChart", "", "duration", TtmlNode.TAG_P, "(Lcom/heytap/health/core/widget/charts/HealthLineChart;J)F", "Lcom/heytap/databaseengine/model/OneTimeSport;", "oneTimeSport", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "typeList", "", "Lcom/heytap/health/core/widget/charts/data/RecordCombinedData;", "e", "(Lcom/heytap/databaseengine/model/OneTimeSport;Ljava/util/ArrayList;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "sportMode", "defaultType", "", "dataList", "Landroid/content/Context;", "context", "Lcom/heytap/health/core/widget/charts/data/RecordMsgData;", CmcdData.STREAMING_FORMAT_HLS, "(ILjava/lang/String;Ljava/util/List;Landroid/content/Context;)Ljava/util/List;", "f", "(Ljava/lang/String;Ljava/util/List;Landroid/content/Context;)Ljava/util/List;", "type", "Lcom/heytap/health/core/widget/charts/data/RecordTimeStampedData;", "list", "mContext", "k", "Lcom/heytap/sports/record/details/RecordDetailsUtils$a;", "it", "Lkotlin/Pair;", NotificationCompat.CATEGORY_MESSAGE, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;Lcom/heytap/sports/record/details/RecordDetailsUtils$a;Lkotlin/Pair;)Lcom/heytap/health/core/widget/charts/data/RecordMsgData;", "j", "(Ljava/lang/String;Ljava/util/List;Landroid/content/Context;)Lcom/heytap/health/core/widget/charts/data/RecordMsgData;", "x", "y", "g", "(Ljava/lang/String;Lkotlin/Pair;FF)Lcom/heytap/health/core/widget/charts/data/RecordMsgData;", "startTime", "", "useZeroValue", "chartType", "Lcom/oplus/aiunit/vision/q5k;", "originList", "Lkotlin/Function1;", "checkValue", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/String;JZLjava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;)Lcom/heytap/health/core/widget/charts/data/RecordCombinedData;", "oldStr", "newStr", "d", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "TAG", "Ljava/lang/String;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nRecordDetailsUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecordDetailsUtils.kt\ncom/heytap/sports/record/details/RecordDetailsUtils$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1124:1\n1563#2:1125\n1634#2,3:1126\n1869#2,2:1129\n1869#2:1131\n1870#2:1133\n1011#2,2:1134\n1#3:1132\n*S KotlinDebug\n*F\n+ 1 RecordDetailsUtils.kt\ncom/heytap/sports/record/details/RecordDetailsUtils$Companion\n*L\n776#1:1125\n776#1:1126,3\n806#1:1129,2\n838#1:1131\n838#1:1133\n1037#1:1134,2\n*E\n"})
    public static final class Companion {

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 RecordDetailsUtils.kt\ncom/heytap/sports/record/details/RecordDetailsUtils$Companion\n*L\n1#1,328:1\n1038#2:329\n*E\n"})
        public static final class a<T> implements Comparator {
            public final /* synthetic */ ArrayList i;

            public a(ArrayList arrayList) {
                this.i = arrayList;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(this.i.indexOf(((RecordCombinedData) t).getType())), Integer.valueOf(this.i.indexOf(((RecordCombinedData) t2).getType())));
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final int n(int i) {
            return RangesKt.coerceAtLeast(i / 1000, 1);
        }

        public static final float o(float f) {
            if (f == 0.0f) {
                return 0.0f;
            }
            return 3600 / f;
        }

        public final String d(String str, String str2, String str3) {
            return fwk.L() ? StringsKt.replace$default(str, str2, str3, false, 4, (Object) null) : str;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
         */
        /* JADX WARN: Removed duplicated region for block: B:54:0x00e0  */
        /* JADX WARN: Removed duplicated region for block: B:68:0x0154  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object e(@NotNull OneTimeSport oneTimeSport, @NotNull ArrayList<String> arrayList, @NotNull Continuation<? super List<RecordCombinedData>> continuation) throws NumberFormatException {
            RecordDetailsUtils$Companion$buildChartDataList$1 recordDetailsUtils$Companion$buildChartDataList$1;
            OneTimeSport oneTimeSport2;
            List list;
            ArrayList<String> arrayList2;
            List list2;
            if (continuation instanceof RecordDetailsUtils$Companion$buildChartDataList$1) {
                recordDetailsUtils$Companion$buildChartDataList$1 = (RecordDetailsUtils$Companion$buildChartDataList$1) continuation;
                int i = recordDetailsUtils$Companion$buildChartDataList$1.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    recordDetailsUtils$Companion$buildChartDataList$1.label = i - Integer.MIN_VALUE;
                } else {
                    recordDetailsUtils$Companion$buildChartDataList$1 = new RecordDetailsUtils$Companion$buildChartDataList$1(this, continuation);
                }
            }
            Object obj = recordDetailsUtils$Companion$buildChartDataList$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = recordDetailsUtils$Companion$buildChartDataList$1.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                ArrayList arrayList3 = new ArrayList();
                for (String str : arrayList) {
                    int iHashCode = str.hashCode();
                    String str2 = RecordCombinedLineChart.KEY_PACE;
                    switch (iHashCode) {
                        case -2048123946:
                            if (str.equals(RecordCombinedLineChart.KEY_100M_PACE)) {
                                str2 = "pace2";
                                break;
                            } else {
                                str2 = null;
                                break;
                            }
                        case -1759080899:
                            if (str.equals(RecordCombinedLineChart.KEY_CLIMB_SPEED)) {
                                str2 = "climbSpeed";
                                break;
                            }
                            break;
                        case -891986215:
                            str2 = RecordCombinedLineChart.KEY_STRIDE;
                            if (!str.equals(RecordCombinedLineChart.KEY_STRIDE)) {
                            }
                            break;
                        case -70023844:
                            str2 = RecordCombinedLineChart.KEY_STEP_CADENCE;
                            if (!str.equals(RecordCombinedLineChart.KEY_STEP_CADENCE)) {
                            }
                            break;
                        case -4379043:
                            str2 = "elevation";
                            if (!str.equals("elevation")) {
                            }
                            break;
                        case 3432979:
                            if (!str.equals(RecordCombinedLineChart.KEY_PACE)) {
                            }
                            break;
                        case 109641799:
                            if (!str.equals(RecordCombinedLineChart.KEY_SPEED)) {
                            }
                            break;
                        case 200416838:
                            str2 = RecordCombinedLineChart.KEY_HEART_RATE;
                            if (!str.equals(RecordCombinedLineChart.KEY_HEART_RATE)) {
                            }
                            break;
                        case 1130304918:
                            if (!str.equals(RecordCombinedLineChart.KEY_REAL_TIME_SPEED)) {
                            }
                            break;
                        case 1931377695:
                            if (str.equals(RecordCombinedLineChart.KEY_STROKE_FREQ)) {
                                str2 = "strokeFreq";
                                break;
                            }
                            break;
                    }
                    if (str2 != null) {
                        arrayList3.add(str2);
                    }
                }
                SportChartDataUtils sportChartDataUtils = SportChartDataUtils.a;
                String data = oneTimeSport.getData();
                recordDetailsUtils$Companion$buildChartDataList$1.L$0 = oneTimeSport;
                recordDetailsUtils$Companion$buildChartDataList$1.L$1 = arrayList;
                recordDetailsUtils$Companion$buildChartDataList$1.L$2 = SpillingKt.nullOutSpilledVariable(arrayList3);
                recordDetailsUtils$Companion$buildChartDataList$1.label = 1;
                Object objS = sportChartDataUtils.s(arrayList3, data, recordDetailsUtils$Companion$buildChartDataList$1);
                if (objS != coroutine_suspended) {
                    oneTimeSport2 = oneTimeSport;
                    list = arrayList3;
                    obj = objS;
                }
                return coroutine_suspended;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list2 = (List) recordDetailsUtils$Companion$buildChartDataList$1.L$4;
                arrayList2 = (ArrayList) recordDetailsUtils$Companion$buildChartDataList$1.L$1;
                ResultKt.throwOnFailure(obj);
                if (list2.size() > 1) {
                    CollectionsKt.sortWith(list2, new a(arrayList2));
                }
                return list2;
            }
            list = (List) recordDetailsUtils$Companion$buildChartDataList$1.L$2;
            arrayList = (ArrayList) recordDetailsUtils$Companion$buildChartDataList$1.L$1;
            OneTimeSport oneTimeSport3 = (OneTimeSport) recordDetailsUtils$Companion$buildChartDataList$1.L$0;
            ResultKt.throwOnFailure(obj);
            oneTimeSport2 = oneTimeSport3;
            ArrayList<String> arrayList4 = arrayList;
            Map map = (Map) obj;
            ArrayList arrayList5 = new ArrayList();
            SportMetaData sportMetaData = (SportMetaData) nk8.a(oneTimeSport2.getMetaData(), SportMetaData.class);
            CoroutineDispatcher io2 = Dispatchers.getIO();
            RecordDetailsUtils$Companion$buildChartDataList$3 recordDetailsUtils$Companion$buildChartDataList$3 = new RecordDetailsUtils$Companion$buildChartDataList$3(arrayList4, sportMetaData, oneTimeSport2, map, arrayList5, null);
            recordDetailsUtils$Companion$buildChartDataList$1.L$0 = SpillingKt.nullOutSpilledVariable(oneTimeSport2);
            recordDetailsUtils$Companion$buildChartDataList$1.L$1 = arrayList4;
            recordDetailsUtils$Companion$buildChartDataList$1.L$2 = SpillingKt.nullOutSpilledVariable(list);
            recordDetailsUtils$Companion$buildChartDataList$1.L$3 = SpillingKt.nullOutSpilledVariable(map);
            recordDetailsUtils$Companion$buildChartDataList$1.L$4 = arrayList5;
            recordDetailsUtils$Companion$buildChartDataList$1.L$5 = SpillingKt.nullOutSpilledVariable(sportMetaData);
            recordDetailsUtils$Companion$buildChartDataList$1.label = 2;
            if (BuildersKt.withContext(io2, recordDetailsUtils$Companion$buildChartDataList$3, recordDetailsUtils$Companion$buildChartDataList$1) != coroutine_suspended) {
                arrayList2 = arrayList4;
                list2 = arrayList5;
                if (list2.size() > 1) {
                }
                return list2;
            }
            return coroutine_suspended;
        }

        @NotNull
        public final List<RecordMsgData> f(@NotNull String defaultType, @NotNull List<RecordCombinedData> dataList, @NotNull Context context) {
            RecordMsgData recordMsgDataJ;
            Intrinsics.checkNotNullParameter(defaultType, "defaultType");
            Intrinsics.checkNotNullParameter(dataList, "dataList");
            Intrinsics.checkNotNullParameter(context, "context");
            ArrayList arrayList = new ArrayList();
            int size = dataList.size();
            for (int i = 0; i < size; i++) {
                List<RecordTimeStampedData> timeStampedDataList = dataList.get(i).getTimeStampedDataList();
                if (!timeStampedDataList.isEmpty() && (recordMsgDataJ = j(dataList.get(i).getType(), timeStampedDataList, context)) != null) {
                    if (Intrinsics.areEqual(dataList.get(i).getType(), defaultType)) {
                        arrayList.add(0, recordMsgDataJ);
                    } else {
                        arrayList.add(recordMsgDataJ);
                    }
                }
            }
            return arrayList;
        }

        public final RecordMsgData g(String type, Pair<String, String> msg, float x, float y) {
            return new RecordMsgData(type, msg, false, false, true, x, y, x, y, 12, null);
        }

        @NotNull
        public final List<RecordMsgData> h(int sportMode, @NotNull String defaultType, @NotNull List<RecordCombinedData> dataList, @NotNull Context context) {
            Intrinsics.checkNotNullParameter(defaultType, "defaultType");
            Intrinsics.checkNotNullParameter(dataList, "dataList");
            Intrinsics.checkNotNullParameter(context, "context");
            ArrayList arrayList = new ArrayList();
            int size = dataList.size();
            for (int i = 0; i < size; i++) {
                List<RecordTimeStampedData> timeStampedDataList = dataList.get(i).getTimeStampedDataList();
                if (!timeStampedDataList.isEmpty()) {
                    if (Intrinsics.areEqual(dataList.get(i).getType(), defaultType)) {
                        arrayList.addAll(0, k(sportMode, dataList.get(i).getType(), timeStampedDataList, context));
                    } else {
                        arrayList.addAll(k(sportMode, dataList.get(i).getType(), timeStampedDataList, context));
                    }
                }
            }
            return arrayList;
        }

        public final RecordMsgData i(String type, SurgeDataBean it, Pair<String, String> msg) {
            return new RecordMsgData(type, msg, false, false, false, it.getStartTime(), it.getStartValue(), it.getEndTime(), it.getEndValue(), 12, null);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x0182, code lost:
        
            if (r17.equals(com.heytap.health.core.widget.charts.RecordCombinedLineChart.KEY_PACE) == false) goto L54;
         */
        /* JADX WARN: Code restructure failed: missing block: B:53:0x02a5, code lost:
        
            if (r17.equals(com.heytap.health.core.widget.charts.RecordCombinedLineChart.KEY_100M_PACE) == false) goto L54;
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x02c8, code lost:
        
            return g(r17, kotlin.TuplesKt.to(r19.getString(com.heytap.sports.R$string.sports_pace_Label), r19.getString(com.heytap.sports.R$string.sports_pace_maxvalue, r2, com.oplus.aiunit.vision.yyk.p((long) ((-1) * r6)))), r7, r6);
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final RecordMsgData j(String type, List<RecordTimeStampedData> list, Context mContext) throws Resources.NotFoundException {
            if (list.isEmpty()) {
                return null;
            }
            fwk.L();
            float y = list.get(0).getY();
            float x = list.get(0).getX();
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (list.get(i).getY() > y) {
                    y = list.get(i).getY();
                    x = list.get(i).getX();
                }
            }
            String strL = l(x);
            switch (type.hashCode()) {
                case -2048123946:
                    break;
                case -891986215:
                    if (type.equals(RecordCombinedLineChart.KEY_STRIDE)) {
                        String string = mContext.getString(R$string.sports_detail_elevation_chart_Y_description);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        String str = " " + StringsKt.trim((CharSequence) string).toString();
                        String quantityString = mContext.getResources().getQuantityString(R$plurals.sports_detail_elevation_chart_Y_description_foot, 0);
                        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
                        String str2 = " " + StringsKt.trim((CharSequence) quantityString).toString();
                        String string2 = mContext.getString(R$string.sports_stride_Label);
                        String string3 = mContext.getString(R$string.sports_stride_maxvalue, strL, d3d.a(2, fwk.g(y / 100.0d)));
                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                        return g(type, TuplesKt.to(string2, d(string3, str, str2)), x, y);
                    }
                    return null;
                case -70023844:
                    if (type.equals(RecordCombinedLineChart.KEY_STEP_CADENCE)) {
                        return g(type, TuplesKt.to(mContext.getString(R$string.sports_frequency_Label), mContext.getString(R$string.sports_frequency_maxvalue, strL, String.valueOf((int) y))), x, y);
                    }
                    return null;
                case -4379043:
                    if (type.equals("elevation")) {
                        String string4 = mContext.getString(R$string.sports_detail_elevation_chart_Y_description);
                        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                        String str3 = " " + StringsKt.trim((CharSequence) string4).toString();
                        String quantityString2 = mContext.getResources().getQuantityString(R$plurals.sports_detail_elevation_chart_Y_description_foot, 0);
                        Intrinsics.checkNotNullExpressionValue(quantityString2, "getQuantityString(...)");
                        String str4 = " " + StringsKt.trim((CharSequence) quantityString2).toString();
                        String string5 = mContext.getString(R$string.sports_elevation_Label);
                        String string6 = mContext.getString(R$string.sports_elevation_maxvalue, strL, String.valueOf(fwk.h((int) y)));
                        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                        return g(type, TuplesKt.to(string5, d(string6, str3, str4)), x, y);
                    }
                    return null;
                case 3432979:
                    break;
                case 109641799:
                    if (type.equals(RecordCombinedLineChart.KEY_SPEED)) {
                        String string7 = mContext.getString(R$string.sports_speed_Label);
                        int i2 = R$string.sports_speed_maxvalue;
                        String str5 = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(y)}, 1));
                        Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
                        return g(type, TuplesKt.to(string7, mContext.getString(i2, strL, str5)), x, y);
                    }
                    return null;
                case 200416838:
                    if (type.equals(RecordCombinedLineChart.KEY_HEART_RATE)) {
                        return g(type, TuplesKt.to(mContext.getString(R$string.sports_heartrate_Label), mContext.getString(R$string.sports_heartrate_maxvalue, strL, String.valueOf((int) y))), x, y);
                    }
                    return null;
                case 1130304918:
                    if (type.equals(RecordCombinedLineChart.KEY_REAL_TIME_SPEED)) {
                        String string8 = mContext.getString(R$string.sports_health_record_speed_unit);
                        Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                        String str6 = " " + StringsKt.trim((CharSequence) string8).toString();
                        String quantityString3 = mContext.getResources().getQuantityString(R$plurals.sports_health_record_speed_mile_unit, 0);
                        Intrinsics.checkNotNullExpressionValue(quantityString3, "getQuantityString(...)");
                        String str7 = " " + StringsKt.trim((CharSequence) quantityString3).toString();
                        String string9 = mContext.getString(R$string.sports_speed_Label);
                        int i3 = R$string.sports_real_time_speed_maxvalue;
                        String str8 = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(fwk.m(y))}, 1));
                        Intrinsics.checkNotNullExpressionValue(str8, "format(...)");
                        String string10 = mContext.getString(i3, strL, str8);
                        Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
                        return g(type, TuplesKt.to(string9, d(string10, str6, str7)), x, y);
                    }
                    return null;
                case 1931377695:
                    if (type.equals(RecordCombinedLineChart.KEY_STROKE_FREQ)) {
                        return g(type, TuplesKt.to(mContext.getString(R$string.sports_stroke_freq_Label), mContext.getString(R$string.sports_stroke_freq_maxvalue, strL, String.valueOf((int) y))), x, y);
                    }
                    return null;
                default:
                    return null;
            }
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Removed duplicated region for block: B:208:0x07a6  */
        /* JADX WARN: Removed duplicated region for block: B:217:0x0821  */
        /* JADX WARN: Removed duplicated region for block: B:96:0x019e  */
        /* JADX WARN: Removed duplicated region for block: B:98:0x01c3  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final List<RecordMsgData> k(int sportMode, String type, List<RecordTimeStampedData> list, Context mContext) throws Resources.NotFoundException {
            ArrayList arrayList;
            int i;
            int i2;
            String strL;
            String strL2;
            String str;
            String str2;
            Context context;
            SurgeDataBean surgeDataBean;
            String str3;
            ArrayList arrayList2;
            String str4;
            SurgeDataBean surgeDataBean2;
            String str5;
            double d;
            SurgeDataBean surgeDataBean3;
            String strG;
            String strG2;
            String strG3;
            String strG4;
            SurgeDataBean surgeDataBean4;
            String str6;
            String str7;
            Context context2;
            ArrayList arrayList3;
            ArrayList arrayList4;
            float y;
            ArrayList arrayList5;
            ArrayList arrayList6 = new ArrayList();
            ArrayList arrayList7 = new ArrayList();
            ArrayList arrayList8 = new ArrayList();
            if (!list.isEmpty()) {
                fwk.L();
                int size = list.size();
                int i3 = 0;
                int i4 = 0;
                while (true) {
                    int i5 = i4;
                    arrayList = arrayList8;
                    if (i3 < size) {
                        long timestamp = list.get(i3).getTimestamp() + 60000;
                        int size2 = list.size();
                        int i6 = size;
                        int i7 = i5;
                        while (true) {
                            if (i7 >= size2) {
                                i7 = i5;
                            } else if (timestamp != list.get(i7).getTimestamp()) {
                                if (timestamp < list.get(i7).getTimestamp()) {
                                    i7--;
                                } else {
                                    i7++;
                                }
                            }
                        }
                        if (i7 != 0) {
                            if (Intrinsics.areEqual(type, RecordCombinedLineChart.KEY_PACE)) {
                                arrayList4 = arrayList6;
                                y = list.get(i3).getY() * (-1);
                            } else {
                                arrayList4 = arrayList6;
                                y = list.get(i3).getY();
                            }
                            float f = y;
                            float y2 = Intrinsics.areEqual(type, RecordCombinedLineChart.KEY_PACE) ? list.get(i7).getY() * (-1) : list.get(i7).getY();
                            float x = (f > y2 ? f - y2 : y2 - f) / ((list.get(i7).getX() - list.get(i3).getX()) / 1000);
                            switch (type.hashCode()) {
                                case -2048123946:
                                    if (type.equals(RecordCombinedLineChart.KEY_100M_PACE) && x >= 0.2d) {
                                        if (f > y2) {
                                            arrayList7.add(new SurgeDataBean(list.get(i3).getX(), f, list.get(i7).getX(), y2, f - y2));
                                            arrayList5 = arrayList4;
                                            break;
                                        } else {
                                            arrayList5 = arrayList4;
                                            arrayList5.add(new SurgeDataBean(list.get(i3).getX(), f, list.get(i7).getX(), y2, y2 - f));
                                            break;
                                        }
                                    } else {
                                        arrayList5 = arrayList4;
                                    }
                                    break;
                                case -1759080899:
                                    if (type.equals(RecordCombinedLineChart.KEY_CLIMB_SPEED) && x >= 0.1d) {
                                    }
                                    break;
                                case -891986215:
                                    if (type.equals(RecordCombinedLineChart.KEY_STRIDE) && x >= 0.002d) {
                                    }
                                    break;
                                case -70023844:
                                    if (type.equals(RecordCombinedLineChart.KEY_STEP_CADENCE) && x >= 0.2d) {
                                    }
                                    break;
                                case -4379043:
                                    if (type.equals("elevation") && x >= 0.1d) {
                                    }
                                    break;
                                case 3432979:
                                    if (type.equals(RecordCombinedLineChart.KEY_PACE) && x >= 0.2d) {
                                    }
                                    break;
                                case 109641799:
                                    if (type.equals(RecordCombinedLineChart.KEY_SPEED) && x >= 0.2d) {
                                    }
                                    break;
                                case 200416838:
                                    if (type.equals(RecordCombinedLineChart.KEY_HEART_RATE) && x >= 0.2d) {
                                    }
                                    break;
                                case 1130304918:
                                    if (type.equals(RecordCombinedLineChart.KEY_REAL_TIME_SPEED) && x >= 0.05d) {
                                    }
                                    break;
                                case 1931377695:
                                    if (type.equals(RecordCombinedLineChart.KEY_STROKE_FREQ) && x >= 0.2d) {
                                    }
                                    break;
                            }
                            i3++;
                            arrayList6 = arrayList5;
                            i4 = i7;
                            arrayList8 = arrayList;
                            size = i6;
                        }
                    } else {
                        ArrayList arrayList9 = arrayList6;
                        if (arrayList9.isEmpty()) {
                            i = -1;
                        } else {
                            double diffValue = ((SurgeDataBean) arrayList9.get(0)).getDiffValue();
                            int size3 = arrayList9.size();
                            i = 0;
                            for (int i8 = 0; i8 < size3; i8++) {
                                double diffValue2 = ((SurgeDataBean) arrayList9.get(i8)).getDiffValue();
                                if (diffValue2 > diffValue) {
                                    i = i8;
                                    diffValue = diffValue2;
                                }
                            }
                        }
                        if (arrayList7.isEmpty()) {
                            i2 = -1;
                        } else {
                            double diffValue3 = ((SurgeDataBean) arrayList7.get(0)).getDiffValue();
                            int size4 = arrayList7.size();
                            i2 = 0;
                            for (int i9 = 0; i9 < size4; i9++) {
                                double diffValue4 = ((SurgeDataBean) arrayList7.get(i9)).getDiffValue();
                                if (diffValue4 > diffValue3) {
                                    i2 = i9;
                                    diffValue3 = diffValue4;
                                }
                            }
                        }
                        SurgeDataBean surgeDataBean5 = i2 != -1 ? (SurgeDataBean) arrayList7.get(i2) : null;
                        if (surgeDataBean5 != null) {
                            Companion companion = RecordDetailsUtils.INSTANCE;
                            strL2 = companion.l(surgeDataBean5.getStartTime());
                            strL = companion.l(surgeDataBean5.getEndTime());
                            Unit unit = Unit.INSTANCE;
                        } else {
                            strL = null;
                            strL2 = null;
                        }
                        SurgeDataBean surgeDataBean6 = i != -1 ? (SurgeDataBean) arrayList9.get(i) : null;
                        if (surgeDataBean6 != null) {
                            Companion companion2 = RecordDetailsUtils.INSTANCE;
                            String strL3 = companion2.l(surgeDataBean6.getStartTime());
                            String strL4 = companion2.l(surgeDataBean6.getEndTime());
                            Unit unit2 = Unit.INSTANCE;
                            str2 = strL4;
                            str = strL3;
                        } else {
                            str = null;
                            str2 = null;
                        }
                        switch (type.hashCode()) {
                            case -2048123946:
                                context = mContext;
                                surgeDataBean = surgeDataBean6;
                                str3 = str2;
                                arrayList2 = arrayList;
                                str4 = str;
                                if (!type.equals(RecordCombinedLineChart.KEY_100M_PACE)) {
                                    return arrayList2;
                                }
                                if (surgeDataBean5 != null) {
                                    if (sportMode == 7) {
                                        strG3 = yyk.g((int) surgeDataBean5.getStartValue());
                                        Intrinsics.checkNotNullExpressionValue(strG3, "formatSwimPace(...)");
                                        strG4 = yyk.g((int) surgeDataBean5.getEndValue());
                                        Intrinsics.checkNotNullExpressionValue(strG4, "formatSwimPace(...)");
                                        Unit unit3 = Unit.INSTANCE;
                                    } else if (sportMode != 809) {
                                        strG3 = yyk.g((int) surgeDataBean5.getStartValue());
                                        Intrinsics.checkNotNullExpressionValue(strG3, "formatSwimPace(...)");
                                        strG4 = yyk.g((int) surgeDataBean5.getEndValue());
                                        Intrinsics.checkNotNullExpressionValue(strG4, "formatSwimPace(...)");
                                        Unit unit4 = Unit.INSTANCE;
                                    } else {
                                        float f2 = 10;
                                        strG3 = yyk.g((int) (surgeDataBean5.getStartValue() * f2));
                                        Intrinsics.checkNotNullExpressionValue(strG3, "formatSwimPace(...)");
                                        strG4 = yyk.g((int) (surgeDataBean5.getEndValue() * f2));
                                        Intrinsics.checkNotNullExpressionValue(strG4, "formatSwimPace(...)");
                                        Unit unit5 = Unit.INSTANCE;
                                    }
                                    arrayList2.add(RecordDetailsUtils.INSTANCE.i(type, surgeDataBean5, TuplesKt.to(context.getString(R$string.sports_pace_Label), context.getString(R$string.sports_pace_surge_up, strL2, strL, strG3, strG4))));
                                }
                                if (surgeDataBean != null) {
                                    if (sportMode == 7) {
                                        strG = yyk.g((int) surgeDataBean.getStartValue());
                                        Intrinsics.checkNotNullExpressionValue(strG, "formatSwimPace(...)");
                                        strG2 = yyk.g((int) surgeDataBean.getEndValue());
                                        Intrinsics.checkNotNullExpressionValue(strG2, "formatSwimPace(...)");
                                        Unit unit6 = Unit.INSTANCE;
                                    } else if (sportMode != 809) {
                                        strG = yyk.g((int) surgeDataBean.getStartValue());
                                        Intrinsics.checkNotNullExpressionValue(strG, "formatSwimPace(...)");
                                        strG2 = yyk.g((int) surgeDataBean.getEndValue());
                                        Intrinsics.checkNotNullExpressionValue(strG2, "formatSwimPace(...)");
                                        Unit unit7 = Unit.INSTANCE;
                                    } else {
                                        float f3 = 10;
                                        strG = yyk.g((int) (surgeDataBean.getStartValue() * f3));
                                        Intrinsics.checkNotNullExpressionValue(strG, "formatSwimPace(...)");
                                        strG2 = yyk.g((int) (surgeDataBean.getEndValue() * f3));
                                        Intrinsics.checkNotNullExpressionValue(strG2, "formatSwimPace(...)");
                                        Unit unit8 = Unit.INSTANCE;
                                    }
                                    arrayList2.add(RecordDetailsUtils.INSTANCE.i(type, surgeDataBean, TuplesKt.to(context.getString(R$string.sports_pace_Label), context.getString(R$string.sports_pace_surge_down, str4, str3, strG, strG2))));
                                }
                                return arrayList2;
                            case -891986215:
                                SurgeDataBean surgeDataBean7 = surgeDataBean6;
                                String str8 = str2;
                                String str9 = str;
                                if (!type.equals(RecordCombinedLineChart.KEY_STRIDE)) {
                                    return arrayList;
                                }
                                String string = mContext.getString(R$string.sports_detail_elevation_chart_Y_description);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                String str10 = " " + StringsKt.trim((CharSequence) string).toString();
                                String quantityString = mContext.getResources().getQuantityString(R$plurals.sports_detail_elevation_chart_Y_description_foot, 0);
                                Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
                                String str11 = " " + StringsKt.trim((CharSequence) quantityString).toString();
                                if (surgeDataBean5 != null) {
                                    Companion companion3 = RecordDetailsUtils.INSTANCE;
                                    d = 100.0d;
                                    String string2 = mContext.getString(R$string.sports_stride_Label);
                                    surgeDataBean2 = surgeDataBean7;
                                    str5 = str9;
                                    String string3 = mContext.getString(R$string.sports_stride_surge_down, strL2, strL, d3d.a(2, fwk.g(surgeDataBean5.getStartValue() / 100.0d)), d3d.a(2, fwk.g(surgeDataBean5.getEndValue() / 100.0d)));
                                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                                    arrayList.add(companion3.i(type, surgeDataBean5, TuplesKt.to(string2, companion3.d(string3, str10, str11))));
                                } else {
                                    surgeDataBean2 = surgeDataBean7;
                                    str5 = str9;
                                    d = 100.0d;
                                }
                                if (surgeDataBean2 != null) {
                                    Companion companion4 = RecordDetailsUtils.INSTANCE;
                                    String string4 = mContext.getString(R$string.sports_stride_Label);
                                    String string5 = mContext.getString(R$string.sports_stride_surge_up, str5, str8, d3d.a(2, fwk.g(surgeDataBean2.getStartValue() / d)), d3d.a(2, fwk.g(surgeDataBean2.getEndValue() / d)));
                                    Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                                    arrayList.add(companion4.i(type, surgeDataBean2, TuplesKt.to(string4, companion4.d(string5, str10, str11))));
                                }
                                return arrayList;
                            case -70023844:
                                SurgeDataBean surgeDataBean8 = surgeDataBean6;
                                String str12 = str2;
                                String str13 = str;
                                if (!type.equals(RecordCombinedLineChart.KEY_STEP_CADENCE)) {
                                    return arrayList;
                                }
                                if (surgeDataBean5 != null) {
                                    arrayList.add(RecordDetailsUtils.INSTANCE.i(type, surgeDataBean5, TuplesKt.to(mContext.getString(R$string.sports_frequency_Label), mContext.getString(R$string.sports_frequency_surge_down, strL2, strL, String.valueOf((int) surgeDataBean5.getStartValue()), String.valueOf((int) surgeDataBean5.getEndValue())))));
                                }
                                if (surgeDataBean8 != null) {
                                    arrayList.add(RecordDetailsUtils.INSTANCE.i(type, surgeDataBean8, TuplesKt.to(mContext.getString(R$string.sports_frequency_Label), mContext.getString(R$string.sports_frequency_surge_up, str13, str12, String.valueOf((int) surgeDataBean8.getStartValue()), String.valueOf((int) surgeDataBean8.getEndValue())))));
                                }
                                return arrayList;
                            case -4379043:
                                String str14 = str2;
                                String str15 = str;
                                if (!type.equals("elevation")) {
                                    return arrayList;
                                }
                                String string6 = mContext.getString(R$string.sports_detail_elevation_chart_Y_description);
                                Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                                String str16 = " " + StringsKt.trim((CharSequence) string6).toString();
                                String quantityString2 = mContext.getResources().getQuantityString(R$plurals.sports_detail_elevation_chart_Y_description_foot, 0);
                                Intrinsics.checkNotNullExpressionValue(quantityString2, "getQuantityString(...)");
                                String str17 = " " + StringsKt.trim((CharSequence) quantityString2).toString();
                                if (surgeDataBean5 != null) {
                                    Companion companion5 = RecordDetailsUtils.INSTANCE;
                                    String string7 = mContext.getString(R$string.sports_elevation_Label);
                                    surgeDataBean3 = surgeDataBean6;
                                    String string8 = mContext.getString(R$string.sports_elevation_surge_down, strL2, strL, String.valueOf(fwk.h((int) surgeDataBean5.getStartValue())), String.valueOf(fwk.h((int) surgeDataBean5.getEndValue())));
                                    Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                                    arrayList.add(companion5.i(type, surgeDataBean5, TuplesKt.to(string7, companion5.d(string8, str16, str17))));
                                } else {
                                    surgeDataBean3 = surgeDataBean6;
                                }
                                if (surgeDataBean3 != null) {
                                    Companion companion6 = RecordDetailsUtils.INSTANCE;
                                    String string9 = mContext.getString(R$string.sports_elevation_Label);
                                    String string10 = mContext.getString(R$string.sports_elevation_surge_up, str15, str14, String.valueOf(fwk.h((int) surgeDataBean3.getStartValue())), String.valueOf(fwk.h((int) surgeDataBean3.getEndValue())));
                                    Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
                                    arrayList.add(companion6.i(type, surgeDataBean3, TuplesKt.to(string9, companion6.d(string10, str16, str17))));
                                }
                                return arrayList;
                            case 3432979:
                                str3 = str2;
                                arrayList2 = arrayList;
                                str4 = str;
                                if (!type.equals(RecordCombinedLineChart.KEY_PACE)) {
                                    return arrayList2;
                                }
                                context = mContext;
                                surgeDataBean = surgeDataBean6;
                                if (surgeDataBean5 != null) {
                                }
                                if (surgeDataBean != null) {
                                }
                                return arrayList2;
                            case 109641799:
                                String str18 = str2;
                                arrayList8 = arrayList;
                                String str19 = str;
                                if (type.equals(RecordCombinedLineChart.KEY_SPEED)) {
                                    if (surgeDataBean5 != null) {
                                        arrayList8.add(RecordDetailsUtils.INSTANCE.i(type, surgeDataBean5, TuplesKt.to(mContext.getString(R$string.sports_speed_Label), mContext.getString(R$string.sports_realtime_speed_surge_down, strL2, strL, String.valueOf((int) surgeDataBean5.getStartValue()), String.valueOf((int) surgeDataBean5.getEndValue())))));
                                    }
                                    if (surgeDataBean6 != null) {
                                        arrayList8.add(RecordDetailsUtils.INSTANCE.i(type, surgeDataBean6, TuplesKt.to(mContext.getString(R$string.sports_speed_Label), mContext.getString(R$string.sports_realtime_speed_surge_up, str19, str18, String.valueOf((int) surgeDataBean6.getStartValue()), String.valueOf((int) surgeDataBean6.getEndValue())))));
                                    }
                                    return arrayList8;
                                }
                                break;
                            case 200416838:
                                String str20 = str2;
                                arrayList8 = arrayList;
                                String str21 = str;
                                if (type.equals(RecordCombinedLineChart.KEY_HEART_RATE)) {
                                    if (surgeDataBean5 != null) {
                                        arrayList8.add(RecordDetailsUtils.INSTANCE.i(type, surgeDataBean5, TuplesKt.to(mContext.getString(R$string.sports_heartrate_Label), mContext.getString(R$string.sports_heartrate_surge_down, strL2, strL, String.valueOf((int) surgeDataBean5.getStartValue()), String.valueOf((int) surgeDataBean5.getEndValue())))));
                                    }
                                    if (surgeDataBean6 != null) {
                                        arrayList8.add(RecordDetailsUtils.INSTANCE.i(type, surgeDataBean6, TuplesKt.to(mContext.getString(R$string.sports_heartrate_Label), mContext.getString(R$string.sports_heartrate_surge_up, str21, str20, String.valueOf((int) surgeDataBean6.getStartValue()), String.valueOf((int) surgeDataBean6.getEndValue())))));
                                    }
                                    return arrayList8;
                                }
                                break;
                            case 1130304918:
                                arrayList8 = arrayList;
                                if (type.equals(RecordCombinedLineChart.KEY_REAL_TIME_SPEED)) {
                                    String string11 = mContext.getString(R$string.sports_health_record_speed_unit);
                                    Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
                                    String str22 = " " + StringsKt.trim((CharSequence) string11).toString();
                                    String quantityString3 = mContext.getResources().getQuantityString(R$plurals.sports_health_record_speed_mile_unit, 0);
                                    Intrinsics.checkNotNullExpressionValue(quantityString3, "getQuantityString(...)");
                                    String str23 = " " + StringsKt.trim((CharSequence) quantityString3).toString();
                                    if (surgeDataBean5 != null) {
                                        Companion companion7 = RecordDetailsUtils.INSTANCE;
                                        String string12 = mContext.getString(R$string.sports_speed_Label);
                                        surgeDataBean4 = surgeDataBean6;
                                        int i10 = R$string.sports_speed_surge_down;
                                        str6 = str;
                                        String str24 = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(fwk.m(surgeDataBean5.getStartValue()))}, 1));
                                        Intrinsics.checkNotNullExpressionValue(str24, "format(...)");
                                        str7 = str2;
                                        String str25 = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(fwk.m(surgeDataBean5.getEndValue()))}, 1));
                                        Intrinsics.checkNotNullExpressionValue(str25, "format(...)");
                                        String string13 = mContext.getString(i10, strL2, strL, str24, str25);
                                        Intrinsics.checkNotNullExpressionValue(string13, "getString(...)");
                                        arrayList8 = arrayList8;
                                        arrayList8.add(companion7.i(type, surgeDataBean5, TuplesKt.to(string12, companion7.d(string13, str22, str23))));
                                    } else {
                                        surgeDataBean4 = surgeDataBean6;
                                        str6 = str;
                                        str7 = str2;
                                    }
                                    if (surgeDataBean4 != null) {
                                        Companion companion8 = RecordDetailsUtils.INSTANCE;
                                        String string14 = mContext.getString(R$string.sports_speed_Label);
                                        int i11 = R$string.sports_speed_surge_up;
                                        String str26 = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(fwk.m(surgeDataBean4.getStartValue()))}, 1));
                                        Intrinsics.checkNotNullExpressionValue(str26, "format(...)");
                                        String str27 = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(fwk.m(surgeDataBean4.getEndValue()))}, 1));
                                        Intrinsics.checkNotNullExpressionValue(str27, "format(...)");
                                        String string15 = mContext.getString(i11, str6, str7, str26, str27);
                                        Intrinsics.checkNotNullExpressionValue(string15, "getString(...)");
                                        arrayList8.add(companion8.i(type, surgeDataBean4, TuplesKt.to(string14, companion8.d(string15, str22, str23))));
                                    }
                                    return arrayList8;
                                }
                                break;
                            case 1931377695:
                                if (type.equals(RecordCombinedLineChart.KEY_STROKE_FREQ)) {
                                    if (surgeDataBean5 != null) {
                                        context2 = mContext;
                                        arrayList3 = arrayList;
                                        arrayList3.add(RecordDetailsUtils.INSTANCE.i(type, surgeDataBean5, TuplesKt.to(context2.getString(R$string.sports_stroke_freq_Label), context2.getString(R$string.sports_stroke_freq_surge_down, strL2, strL, String.valueOf((int) surgeDataBean5.getStartValue()), String.valueOf((int) surgeDataBean5.getEndValue())))));
                                    } else {
                                        context2 = mContext;
                                        arrayList3 = arrayList;
                                    }
                                    if (surgeDataBean6 != null) {
                                        arrayList3.add(RecordDetailsUtils.INSTANCE.i(type, surgeDataBean6, TuplesKt.to(context2.getString(R$string.sports_stroke_freq_Label), context2.getString(R$string.sports_stroke_freq_surge_up, str, str2, String.valueOf((int) surgeDataBean6.getStartValue()), String.valueOf((int) surgeDataBean6.getEndValue())))));
                                    }
                                    return arrayList3;
                                }
                            default:
                                return arrayList;
                        }
                    }
                }
                return arrayList;
            }
            return arrayList8;
        }

        @NotNull
        public final String l(float time) {
            if (time < 3600000.0f) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                float f = 60000L;
                String str = String.format(Locale.getDefault(), "%02d:%02d:%02d", Arrays.copyOf(new Object[]{0, Integer.valueOf((int) (time / f)), Integer.valueOf((int) ((time % f) / 1000))}, 3));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                return str;
            }
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            float f2 = 3600000L;
            float f3 = 60000L;
            String str2 = String.format(Locale.getDefault(), "%02d:%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf((int) (time / f2)), Integer.valueOf((int) ((time % f2) / f3)), Integer.valueOf((int) ((time % f3) / 1000))}, 3));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            return str2;
        }

        public final RecordCombinedData m(String type, long startTime, boolean useZeroValue, String chartType, List<SportChartOriginData> originList, Function1<? super Float, Float> checkValue) {
            List<RecordTimeStampedData> mutableList;
            int i = 0;
            Float fValueOf = null;
            List<TimeStampedData> listF = SportChartDataUtils.a.f(startTime, useZeroValue, useZeroValue && Intrinsics.areEqual(type, "elevation"), originList, new Function1() { // from class: com.oplus.aiunit.vision.wig
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Integer.valueOf(RecordDetailsUtils.Companion.n(((Integer) obj).intValue()));
                }
            }, false, (Intrinsics.areEqual(type, RecordCombinedLineChart.KEY_PACE) && Intrinsics.areEqual(chartType, RecordCombinedLineChart.KEY_REAL_TIME_SPEED)) ? new Function1() { // from class: com.oplus.aiunit.vision.xig
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Float.valueOf(RecordDetailsUtils.Companion.o(((Float) obj).floatValue()));
                }
            } : null);
            if (listF == null) {
                return null;
            }
            List<TimeStampedData> list = listF;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (TimeStampedData timeStampedData : list) {
                arrayList.add(new RecordTimeStampedData(timeStampedData.getTimestamp(), checkValue.invoke(Float.valueOf(timeStampedData.getY())).floatValue(), timeStampedData.getTimestamp() + startTime));
            }
            if (!useZeroValue || Intrinsics.areEqual(type, "elevation")) {
                mutableList = CollectionsKt.toMutableList((Collection) arrayList);
            } else {
                int size = arrayList.size();
                int size2 = arrayList.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size2) {
                        break;
                    }
                    if (((RecordTimeStampedData) arrayList.get(i2)).getY() != 0.0f) {
                        i = i2;
                        break;
                    }
                    i2++;
                }
                int size3 = arrayList.size() - 1;
                while (true) {
                    if (-1 >= size3) {
                        break;
                    }
                    if (((RecordTimeStampedData) arrayList.get(size3)).getY() != 0.0f) {
                        size = size3 + 1;
                        break;
                    }
                    size3--;
                }
                mutableList = size > i ? CollectionsKt.toMutableList((Collection) arrayList.subList(i, size)) : new ArrayList();
            }
            Float fValueOf2 = null;
            for (RecordTimeStampedData recordTimeStampedData : mutableList) {
                if (fValueOf == null || fValueOf.floatValue() > recordTimeStampedData.getY()) {
                    fValueOf = Float.valueOf(recordTimeStampedData.getY());
                }
                if (fValueOf2 == null || fValueOf2.floatValue() < recordTimeStampedData.getY()) {
                    fValueOf2 = Float.valueOf(recordTimeStampedData.getY());
                }
            }
            return new RecordCombinedData(chartType, mutableList, fValueOf != null ? fValueOf.floatValue() : 0.0f, fValueOf2 != null ? fValueOf2.floatValue() : 0.0f);
        }

        public final float p(@NotNull HealthLineChart lineChart, long duration) {
            Intrinsics.checkNotNullParameter(lineChart, "lineChart");
            return (float) (duration / lineChart.getXAxisTimeUnit().getUnit());
        }

        public Companion() {
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001aR\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018\"\u0004\b\u001f\u0010\u001aR\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u001e\u0010\u0018\"\u0004\b \u0010\u001aR\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010!\u001a\u0004\b\u0015\u0010\"\"\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/heytap/sports/record/details/RecordDetailsUtils$a;", "", "", "startTime", "startValue", "endTime", "endValue", "", "diffValue", "<init>", "(FFFFD)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, UserInfo.SEX_FEMALE, "d", "()F", "setStartTime", "(F)V", "b", "e", "setStartValue", "c", "setEndTime", "setEndValue", "D", "()D", "setDiffValue", "(D)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.record.details.RecordDetailsUtils$a, reason: from toString */
    public static final /* data */ class SurgeDataBean {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public float startTime;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public float startValue;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public float endTime;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public float endValue;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public double diffValue;

        public SurgeDataBean(float f, float f2, float f3, float f4, double d) {
            this.startTime = f;
            this.startValue = f2;
            this.endTime = f3;
            this.endValue = f4;
            this.diffValue = d;
        }

        /* renamed from: a, reason: from getter */
        public final double getDiffValue() {
            return this.diffValue;
        }

        /* renamed from: b, reason: from getter */
        public final float getEndTime() {
            return this.endTime;
        }

        /* renamed from: c, reason: from getter */
        public final float getEndValue() {
            return this.endValue;
        }

        /* renamed from: d, reason: from getter */
        public final float getStartTime() {
            return this.startTime;
        }

        /* renamed from: e, reason: from getter */
        public final float getStartValue() {
            return this.startValue;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SurgeDataBean)) {
                return false;
            }
            SurgeDataBean surgeDataBean = (SurgeDataBean) other;
            return Float.compare(this.startTime, surgeDataBean.startTime) == 0 && Float.compare(this.startValue, surgeDataBean.startValue) == 0 && Float.compare(this.endTime, surgeDataBean.endTime) == 0 && Float.compare(this.endValue, surgeDataBean.endValue) == 0 && Double.compare(this.diffValue, surgeDataBean.diffValue) == 0;
        }

        public int hashCode() {
            return (((((((Float.hashCode(this.startTime) * 31) + Float.hashCode(this.startValue)) * 31) + Float.hashCode(this.endTime)) * 31) + Float.hashCode(this.endValue)) * 31) + Double.hashCode(this.diffValue);
        }

        @NotNull
        public String toString() {
            return "SurgeDataBean(startTime=" + this.startTime + ", startValue=" + this.startValue + ", endTime=" + this.endTime + ", endValue=" + this.endValue + ", diffValue=" + this.diffValue + ")";
        }
    }
}
