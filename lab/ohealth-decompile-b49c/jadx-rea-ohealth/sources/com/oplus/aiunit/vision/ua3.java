package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.Closeable;
import java.io.IOException;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/ua3;", "", "<init>", "()V", "Ljava/io/Closeable;", "stream", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/io/Closeable;)V", "lib_webext_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class ua3 {

    @NotNull
    public static final ua3 a = new ua3();

    public final void a(@Nullable Closeable stream) throws IOException {
        if (stream != null) {
            try {
                stream.close();
            } catch (Exception unused) {
            }
        }
    }
}
