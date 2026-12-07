package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/vision/b46;", "", "<init>", "()V", "", IDeviceEvent.FLAG_MAC, "secondPhoneName", "", "b", "(Ljava/lang/String;Ljava/lang/String;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Ljava/lang/String;", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class b46 {

    @NotNull
    public static final b46 a = new b46();

    @NotNull
    public final String a(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        String strD = ifi.d(jf8.b(), "second_phone_name_" + mac, "");
        Intrinsics.checkNotNullExpressionValue(strD, "getStr(...)");
        return strD;
    }

    public final void b(@NotNull String mac, @NotNull String secondPhoneName) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(secondPhoneName, "secondPhoneName");
        ifi.g(jf8.b(), "second_phone_name_" + mac, secondPhoneName);
    }
}
