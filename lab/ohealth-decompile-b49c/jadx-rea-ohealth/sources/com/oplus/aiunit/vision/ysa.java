package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/oplus/aiunit/vision/ysa;", "", "<init>", "()V", "", "", "strings", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)[B", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLegacyStrBinPayloadBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LegacyStrBinPayloadBuilder.kt\ncom/heytap/facekit/packageBin/font/LegacyStrBinPayloadBuilder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,42:1\n1855#2,2:43\n*S KotlinDebug\n*F\n+ 1 LegacyStrBinPayloadBuilder.kt\ncom/heytap/facekit/packageBin/font/LegacyStrBinPayloadBuilder\n*L\n28#1:43,2\n*E\n"})
/* loaded from: classes8.dex */
public final class ysa {

    @NotNull
    public static final ysa a = new ysa();

    @NotNull
    public final byte[] a(@NotNull List<String> strings) {
        Intrinsics.checkNotNullParameter(strings, "strings");
        if (strings.isEmpty()) {
            return new byte[0];
        }
        alb albVar = new alb(null, 1, null);
        alb albVar2 = new alb(null, 1, null);
        int size = strings.size() * 8;
        Iterator<T> it = strings.iterator();
        while (it.hasNext()) {
            byte[] bArrEncodeToByteArray = StringsKt.encodeToByteArray((String) it.next());
            int iA = size + 24 + albVar2.a();
            albVar.f(bArrEncodeToByteArray.length);
            albVar.f(iA);
            albVar2.d(bArrEncodeToByteArray);
        }
        return ArraysKt.plus(albVar.b(), albVar2.b());
    }
}
