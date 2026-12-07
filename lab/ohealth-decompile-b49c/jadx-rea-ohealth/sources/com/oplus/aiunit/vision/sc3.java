package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0003R$\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00078\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/sc3;", "", "<init>", "()V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "", "value", "Z", "c", "()Z", "active", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nColdStartCompositeHoldGate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ColdStartCompositeHoldGate.kt\ncom/heytap/health/video/depth/gl/ColdStartCompositeHoldGate\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,34:1\n1#2:35\n*E\n"})
/* loaded from: classes10.dex */
public final class sc3 {

    /* renamed from: a, reason: from kotlin metadata */
    public volatile boolean active;

    public final void a() {
        if (this.active) {
            throw new IllegalStateException("coldStartCompositeHold already active");
        }
        this.active = true;
    }

    public final void b() {
        if (!this.active) {
            throw new IllegalStateException("coldStartCompositeHold not active");
        }
        this.active = false;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getActive() {
        return this.active;
    }
}
