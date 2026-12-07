package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.sport.cast.SportCastQueryMode;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\tJ\u0017\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/oplus/aiunit/vision/n1k;", "", "<init>", "()V", "Lcom/heytap/health/sport/cast/SportCastQueryMode;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/heytap/health/sport/cast/SportCastQueryMode;", "", "b", "()Z", "c", "Landroid/content/Context;", "context", "", "d", "(Landroid/content/Context;)V", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class n1k {
    @NotNull
    public final SportCastQueryMode a() {
        return com.heytap.health.sport.cast.a.a.e();
    }

    public final boolean b() {
        return a() == SportCastQueryMode.ALWAYS_ALLOW;
    }

    public final boolean c() {
        return a() == SportCastQueryMode.ALWAYS_OFF;
    }

    public final void d(@Nullable Context context) {
        com.heytap.health.sport.cast.a.a.d(context);
    }
}
