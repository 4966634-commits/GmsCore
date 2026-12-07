package com.heytap.facekit.api.logic.setstyles;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.ssl;
import com.oplus.aiunit.vision.tsl;
import com.oplus.aiunit.vision.xs6;
import com.oplus.aiunit.vision.ysh;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a!\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001f\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0006\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/oplus/aiunit/vision/ssl;", "rebuilt", "liveStyle0", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/ssl;Lcom/oplus/aiunit/vision/ssl;)V", "b", "lib-face-kit_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEditorOverlay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorOverlay.kt\ncom/heytap/facekit/api/logic/setstyles/EditorOverlayKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,48:1\n800#2,11:49\n800#2,11:60\n*S KotlinDebug\n*F\n+ 1 EditorOverlay.kt\ncom/heytap/facekit/api/logic/setstyles/EditorOverlayKt\n*L\n35#1:49,11\n44#1:60,11\n*E\n"})
/* loaded from: classes8.dex */
public final class EditorOverlayKt {
    public static final void a(@NotNull ssl rebuilt, @Nullable ssl sslVar) {
        Intrinsics.checkNotNullParameter(rebuilt, "rebuilt");
        if (sslVar == null) {
            return;
        }
        b(rebuilt, sslVar);
    }

    public static final void b(ssl sslVar, ssl sslVar2) {
        List<ysh> listA = sslVar2.a();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listA) {
            if (obj instanceof xs6) {
                arrayList.add(obj);
            }
        }
        CollectionsKt.removeAll((List) sslVar.a(), (Function1) new Function1<ysh, Boolean>() { // from class: com.heytap.facekit.api.logic.setstyles.EditorOverlayKt$overlayEditWidgets$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull ysh it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return Boolean.valueOf(it instanceof xs6);
            }
        });
        if (arrayList.isEmpty()) {
            return;
        }
        ssl sslVar3 = new ssl();
        sslVar3.a().addAll(arrayList);
        List<ysh> listA2 = tsl.a(sslVar3).a();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listA2) {
            if (obj2 instanceof xs6) {
                arrayList2.add(obj2);
            }
        }
        sslVar.a().addAll(arrayList2);
    }
}
