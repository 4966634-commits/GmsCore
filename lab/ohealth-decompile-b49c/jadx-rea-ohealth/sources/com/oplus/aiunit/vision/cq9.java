package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.net.UnknownHostException;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0001\u0005J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/aiunit/vision/cq9;", "", "Lcom/oplus/aiunit/vision/cq9$a;", "chain", "Lcom/oplus/aiunit/vision/sg6;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/cq9$a;)Lcom/oplus/aiunit/vision/sg6;", "common_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public interface cq9 {

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/cq9$a;", "", "Lcom/oplus/aiunit/vision/qg6;", "request", "()Lcom/oplus/aiunit/vision/qg6;", "source", "Lcom/oplus/aiunit/vision/sg6;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/qg6;)Lcom/oplus/aiunit/vision/sg6;", "common_release"}, k = 1, mv = {1, 4, 0})
    public interface a {
        @NotNull
        sg6 a(@NotNull DnsRequest source);

        @NotNull
        DnsRequest request();
    }

    @NotNull
    sg6 a(@NotNull a chain) throws UnknownHostException;
}
