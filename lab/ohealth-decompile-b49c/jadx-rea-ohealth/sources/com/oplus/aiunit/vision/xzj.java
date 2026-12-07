package com.oplus.aiunit.vision;

import android.content.ContentResolver;
import android.provider.Settings;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/xzj;", "", "<init>", "()V", "", "value", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)Z", "Landroid/content/ContentResolver;", "resolver", "b", "(Landroid/content/ContentResolver;)Z", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class xzj {

    @NotNull
    public static final xzj a = new xzj();

    public final boolean a(int value) {
        return value == 1;
    }

    public final boolean b(@NotNull ContentResolver resolver) {
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        int i = 0;
        try {
            i = Settings.Secure.getInt(resolver, "Setting_AodSceneInfoSwitchEnable", 0);
        } catch (Exception e) {
            f2b.v("SportCastScreenPowerObserver", "[ScreenPower] read Setting_AodSceneInfoSwitchEnable failed: " + e.getMessage());
        }
        boolean zA = a(i);
        f2b.o("SportCastScreenPowerObserver", "[ScreenPower] Setting_AodSceneInfoSwitchEnable=" + i + ", aodFluidCloudShown=" + zA);
        return zA;
    }
}
