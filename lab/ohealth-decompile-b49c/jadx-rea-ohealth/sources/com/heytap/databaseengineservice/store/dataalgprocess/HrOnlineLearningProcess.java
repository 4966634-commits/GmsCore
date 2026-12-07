package com.heytap.databaseengineservice.store.dataalgprocess;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.sqlite.db.SimpleSQLiteQuery;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.RunExtra;
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.DBHeartRateDataStat;
import com.heytap.databaseengineservice.db.table.DBOneTimeSport;
import com.heytap.databaseengineservice.store.dataalgprocess.HrOnlineLearningProcess;
import com.heytap.databaseengineservice.store.stat.UserParaForStaticCal;
import com.heytap.health.core.widget.charts.RecordCombinedLineChart;
import com.heytap.health.hr.jni.HrOnlineLearningAlgorithm;
import com.heytap.health.hr.para.PersonalData;
import com.heytap.health.hr.para.SportRecord;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.cgl;
import com.oplus.aiunit.vision.cr9;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.i25;
import com.oplus.aiunit.vision.m80;
import com.oplus.aiunit.vision.mv8;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.o80;
import com.oplus.aiunit.vision.q42;
import com.oplus.aiunit.vision.qq9;
import com.oplus.aiunit.vision.r5l;
import com.oplus.aiunit.vision.wm4;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 >2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0017\u001a\u00020\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0016\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001c\u001a\u00020\u001b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u000eH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00190\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010#\u001a\u00020\"2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00190 H\u0002¢\u0006\u0004\b#\u0010$J\u001d\u0010%\u001a\u00020\"2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00190 H\u0002¢\u0006\u0004\b%\u0010$J%\u0010)\u001a\u00020(2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\"0\u000e2\u0006\u0010'\u001a\u00020\"H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b,\u0010-J#\u00100\u001a\b\u0012\u0004\u0012\u00020\"0\u000e2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020.0 H\u0002¢\u0006\u0004\b0\u00101J#\u00102\u001a\b\u0012\u0004\u0012\u00020\"0\u000e2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020.0 H\u0002¢\u0006\u0004\b2\u00101J\u001d\u00104\u001a\b\u0012\u0004\u0012\u00020.0\u000e2\u0006\u00103\u001a\u00020\u0004H\u0002¢\u0006\u0004\b4\u0010\u001fJ#\u00106\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004052\u0006\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b6\u00107J\u001f\u00108\u001a\b\u0012\u0004\u0012\u00020\"0\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b8\u0010\u001fJ\u001d\u0010:\u001a\b\u0012\u0004\u0012\u0002090\u000e2\u0006\u00103\u001a\u00020\u0004H\u0002¢\u0006\u0004\b:\u0010\u001fJ7\u0010<\u001a\b\u0012\u0004\u0012\u0002090\u000e2\b\u00103\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010;\u001a\u00020\"H\u0002¢\u0006\u0004\b<\u0010=¨\u0006?"}, d2 = {"Lcom/heytap/databaseengineservice/store/dataalgprocess/HrOnlineLearningProcess;", "Lcom/oplus/aiunit/vision/mv8;", "<init>", "()V", "", "deviceUniqueId", "", "startTime", "endTime", "", "needStat", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;JJZ)V", "", "Lcom/heytap/health/hr/para/SportRecord;", "u", "()Ljava/util/List;", "data", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/String;)Z", "detailData", "sportRecord", "k", "(Ljava/lang/String;Lcom/heytap/health/hr/para/SportRecord;)V", "Lcom/oplus/aiunit/vision/o80;", "valueList", "", "r", "(Ljava/util/List;)F", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;)Ljava/util/List;", "", "heartRates", "", TtmlNode.TAG_P, "(Ljava/util/List;)I", "o", "dataList", "size", "", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/util/List;I)[I", "Lcom/heytap/health/hr/para/PersonalData;", "q", "()Lcom/heytap/health/hr/para/PersonalData;", "Lcom/oplus/aiunit/vision/m80;", "algHeartRateDataList", "t", "(Ljava/util/List;)Ljava/util/List;", CmcdData.STREAMING_FORMAT_SS, "ssoid", "n", "", "v", "(Ljava/lang/String;)Ljava/util/Map;", "j", "Lcom/heytap/databaseengineservice/db/table/DBOneTimeSport;", "y", "limit", "x", "(Ljava/lang/String;JJI)Ljava/util/List;", "e", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHrOnlineLearningProcess.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HrOnlineLearningProcess.kt\ncom/heytap/databaseengineservice/store/dataalgprocess/HrOnlineLearningProcess\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,476:1\n1869#2,2:477\n1969#2,14:479\n739#2,9:493\n1869#2,2:506\n1869#2,2:508\n1869#2,2:510\n739#2,9:512\n37#3:502\n36#3,3:503\n37#3:521\n36#3,3:522\n37#3:525\n36#3,3:526\n37#3:529\n36#3,3:530\n*S KotlinDebug\n*F\n+ 1 HrOnlineLearningProcess.kt\ncom/heytap/databaseengineservice/store/dataalgprocess/HrOnlineLearningProcess\n*L\n89#1:477,2\n159#1:479,14\n188#1:493,9\n286#1:506,2\n294#1:508,2\n305#1:510,2\n348#1:512,9\n189#1:502\n189#1:503,3\n349#1:521\n349#1:522,3\n63#1:525\n63#1:526,3\n77#1:529\n77#1:530,3\n*E\n"})
/* loaded from: classes8.dex */
public final class HrOnlineLearningProcess extends mv8 {
    public static final void w(HrOnlineLearningProcess hrOnlineLearningProcess) {
        List<SportRecord> listU = hrOnlineLearningProcess.u();
        if (listU.isEmpty()) {
            wm4.c("HrOnlineLearningProcess", "no data for alg check");
            return;
        }
        int[] iArr = new int[listU.size()];
        List<SportRecord> list = listU;
        HrOnlineLearningAlgorithm.selectSportRecord((SportRecord[]) list.toArray(new SportRecord[0]), listU.size(), iArr);
        String string = Arrays.toString(iArr);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        wm4.c("HrOnlineLearningProcess", "outputArray: " + string);
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (iArr[i] == 1) {
                arrayList.add(listU.get(i));
            }
        }
        float[] fArrProcessHrOnlineLearning = HrOnlineLearningAlgorithm.processHrOnlineLearning(hrOnlineLearningProcess.c, (SportRecord[]) arrayList.toArray(new SportRecord[0]), arrayList.size(), hrOnlineLearningProcess.q());
        cr9 cr9VarE = q42.a.e();
        Intrinsics.checkNotNull(fArrProcessHrOnlineLearning);
        cr9VarE.h(fArrProcessHrOnlineLearning);
        wm4.c("HrOnlineLearningProcess", "process end...");
    }

    @Override // com.oplus.aiunit.vision.uo9
    public void a(@Nullable String deviceUniqueId, long startTime, long endTime, boolean needStat) {
        wm4.c("HrOnlineLearningProcess", "process start...");
        this.d.execute(new Runnable() { // from class: com.oplus.aiunit.vision.sh9
            @Override // java.lang.Runnable
            public final void run() {
                HrOnlineLearningProcess.w(this.i);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0078 A[Catch: Exception -> 0x0059, LOOP:1: B:25:0x0078->B:28:0x0099, LOOP_START, PHI: r2
  0x0078: PHI (r2v5 int) = (r2v4 int), (r2v6 int) binds: [B:23:0x0075, B:28:0x0099] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x0059, blocks: (B:10:0x001f, B:12:0x0031, B:13:0x0039, B:15:0x003f, B:18:0x004c, B:22:0x005f, B:25:0x0078, B:27:0x007b, B:21:0x005b), top: B:31:0x001f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<o80> i(String data) {
        List listEmptyList;
        String[] strArr;
        int i;
        int i2;
        f2b.o("HrOnlineLearningProcess", "buildAlgRecoveryHR");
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
                            o80 o80Var = new o80();
                            o80Var.d((long) Double.parseDouble(strArr[i2]));
                            o80Var.c((int) Double.parseDouble(strArr[i2 + 1]));
                            arrayList.add(o80Var);
                            i2 += i;
                        }
                    }
                }
            } catch (Exception e) {
                f2b.v("HrOnlineLearningProcess", "buildDetailData() e:" + e.getMessage());
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0078 A[Catch: Exception -> 0x0059, LOOP:1: B:25:0x0078->B:28:0x008b, LOOP_START, PHI: r2
  0x0078: PHI (r2v5 int) = (r2v4 int), (r2v6 int) binds: [B:23:0x0075, B:28:0x008b] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x0059, blocks: (B:10:0x001f, B:12:0x0031, B:13:0x0039, B:15:0x003f, B:18:0x004c, B:22:0x005f, B:25:0x0078, B:27:0x007b, B:21:0x005b), top: B:31:0x001f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<Integer> j(String data) {
        List listEmptyList;
        String[] strArr;
        int i;
        int i2;
        f2b.o("HrOnlineLearningProcess", "build detail data");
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
                f2b.v("HrOnlineLearningProcess", "buildDetailData() e:" + e.getMessage());
            }
        }
        return arrayList;
    }

    public final void k(String detailData, SportRecord sportRecord) {
        if (detailData == null || detailData.length() == 0) {
            return;
        }
        Map<String, String> mapV = v(detailData);
        List<Integer> listJ = j(mapV.get(RecordCombinedLineChart.KEY_HEART_RATE));
        List<Integer> listJ2 = j(mapV.get("hrPostData"));
        List<Integer> listJ3 = j(mapV.get("hrMotionPower"));
        List<Integer> listJ4 = j(mapV.get(RecordCombinedLineChart.KEY_PACE));
        List<Integer> listJ5 = j(mapV.get(RecordCombinedLineChart.KEY_STEP_CADENCE));
        List<Integer> listJ6 = j(mapV.get("elevation"));
        List<Integer> listJ7 = j(mapV.get("runningPower"));
        List<Integer> listJ8 = j(mapV.get("stanceTime"));
        List<Integer> listJ9 = j(mapV.get("verticalOscillation"));
        List<Integer> listJ10 = j(mapV.get("stanceBalance"));
        List<Integer> listJ11 = j(mapV.get("verticalRatio"));
        List<o80> listI = i(mapV.get("recoveryHeartRate"));
        Iterator it = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(listJ.size()), Integer.valueOf(listJ2.size()), Integer.valueOf(listJ3.size()), Integer.valueOf(listJ4.size()), Integer.valueOf(listJ5.size()), Integer.valueOf(listJ6.size()), Integer.valueOf(listJ7.size()), Integer.valueOf(listJ8.size()), Integer.valueOf(listJ9.size()), Integer.valueOf(listJ10.size()), Integer.valueOf(listJ11.size())}).iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            int iIntValue = ((Number) next).intValue();
            do {
                Object next2 = it.next();
                Object obj = next;
                int iIntValue2 = ((Number) next2).intValue();
                if (iIntValue < iIntValue2) {
                    iIntValue = iIntValue2;
                    next = next2;
                } else {
                    next = obj;
                }
            } while (it.hasNext());
        }
        int iIntValue3 = ((Number) next).intValue();
        sportRecord.hr = m(listJ, iIntValue3);
        sportRecord.postdata = m(listJ2, iIntValue3);
        sportRecord.motionAccPower = m(listJ3, iIntValue3);
        sportRecord.speed = m(listJ4, iIntValue3);
        sportRecord.stepFrequency = m(listJ5, iIntValue3);
        sportRecord.elevation = m(listJ6, iIntValue3);
        sportRecord.runningPower = m(listJ7, iIntValue3);
        sportRecord.stanceTime = m(listJ8, iIntValue3);
        sportRecord.verticalOscillation = m(listJ9, iIntValue3);
        sportRecord.stanceTimeBalance = m(listJ10, iIntValue3);
        sportRecord.verticalRatio = m(listJ11, iIntValue3);
        sportRecord.length = iIntValue3;
        sportRecord.recoveryHrRate = r(listI);
    }

    public final boolean l(String data) {
        if (data == null || data.length() == 0) {
            return false;
        }
        return !StringsKt.endsWith$default(data, ".pbce", false, 2, (Object) null);
    }

    public final int[] m(List<Integer> dataList, int size) {
        int[] iArr = new int[size];
        Arrays.fill(iArr, 0);
        int size2 = dataList.size();
        for (int i = 0; i < size2; i++) {
            iArr[i] = dataList.get(i).intValue();
        }
        return iArr;
    }

    public final List<m80> n(String ssoid) {
        int i = h55.i(System.currentTimeMillis());
        List<DBHeartRateDataStat> listE = this.b.Z().e(ssoid, h55.i(System.currentTimeMillis() - 518400000), i);
        ArrayList arrayList = new ArrayList();
        Intrinsics.checkNotNull(listE);
        for (DBHeartRateDataStat dBHeartRateDataStat : listE) {
            m80 m80Var = new m80();
            m80Var.c(dBHeartRateDataStat.getRestHeartRate());
            m80Var.d(dBHeartRateDataStat.getSleepBaseHeartRate());
            arrayList.add(m80Var);
        }
        return arrayList;
    }

    public final int o(List<o80> heartRates) {
        if (heartRates.isEmpty()) {
            return 0;
        }
        int recoveryHeartRate = heartRates.get(0).getRecoveryHeartRate();
        if (recoveryHeartRate <= 0) {
            int size = heartRates.size();
            for (int i = 1; i < size; i++) {
                if (heartRates.get(i).getRecoveryHeartRate() > 0) {
                    return heartRates.get(i).getRecoveryHeartRate();
                }
            }
        }
        return recoveryHeartRate;
    }

    public final int p(List<o80> heartRates) {
        int recoveryHeartRate = 0;
        if (!heartRates.isEmpty()) {
            long timestamp = heartRates.get(0).getTimestamp();
            int size = heartRates.size();
            int i = 1;
            while (true) {
                if (i >= size) {
                    break;
                }
                o80 o80Var = heartRates.get(i);
                if (o80Var.getTimestamp() - timestamp > 70000) {
                    break;
                }
                if (o80Var.getTimestamp() - timestamp >= 60000 && o80Var.getRecoveryHeartRate() > 0) {
                    recoveryHeartRate = o80Var.getRecoveryHeartRate();
                    break;
                }
                i++;
            }
            if (recoveryHeartRate <= 0) {
                for (int size2 = heartRates.size() - 1; size2 > 0; size2--) {
                    o80 o80Var2 = heartRates.get(size2);
                    if (o80Var2.getTimestamp() - timestamp < 50000) {
                        break;
                    }
                    if (o80Var2.getTimestamp() - timestamp <= 60000 && o80Var2.getRecoveryHeartRate() > 0) {
                        return o80Var2.getRecoveryHeartRate();
                    }
                }
            }
        }
        return recoveryHeartRate;
    }

    public final PersonalData q() {
        UserParaForStaticCal userParaForStaticCalF = r5l.f(this.b.h1().query(this.c));
        PersonalData personalData = new PersonalData();
        personalData.gender = !Intrinsics.areEqual(UserInfo.SEX_FEMALE, userParaForStaticCalF.getGender()) ? 1 : 0;
        personalData.age = r5l.b(userParaForStaticCalF.getBirthday(), h55.i(System.currentTimeMillis()));
        personalData.height = userParaForStaticCalF.getHeight();
        personalData.weight = userParaForStaticCalF.getWeight();
        String ssoid = this.c;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        List<m80> listN = n(ssoid);
        personalData.restingHr = CollectionsKt.toIntArray(s(listN));
        personalData.sleepHr = CollectionsKt.toIntArray(t(listN));
        return personalData;
    }

    public final float r(List<o80> valueList) {
        return (float) ((o(valueList) - p(valueList)) / 10.0d);
    }

    public final List<Integer> s(List<m80> algHeartRateDataList) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = algHeartRateDataList.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((m80) it.next()).getRestHeartRate()));
        }
        return arrayList;
    }

    public final List<Integer> t(List<m80> algHeartRateDataList) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = algHeartRateDataList.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((m80) it.next()).getSleepBaseHeartRate()));
        }
        return arrayList;
    }

    public final List<SportRecord> u() {
        ArrayList arrayList = new ArrayList();
        String ssoid = this.c;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        for (DBOneTimeSport dBOneTimeSport : y(ssoid)) {
            SportRecord sportRecord = new SportRecord();
            SportMetaData sportMetaData = (SportMetaData) nk8.a(dBOneTimeSport.getMetaData(), SportMetaData.class);
            RunExtra runExtra = (RunExtra) nk8.a(sportMetaData.getRunExtra(), RunExtra.class);
            sportRecord.kilometer = sportMetaData.getTotalDistance() / 1000;
            if (runExtra != null) {
                sportRecord.vo2max = (int) runExtra.getVo2max();
                sportRecord.lactate = runExtra.getLactateHrm();
                Long realFeelTemp = runExtra.getRealFeelTemp();
                sportRecord.temperature = realFeelTemp != null ? (int) realFeelTemp.longValue() : 0;
                Long humidity = runExtra.getHumidity();
                sportRecord.humidity = humidity != null ? (int) humidity.longValue() : 0;
            }
            sportRecord.time = (int) (dBOneTimeSport.getStartTimestamp() / 1000);
            sportRecord.motionType = dBOneTimeSport.getSportMode();
            String data = dBOneTimeSport.getData();
            if (data != null && data.length() != 0) {
                if (l(dBOneTimeSport.getData())) {
                    k(cgl.N(dBOneTimeSport.getData()), sportRecord);
                } else {
                    OneTimeSport oneTimeSportU = i25.a.u(dBOneTimeSport);
                    qq9.d dVarJ = q42.a.j();
                    String data2 = oneTimeSportU.getData();
                    Intrinsics.checkNotNullExpressionValue(data2, "getData(...)");
                    OneTimeSport oneTimeSportN = dVarJ.N(data2);
                    if (oneTimeSportN != null) {
                        k(oneTimeSportN.getData(), sportRecord);
                    }
                }
            }
            arrayList.add(sportRecord);
        }
        return arrayList;
    }

    public final Map<String, String> v(String data) {
        try {
            Object objFromJson = new Gson().fromJson(data, new TypeToken<Map<String, ? extends String>>() { // from class: com.heytap.databaseengineservice.store.dataalgprocess.HrOnlineLearningProcess$parseData$1
            }.getType());
            Intrinsics.checkNotNull(objFromJson);
            return (Map) objFromJson;
        } catch (Exception e) {
            f2b.g("HrOnlineLearningProcess", "parseData Exception :" + e.getMessage());
            return new HashMap();
        }
    }

    public final List<DBOneTimeSport> x(String ssoid, long startTime, long endTime, int limit) {
        List<DBOneTimeSport> listP = this.b.S0().p(new SimpleSQLiteQuery("SELECT * FROM DBOneTimeSport WHERE ssoid = ? AND start_time >= ? AND start_time <= ? AND display != 2 AND device_category NOT IN ('Phone','mobile','') AND sport_mode != 38 ORDER BY CASE WHEN sport_mode IN (909,10,13,14,15,16,17,18,21,22,37,2) THEN 5 WHEN sport_mode = 40 THEN 4 WHEN sport_mode IN (1,19) THEN 3 WHEN sport_mode IN (3,34) THEN 2 ELSE 1 END DESC, start_time DESC LIMIT ?", new Object[]{ssoid, Long.valueOf(startTime), Long.valueOf(endTime), Integer.valueOf(limit)}));
        Intrinsics.checkNotNullExpressionValue(listP, "queryByPriorityWithTimeRange(...)");
        return listP;
    }

    public final List<DBOneTimeSport> y(String ssoid) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = jCurrentTimeMillis - 7776000000L;
        List<DBOneTimeSport> arrayList = new ArrayList<>();
        try {
            arrayList.addAll(x(ssoid, j, jCurrentTimeMillis, 40));
            for (long j2 = j; arrayList.size() < 40 && j2 > 0; j2 = 0) {
                List<DBOneTimeSport> listX = x(ssoid, 0L, j2, 40 - arrayList.size());
                if (listX.isEmpty()) {
                    break;
                }
                arrayList.addAll(listX);
            }
            if (arrayList.size() > 40) {
                arrayList = arrayList.subList(0, 40);
            }
            wm4.c("HrOnlineLearningProcess", "querySportRecordsByPriority: found " + arrayList.size() + " records for ssoid:" + ssoid);
            return arrayList;
        } catch (Exception e) {
            wm4.b("HrOnlineLearningProcess", "querySportRecordsByPriority error: " + e.getMessage());
            return arrayList;
        }
    }
}
