package com.heytap.health.sleepcheck.jni;

import com.heytap.health.sleepcheck.para.OsaResult;
import com.heytap.health.sleepcheck.para.SnoreUserBean;
import com.heytap.health.sleepcheck.result.SleepCheckAndSleepScoreResult;

/* loaded from: classes11.dex */
public class SleepAnalysisAlgorithm {
    static {
        System.loadLibrary("sleepAnalysis");
    }

    public static native short initLog(SleepLogListener sleepLogListener);

    public static native SleepCheckAndSleepScoreResult sleepCheckAndSleepScore(int i, long j, long j2, short[] sArr, byte[] bArr, int i2, SnoreUserBean snoreUserBean, OsaResult osaResult);
}
