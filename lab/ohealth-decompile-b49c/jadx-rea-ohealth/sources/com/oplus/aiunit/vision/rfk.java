package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0006J\r\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\u0006J\u0015\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/rfk;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/qfk;", "d", "()Lcom/oplus/aiunit/vision/qfk;", "b", "c", "", "showActions", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Z)Lcom/oplus/aiunit/vision/qfk;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class rfk {

    @NotNull
    public static final rfk a = new rfk();

    @NotNull
    public final SportNotificationPersistenceFlags a(boolean showActions) {
        return showActions ? d() : c();
    }

    @NotNull
    public final SportNotificationPersistenceFlags b() {
        return new SportNotificationPersistenceFlags(true, false);
    }

    @NotNull
    public final SportNotificationPersistenceFlags c() {
        return new SportNotificationPersistenceFlags(false, false);
    }

    @NotNull
    public final SportNotificationPersistenceFlags d() {
        return new SportNotificationPersistenceFlags(true, false);
    }
}
