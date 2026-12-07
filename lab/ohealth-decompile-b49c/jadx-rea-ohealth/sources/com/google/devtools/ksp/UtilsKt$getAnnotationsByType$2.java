package com.google.devtools.ksp;

import androidx.exifinterface.media.ExifInterface;
import com.oplus.aiunit.vision.hja;
import java.lang.annotation.Annotation;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KClass;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/oplus/aiunit/vision/hja;", "it", "invoke", "(Lcom/oplus/aiunit/vision/hja;)Ljava/lang/annotation/Annotation;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes4.dex */
final class UtilsKt$getAnnotationsByType$2 extends Lambda implements Function1<hja, Annotation> {
    final /* synthetic */ KClass<Annotation> $annotationKClass;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UtilsKt$getAnnotationsByType$2(KClass<Annotation> kClass) {
        super(1);
        this.$annotationKClass = kClass;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Annotation invoke(hja it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return UtilsKt.D(it, JvmClassMappingKt.getJavaClass((KClass) this.$annotationKClass));
    }
}
