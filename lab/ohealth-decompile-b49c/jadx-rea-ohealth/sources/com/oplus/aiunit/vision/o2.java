package com.oplus.aiunit.vision;

import androidx.media3.extractor.ts.TsExtractor;
import com.heytap.health.protocol.dm.DMProto$DMCmdId;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public final class o2 {
    public static final SimpleDateFormat a = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    public static Map b;

    static {
        HashMap map = new HashMap();
        map.put(80, q2.class);
        map.put(81, l4.class);
        map.put(87, l4.class);
        map.put(82, f4.class);
        map.put(83, l3.class);
        map.put(114, a3.class);
        map.put(115, b3.class);
        map.put(127, z2.class);
        map.put(225, c3.class);
        map.put(226, a3.class);
        map.put(Integer.valueOf(ScreenMirrorSportProto.OPPO_SPORT_TYPE.CHEST_TRAINING_VALUE), b3.class);
        map.put(230, z2.class);
        map.put(Integer.valueOf(ScreenMirrorSportProto.OPPO_SPORT_TYPE.LOWER_LIMB_TRAINING_VALUE), d3.class);
        map.put(Integer.valueOf(FitnessProto$FitnessCmdId.CMD_MENSTRUAL_PERIOD_DATA_VALUE), d4.class);
        map.put(Integer.valueOf(ScreenMirrorSportProto.OPPO_SPORT_TYPE.TREADMILL_CLIMB_VALUE), r3.class);
        map.put(192, n2.class);
        map.put(91, g2.class);
        map.put(132, u3.class);
        map.put(Integer.valueOf(FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_MODIFIED_ASK_VALUE), c2.class);
        map.put(130, g4.class);
        map.put(Integer.valueOf(FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_SELECTED_SEND_VALUE), a4.class);
        map.put(134, k4.class);
        map.put(135, j2.class);
        map.put(139, p4.class);
        map.put(Integer.valueOf(TsExtractor.TS_STREAM_TYPE_DTS_HD), k4.class);
        map.put(140, a2.class);
        map.put(Integer.valueOf(ScreenMirrorSportProto.OPPO_SPORT_TYPE.WUSHU_VALUE), z3.class);
        map.put(137, l3.class);
        map.put(Integer.valueOf(TsExtractor.TS_STREAM_TYPE_DTS), c2.class);
        map.put(183, u2.class);
        map.put(Integer.valueOf(FitnessProto$FitnessCmdId.CMD_MCU_SPO2_ALL_DAY_MONITOR_VALUE), r2.class);
        map.put(185, v2.class);
        map.put(249, s2.class);
        map.put(Integer.valueOf(DMProto$DMCmdId.CID_DM_PULL_UP_DEVICE_APP_SMALL_VALUE), q3.class);
        map.put(16, l3.class);
        map.put(17, i2.class);
        map.put(18, d3.class);
        map.put(19, f3.class);
        map.put(20, a3.class);
        map.put(142, c2.class);
        map.put(103, l2.class);
        map.put(26, u4.class);
        b = Collections.unmodifiableMap(map);
    }

    public static p2 a(byte[] bArr, String str) {
        if (bArr != null && bArr.length > 0) {
            try {
                int iC = o3q.c(bArr[0]);
                Class cls = (Class) b.get(Integer.valueOf(iC));
                if (cls != null) {
                    p2 p2Var = (p2) cls.getConstructor(byte[].class).newInstance(bArr);
                    p2Var.h(str);
                    return p2Var;
                }
                m5q.c(null, "failed to create ATDeviceData obj,undefined:" + String.format("%X", Integer.valueOf(iC)), 1);
                return new o4(bArr);
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
