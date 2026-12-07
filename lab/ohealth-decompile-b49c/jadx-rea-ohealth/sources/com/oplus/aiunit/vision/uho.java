package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import androidx.media3.common.MimeTypes;
import com.garmin.fit.Profile$Type;
import com.platform.account.webview.constant.Constants;

/* loaded from: classes9.dex */
public class uho extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c(MimeTypes.BASE_TYPE_VIDEO, 184);
        h = m4cVar;
        Profile$Type profile$Type = Profile$Type.STRING;
        m4cVar.a(new yk7(Constants.KEY_WEB_URL, 0, 7, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        m4cVar.a(new yk7("hosting_provider", 1, 7, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        m4cVar.a(new yk7("duration", 2, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "ms", false, Profile$Type.UINT32));
    }
}
