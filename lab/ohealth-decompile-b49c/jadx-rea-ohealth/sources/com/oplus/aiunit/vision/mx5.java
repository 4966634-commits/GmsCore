package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.garmin.fit.Profile$Type;
import com.heytap.databaseengineservice.db.table.DBTableConstants;

/* loaded from: classes9.dex */
public class mx5 extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("device_info", 23);
        h = m4cVar;
        m4cVar.a(new yk7("timestamp", 253, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, Profile$Type.DATE_TIME));
        m4cVar.a(new yk7("device_index", 0, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.DEVICE_INDEX));
        Profile$Type profile$Type = Profile$Type.UINT8;
        m4cVar.a(new yk7("device_type", 1, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        m4cVar.d.get(2).k.add(new dtl("ble_device_type", 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, ""));
        m4cVar.d.get(2).k.get(0).b(25, 3L);
        m4cVar.d.get(2).k.add(new dtl("antplus_device_type", 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, ""));
        m4cVar.d.get(2).k.get(1).b(25, 1L);
        m4cVar.d.get(2).k.add(new dtl("ant_device_type", 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, ""));
        m4cVar.d.get(2).k.get(2).b(25, 0L);
        m4cVar.d.get(2).k.add(new dtl("local_device_type", 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, ""));
        m4cVar.d.get(2).k.get(3).b(25, 5L);
        m4cVar.a(new yk7(DBTableConstants.BloodPressure.MANUFACTURER, 2, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.MANUFACTURER));
        m4cVar.a(new yk7(DBTableConstants.UserBoundDeviceTable.SERIAL_NUMBER, 3, 140, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.UINT32Z));
        Profile$Type profile$Type2 = Profile$Type.UINT16;
        m4cVar.a(new yk7("product", 4, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type2));
        m4cVar.d.get(5).k.add(new dtl("favero_product", 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, ""));
        m4cVar.d.get(5).k.get(0).b(2, 263L);
        m4cVar.d.get(5).k.add(new dtl("garmin_product", 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, ""));
        m4cVar.d.get(5).k.get(1).b(2, 1L);
        m4cVar.d.get(5).k.get(1).b(2, 15L);
        m4cVar.d.get(5).k.get(1).b(2, 13L);
        m4cVar.d.get(5).k.get(1).b(2, 89L);
        m4cVar.a(new yk7("software_version", 5, 132, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type2));
        m4cVar.a(new yk7("hardware_version", 6, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        m4cVar.a(new yk7("cum_operating_time", 7, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, Profile$Type.UINT32));
        m4cVar.a(new yk7("battery_voltage", 10, 132, 256.0d, AudioStats.AUDIO_AMPLITUDE_NONE, ExifInterface.GPS_MEASUREMENT_INTERRUPTED, false, profile$Type2));
        m4cVar.a(new yk7("battery_status", 11, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.BATTERY_STATUS));
        m4cVar.a(new yk7("sensor_position", 18, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.BODY_LOCATION));
        Profile$Type profile$Type3 = Profile$Type.STRING;
        m4cVar.a(new yk7("descriptor", 19, 7, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type3));
        m4cVar.a(new yk7("ant_transmission_type", 20, 10, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.UINT8Z));
        m4cVar.a(new yk7("ant_device_number", 21, 139, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.UINT16Z));
        m4cVar.a(new yk7("ant_network", 22, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.ANT_NETWORK));
        m4cVar.a(new yk7("source_type", 25, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.SOURCE_TYPE));
        m4cVar.a(new yk7("product_name", 27, 7, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type3));
        m4cVar.a(new yk7("battery_level", 32, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "%", false, profile$Type));
    }

    public mx5() {
        super(zd7.b(23));
    }

    public void h(Short sh) {
        f(0, 0, sh, 65535);
    }

    public void i(Integer num) {
        f(2, 0, num, 65535);
    }

    public void j(Integer num) {
        f(4, 0, num, 65535);
    }

    public void k(String str) {
        f(27, 0, str, 65535);
    }

    public void l(Long l) {
        f(3, 0, l, 65535);
    }

    public void m(Float f) {
        f(5, 0, f, 65535);
    }

    public void n(d55 d55Var) {
        f(253, 0, d55Var.h(), 65535);
    }
}
