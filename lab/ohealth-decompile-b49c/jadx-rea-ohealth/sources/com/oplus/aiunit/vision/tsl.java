package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.JsonArray;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/ssl;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/ssl;)Lcom/oplus/aiunit/vision/ssl;", "lib-face-kit_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStyleGroupDeepClone.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StyleGroupDeepClone.kt\ncom/heytap/facekit/manifest/element/StyleGroupDeepCloneKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,36:1\n1855#2,2:37\n*S KotlinDebug\n*F\n+ 1 StyleGroupDeepClone.kt\ncom/heytap/facekit/manifest/element/StyleGroupDeepCloneKt\n*L\n30#1:37,2\n*E\n"})
/* loaded from: classes8.dex */
public final class tsl {
    @NotNull
    public static final ssl a(@NotNull ssl sslVar) {
        Intrinsics.checkNotNullParameter(sslVar, "<this>");
        ssl sslVar2 = new ssl();
        for (ysh yshVar : sslVar.a()) {
            sslVar2.b(new JsonArray(CollectionsKt.listOf(zsh.a.a(yshVar))), yshVar.getLayerIndex());
        }
        return sslVar2;
    }
}
