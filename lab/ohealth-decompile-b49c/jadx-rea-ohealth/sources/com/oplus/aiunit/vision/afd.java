package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lokio/ByteString;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lokio/ByteString;)I", "com.oplus.nearx.cloudconfig-proto-wire"}, k = 2, mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class afd {
    public static final int a(@NotNull ByteString sizes) {
        Intrinsics.checkParameterIsNotNull(sizes, "$this$sizes");
        return sizes.size();
    }
}
