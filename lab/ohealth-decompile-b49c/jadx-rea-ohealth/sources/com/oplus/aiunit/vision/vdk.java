package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.notification.SportLaunchConsentNotificationStyle;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\f¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/vdk;", "", "<init>", "()V", "Lcom/heytap/sports/cast/notification/SportLaunchConsentNotificationStyle;", "style", "", "attachCustomCard", "c", "(Lcom/heytap/sports/cast/notification/SportLaunchConsentNotificationStyle;Z)Z", "appInForeground", "b", "(Z)Z", "", "currentCount", "localProcessForeground", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(IZ)I", "isChangingConfigurations", "d", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class vdk {

    @NotNull
    public static final vdk a = new vdk();

    public final int a(int currentCount, boolean localProcessForeground) {
        return currentCount > 0 ? currentCount : localProcessForeground ? 1 : 0;
    }

    public final boolean b(boolean appInForeground) {
        return !appInForeground;
    }

    public final boolean c(@NotNull SportLaunchConsentNotificationStyle style, boolean attachCustomCard) {
        Intrinsics.checkNotNullParameter(style, "style");
        return style == SportLaunchConsentNotificationStyle.OPPO_LIVE_UPDATE && attachCustomCard;
    }

    public final boolean d(boolean isChangingConfigurations) {
        return !isChangingConfigurations;
    }
}
