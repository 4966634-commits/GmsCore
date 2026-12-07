package com.heytap.health.dataShare.strava.data.utils;

import android.os.Build;
import androidx.compose.runtime.internal.StabilityInferred;
import com.garmin.fit.Event;
import com.garmin.fit.EventType;
import com.garmin.fit.File;
import com.garmin.fit.Fit;
import com.garmin.fit.FitRuntimeException;
import com.garmin.fit.Sport;
import com.garmin.fit.SubSport;
import com.garmin.fit.TimerTrigger;
import com.garmin.fit.a;
import com.garmin.fit.b;
import com.garmin.fit.c;
import com.garmin.fit.e;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.RunExtra;
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.core.widget.charts.RecordCombinedLineChart;
import com.heytap.health.dataShare.strava.data.utils.EncodeActivity;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.d55;
import com.oplus.aiunit.vision.era;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fmg;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.m4c;
import com.oplus.aiunit.vision.mx5;
import com.oplus.aiunit.vision.ns;
import com.oplus.aiunit.vision.o56;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.uv5;
import java.io.IOException;
import java.time.Instant;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Random;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/heytap/health/dataShare/strava/data/utils/EncodeActivity;", "", "<init>", "()V", "Companion", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class EncodeActivity {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String FIT_DIRECT = "fits";

    @NotNull
    private static final String TAG = "EncodeActivity";

    @Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JO\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u0015\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00042\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\u001f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00180\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u001aJ\u0017\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b!\u0010\u001aJ#\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\"2\u0006\u0010\n\u001a\u00020\u0017H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020&2\u0006\u0010%\u001a\u00020\u000bH\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020)2\u0006\u0010%\u001a\u00020\u000bH\u0002¢\u0006\u0004\b*\u0010+J7\u0010/\u001a\u00020\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100,2\u0006\u0010-\u001a\u00020\u00172\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010.\u001a\u00020\u0017H\u0003¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\u00172\u0006\u0010.\u001a\u00020\u0017H\u0002¢\u0006\u0004\b1\u00102J:\u00108\u001a\u00020\u00122\u0006\u0010.\u001a\u00020\u00172!\u00107\u001a\u001d\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b4\u0012\b\b5\u0012\u0004\b\b(6\u0012\u0004\u0012\u00020\u001203H\u0002¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b:\u0010;R\u0014\u0010<\u001a\u00020\u00178\u0002X\u0082T¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010>\u001a\u00020\u00178\u0006X\u0086T¢\u0006\u0006\n\u0004\b>\u0010=¨\u0006?"}, d2 = {"Lcom/heytap/health/dataShare/strava/data/utils/EncodeActivity$Companion;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/d55;", "endTime", "startTime", "Lcom/heytap/databaseengine/model/SportMetaData;", "metaData", "Lcom/heytap/databaseengine/model/OneTimeSport;", "data", "", "laps", "Lcom/heytap/databaseengine/model/RunExtra;", "runExtra", "", "Lcom/oplus/aiunit/vision/m4c;", "messages", "", "setSessionRecord", "(Lcom/oplus/aiunit/vision/d55;Lcom/oplus/aiunit/vision/d55;Lcom/heytap/databaseengine/model/SportMetaData;Lcom/heytap/databaseengine/model/OneTimeSport;ILcom/heytap/databaseengine/model/RunExtra;Ljava/util/List;)V", "setDetailRecord", "(Lcom/heytap/databaseengine/model/OneTimeSport;Lcom/oplus/aiunit/vision/d55;Ljava/util/List;)V", "", "", "buildTimeData", "(Ljava/lang/String;)Ljava/util/List;", "buildLongData", "buildLatData", "", "coordinate", "convertToSemicircles", "(D)J", "buildDetailData", "", "parseData", "(Ljava/lang/String;)Ljava/util/Map;", "sportMode", "Lcom/garmin/fit/SubSport;", "getSubSport", "(I)Lcom/garmin/fit/SubSport;", "Lcom/garmin/fit/Sport;", "getSport", "(I)Lcom/garmin/fit/Sport;", "", "filename", "dataClient", "createActivityFile", "(Ljava/util/List;Ljava/lang/String;Lcom/oplus/aiunit/vision/d55;Ljava/lang/String;)V", "getProductName", "(Ljava/lang/String;)Ljava/lang/String;", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "result", "callback", "requestCloudDeviceInfo", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "createTimeBasedActivity", "(Lcom/heytap/databaseengine/model/OneTimeSport;)V", "TAG", "Ljava/lang/String;", "FIT_DIRECT", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEncodeActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EncodeActivity.kt\ncom/heytap/health/dataShare/strava/data/utils/EncodeActivity$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,712:1\n1969#2,14:713\n739#2,9:727\n739#2,9:740\n739#2,9:753\n739#2,9:766\n37#3:736\n36#3,3:737\n37#3:749\n36#3,3:750\n37#3:762\n36#3,3:763\n37#3:775\n36#3,3:776\n*S KotlinDebug\n*F\n+ 1 EncodeActivity.kt\ncom/heytap/health/dataShare/strava/data/utils/EncodeActivity$Companion\n*L\n263#1:713,14\n378#1:727,9\n405#1:740,9\n432#1:753,9\n477#1:766,9\n379#1:736\n379#1:737,3\n406#1:749\n406#1:750,3\n433#1:762\n433#1:763,3\n478#1:775\n478#1:776,3\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x0077  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0078 A[Catch: Exception -> 0x0059, LOOP:1: B:25:0x0078->B:28:0x008b, LOOP_START, PHI: r2
  0x0078: PHI (r2v5 int) = (r2v4 int), (r2v6 int) binds: [B:23:0x0075, B:28:0x008b] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x0059, blocks: (B:10:0x001f, B:12:0x0031, B:13:0x0039, B:15:0x003f, B:18:0x004c, B:22:0x005f, B:25:0x0078, B:27:0x007b, B:21:0x005b), top: B:31:0x001f }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private final List<Integer> buildDetailData(String data) {
            List listEmptyList;
            String[] strArr;
            int i;
            int i2;
            f2b.o(EncodeActivity.TAG, "build detail data");
            ArrayList arrayList = new ArrayList();
            if (data != null && data.length() != 0 && data.length() > 2) {
                try {
                    List<String> listSplit = new Regex(Consistents.CONTACT_DOS).split(data, 0);
                    if (listSplit.isEmpty()) {
                        listEmptyList = CollectionsKt.emptyList();
                        strArr = (String[]) listEmptyList.toArray(new String[0]);
                        i = (int) Double.parseDouble(strArr[0]);
                        i2 = i + 1;
                        if (strArr.length < i2 + i) {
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
                        strArr = (String[]) listEmptyList.toArray(new String[0]);
                        i = (int) Double.parseDouble(strArr[0]);
                        i2 = i + 1;
                        if (strArr.length < i2 + i) {
                            while (i2 < strArr.length) {
                                arrayList.add(Integer.valueOf((int) Double.parseDouble(strArr[i2 + 1])));
                                i2 += i;
                            }
                        }
                    }
                } catch (Exception e) {
                    f2b.v(EncodeActivity.TAG, "buildDetailData() e:" + e.getMessage());
                }
            }
            return arrayList;
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x0077  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0078 A[Catch: Exception -> 0x0059, LOOP:1: B:25:0x0078->B:28:0x008e, LOOP_START, PHI: r3
  0x0078: PHI (r3v4 int) = (r3v3 int), (r3v5 int) binds: [B:23:0x0075, B:28:0x008e] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x0059, blocks: (B:10:0x001f, B:12:0x0031, B:13:0x0039, B:15:0x003f, B:18:0x004c, B:22:0x005f, B:25:0x0078, B:27:0x007b, B:21:0x005b), top: B:31:0x001f }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private final List<Long> buildLatData(String data) {
            List listEmptyList;
            String[] strArr;
            int i;
            int i2;
            f2b.o(EncodeActivity.TAG, "build lat data");
            ArrayList arrayList = new ArrayList();
            if (data != null && data.length() != 0 && data.length() > 2) {
                try {
                    List<String> listSplit = new Regex(Consistents.CONTACT_DOS).split(data, 0);
                    if (listSplit.isEmpty()) {
                        listEmptyList = CollectionsKt.emptyList();
                        strArr = (String[]) listEmptyList.toArray(new String[0]);
                        i = (int) Double.parseDouble(strArr[0]);
                        i2 = i + 1;
                        if (strArr.length < i2 + i) {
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
                        strArr = (String[]) listEmptyList.toArray(new String[0]);
                        i = (int) Double.parseDouble(strArr[0]);
                        i2 = i + 1;
                        if (strArr.length < i2 + i) {
                            while (i2 < strArr.length) {
                                arrayList.add(Long.valueOf(convertToSemicircles(Double.parseDouble(strArr[i2 + 1]))));
                                i2 += i;
                            }
                        }
                    }
                } catch (Exception e) {
                    f2b.v(EncodeActivity.TAG, "buildLatData() e:" + e.getMessage());
                }
            }
            return arrayList;
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x0077  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0078 A[Catch: Exception -> 0x0059, LOOP:1: B:25:0x0078->B:28:0x008e, LOOP_START, PHI: r3
  0x0078: PHI (r3v4 int) = (r3v3 int), (r3v5 int) binds: [B:23:0x0075, B:28:0x008e] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x0059, blocks: (B:10:0x001f, B:12:0x0031, B:13:0x0039, B:15:0x003f, B:18:0x004c, B:22:0x005f, B:25:0x0078, B:27:0x007b, B:21:0x005b), top: B:31:0x001f }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private final List<Long> buildLongData(String data) {
            List listEmptyList;
            String[] strArr;
            int i;
            int i2;
            f2b.o(EncodeActivity.TAG, "build long data");
            ArrayList arrayList = new ArrayList();
            if (data != null && data.length() != 0 && data.length() > 2) {
                try {
                    List<String> listSplit = new Regex(Consistents.CONTACT_DOS).split(data, 0);
                    if (listSplit.isEmpty()) {
                        listEmptyList = CollectionsKt.emptyList();
                        strArr = (String[]) listEmptyList.toArray(new String[0]);
                        i = (int) Double.parseDouble(strArr[0]);
                        i2 = i + 1;
                        if (strArr.length < i2 + i) {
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
                        strArr = (String[]) listEmptyList.toArray(new String[0]);
                        i = (int) Double.parseDouble(strArr[0]);
                        i2 = i + 1;
                        if (strArr.length < i2 + i) {
                            while (i2 < strArr.length) {
                                arrayList.add(Long.valueOf(convertToSemicircles(Double.parseDouble(strArr[i2 + 2]))));
                                i2 += i;
                            }
                        }
                    }
                } catch (Exception e) {
                    f2b.v(EncodeActivity.TAG, "buildLongData() e:" + e.getMessage());
                }
            }
            return arrayList;
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x0077  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0078 A[Catch: Exception -> 0x0059, LOOP:1: B:25:0x0078->B:28:0x0089, LOOP_START, PHI: r2
  0x0078: PHI (r2v5 int) = (r2v4 int), (r2v6 int) binds: [B:23:0x0075, B:28:0x0089] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x0059, blocks: (B:10:0x001f, B:12:0x0031, B:13:0x0039, B:15:0x003f, B:18:0x004c, B:22:0x005f, B:25:0x0078, B:27:0x007b, B:21:0x005b), top: B:31:0x001f }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private final List<Long> buildTimeData(String data) {
            List listEmptyList;
            String[] strArr;
            int i;
            int i2;
            f2b.o(EncodeActivity.TAG, "build time data ");
            ArrayList arrayList = new ArrayList();
            if (data != null && data.length() != 0 && data.length() > 2) {
                try {
                    List<String> listSplit = new Regex(Consistents.CONTACT_DOS).split(data, 0);
                    if (listSplit.isEmpty()) {
                        listEmptyList = CollectionsKt.emptyList();
                        strArr = (String[]) listEmptyList.toArray(new String[0]);
                        i = (int) Double.parseDouble(strArr[0]);
                        i2 = i + 1;
                        if (strArr.length < i2 + i) {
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
                        strArr = (String[]) listEmptyList.toArray(new String[0]);
                        i = (int) Double.parseDouble(strArr[0]);
                        i2 = i + 1;
                        if (strArr.length < i2 + i) {
                            while (i2 < strArr.length) {
                                arrayList.add(Long.valueOf((long) Double.parseDouble(strArr[i2])));
                                i2 += i;
                            }
                        }
                    }
                } catch (Exception e) {
                    f2b.v(EncodeActivity.TAG, "buildDetailData() e:" + e.getMessage());
                }
            }
            return arrayList;
        }

        private final long convertToSemicircles(double coordinate) {
            return -((long) ((coordinate * Integer.MIN_VALUE) / 180));
        }

        /* JADX INFO: Access modifiers changed from: private */
        @JvmStatic
        public final void createActivityFile(List<? extends m4c> messages, String filename, d55 startTime, String dataClient) throws IOException {
            f2b.o(EncodeActivity.TAG, "createActivityFile");
            File file = File.ACTIVITY;
            int iNextInt = new Random().nextInt();
            c cVar = new c();
            cVar.l(file);
            cVar.h(255);
            cVar.i(0);
            cVar.k(startTime);
            long j = iNextInt;
            cVar.j(Long.valueOf(j));
            mx5 mx5Var = new mx5();
            mx5Var.h((short) 0);
            mx5Var.i(255);
            mx5Var.j(0);
            mx5Var.k(getProductName(dataClient));
            mx5Var.l(Long.valueOf(j));
            mx5Var.m(Float.valueOf(1.0f));
            mx5Var.n(startTime);
            String str = jf8.b().getFilesDir().getAbsolutePath() + "/fits";
            f2b.o(EncodeActivity.TAG, "path:" + str);
            if (!new java.io.File(str).exists()) {
                new java.io.File(str).mkdirs();
            }
            if (new java.io.File(str + "/" + filename).exists()) {
                f2b.g(EncodeActivity.TAG, "has the same file");
                return;
            }
            new java.io.File(str + "/" + filename).createNewFile();
            try {
                b bVar = new b(new java.io.File(str + "/" + filename), Fit.ProtocolVersion.V2_0);
                bVar.c(cVar);
                bVar.c(mx5Var);
                Iterator<? extends m4c> it = messages.iterator();
                while (it.hasNext()) {
                    bVar.c(it.next());
                }
                try {
                    bVar.a();
                    f2b.o(EncodeActivity.TAG, "Encoded FIT Activity file " + str + "/" + filename);
                } catch (FitRuntimeException unused) {
                    f2b.g(EncodeActivity.TAG, "Error closing encode.");
                }
            } catch (FitRuntimeException unused2) {
                f2b.g(EncodeActivity.TAG, "Error opening file " + str + "/" + filename);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [T, java.lang.Object, java.lang.String] */
        private final String getProductName(String dataClient) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ?? MANUFACTURER = Build.MANUFACTURER;
            Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
            objectRef.element = MANUFACTURER;
            if (StringsKt.contains$default((CharSequence) dataClient, (CharSequence) ":", false, 2, (Object) null)) {
                requestCloudDeviceInfo(dataClient, new Function1() { // from class: com.oplus.aiunit.vision.hw6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return EncodeActivity.Companion.getProductName$lambda$6(objectRef, (String) obj);
                    }
                });
            }
            return (String) objectRef.element;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public static final Unit getProductName$lambda$6(Ref.ObjectRef objectRef, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            objectRef.element = it;
            return Unit.INSTANCE;
        }

        private final Sport getSport(int sportMode) {
            if (sportMode == 1) {
                return Sport.WALKING;
            }
            if (sportMode == 2) {
                return Sport.RUNNING;
            }
            if (sportMode == 3) {
                return Sport.CYCLING;
            }
            if (sportMode == 7) {
                return Sport.SWIMMING;
            }
            if (sportMode == 8) {
                return Sport.GOLF;
            }
            if (sportMode != 21 && sportMode != 22) {
                if (sportMode == 36) {
                    return Sport.MOUNTAINEERING;
                }
                if (sportMode == 37) {
                    return Sport.RUNNING;
                }
                if (sportMode == 503) {
                    return Sport.INLINE_SKATING;
                }
                if (sportMode == 504) {
                    return Sport.ROCK_CLIMBING;
                }
                switch (sportMode) {
                    case 5:
                        return Sport.FLOOR_CLIMBING;
                    case 10:
                        return Sport.RUNNING;
                    case 33:
                        return Sport.ROWING;
                    case 127:
                        return Sport.TRAINING;
                    case 212:
                        return Sport.TRAINING;
                    case 213:
                        return Sport.TRAINING;
                    case 214:
                        return Sport.TRAINING;
                    case 215:
                        return Sport.BOXING;
                    case 216:
                        return Sport.TRAINING;
                    case 217:
                        return Sport.TRAINING;
                    case 218:
                        return Sport.TRAINING;
                    case 219:
                        return Sport.TRAINING;
                    case 220:
                        return Sport.TRAINING;
                    case 221:
                        return Sport.TRAINING;
                    case 222:
                        return Sport.TRAINING;
                    case 223:
                        return Sport.TRAINING;
                    case 224:
                        return Sport.TRAINING;
                    case 225:
                        return Sport.TRAINING;
                    case 226:
                        return Sport.TRAINING;
                    case WUSHU_VALUE:
                        return Sport.TRAINING;
                    case LOWER_LIMB_TRAINING_VALUE:
                        return Sport.TRAINING;
                    case CHEST_TRAINING_VALUE:
                        return Sport.TRAINING;
                    case 230:
                        return Sport.TRAINING;
                    case 309:
                        return Sport.MEDITATION;
                    case 506:
                        return Sport.HIKING;
                    case 601:
                        return Sport.CRICKET;
                    case 602:
                        return Sport.BASEBALL;
                    case 603:
                        return Sport.AMERICAN_FOOTBALL;
                    case 604:
                        return Sport.BASKETBALL;
                    case 607:
                        return Sport.VOLLEYBALL;
                    case 609:
                        return Sport.HOCKEY;
                    case 610:
                        return Sport.TENNIS;
                    case 611:
                        return Sport.SOCCER;
                    case 704:
                        return Sport.ICE_SKATING;
                    case 706:
                        return Sport.SNOWMOBILING;
                    case SURFING_VALUE:
                        return Sport.SURFING;
                    case SAILBOAT_VALUE:
                        return Sport.SAILING;
                    case CANOE_AND_KAYAK_VALUE:
                        return Sport.KAYAKING;
                    case ROWING_VALUE:
                        return Sport.ROWING;
                    case DIVING_VALUE:
                        return Sport.DIVING;
                    case 906:
                        return Sport.HORSEBACK_RIDING;
                    case 908:
                        return Sport.JUMP_ROPE;
                    case PLAYGROUND_RUN_VALUE:
                        return Sport.RUNNING;
                    default:
                        switch (sportMode) {
                            case 13:
                                return Sport.RUNNING;
                            case 14:
                                return Sport.RUNNING;
                            case 15:
                                return Sport.RUNNING;
                            case 16:
                                return Sport.RUNNING;
                            case 17:
                                return Sport.RUNNING;
                            case 18:
                                return Sport.RUNNING;
                            case 19:
                                return Sport.WALKING;
                            default:
                                switch (sportMode) {
                                    case 40:
                                        return Sport.RUNNING;
                                    case 41:
                                        return Sport.WALKING;
                                    case 42:
                                        return Sport.HIIT;
                                    case 43:
                                        return Sport.RUNNING;
                                    case 44:
                                        return Sport.RUNNING;
                                    default:
                                        switch (sportMode) {
                                            case 201:
                                                return Sport.TRAINING;
                                            case 202:
                                                return Sport.TRAINING;
                                            case 203:
                                                return Sport.TRAINING;
                                            case 204:
                                                return Sport.TRAINING;
                                            case 205:
                                                return Sport.TRAINING;
                                            case 206:
                                                return Sport.TRAINING;
                                            case 207:
                                                return Sport.TRAINING;
                                            case 208:
                                                return Sport.TRAINING;
                                            case 209:
                                                return Sport.TRAINING;
                                            case 210:
                                                return Sport.TRAINING;
                                            default:
                                                switch (sportMode) {
                                                    case 401:
                                                        return Sport.DANCE;
                                                    case 402:
                                                        return Sport.DANCE;
                                                    case 403:
                                                        return Sport.DANCE;
                                                    case 404:
                                                        return Sport.DANCE;
                                                    case 405:
                                                        return Sport.DANCE;
                                                    case 406:
                                                        return Sport.DANCE;
                                                    case 407:
                                                        return Sport.DANCE;
                                                    case 408:
                                                        return Sport.DANCE;
                                                    case 409:
                                                        return Sport.DANCE;
                                                    case 410:
                                                        return Sport.DANCE;
                                                    default:
                                                        return Sport.GENERIC;
                                                }
                                        }
                                }
                        }
                }
            }
            return Sport.RUNNING;
        }

        private final SubSport getSubSport(int sportMode) {
            if (sportMode == 1) {
                return SubSport.SPEED_WALKING;
            }
            if (sportMode == 5) {
                return SubSport.STAIR_CLIMBING;
            }
            if (sportMode != 7) {
                if (sportMode == 21) {
                    return SubSport.TREADMILL;
                }
                if (sportMode == 22) {
                    return SubSport.MATCH;
                }
                switch (sportMode) {
                    case 7:
                        break;
                    case 10:
                        return SubSport.INDOOR_RUNNING;
                    case 12:
                        return SubSport.YOGA;
                    case 19:
                        return SubSport.INDOOR_WALKING;
                    case 37:
                        return SubSport.TRAIL;
                    case 211:
                        return SubSport.STRENGTH_TRAINING;
                    case 217:
                        return SubSport.FLEXIBILITY_TRAINING;
                    case 290:
                        return SubSport.STRENGTH_TRAINING;
                    case 608:
                        return SubSport.TABLE_TENNIS;
                    case 704:
                        return SubSport.SKATE_SKIING;
                    default:
                        switch (sportMode) {
                            case 31:
                                return SubSport.BADMINTON;
                            case 32:
                                return SubSport.ELLIPTICAL;
                            case 33:
                                return SubSport.INDOOR_ROWING;
                            case 34:
                                return SubSport.SPIN;
                            default:
                                switch (sportMode) {
                                    case 301:
                                        return SubSport.YOGA;
                                    case 302:
                                        return SubSport.YOGA;
                                    case 303:
                                        return SubSport.YOGA;
                                    case 304:
                                        return SubSport.YOGA;
                                    case 305:
                                        return SubSport.YOGA;
                                    case 306:
                                        return SubSport.YOGA;
                                    case 307:
                                        return SubSport.YOGA;
                                    case 308:
                                        return SubSport.YOGA;
                                    default:
                                        switch (sportMode) {
                                            case 310:
                                                return SubSport.YOGA;
                                            case 311:
                                                return SubSport.PILATES;
                                            case 312:
                                                return SubSport.YOGA;
                                            case 313:
                                                return SubSport.YOGA;
                                            default:
                                                return SubSport.GENERIC;
                                        }
                                }
                        }
                }
            }
            return SubSport.LAP_SWIMMING;
        }

        private final Map<String, String> parseData(String data) {
            try {
                Object objFromJson = new Gson().fromJson(data, new TypeToken<Map<String, ? extends String>>() { // from class: com.heytap.health.dataShare.strava.data.utils.EncodeActivity$Companion$parseData$1
                }.getType());
                Intrinsics.checkNotNull(objFromJson);
                return (Map) objFromJson;
            } catch (Exception e) {
                f2b.g(EncodeActivity.TAG, "parseData Exception :" + e.getMessage());
                return new HashMap();
            }
        }

        private final void requestCloudDeviceInfo(String dataClient, final Function1<? super String, Unit> callback) {
            ur5.d(dataClient).a(new Function1() { // from class: com.oplus.aiunit.vision.gw6
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return EncodeActivity.Companion.requestCloudDeviceInfo$lambda$7(callback, (uv5) obj);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit requestCloudDeviceInfo$lambda$7(Function1 function1, uv5 applyInfo) {
            String deviceName;
            Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
            UserDeviceInfo deviceInfo = applyInfo.getDeviceInfo();
            if (deviceInfo == null || (deviceName = deviceInfo.getDeviceName()) == null) {
                deviceName = "";
            }
            function1.invoke(deviceName);
            return Unit.INSTANCE;
        }

        private final void setDetailRecord(OneTimeSport data, d55 startTime, List<m4c> messages) {
            d55 d55Var;
            List<Integer> list;
            float f;
            List<Integer> list2;
            List<Integer> list3;
            boolean z;
            List<Long> list4;
            List<Long> list5;
            List<Integer> list6;
            List<Long> list7;
            int i;
            String data2 = data.getData();
            Intrinsics.checkNotNullExpressionValue(data2, "getData(...)");
            Map<String, String> data3 = parseData(data2);
            f2b.c(EncodeActivity.TAG, "dataMap:" + data3);
            List<Long> listBuildLatData = buildLatData(data3.get("gps"));
            List<Long> listBuildLongData = buildLongData(data3.get("gps"));
            List<Integer> listBuildDetailData = buildDetailData(data3.get("state"));
            List<Long> listBuildTimeData = buildTimeData(data3.get("state"));
            List<Integer> listBuildDetailData2 = buildDetailData(data3.get(RecordCombinedLineChart.KEY_HEART_RATE));
            List<Integer> listBuildDetailData3 = buildDetailData(data3.get(RecordCombinedLineChart.KEY_STEP_CADENCE));
            List<Integer> listBuildDetailData4 = buildDetailData(data3.get("badmintonFreq"));
            List<Integer> listBuildDetailData5 = buildDetailData(data3.get("rowingFreq"));
            List<Integer> listBuildDetailData6 = buildDetailData(data3.get("ellipticalFreq"));
            List<Integer> listBuildDetailData7 = buildDetailData(data3.get(RecordCombinedLineChart.KEY_PACE));
            List<Integer> listBuildDetailData8 = buildDetailData(data3.get("elevation"));
            List<Integer> listBuildDetailData9 = buildDetailData(data3.get("distance"));
            List<Long> list8 = listBuildLongData;
            List<Integer> listBuildDetailData10 = buildDetailData(data3.get(RecordCombinedLineChart.KEY_STRIDE));
            List<Long> list9 = listBuildLatData;
            List<Integer> listBuildDetailData11 = buildDetailData(data3.get("stanceTime"));
            List<Integer> listBuildDetailData12 = buildDetailData(data3.get("verticalOscillation"));
            List<Integer> listBuildDetailData13 = buildDetailData(data3.get("stanceBalance"));
            List<Integer> listBuildDetailData14 = buildDetailData(data3.get("verticalRatio"));
            List<Integer> listBuildDetailData15 = buildDetailData(data3.get("runningPower"));
            Iterator it = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(list9.size()), Integer.valueOf(list8.size()), Integer.valueOf(listBuildDetailData.size()), Integer.valueOf(listBuildTimeData.size()), Integer.valueOf(listBuildDetailData2.size()), Integer.valueOf(listBuildDetailData3.size()), Integer.valueOf(listBuildDetailData4.size()), Integer.valueOf(listBuildDetailData5.size()), Integer.valueOf(listBuildDetailData6.size()), Integer.valueOf(listBuildDetailData7.size()), Integer.valueOf(listBuildDetailData8.size()), Integer.valueOf(listBuildDetailData9.size()), Integer.valueOf(listBuildDetailData10.size()), Integer.valueOf(listBuildDetailData11.size()), Integer.valueOf(listBuildDetailData12.size()), Integer.valueOf(listBuildDetailData13.size()), Integer.valueOf(listBuildDetailData14.size()), Integer.valueOf(listBuildDetailData15.size())}).iterator();
            if (!it.hasNext()) {
                throw new NoSuchElementException();
            }
            Object next = it.next();
            if (it.hasNext()) {
                int iIntValue = ((Number) next).intValue();
                while (true) {
                    Object next2 = it.next();
                    Object obj = next;
                    int iIntValue2 = ((Number) next2).intValue();
                    if (iIntValue < iIntValue2) {
                        iIntValue = iIntValue2;
                        next = next2;
                    } else {
                        next = obj;
                    }
                    if (!it.hasNext()) {
                        break;
                    }
                    list9 = list9;
                    listBuildDetailData15 = listBuildDetailData15;
                }
            }
            int iIntValue3 = ((Number) next).intValue();
            StringBuilder sb = new StringBuilder();
            List<Integer> list10 = listBuildDetailData15;
            sb.append("maxSize:");
            sb.append(iIntValue3);
            f2b.o(EncodeActivity.TAG, sb.toString());
            if (iIntValue3 <= 0) {
                fmg fmgVar = new fmg();
                fmgVar.u(startTime);
                messages.add(fmgVar);
            }
            int i2 = 0;
            boolean z2 = false;
            while (i2 < iIntValue3) {
                String[] PHONE_DEVICE = o56.j;
                int i3 = iIntValue3;
                Intrinsics.checkNotNullExpressionValue(PHONE_DEVICE, "PHONE_DEVICE");
                if (ArraysKt.contains(PHONE_DEVICE, data.getDeviceType()) || listBuildTimeData.size() <= i2) {
                    list = listBuildDetailData10;
                    d55Var = new d55(Date.from(Instant.ofEpochMilli(data.getStartTimestamp() + (i2 * 1000))));
                } else {
                    d55Var = new d55(Date.from(Instant.ofEpochMilli(listBuildTimeData.get(i2).longValue())));
                    list = listBuildDetailData10;
                }
                if (listBuildDetailData.size() <= i2 || listBuildDetailData.get(i2).intValue() != 1) {
                    if (listBuildDetailData.size() > i2 && listBuildDetailData.get(i2).intValue() == 0 && z2) {
                        a aVar = new a();
                        aVar.k(d55Var);
                        aVar.h(Event.TIMER);
                        aVar.i(EventType.START);
                        aVar.j(TimerTrigger.MANUAL);
                        messages.add(aVar);
                        z2 = false;
                    }
                    fmg fmgVar2 = new fmg();
                    fmgVar2.u(d55Var);
                    if (listBuildDetailData2.size() > i2) {
                        fmgVar2.m(Short.valueOf((short) listBuildDetailData2.get(i2).intValue()));
                    }
                    if (listBuildDetailData3.size() > i2) {
                        fmgVar2.i(Short.valueOf((short) (listBuildDetailData3.get(i2).intValue() / 2)));
                    }
                    if (listBuildDetailData4.size() > i2) {
                        fmgVar2.i(Short.valueOf((short) (listBuildDetailData4.get(i2).intValue() / 2)));
                    }
                    if (listBuildDetailData5.size() > i2) {
                        fmgVar2.i(Short.valueOf((short) (listBuildDetailData5.get(i2).intValue() / 2)));
                    }
                    if (listBuildDetailData6.size() > i2) {
                        fmgVar2.i(Short.valueOf((short) (listBuildDetailData6.get(i2).intValue() / 2)));
                    }
                    if (listBuildDetailData7.size() > i2) {
                        fmgVar2.q(Float.valueOf(1000.0f / RangesKt.coerceAtLeast(listBuildDetailData7.get(i2).intValue(), 1)));
                        fmgVar2.l(Float.valueOf(1000.0f / RangesKt.coerceAtLeast(listBuildDetailData7.get(i2).intValue(), 1)));
                    }
                    if (listBuildDetailData8.size() > i2) {
                        fmgVar2.h(Float.valueOf(listBuildDetailData8.get(i2).floatValue() / 10.0f));
                        fmgVar2.k(Float.valueOf(listBuildDetailData8.get(i2).floatValue() / 10.0f));
                    }
                    if (listBuildDetailData9.size() > i2) {
                        fmgVar2.j(Float.valueOf(listBuildDetailData9.get(i2).intValue()));
                    }
                    if (list.size() > i2) {
                        list2 = list;
                        f = 10.0f;
                        fmgVar2.t(Float.valueOf(list2.get(i2).floatValue() * 10.0f));
                    } else {
                        f = 10.0f;
                        list2 = list;
                    }
                    if (listBuildDetailData11.size() > i2) {
                        list3 = listBuildDetailData11;
                        list = list2;
                        fmgVar2.r(Float.valueOf(list3.get(i2).intValue()));
                    } else {
                        list = list2;
                        list3 = listBuildDetailData11;
                    }
                    if (listBuildDetailData12.size() > i2) {
                        fmgVar2.v(Float.valueOf(listBuildDetailData12.get(i2).intValue()));
                    }
                    if (listBuildDetailData13.size() > i2) {
                        fmgVar2.s(Float.valueOf(listBuildDetailData13.get(i2).floatValue() * f));
                    }
                    if (listBuildDetailData14.size() > i2) {
                        fmgVar2.w(Float.valueOf(listBuildDetailData14.get(i2).floatValue() * f));
                    }
                    if (list10.size() > i2) {
                        fmgVar2.p(list10.get(i2));
                    }
                    if (list9.size() > i2) {
                        list5 = list9;
                        z = z2;
                        list4 = listBuildTimeData;
                        fmgVar2.n(Integer.valueOf((int) list5.get(i2).longValue()));
                    } else {
                        z = z2;
                        list4 = listBuildTimeData;
                        list5 = list9;
                    }
                    if (list8.size() > i2) {
                        list7 = list8;
                        list6 = list3;
                        i = i2;
                        fmgVar2.o(Integer.valueOf((int) list7.get(i2).longValue()));
                    } else {
                        list6 = list3;
                        list7 = list8;
                        i = i2;
                    }
                    messages.add(fmgVar2);
                    z2 = z;
                } else {
                    if (!z2) {
                        a aVar2 = new a();
                        aVar2.k(d55Var);
                        aVar2.h(Event.TIMER);
                        aVar2.i(EventType.STOP_ALL);
                        messages.add(aVar2);
                        z2 = true;
                    }
                    list5 = list9;
                    list6 = listBuildDetailData11;
                    list4 = listBuildTimeData;
                    list7 = list8;
                    i = i2;
                }
                i2 = i + 1;
                list8 = list7;
                listBuildTimeData = list4;
                iIntValue3 = i3;
                listBuildDetailData10 = list;
                listBuildDetailData11 = list6;
                list9 = list5;
            }
        }

        private final void setSessionRecord(d55 endTime, d55 startTime, SportMetaData metaData, OneTimeSport data, int laps, RunExtra runExtra, List<m4c> messages) {
            List<Integer> hrZone;
            e eVar = new e();
            eVar.m(0);
            eVar.s(endTime);
            eVar.p(startTime);
            eVar.x(Float.valueOf(metaData.getTotalTime() / 1000.0f));
            long jLongValue = endTime.h().longValue();
            Intrinsics.checkNotNullExpressionValue(startTime.h(), "getTimestamp(...)");
            eVar.w(Float.valueOf(jLongValue - r8.longValue()));
            eVar.o(getSport(data.getSportMode()));
            eVar.q(getSubSport(data.getSportMode()));
            eVar.k(0);
            eVar.n(Integer.valueOf(laps));
            if (runExtra != null && (hrZone = runExtra.getHrZone()) != null) {
                int size = hrZone.size();
                for (int i = 0; i < size; i++) {
                    eVar.r(i, Float.valueOf(hrZone.get(i).intValue()));
                }
            }
            if (metaData.getTotalDistance() > 0) {
                eVar.v(Float.valueOf(metaData.getTotalDistance()));
            }
            if (metaData.getTotalCalories() > 0) {
                eVar.u(Integer.valueOf((int) (metaData.getTotalCalories() / 1000)));
            }
            if (metaData.getTotalClimb() > 0) {
                eVar.t(Integer.valueOf(metaData.getTotalClimb()));
            }
            if (metaData.getAvgHeartRate() > 0) {
                eVar.i(Short.valueOf((short) metaData.getAvgHeartRate()));
            }
            if (metaData.getAvgPace() > 0) {
                eVar.j(Float.valueOf(1000.0f / RangesKt.coerceAtLeast(metaData.getAvgPace(), 1)));
            }
            if (metaData.getAvgStepRate() > 0) {
                eVar.h(Short.valueOf((short) (metaData.getAvgStepRate() / 2)));
            }
            if (metaData.getMaxHeartRate() > 0) {
                eVar.l(Short.valueOf((short) metaData.getMaxHeartRate()));
            }
            messages.add(eVar);
        }

        @JvmStatic
        public final synchronized void createTimeBasedActivity(@NotNull OneTimeSport data) {
            int size;
            float f;
            int i;
            Intrinsics.checkNotNullParameter(data, "data");
            f2b.o(EncodeActivity.TAG, "base activity");
            List<m4c> arrayList = new ArrayList<>();
            d55 d55Var = new d55(Date.from(Instant.ofEpochMilli(data.getStartTimestamp())));
            String str = data.getSportMode() + "_" + data.getStartTimestamp() + "_" + data.getTimestamp() + ".fit";
            d55 d55Var2 = new d55(Date.from(Instant.ofEpochMilli(data.getTimestamp())));
            a aVar = new a();
            aVar.k(d55Var);
            aVar.h(Event.TIMER);
            aVar.i(EventType.START);
            aVar.j(TimerTrigger.MANUAL);
            arrayList.add(aVar);
            SportMetaData sportMetaData = (SportMetaData) GsonUtil.a(data.getMetaData(), SportMetaData.class);
            if (sportMetaData == null) {
                f2b.o(EncodeActivity.TAG, "metadata is null, return");
                return;
            }
            setDetailRecord(data, d55Var, arrayList);
            fmg fmgVar = new fmg();
            fmgVar.u(new d55(Date.from(Instant.ofEpochMilli(data.getStartTimestamp() + sportMetaData.getTotalTime()))));
            arrayList.add(fmgVar);
            RunExtra runExtra = (RunExtra) GsonUtil.a(sportMetaData.getRunExtra(), RunExtra.class);
            int i2 = 0;
            if ((runExtra != null ? runExtra.getKmPace() : null) != null) {
                List<Integer> kmPace = runExtra.getKmPace();
                Intrinsics.checkNotNull(kmPace);
                size = kmPace.size();
            } else {
                size = 0;
            }
            f2b.o(EncodeActivity.TAG, "laps:" + size);
            float f2 = 1000.0f;
            if (size <= 0) {
                era eraVar = new era();
                eraVar.h(0);
                eraVar.j(d55Var2);
                eraVar.i(d55Var);
                eraVar.m(Float.valueOf(sportMetaData.getTotalTime() / 1000.0f));
                long jLongValue = d55Var2.h().longValue();
                Intrinsics.checkNotNullExpressionValue(d55Var.h(), "getTimestamp(...)");
                eraVar.l(Float.valueOf(jLongValue - r9.longValue()));
                eraVar.k(Float.valueOf(sportMetaData.getTotalDistance()));
                arrayList.add(eraVar);
                f = 1000.0f;
                size = 1;
                i = 1;
            } else {
                d55 d55Var3 = d55Var;
                while (i2 < size) {
                    era eraVar2 = new era();
                    eraVar2.h(Integer.valueOf(i2));
                    long startTimestamp = data.getStartTimestamp();
                    float f3 = f2;
                    Intrinsics.checkNotNull(runExtra.getKmPace());
                    d55 d55Var4 = new d55(Date.from(Instant.ofEpochMilli(startTimestamp + (r10.get(i2).intValue() * 1000))));
                    eraVar2.j(d55Var4);
                    eraVar2.i(d55Var3);
                    Intrinsics.checkNotNull(runExtra.getKmPace());
                    eraVar2.m(Float.valueOf(r10.get(i2).intValue()));
                    Intrinsics.checkNotNull(runExtra.getKmPace());
                    eraVar2.l(Float.valueOf(r10.get(i2).intValue()));
                    eraVar2.k(Float.valueOf(f3));
                    arrayList.add(eraVar2);
                    i2++;
                    d55Var3 = d55Var4;
                    f2 = f3;
                }
                f = f2;
                d55 d55Var5 = d55Var3;
                i = 1;
                if (sportMetaData.getTotalDistance() % 1000 != 0) {
                    era eraVar3 = new era();
                    eraVar3.h(Integer.valueOf(size));
                    eraVar3.j(d55Var2);
                    eraVar3.i(d55Var5);
                    long jLongValue2 = d55Var2.h().longValue();
                    Intrinsics.checkNotNullExpressionValue(d55Var5.h(), "getTimestamp(...)");
                    eraVar3.m(Float.valueOf(jLongValue2 - r13.longValue()));
                    long jLongValue3 = d55Var2.h().longValue();
                    Intrinsics.checkNotNullExpressionValue(d55Var5.h(), "getTimestamp(...)");
                    eraVar3.l(Float.valueOf(jLongValue3 - r10.longValue()));
                    eraVar3.k(Float.valueOf(sportMetaData.getTotalDistance() % 1000));
                    arrayList.add(eraVar3);
                    size++;
                }
            }
            a aVar2 = new a();
            aVar2.k(d55Var2);
            aVar2.h(Event.TIMER);
            aVar2.i(EventType.STOP_ALL);
            arrayList.add(aVar2);
            setSessionRecord(d55Var2, d55Var, sportMetaData, data, size, runExtra, arrayList);
            ns nsVar = new ns();
            nsVar.j(d55Var2);
            nsVar.i(Integer.valueOf(i));
            Intrinsics.checkNotNullExpressionValue(TimeZone.getTimeZone(ZoneId.systemDefault()), "getTimeZone(...)");
            nsVar.h(Long.valueOf(d55Var2.h().longValue() + ((r6.getRawOffset() + r6.getDSTSavings()) / 1000)));
            nsVar.k(Float.valueOf(sportMetaData.getTotalTime() / f));
            arrayList.add(nsVar);
            f2b.o(EncodeActivity.TAG, "messages:" + arrayList);
            String deviceUniqueId = data.getDeviceUniqueId();
            Intrinsics.checkNotNullExpressionValue(deviceUniqueId, "getDeviceUniqueId(...)");
            createActivityFile(arrayList, str, d55Var, deviceUniqueId);
        }

        private Companion() {
        }
    }

    @JvmStatic
    private static final void createActivityFile(List<? extends m4c> list, String str, d55 d55Var, String str2) throws IOException {
        INSTANCE.createActivityFile(list, str, d55Var, str2);
    }

    @JvmStatic
    public static final synchronized void createTimeBasedActivity(@NotNull OneTimeSport oneTimeSport) {
        INSTANCE.createTimeBasedActivity(oneTimeSport);
    }
}
