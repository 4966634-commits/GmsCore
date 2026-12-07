package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00000\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/ysh;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/ysh;)Z", "Lcom/oplus/aiunit/vision/ssl;", "group", "", "b", "(Lcom/oplus/aiunit/vision/ssl;)Ljava/util/List;", "lib-face-kit_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSkeletonClassifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SkeletonClassifier.kt\ncom/heytap/facekit/api/logic/setstyles/SkeletonClassifierKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,56:1\n819#2:57\n847#2,2:58\n*S KotlinDebug\n*F\n+ 1 SkeletonClassifier.kt\ncom/heytap/facekit/api/logic/setstyles/SkeletonClassifierKt\n*L\n54#1:57\n54#1:58,2\n*E\n"})
/* loaded from: classes8.dex */
public final class cqi {
    public static final boolean a(@NotNull ysh yshVar) {
        Intrinsics.checkNotNullParameter(yshVar, "<this>");
        if ((yshVar instanceof a1a) || (yshVar instanceof zoo) || (yshVar instanceof r88) || (yshVar instanceof jqe) || (yshVar instanceof y1i) || (yshVar instanceof iy4) || (yshVar instanceof ky4) || (yshVar instanceof ikc)) {
            return true;
        }
        return yshVar instanceof a4a ? zs6.a((a4a) yshVar) : (yshVar instanceof r6n) || (yshVar instanceof ea3);
    }

    @NotNull
    public static final List<ysh> b(@NotNull ssl group) {
        Intrinsics.checkNotNullParameter(group, "group");
        List<ysh> listA = group.a();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listA) {
            if (!a((ysh) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
