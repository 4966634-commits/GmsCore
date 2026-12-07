package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a%\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\n\u001a\u00020\t*\u00020\u00002\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/vision/w1f;", "Lkotlin/Function1;", "", "", "tagHandler", "Lokio/ByteString;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/w1f;Lkotlin/jvm/functions/Function1;)Lokio/ByteString;", "tag", "", "b", "(Lcom/oplus/aiunit/vision/w1f;I)V", "cloudconfig-proto"}, k = 2, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class pup {
    @NotNull
    public static final ByteString a(@NotNull w1f forEachTag, @NotNull Function1<? super Integer, ? extends Object> tagHandler) throws IOException {
        Intrinsics.checkParameterIsNotNull(forEachTag, "$this$forEachTag");
        Intrinsics.checkParameterIsNotNull(tagHandler, "tagHandler");
        long jC = forEachTag.c();
        while (true) {
            int iF = forEachTag.f();
            if (iF == -1) {
                forEachTag.d(jC);
                return ByteString.EMPTY;
            }
            tagHandler.invoke(Integer.valueOf(iF));
        }
    }

    public static final void b(@NotNull w1f readUnknownField, int i) {
        Intrinsics.checkParameterIsNotNull(readUnknownField, "$this$readUnknownField");
    }
}
