package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00132\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u000f\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\bJ\u0019\u0010\u0014\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0010R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/p0d;", "Lcom/oplus/aiunit/vision/ox9;", "<init>", "()V", "", "macAddress", "", "f", "(Ljava/lang/String;)V", "", "commandId", "", "data", "d", "(I[B)V", "e", "([B)V", "c", "key", "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/wsn;", "Lcom/oplus/aiunit/vision/wsn;", "worker", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class p0d implements ox9 {

    /* renamed from: a, reason: from kotlin metadata */
    @Nullable
    public wsn worker;

    @Override // com.oplus.aiunit.vision.ox9
    public void a(@Nullable byte[] data) {
        wsn wsnVar = this.worker;
        if (wsnVar != null) {
            wsnVar.a(data);
        }
    }

    @Override // com.oplus.aiunit.vision.ox9
    public void b(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        wsn wsnVar = this.worker;
        if (wsnVar != null) {
            wsnVar.b(key);
        }
    }

    @Override // com.oplus.aiunit.vision.ox9
    public void c(@Nullable byte[] data) {
        wsn wsnVar = this.worker;
        if (wsnVar != null) {
            wsnVar.c(data);
        }
    }

    @Override // com.oplus.aiunit.vision.ox9
    public void d(int commandId, @Nullable byte[] data) {
        wsn wsnVar = this.worker;
        if (wsnVar != null) {
            wsnVar.d(commandId, data);
        }
    }

    @Override // com.oplus.aiunit.vision.ox9
    public void e(@Nullable byte[] data) {
        wsn wsnVar = this.worker;
        if (wsnVar != null) {
            wsnVar.e(data);
        }
    }

    public final void f(@NotNull String macAddress) {
        Intrinsics.checkNotNullParameter(macAddress, "macAddress");
        this.worker = wsn.INSTANCE.a(macAddress);
    }
}
