package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.net.DatagramSocket;
import java.net.SocketException;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/aiunit/vision/tc5;", "Lcom/oplus/aiunit/vision/h45;", "<init>", "()V", "Ljava/net/DatagramSocket;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/net/DatagramSocket;", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class tc5 implements h45 {
    @Override // com.oplus.aiunit.vision.h45
    @Nullable
    public DatagramSocket a() throws SocketException {
        return new DatagramSocket();
    }
}
