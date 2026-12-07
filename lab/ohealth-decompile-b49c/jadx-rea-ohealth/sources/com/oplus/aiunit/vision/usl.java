package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\n\u0010\u000b\u0082\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/vision/usl;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/ssl;", "styleGroup", "", "styleIndex", "Lkotlin/Result;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/ssl;I)Ljava/lang/Object;", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStyleInvariant.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StyleInvariant.kt\ncom/heytap/facekit/api/common/StyleInvariant\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,61:1\n1747#2,3:62\n1747#2,3:65\n1747#2,3:68\n*S KotlinDebug\n*F\n+ 1 StyleInvariant.kt\ncom/heytap/facekit/api/common/StyleInvariant\n*L\n45#1:62,3\n46#1:65,3\n47#1:68,3\n*E\n"})
/* loaded from: classes8.dex */
public final class usl {

    @NotNull
    public static final usl a = new usl();

    @NotNull
    public final Object a(@NotNull ssl styleGroup, int styleIndex) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(styleGroup, "styleGroup");
        List<ysh> listA = styleGroup.a();
        boolean z3 = true;
        if ((listA instanceof Collection) && listA.isEmpty()) {
            z = false;
        } else {
            Iterator<T> it = listA.iterator();
            while (it.hasNext()) {
                if (((ysh) it.next()) instanceof zoo) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        List<ysh> listA2 = styleGroup.a();
        if ((listA2 instanceof Collection) && listA2.isEmpty()) {
            z2 = false;
        } else {
            Iterator<T> it2 = listA2.iterator();
            while (it2.hasNext()) {
                if (((ysh) it2.next()) instanceof r88) {
                    z2 = true;
                    break;
                }
            }
            z2 = false;
        }
        List<ysh> listA3 = styleGroup.a();
        if ((listA3 instanceof Collection) && listA3.isEmpty()) {
            z3 = false;
        } else {
            Iterator<T> it3 = listA3.iterator();
            while (it3.hasNext()) {
                if (((ysh) it3.next()) instanceof jqe) {
                    break;
                }
            }
            z3 = false;
        }
        if (!z && !z2 && !z3) {
            Result.Companion companion = Result.INSTANCE;
            return Result.m4889constructorimpl(Unit.INSTANCE);
        }
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        if (z) {
            listCreateListBuilder.add("VjaAnimation");
        }
        if (z2) {
            listCreateListBuilder.add("FsAnimation");
        }
        if (z3) {
            listCreateListBuilder.add("PngDeltaAnimation");
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.build(listCreateListBuilder), "/", null, null, 0, null, null, 62, null);
        Result.Companion companion2 = Result.INSTANCE;
        return Result.m4889constructorimpl(ResultKt.createFailure(new IllegalStateException("style[" + styleIndex + "] AOD 模式不允许 " + strJoinToString$default)));
    }
}
