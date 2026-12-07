package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import androidx.exifinterface.media.ExifInterface;
import com.garmin.fit.Profile$Type;

/* loaded from: classes9.dex */
public class sq5 extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("device_aux_battery_info", 375);
        h = m4cVar;
        m4cVar.a(new yk7("timestamp", 253, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.DATE_TIME));
        m4cVar.a(new yk7("device_index", 0, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.DEVICE_INDEX));
        m4cVar.a(new yk7("battery_voltage", 1, 132, 256.0d, AudioStats.AUDIO_AMPLITUDE_NONE, ExifInterface.GPS_MEASUREMENT_INTERRUPTED, false, Profile$Type.UINT16));
        m4cVar.a(new yk7("battery_status", 2, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.BATTERY_STATUS));
        m4cVar.a(new yk7("battery_identifier", 3, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.UINT8));
    }
}
