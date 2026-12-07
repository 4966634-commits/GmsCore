package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.JsonArray;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/ssl;", "Lkotlinx/serialization/json/JsonArray;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/ssl;)Lkotlinx/serialization/json/JsonArray;", "lib-face-kit_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScreenElementJsonEncoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScreenElementJsonEncoder.kt\ncom/heytap/facekit/manifest/ScreenElementJsonEncoderKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,400:1\n1855#2,2:401\n*S KotlinDebug\n*F\n+ 1 ScreenElementJsonEncoder.kt\ncom/heytap/facekit/manifest/ScreenElementJsonEncoderKt\n*L\n397#1:401,2\n*E\n"})
/* loaded from: classes8.dex */
public final class ath {
    @NotNull
    public static final JsonArray a(@NotNull ssl sslVar) {
        Intrinsics.checkNotNullParameter(sslVar, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = sslVar.a().iterator();
        while (it.hasNext()) {
            arrayList.add(zsh.a.a((ysh) it.next()));
        }
        return new JsonArray(arrayList);
    }
}
