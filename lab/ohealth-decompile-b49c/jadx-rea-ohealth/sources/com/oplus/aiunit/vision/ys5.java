package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.databaseengine.model.DisturbSleep;
import com.heytap.databaseengine.model.SegmentSleepPara;
import com.heytap.databaseengine.model.SleepCheckResult;
import com.heytap.databaseengine.model.SleepDataStat;
import com.heytap.databaseengineservice.db.table.DBSleep;
import com.heytap.databaseengineservice.db.table.DBSleepDataStat;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalAchievement;
import com.heytap.health.device_data_sync.IDataSyncService;
import com.heytap.health.device_data_sync.data_sync.SleepCalibrationItem;
import com.heytap.health.device_data_sync.data_sync.SleepFixDataItem;
import com.heytap.health.device_settings.setting.IDeviceSettingService;
import com.heytap.health.health.sleep.DisturbService;
import com.heytap.health.sleepcheck.result.SleepCheckAndSleepScoreResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00142\u00020\u00012\u00020\u0002:\u0001\u0014B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u001f\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ=\u0010&\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\r2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\rH\u0016¢\u0006\u0004\b&\u0010'J%\u0010,\u001a\b\u0012\u0004\u0012\u00020+0\u001e2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020(H\u0016¢\u0006\u0004\b,\u0010-J=\u0010.\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\r2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\rH\u0002¢\u0006\u0004\b.\u0010'J\u0017\u0010/\u001a\u00020\n2\u0006\u0010%\u001a\u00020\rH\u0002¢\u0006\u0004\b/\u00100J5\u00105\u001a\u00020\u00072\u0006\u00101\u001a\u00020(2\u0006\u0010$\u001a\u00020#2\f\u00104\u001a\b\u0012\u0004\u0012\u000203022\u0006\u0010\u0017\u001a\u00020\u0012H\u0002¢\u0006\u0004\b5\u00106J-\u00109\u001a\u00020\u00072\u0006\u0010$\u001a\u00020#2\f\u00108\u001a\b\u0012\u0004\u0012\u000207022\u0006\u0010\u0017\u001a\u00020\u0012H\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010=\u001a\u00020\u00072\u0006\u0010<\u001a\u00020;H\u0002¢\u0006\u0004\b=\u0010>JE\u0010@\u001a\u00020\u00072\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u000e\u00108\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001070\u001e2\u0006\u0010?\u001a\u00020;2\u0006\u00101\u001a\u00020(2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b@\u0010AJ7\u0010C\u001a\u00020\u00072\u0006\u0010B\u001a\u00020;2\u000e\u00108\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001070\u001e2\u0006\u00101\u001a\u00020(2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\bC\u0010DJS\u0010H\u001a\u00020\u00072\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\f\u00104\u001a\b\u0012\u0004\u0012\u0002030\u001e2\u0006\u0010?\u001a\u00020;2\u000e\u0010G\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010F0E2\u0006\u00101\u001a\u00020(2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\bH\u0010IJ?\u0010K\u001a\u00020\u00072\u0006\u0010B\u001a\u00020;2\u000e\u0010G\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010F0E2\u0006\u0010J\u001a\u00020\u00122\u0006\u00101\u001a\u00020(2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\bK\u0010L¨\u0006M"}, d2 = {"Lcom/oplus/aiunit/vision/ys5;", "Lcom/oplus/aiunit/vision/dr9;", "Lcom/oplus/aiunit/vision/cr9;", "<init>", "()V", "", "floatArray", "", CmcdData.STREAMING_FORMAT_HLS, "([F)V", "", "e", "()Z", "", "b", "()Ljava/lang/String;", "", DBPhysicalMentalAchievement.LEVEL, "", "date", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(BI)V", IDeviceEvent.FLAG_MAC, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;)I", "d", "score", "g", "(II)V", "ssoid", "", "Lcom/heytap/databaseengineservice/db/table/DBSleep;", "dbSleepList", "", "sleepStatus", "Lcom/heytap/health/sleepcheck/result/SleepCheckAndSleepScoreResult;", "sleepCheckAndSleepScoreResult", "dataClient", "c", "(Ljava/lang/String;Ljava/util/List;[SLcom/heytap/health/sleepcheck/result/SleepCheckAndSleepScoreResult;Ljava/lang/String;)V", "", "startTime", "endTime", "Lcom/heytap/databaseengine/model/DisturbSleep;", "f", "(JJ)Ljava/util/List;", "u", "y", "(Ljava/lang/String;)Z", "firstSleepDataTime", "", "Lcom/heytap/health/device_data_sync/data_sync/SleepFixDataItem;", "sleepFixDataItemList", "r", "(JLcom/heytap/health/sleepcheck/result/SleepCheckAndSleepScoreResult;Ljava/util/List;I)V", "Lcom/heytap/health/device_data_sync/data_sync/SleepCalibrationItem;", "sleepCalibrationItems", CmcdData.STREAMING_FORMAT_SS, "(Lcom/heytap/health/sleepcheck/result/SleepCheckAndSleepScoreResult;Ljava/util/List;I)V", "Lcom/heytap/databaseengineservice/db/table/DBSleepDataStat;", "checkedStat", "v", "(Lcom/heytap/databaseengineservice/db/table/DBSleepDataStat;)V", "checkStat", ExifInterface.LONGITUDE_EAST, "(Ljava/util/List;Ljava/util/List;Lcom/heytap/databaseengineservice/db/table/DBSleepDataStat;J[S)V", "dbSleepDataStat", "t", "(Lcom/heytap/databaseengineservice/db/table/DBSleepDataStat;Ljava/util/List;J[S)V", "", "Lcom/heytap/databaseengine/model/SegmentSleepPara;", "segmentSleepParas", "z", "(Ljava/util/List;Ljava/util/List;Lcom/heytap/databaseengineservice/db/table/DBSleepDataStat;[Lcom/heytap/databaseengine/model/SegmentSleepPara;J[S)V", TypedValues.Custom.S_INT, "D", "(Lcom/heytap/databaseengineservice/db/table/DBSleepDataStat;[Lcom/heytap/databaseengine/model/SegmentSleepPara;IJ[S)V", "depend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class ys5 implements dr9, cr9 {
    public static final void A(ys5 ys5Var, final DBSleepDataStat dBSleepDataStat, SegmentSleepPara[] segmentSleepParaArr, long j, short[] sArr, List list, List list2, int i) throws JSONException {
        if (i > -1) {
            try {
                wm4.c("DeviceDelegateImpl", "send sleep fix data to device result: " + i);
                ys5Var.D(dBSleepDataStat, segmentSleepParaArr, i, j, sArr);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(SleepDataStat.SLEEP_CHECK_RESULT_DEVICE_USED, i);
                jSONObject.put(SleepDataStat.RESULT_NEED_SEND_TO_DEVICE, "0_");
                jSONObject.put(SleepDataStat.SLEEP_CHECK_RESULT_SENT, "1_" + nk8.g(list));
                dBSleepDataStat.setMetadata(cgl.O(dBSleepDataStat.getMetadata(), jSONObject.toString()));
                wm4.a("DeviceDelegateImpl", "check sleep data result update: " + dBSleepDataStat);
                iw8.e("DeviceDImpl").execute(new Runnable() { // from class: com.oplus.aiunit.vision.ws5
                    @Override // java.lang.Runnable
                    public final void run() {
                        ys5.B(dBSleepDataStat);
                    }
                });
                return;
            } catch (JSONException e) {
                wm4.b("DeviceDelegateImpl", "sleepCheckResult device used check data JSONException e: " + e.getMessage());
                return;
            }
        }
        if (i != -100000) {
            wm4.c("DeviceDelegateImpl", "send sleep result from device: false");
            try {
                final DBSleepDataStat dBSleepDataStatC = new afj().c(list2);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(SleepDataStat.RESULT_NEED_SEND_TO_DEVICE, "1_" + nk8.g(dBSleepDataStat));
                jSONObject2.put(SleepDataStat.SLEEP_CHECK_RESULT_SENT, "0_" + nk8.g(list));
                dBSleepDataStatC.setMetadata(cgl.O(dBSleepDataStat.getMetadata(), jSONObject2.toString()));
                wm4.a("DeviceDelegateImpl", "updateNewCheckData sleep calibration data not success update: " + dBSleepDataStatC.getMetadata());
                iw8.e("DeviceDImpl").execute(new Runnable() { // from class: com.oplus.aiunit.vision.xs5
                    @Override // java.lang.Runnable
                    public final void run() {
                        ys5.C(dBSleepDataStatC);
                    }
                });
            } catch (JSONException e2) {
                wm4.b("DeviceDelegateImpl", "sleepCheckResult device used check data JSONException e: " + e2.getMessage());
            }
        }
    }

    public static final void B(DBSleepDataStat dBSleepDataStat) {
        uck.b(1011).a(CollectionsKt.listOf(dBSleepDataStat), false);
    }

    public static final void C(DBSleepDataStat dBSleepDataStat) {
        uck.b(1011).a(CollectionsKt.listOf(dBSleepDataStat), false);
    }

    public static final void F(ys5 ys5Var, final DBSleepDataStat dBSleepDataStat, List list, long j, short[] sArr, List list2, int i) throws JSONException {
        ys5Var.t(dBSleepDataStat, list, j, sArr);
        if (i == 100000) {
            try {
                wm4.c("DeviceDelegateImpl", "updateNewCheckData send sleep calibration data to device result: " + i);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(SleepDataStat.RESULT_NEED_SEND_TO_DEVICE, "0_");
                jSONObject.put(SleepDataStat.SLEEP_CALIBRATION_RESULT_SENT, "1_" + nk8.g(list));
                dBSleepDataStat.setMetadata(cgl.O(dBSleepDataStat.getMetadata(), jSONObject.toString()));
                wm4.a("DeviceDelegateImpl", "updateNewCheckData sleep calibration data result update: " + dBSleepDataStat.getMetadata());
                iw8.e("DeviceDImpl").execute(new Runnable() { // from class: com.oplus.aiunit.vision.us5
                    @Override // java.lang.Runnable
                    public final void run() {
                        ys5.G(dBSleepDataStat);
                    }
                });
                return;
            } catch (JSONException e) {
                wm4.b("DeviceDelegateImpl", "sleepCheckResult device used check data JSONException e: " + e.getMessage());
                return;
            }
        }
        if (i != -100000 || (!list2.isEmpty() && ((DBSleep) list2.get(0)).getDataVersion() == 12)) {
            wm4.c("DeviceDelegateImpl", "updateNewCheckData send sleep calibration result from device: false");
            try {
                wm4.c("DeviceDelegateImpl", "updateNewCheckData send sleep calibration data to device result: " + i);
                final DBSleepDataStat dBSleepDataStatC = new afj().c(list2);
                JSONObject jSONObject2 = new JSONObject();
                if (i == 0) {
                    jSONObject2.put(SleepDataStat.RESULT_NEED_SEND_TO_DEVICE, "0_");
                } else {
                    jSONObject2.put(SleepDataStat.RESULT_NEED_SEND_TO_DEVICE, "1_" + nk8.g(dBSleepDataStat));
                }
                jSONObject2.put(SleepDataStat.SLEEP_CALIBRATION_RESULT_SENT, "0_" + nk8.g(list));
                dBSleepDataStatC.setMetadata(cgl.O(dBSleepDataStat.getMetadata(), jSONObject2.toString()));
                wm4.a("DeviceDelegateImpl", "updateNewCheckData sleep calibration data not success update: " + dBSleepDataStatC.getMetadata());
                iw8.e("DeviceDImpl").execute(new Runnable() { // from class: com.oplus.aiunit.vision.vs5
                    @Override // java.lang.Runnable
                    public final void run() {
                        ys5.H(dBSleepDataStatC);
                    }
                });
            } catch (JSONException e2) {
                wm4.b("DeviceDelegateImpl", "sleepCheckResult device used check data JSONException e: " + e2.getMessage());
            }
        }
    }

    public static final void G(DBSleepDataStat dBSleepDataStat) {
        uck.b(1011).a(CollectionsKt.listOf(dBSleepDataStat), false);
    }

    public static final void H(DBSleepDataStat dBSleepDataStat) {
        uck.b(1011).a(CollectionsKt.listOf(dBSleepDataStat), false);
    }

    public static final void w(int i) {
        if (i != 100000) {
            f2b.o("DeviceDelegateImpl", "sendOsaLevelToDevice send osa level result from device: false");
            return;
        }
        f2b.o("DeviceDelegateImpl", "sendOsaLevelToDevice send osa level to device result: " + i);
    }

    public static final void x(int i) {
        if (i != 100000) {
            wm4.c("DeviceDelegateImpl", "updateNewCheckData send sleep check score result from device: false");
            return;
        }
        wm4.c("DeviceDelegateImpl", "updateNewCheckData send sleep check score to device result: " + i);
    }

    public final void D(DBSleepDataStat dbSleepDataStat, SegmentSleepPara[] segmentSleepParas, int integer, long firstSleepDataTime, short[] sleepStatus) {
        int i;
        SegmentSleepPara[] segmentSleepParaArr = segmentSleepParas;
        long fallAsleep = dbSleepDataStat.getFallAsleep();
        long sleepOut = dbSleepDataStat.getSleepOut();
        int length = segmentSleepParaArr.length;
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        long j4 = 0;
        int i2 = 0;
        boolean z = true;
        while (i2 < length) {
            SegmentSleepPara segmentSleepPara = segmentSleepParaArr[i2];
            Intrinsics.checkNotNull(segmentSleepPara);
            int sleepOutPoint = segmentSleepPara.getSleepOutPoint() - segmentSleepPara.getSleepInPoint();
            int i3 = length;
            long j5 = j;
            if (((integer >> i2) & 1) == 1) {
                wm4.c("DeviceDelegateImpl", "update fallAsleep and sleep out");
                if (segmentSleepPara.getCheckInSleepPoint() + segmentSleepPara.getCheckOutSleepPoint() <= sleepOutPoint) {
                    if (z) {
                        i = 1;
                        fallAsleep = cgl.g(firstSleepDataTime + ((segmentSleepPara.getSleepInPoint() + segmentSleepPara.getCheckInSleepPoint()) * 60000), true);
                        z = false;
                    } else {
                        i = 1;
                    }
                    sleepOut = cgl.g(firstSleepDataTime + (((segmentSleepPara.getSleepOutPoint() + i) - segmentSleepPara.getCheckOutSleepPoint()) * 60000), false);
                }
            } else {
                wm4.c("DeviceDelegateImpl", "seg indexInterval:" + sleepOutPoint);
                int i4 = sleepOutPoint + 1;
                int iCoerceAtMost = RangesKt.coerceAtMost(segmentSleepPara.getCheckInSleepPoint(), i4);
                for (int i5 = 0; i5 < iCoerceAtMost; i5++) {
                    short s = (short) (sleepStatus[segmentSleepPara.getSleepInPoint() + i5] & 7);
                    if (s == 0 || s == 4) {
                        j4++;
                    } else if (s == 1) {
                        j2++;
                    } else if (s == 2) {
                        j5++;
                    } else if (s == 3) {
                        j3++;
                    }
                }
                int iCoerceAtMost2 = RangesKt.coerceAtMost(segmentSleepPara.getCheckOutSleepPoint(), RangesKt.coerceAtLeast(i4 - segmentSleepPara.getCheckInSleepPoint(), 0));
                for (int i6 = 0; i6 < iCoerceAtMost2; i6++) {
                    short s2 = (short) (sleepStatus[segmentSleepPara.getSleepOutPoint() - i6] & 7);
                    if (s2 == 0 || s2 == 4) {
                        j4++;
                    } else if (s2 == 1) {
                        j2++;
                    } else if (s2 == 2) {
                        j5++;
                    } else if (s2 == 3) {
                        j3++;
                    }
                }
            }
            j = j5;
            i2++;
            segmentSleepParaArr = segmentSleepParas;
            length = i3;
        }
        long j6 = j;
        dbSleepDataStat.setFallAsleep(fallAsleep);
        dbSleepDataStat.setTotalSleepTime(dbSleepDataStat.getTotalSleepTime() + j6 + j2 + j3);
        dbSleepDataStat.setTotalDeepSleepTime(dbSleepDataStat.getTotalDeepSleepTime() + j6);
        dbSleepDataStat.setTotalLightlySleepTime(dbSleepDataStat.getTotalLightlySleepTime() + j2);
        dbSleepDataStat.setTotalRemTime(dbSleepDataStat.getTotalRemTime() + j3);
        dbSleepDataStat.setTotalWakeUpTime(dbSleepDataStat.getTotalWakeUpTime() + j4);
        dbSleepDataStat.setSleepOut(sleepOut);
    }

    public final void E(final List<? extends DBSleep> dbSleepList, final List<? extends SleepCalibrationItem> sleepCalibrationItems, final DBSleepDataStat checkStat, final long firstSleepDataTime, final short[] sleepStatus) {
        wm4.c("DeviceDelegateImpl", "updateNewCheckData send calibration sleep data to device: " + sleepCalibrationItems);
        if (l80.b(sleepCalibrationItems)) {
            wm4.c("DeviceDelegateImpl", "updateNewCheckData sleep data is null or empty");
        } else {
            ((IDataSyncService) u1.c().g(IDataSyncService.class)).K2(sleepCalibrationItems, new ci3() { // from class: com.oplus.aiunit.vision.ss5
                @Override // com.oplus.aiunit.vision.ci3
                public final void onResult(Object obj) throws JSONException {
                    ys5.F(this.a, checkStat, sleepCalibrationItems, firstSleepDataTime, sleepStatus, dbSleepList, ((Integer) obj).intValue());
                }
            });
        }
    }

    @Override // com.oplus.aiunit.vision.cr9
    public void a(byte level, int date) {
        ((IDataSyncService) u1.c().g(IDataSyncService.class)).J0(level, (int) (h55.a(date) / 1000), new ci3() { // from class: com.oplus.aiunit.vision.qs5
            @Override // com.oplus.aiunit.vision.ci3
            public final void onResult(Object obj) {
                ys5.w(((Integer) obj).intValue());
            }
        });
    }

    @Override // com.oplus.aiunit.vision.dr9
    @NotNull
    public String b() {
        return "NAP_SUNSHINEDURATION";
    }

    @Override // com.oplus.aiunit.vision.cr9
    public void c(@NotNull String ssoid, @NotNull List<? extends DBSleep> dbSleepList, @NotNull short[] sleepStatus, @NotNull SleepCheckAndSleepScoreResult sleepCheckAndSleepScoreResult, @NotNull String dataClient) throws JSONException {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        Intrinsics.checkNotNullParameter(dbSleepList, "dbSleepList");
        Intrinsics.checkNotNullParameter(sleepStatus, "sleepStatus");
        Intrinsics.checkNotNullParameter(sleepCheckAndSleepScoreResult, "sleepCheckAndSleepScoreResult");
        Intrinsics.checkNotNullParameter(dataClient, "dataClient");
        u(ssoid, dbSleepList, sleepStatus, sleepCheckAndSleepScoreResult, dataClient);
    }

    @Override // com.oplus.aiunit.vision.cr9
    public int d(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        return ((IDataSyncService) u1.c().g(IDataSyncService.class)).d(mac);
    }

    @Override // com.oplus.aiunit.vision.dr9
    public boolean e() {
        Object objNavigation = u1.c().a("/settings/device/DeviceSettingServiceImpl").navigation();
        IDeviceSettingService iDeviceSettingService = objNavigation instanceof IDeviceSettingService ? (IDeviceSettingService) objNavigation : null;
        return iDeviceSettingService != null && iDeviceSettingService.b();
    }

    @Override // com.oplus.aiunit.vision.cr9
    @NotNull
    public List<DisturbSleep> f(long startTime, long endTime) {
        List<DisturbSleep> listS0 = ((DisturbService) u1.c().g(DisturbService.class)).s0(startTime, endTime);
        Intrinsics.checkNotNullExpressionValue(listS0, "queryDisturbData(...)");
        return listS0;
    }

    @Override // com.oplus.aiunit.vision.cr9
    public void g(int score, int date) {
        ((IDataSyncService) u1.c().g(IDataSyncService.class)).B1(score, (int) (h55.a(date) / 1000), new ci3() { // from class: com.oplus.aiunit.vision.rs5
            @Override // com.oplus.aiunit.vision.ci3
            public final void onResult(Object obj) {
                ys5.x(((Integer) obj).intValue());
            }
        });
    }

    @Override // com.oplus.aiunit.vision.cr9
    public void h(@NotNull float[] floatArray) {
        Intrinsics.checkNotNullParameter(floatArray, "floatArray");
    }

    @Override // com.oplus.aiunit.vision.cr9
    public int i(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        return ((IDataSyncService) u1.c().g(IDataSyncService.class)).i(mac);
    }

    public final void r(long firstSleepDataTime, SleepCheckAndSleepScoreResult sleepCheckAndSleepScoreResult, List<SleepFixDataItem> sleepFixDataItemList, int i) {
        if (i >= 5) {
            wm4.d("DeviceDelegateImpl", "buildDataSendToDevice data seg big than 5!");
            return;
        }
        com.heytap.health.sleepcheck.result.SegmentSleepPara segmentSleepPara = sleepCheckAndSleepScoreResult.segmentSleepParas[i];
        int i2 = segmentSleepPara.check_inSleepPoint;
        int i3 = segmentSleepPara.check_outSleepPoint;
        int i4 = segmentSleepPara.check_sleepLatency;
        SleepFixDataItem sleepFixDataItem = new SleepFixDataItem();
        long j = 1000;
        sleepFixDataItem.setSleepOriginalInTime((int) (((sleepCheckAndSleepScoreResult.segmentInfo[i][0] * 60000) + firstSleepDataTime) / j));
        sleepFixDataItem.setSleepOriginalOutTime((int) (((sleepCheckAndSleepScoreResult.segmentInfo[i][1] * 60000) + firstSleepDataTime) / j));
        int i5 = sleepCheckAndSleepScoreResult.segmentInfo[i][0];
        sleepFixDataItem.setSleepInTime((int) (((RangesKt.coerceAtLeast(i2 + i5, i5) * 60000) + firstSleepDataTime) / j));
        int i6 = sleepCheckAndSleepScoreResult.segmentInfo[i][1];
        sleepFixDataItem.setSleepOutTime((int) (((RangesKt.coerceAtMost(i6 - i3, i6) * 60000) + firstSleepDataTime) / j));
        sleepFixDataItem.setSleepCost(i4);
        sleepFixDataItem.setLastSleepTime((int) (((sleepCheckAndSleepScoreResult.segmentInfo[i][1] * 60000) + firstSleepDataTime) / j));
        sleepFixDataItemList.add(sleepFixDataItem);
    }

    public final void s(SleepCheckAndSleepScoreResult sleepCheckAndSleepScoreResult, List<SleepCalibrationItem> sleepCalibrationItems, int i) {
        if (i >= 20) {
            wm4.d("DeviceDelegateImpl", "buildNewProtocolDataToDevice data seg big than 20!");
            return;
        }
        int i2 = sleepCheckAndSleepScoreResult.segmentSleepParas[i].check_num;
        for (int i3 = 0; i3 < i2; i3++) {
            SleepCalibrationItem sleepCalibrationItem = new SleepCalibrationItem();
            long j = 1000;
            sleepCalibrationItem.setStartTimestamp((int) (sleepCheckAndSleepScoreResult.segmentSleepParas[i].check_start_finish_ts[0][i3] / j));
            sleepCalibrationItem.setEndTimestamp((int) (sleepCheckAndSleepScoreResult.segmentSleepParas[i].check_start_finish_ts[1][i3] / j));
            sleepCalibrationItems.add(sleepCalibrationItem);
        }
    }

    public final void t(DBSleepDataStat dbSleepDataStat, List<? extends SleepCalibrationItem> sleepCalibrationItems, long firstSleepDataTime, short[] sleepStatus) {
        Iterator<? extends SleepCalibrationItem> it = sleepCalibrationItems.iterator();
        while (it.hasNext()) {
            Intrinsics.checkNotNull(it.next());
            if (r10.getStartTimestamp() * 1000 == firstSleepDataTime) {
                dbSleepDataStat.setFallAsleep(cgl.g((r10.getEndTimestamp() * 1000) + 60000, true));
            }
            long j = 60000;
            if ((r10.getEndTimestamp() * 1000) + j == (sleepStatus.length * j) + firstSleepDataTime) {
                dbSleepDataStat.setSleepOut(cgl.g(r10.getStartTimestamp() * 1000, false));
            }
        }
    }

    public final void u(String ssoid, List<? extends DBSleep> dbSleepList, short[] sleepStatus, SleepCheckAndSleepScoreResult sleepCheckAndSleepScoreResult, String dataClient) throws JSONException {
        JSONObject jSONObject;
        wm4.c("DeviceDelegateImpl", "processCheckResult() sleepCheckAndSleepScoreResult: " + sleepCheckAndSleepScoreResult);
        int i = sleepCheckAndSleepScoreResult.sleepScore;
        int i2 = sleepCheckAndSleepScoreResult.sleepScoreCheck;
        long startTimestamp = dbSleepList.get(0).getStartTimestamp();
        String deviceUniqueId = dbSleepList.get(0).getDeviceUniqueId();
        Intrinsics.checkNotNullExpressionValue(deviceUniqueId, "getDeviceUniqueId(...)");
        int i3 = h55.i(h55.p(startTimestamp));
        SleepCheckResult sleepCheckResult = new SleepCheckResult();
        sleepCheckResult.setSleepScore(i);
        sleepCheckResult.setSleepScoreCheck(i2);
        sleepCheckResult.setTotalSleepMinutes(sleepCheckAndSleepScoreResult.totalSleepMinutes);
        sleepCheckResult.setSegment(sleepCheckAndSleepScoreResult.segment);
        sleepCheckResult.setSegmentInfo(sleepCheckAndSleepScoreResult.segmentInfo);
        SegmentSleepPara[] segmentSleepParaArr = new SegmentSleepPara[sleepCheckAndSleepScoreResult.segment];
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i4 = sleepCheckAndSleepScoreResult.segment;
        long j = startTimestamp;
        long j2 = 0;
        int i5 = 0;
        long j3 = 0;
        long j4 = 0;
        long j5 = 0;
        ArrayList arrayList3 = arrayList2;
        long j6 = 0;
        while (i5 < i4) {
            ArrayList arrayList4 = arrayList3;
            com.heytap.health.sleepcheck.result.SegmentSleepPara segmentSleepPara = sleepCheckAndSleepScoreResult.segmentSleepParas[i5];
            ArrayList arrayList5 = arrayList;
            int i6 = segmentSleepPara.check_inSleepPoint;
            int i7 = i4;
            int i8 = segmentSleepPara.check_outSleepPoint;
            int i9 = segmentSleepPara.check_sleepLatency;
            SegmentSleepPara segmentSleepPara2 = new SegmentSleepPara();
            segmentSleepParaArr[i5] = segmentSleepPara2;
            Intrinsics.checkNotNull(segmentSleepPara2);
            int i10 = i5;
            segmentSleepPara2.setSleepInPoint(sleepCheckAndSleepScoreResult.segmentSleepParas[i10].sleepInPoint);
            SegmentSleepPara segmentSleepPara3 = segmentSleepParaArr[i10];
            Intrinsics.checkNotNull(segmentSleepPara3);
            segmentSleepPara3.setSleepOutPoint(sleepCheckAndSleepScoreResult.segmentSleepParas[i10].sleepOutPoint);
            SegmentSleepPara segmentSleepPara4 = segmentSleepParaArr[i10];
            Intrinsics.checkNotNull(segmentSleepPara4);
            segmentSleepPara4.setSleepMinutes(sleepCheckAndSleepScoreResult.segmentSleepParas[i10].sleepMinutes);
            SegmentSleepPara segmentSleepPara5 = segmentSleepParaArr[i10];
            Intrinsics.checkNotNull(segmentSleepPara5);
            segmentSleepPara5.setDeepMinutes(sleepCheckAndSleepScoreResult.segmentSleepParas[i10].deepMinutes);
            SegmentSleepPara segmentSleepPara6 = segmentSleepParaArr[i10];
            Intrinsics.checkNotNull(segmentSleepPara6);
            segmentSleepPara6.setLowMinutes(sleepCheckAndSleepScoreResult.segmentSleepParas[i10].lowMinutes);
            SegmentSleepPara segmentSleepPara7 = segmentSleepParaArr[i10];
            Intrinsics.checkNotNull(segmentSleepPara7);
            segmentSleepPara7.setRemMinutes(sleepCheckAndSleepScoreResult.segmentSleepParas[i10].remMinutes);
            SegmentSleepPara segmentSleepPara8 = segmentSleepParaArr[i10];
            Intrinsics.checkNotNull(segmentSleepPara8);
            segmentSleepPara8.setWakeMinutes(sleepCheckAndSleepScoreResult.segmentSleepParas[i10].wakeMinutes);
            SegmentSleepPara segmentSleepPara9 = segmentSleepParaArr[i10];
            Intrinsics.checkNotNull(segmentSleepPara9);
            segmentSleepPara9.setWakeCount(sleepCheckAndSleepScoreResult.segmentSleepParas[i10].wakeCount);
            SegmentSleepPara segmentSleepPara10 = segmentSleepParaArr[i10];
            Intrinsics.checkNotNull(segmentSleepPara10);
            segmentSleepPara10.setCheckInSleepPoint(i6);
            SegmentSleepPara segmentSleepPara11 = segmentSleepParaArr[i10];
            Intrinsics.checkNotNull(segmentSleepPara11);
            segmentSleepPara11.setCheckOutSleepPoint(i8);
            SegmentSleepPara segmentSleepPara12 = segmentSleepParaArr[i10];
            Intrinsics.checkNotNull(segmentSleepPara12);
            segmentSleepPara12.setCheckSleepLatency(i9);
            com.heytap.health.sleepcheck.result.SegmentSleepPara segmentSleepPara13 = sleepCheckAndSleepScoreResult.segmentSleepParas[i10];
            long j7 = j6 + segmentSleepPara13.sleepMinutes;
            j2 += segmentSleepPara13.deepMinutes;
            j4 += segmentSleepPara13.lowMinutes;
            j5 += segmentSleepPara13.remMinutes;
            j3 += segmentSleepPara13.wakeMinutes;
            long j8 = j;
            r(j8, sleepCheckAndSleepScoreResult, arrayList5, i10);
            SegmentSleepPara segmentSleepPara14 = segmentSleepParaArr[i10];
            Intrinsics.checkNotNull(segmentSleepPara14);
            segmentSleepPara14.setCheckNum(sleepCheckAndSleepScoreResult.segmentSleepParas[i10].check_num);
            SegmentSleepPara segmentSleepPara15 = segmentSleepParaArr[i10];
            Intrinsics.checkNotNull(segmentSleepPara15);
            segmentSleepPara15.setCheckStartFinishTs(sleepCheckAndSleepScoreResult.segmentSleepParas[i10].check_start_finish_ts);
            s(sleepCheckAndSleepScoreResult, arrayList4, i10);
            i5 = i10 + 1;
            j = j8;
            arrayList3 = arrayList4;
            arrayList = arrayList5;
            i4 = i7;
            j6 = j7;
        }
        ArrayList arrayList6 = arrayList3;
        ArrayList arrayList7 = arrayList;
        long j9 = j;
        sleepCheckResult.setSegmentSleepParas(segmentSleepParaArr);
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put(SleepDataStat.SLEEP_CHECK_RESULT, nk8.g(sleepCheckResult));
            jSONObject = jSONObject2;
        } catch (JSONException e) {
            String message = e.getMessage();
            StringBuilder sb = new StringBuilder();
            jSONObject = jSONObject2;
            sb.append("sleepCheckResult JSONException e: ");
            sb.append(message);
            wm4.b("DeviceDelegateImpl", sb.toString());
        }
        DBSleepDataStat dBSleepDataStat = new DBSleepDataStat();
        dBSleepDataStat.setSsoid(ssoid);
        dBSleepDataStat.setFallAsleep(cgl.g(j9, true));
        dBSleepDataStat.setSleepOut(cgl.g(j9 + (60000 * sleepStatus.length), false));
        dBSleepDataStat.setTotalSleepTime(j6);
        dBSleepDataStat.setTotalDeepSleepTime(j2);
        dBSleepDataStat.setTotalLightlySleepTime(j4);
        dBSleepDataStat.setTotalRemTime(j5);
        dBSleepDataStat.setTotalWakeUpTime(j3);
        dBSleepDataStat.setDate(i3);
        if (y(deviceUniqueId)) {
            dBSleepDataStat.setSleepScore(0);
            dBSleepDataStat.setCheckedSleepScore(0);
        } else {
            dBSleepDataStat.setSleepScore(Integer.valueOf(i));
            dBSleepDataStat.setCheckedSleepScore(Integer.valueOf(i2));
        }
        dBSleepDataStat.setMetadata(jSONObject.toString());
        dBSleepDataStat.setSyncStatus(0);
        dBSleepDataStat.setModifiedTimestamp(0L);
        dBSleepDataStat.setTimezone(h55.s(null));
        v(dBSleepDataStat);
        E(dbSleepList, arrayList6, dBSleepDataStat, j9, sleepStatus);
        z(dbSleepList, arrayList7, dBSleepDataStat, segmentSleepParaArr, j9, sleepStatus);
    }

    public final void v(DBSleepDataStat checkedStat) {
        wm4.c("DeviceDelegateImpl", "saveTodayCheckData jsonStr: " + checkedStat.getMetadata());
        wm4.a("DeviceDelegateImpl", "saveTodayCheckData data: " + checkedStat);
        uck.b(1011).a(CollectionsKt.listOf(checkedStat), false);
    }

    public final boolean y(String dataClient) {
        return y9k.a(dataClient).m5();
    }

    public final void z(final List<? extends DBSleep> dbSleepList, final List<? extends SleepFixDataItem> sleepFixDataItemList, final DBSleepDataStat checkStat, final SegmentSleepPara[] segmentSleepParas, final long firstSleepDataTime, final short[] sleepStatus) {
        wm4.c("DeviceDelegateImpl", "send check sleep data to device: " + sleepFixDataItemList + ", metadata: " + checkStat.getMetadata());
        if (l80.b(sleepFixDataItemList)) {
            wm4.c("DeviceDelegateImpl", "updateCheckData sleep fix data is null or empty");
        } else {
            ((IDataSyncService) u1.c().g(IDataSyncService.class)).P1(sleepFixDataItemList, new ci3() { // from class: com.oplus.aiunit.vision.ts5
                @Override // com.oplus.aiunit.vision.ci3
                public final void onResult(Object obj) throws JSONException {
                    ys5.A(this.a, checkStat, segmentSleepParas, firstSleepDataTime, sleepStatus, sleepFixDataItemList, dbSleepList, ((Integer) obj).intValue());
                }
            });
        }
    }
}
