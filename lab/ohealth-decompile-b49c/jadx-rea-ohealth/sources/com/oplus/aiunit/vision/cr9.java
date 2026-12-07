package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.databaseengine.model.DisturbSleep;
import com.heytap.databaseengineservice.db.table.DBSleep;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalAchievement;
import com.heytap.health.sleepcheck.result.SleepCheckAndSleepScoreResult;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\r\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u000f\u0010\u0010J=\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\t2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\tH&¢\u0006\u0004\b\u001a\u0010\u001bJ%\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u00122\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001cH&¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\"H&¢\u0006\u0004\b$\u0010%¨\u0006&À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/cr9;", "", "", DBPhysicalMentalAchievement.LEVEL, "", "date", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(BI)V", "", IDeviceEvent.FLAG_MAC, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;)I", "d", "score", "g", "(II)V", "ssoid", "", "Lcom/heytap/databaseengineservice/db/table/DBSleep;", "dbSleepList", "", "sleepStatus", "Lcom/heytap/health/sleepcheck/result/SleepCheckAndSleepScoreResult;", "sleepCheckAndSleepScoreResult", "dataClient", "c", "(Ljava/lang/String;Ljava/util/List;[SLcom/heytap/health/sleepcheck/result/SleepCheckAndSleepScoreResult;Ljava/lang/String;)V", "", "startTime", "endTime", "Lcom/heytap/databaseengine/model/DisturbSleep;", "f", "(JJ)Ljava/util/List;", "", "floatArray", CmcdData.STREAMING_FORMAT_HLS, "([F)V", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public interface cr9 {
    void a(byte level, int date);

    void c(@NotNull String ssoid, @NotNull List<? extends DBSleep> dbSleepList, @NotNull short[] sleepStatus, @NotNull SleepCheckAndSleepScoreResult sleepCheckAndSleepScoreResult, @NotNull String dataClient);

    int d(@NotNull String mac);

    @NotNull
    List<DisturbSleep> f(long startTime, long endTime);

    void g(int score, int date);

    void h(@NotNull float[] floatArray);

    int i(@NotNull String mac);
}
