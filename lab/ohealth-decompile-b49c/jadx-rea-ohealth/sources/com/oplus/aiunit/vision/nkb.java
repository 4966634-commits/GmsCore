package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.facekit.converter.type.ManifestWidgetType;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fR \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/oplus/aiunit/vision/nkb;", "", "<init>", "()V", "Lcom/heytap/facekit/converter/type/ManifestWidgetType;", "widgetType", "Lcom/oplus/aiunit/vision/mkb;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/facekit/converter/type/ManifestWidgetType;)Lcom/oplus/aiunit/vision/mkb;", "encoder", "", "b", "(Lcom/oplus/aiunit/vision/mkb;)V", "", "Ljava/util/Map;", "encoders", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMcuWidgetEncoderFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 McuWidgetEncoderFactory.kt\ncom/heytap/facekit/converter/mcuJsonEncoder/McuWidgetEncoderFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,70:1\n1855#2,2:71\n*S KotlinDebug\n*F\n+ 1 McuWidgetEncoderFactory.kt\ncom/heytap/facekit/converter/mcuJsonEncoder/McuWidgetEncoderFactory\n*L\n38#1:71,2\n*E\n"})
/* loaded from: classes8.dex */
public final class nkb {

    @NotNull
    public static final nkb a = new nkb();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Map<ManifestWidgetType, mkb> encoders = new LinkedHashMap();

    @Nullable
    public final mkb a(@NotNull ManifestWidgetType widgetType) {
        Intrinsics.checkNotNullParameter(widgetType, "widgetType");
        return encoders.get(widgetType);
    }

    public final void b(@NotNull mkb encoder) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Iterator<T> it = encoder.getSupportedTypes().iterator();
        while (it.hasNext()) {
            encoders.put((ManifestWidgetType) it.next(), encoder);
        }
    }
}
