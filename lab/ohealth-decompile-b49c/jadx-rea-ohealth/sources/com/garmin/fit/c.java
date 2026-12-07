package com.garmin.fit;

import androidx.camera.video.AudioStats;
import androidx.core.provider.FontsContractCompat;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.oplus.aiunit.vision.d55;
import com.oplus.aiunit.vision.dtl;
import com.oplus.aiunit.vision.m4c;
import com.oplus.aiunit.vision.yk7;
import com.oplus.aiunit.vision.zd7;

/* loaded from: classes9.dex */
public class c extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c(FontsContractCompat.Columns.FILE_ID, 0);
        h = m4cVar;
        m4cVar.a(new yk7("type", 0, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.FILE));
        m4cVar.a(new yk7(DBTableConstants.BloodPressure.MANUFACTURER, 1, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.MANUFACTURER));
        Profile$Type profile$Type = Profile$Type.UINT16;
        m4cVar.a(new yk7("product", 2, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        m4cVar.d.get(2).k.add(new dtl("favero_product", 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, ""));
        m4cVar.d.get(2).k.get(0).b(1, 263L);
        m4cVar.d.get(2).k.add(new dtl("garmin_product", 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, ""));
        m4cVar.d.get(2).k.get(1).b(1, 1L);
        m4cVar.d.get(2).k.get(1).b(1, 15L);
        m4cVar.d.get(2).k.get(1).b(1, 13L);
        m4cVar.d.get(2).k.get(1).b(1, 89L);
        m4cVar.a(new yk7(DBTableConstants.UserBoundDeviceTable.SERIAL_NUMBER, 3, 140, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.UINT32Z));
        m4cVar.a(new yk7("time_created", 4, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.DATE_TIME));
        m4cVar.a(new yk7("number", 5, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        m4cVar.a(new yk7("product_name", 8, 7, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.STRING));
    }

    public c() {
        super(zd7.b(0));
    }

    public void h(Integer num) {
        f(1, 0, num, 65535);
    }

    public void i(Integer num) {
        f(2, 0, num, 65535);
    }

    public void j(Long l) {
        f(3, 0, l, 65535);
    }

    public void k(d55 d55Var) {
        f(4, 0, d55Var.h(), 65535);
    }

    public void l(File file) {
        f(0, 0, Short.valueOf(file.value), 65535);
    }
}
