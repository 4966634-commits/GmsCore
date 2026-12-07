package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.wristtemperature.WristTemperatureStat;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/oplus/aiunit/vision/mgi;", "", "<init>", "()V", "", "Lcom/heytap/databaseengine/model/wristtemperature/WristTemperatureStat;", "dataList", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)F", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class mgi {
    public final float a(@NotNull List<WristTemperatureStat> dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        if (dataList.isEmpty()) {
            return -10000.0f;
        }
        WristTemperatureStat wristTemperatureStat = dataList.get(0);
        if (wristTemperatureStat.getWristTemperature() != 0 && wristTemperatureStat.getDayBaseLineWristTemperature() != 0) {
            return (wristTemperatureStat.getWristTemperature() - wristTemperatureStat.getDayBaseLineWristTemperature()) / 100.0f;
        }
        f2b.o("SignsTransform", "getTemperatureOffset data to no avail:" + wristTemperatureStat.getWristTemperature() + " ," + wristTemperatureStat.getDayBaseLineWristTemperature());
        return -10000.0f;
    }
}
