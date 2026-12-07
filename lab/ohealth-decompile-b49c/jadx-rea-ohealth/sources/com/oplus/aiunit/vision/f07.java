package com.oplus.aiunit.vision;

import android.util.Log;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00112\u00020\u0001:\u0001\nB\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/f07;", "Lcom/oplus/aiunit/vision/g07;", "Lcom/oplus/aiunit/vision/w2f;", "Lcom/oplus/aiunit/vision/fun;", "transportFactoryProvider", "<init>", "(Lcom/oplus/aiunit/vision/w2f;)V", "Lcom/oplus/aiunit/vision/w4i;", "sessionEvent", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/w4i;)V", "value", "", "c", "(Lcom/oplus/aiunit/vision/w4i;)[B", "Lcom/oplus/aiunit/vision/w2f;", "b", "com.google.firebase-firebase-sessions"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class f07 implements g07 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final w2f<fun> transportFactoryProvider;

    public f07(@NotNull w2f<fun> transportFactoryProvider) {
        Intrinsics.checkNotNullParameter(transportFactoryProvider, "transportFactoryProvider");
        this.transportFactoryProvider = transportFactoryProvider;
    }

    @Override // com.oplus.aiunit.vision.g07
    public void a(@NotNull SessionEvent sessionEvent) {
        Intrinsics.checkNotNullParameter(sessionEvent, "sessionEvent");
        this.transportFactoryProvider.get().a("FIREBASE_APPQUALITY_SESSION", SessionEvent.class, hx6.b("json"), new ltn() { // from class: com.oplus.aiunit.vision.e07
            @Override // com.oplus.aiunit.vision.ltn
            public final Object apply(Object obj) {
                return this.a.c((SessionEvent) obj);
            }
        }).a(b07.e(sessionEvent));
    }

    public final byte[] c(SessionEvent value) {
        String strEncode = x4i.a.c().encode(value);
        Intrinsics.checkNotNullExpressionValue(strEncode, "SessionEvents.SESSION_EVENT_ENCODER.encode(value)");
        Log.d("EventGDTLogger", "Session Event: " + strEncode);
        byte[] bytes = strEncode.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        return bytes;
    }
}
