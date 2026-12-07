package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.dataShare.StravaActivity;
import com.heytap.health.osahssdkself.HealthLogProxy;
import com.heytap.health.osahssdkself.OsahsSDKNative;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\"\u0016\u0010\u0005\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0001\u0010\u0004¨\u0006\u0006"}, d2 = {"", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "", "Z", "isAlreadyInit", "sleep_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class qkg {
    public static boolean a;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"com/oplus/aiunit/vision/qkg$a", "Lcom/heytap/health/osahssdkself/HealthLogProxy;", "", "p0", "", "debug", "(Ljava/lang/String;)V", "info", StravaActivity.ERROR, "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements HealthLogProxy {
        @Override // com.heytap.health.osahssdkself.HealthLogProxy
        public void debug(String p0) {
            f2b.c("snore_c_log", p0);
        }

        @Override // com.heytap.health.osahssdkself.HealthLogProxy
        public void error(String p0) {
            f2b.g("snore_c_log", p0);
        }

        @Override // com.heytap.health.osahssdkself.HealthLogProxy
        public void info(String p0) {
            f2b.o("snore_c_log", p0);
        }
    }

    public static final void a() {
        if (a) {
            f2b.o("snore_c_log", "already init health log success");
        } else if (OsahsSDKNative.initHealthLog(new a()) == 0) {
            f2b.o("snore_c_log", "init health log success");
            a = true;
        }
    }
}
