package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.dataShare.StravaActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u0000 \u00112\u00020\u0001:\u0001\u000bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0010\u001a\n \u000e*\u0004\u0018\u00010\r0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/xhe;", "Lcom/oplus/aiunit/vision/zhe;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/oplus/aiunit/vision/yhe;", StravaActivity.READ_SCOPE, "()Lcom/oplus/aiunit/vision/yhe;", "state", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/yhe;)V", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "Landroid/content/SharedPreferences;", "preferences", "b", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class xhe implements zhe {

    /* renamed from: a, reason: from kotlin metadata */
    public final SharedPreferences preferences;

    public xhe(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.preferences = context.getSharedPreferences("sport_cast_phone_session_id", 0);
    }

    @Override // com.oplus.aiunit.vision.zhe
    public void a(@NotNull PhoneSportSessionIdState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (this.preferences.edit().putLong("session_id", state.getSessionId()).putBoolean("active", state.getActive()).commit()) {
            return;
        }
        f2b.v("PhoneSportSessionIdStore", "persist phone session_id state failed");
    }

    @Override // com.oplus.aiunit.vision.zhe
    @NotNull
    /* renamed from: read */
    public PhoneSportSessionIdState getState() {
        return new PhoneSportSessionIdState(this.preferences.getLong("session_id", 0L), this.preferences.getBoolean("active", false));
    }
}
