package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.connect.rawapi.IHeytap;
import com.oplus.aiunit.vision.t8h;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0013\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/w8h;", "Lcom/oplus/aiunit/vision/t8h;", "<init>", "()V", "Lcom/oplus/aiunit/vision/t8h$a;", "listener", "", "b", "(Lcom/oplus/aiunit/vision/t8h$a;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "", IDeviceEvent.FLAG_MAC, "", "getRunMode", "(Ljava/lang/String;)I", "Lcom/oplus/aiunit/vision/wma;", "Lcom/oplus/aiunit/vision/wma;", "getLCbManager", "()Lcom/oplus/aiunit/vision/wma;", "lCbManager", "lib_heytapconnect_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class w8h implements t8h {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final wma lCbManager = wma.INSTANCE.a();

    public static final int d(String str, IHeytap iHeytap) {
        Intrinsics.checkNotNullParameter(iHeytap, "iHeytap");
        return iHeytap.getRunMode(str);
    }

    @Override // com.oplus.aiunit.vision.t8h
    public void a(@NotNull t8h.a listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.lCbManager.A(listener);
    }

    @Override // com.oplus.aiunit.vision.t8h
    public void b(@NotNull t8h.a listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.lCbManager.w(listener);
    }

    @Override // com.oplus.aiunit.vision.t8h
    public int getRunMode(@NotNull final String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        return ((Number) this.lCbManager.k("getRunMode", 0, new Function1() { // from class: com.oplus.aiunit.vision.v8h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(w8h.d(mac, (IHeytap) obj));
            }
        })).intValue();
    }
}
