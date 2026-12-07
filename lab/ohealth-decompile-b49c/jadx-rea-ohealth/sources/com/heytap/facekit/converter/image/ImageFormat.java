package com.heytap.facekit.converter.image;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0010\b\u0080\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\n\u0010\tj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/heytap/facekit/converter/image/ImageFormat;", "", "", "value", "bytesPerPixel", "<init>", "(Ljava/lang/String;III)V", "I", "getValue", "()I", "getBytesPerPixel", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "PNG", "RGBA8888", "RGB565", "RGBA4444", "JPG", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nImageFormat.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageFormat.kt\ncom/heytap/facekit/converter/image/ImageFormat\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,47:1\n8811#2,2:48\n9071#2,4:50\n*S KotlinDebug\n*F\n+ 1 ImageFormat.kt\ncom/heytap/facekit/converter/image/ImageFormat\n*L\n37#1:48,2\n37#1:50,4\n*E\n"})
/* loaded from: classes8.dex */
public enum ImageFormat {
    PNG(0, 0),
    RGBA8888(1, 4),
    RGB565(4, 2),
    RGBA4444(6, 2),
    JPG(250, 0);


    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Map<Integer, ImageFormat> VALUE_MAP;
    private final int bytesPerPixel;
    private final int value;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/heytap/facekit/converter/image/ImageFormat$a;", "", "<init>", "()V", "", "value", "Lcom/heytap/facekit/converter/image/ImageFormat;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)Lcom/heytap/facekit/converter/image/ImageFormat;", "", "VALUE_MAP", "Ljava/util/Map;", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* renamed from: com.heytap.facekit.converter.image.ImageFormat$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final ImageFormat a(int value) {
            return (ImageFormat) ImageFormat.VALUE_MAP.get(Integer.valueOf(value));
        }

        public Companion() {
        }
    }

    static {
        ImageFormat[] imageFormatArrValues = values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(imageFormatArrValues.length), 16));
        for (ImageFormat imageFormat : imageFormatArrValues) {
            linkedHashMap.put(Integer.valueOf(imageFormat.value), imageFormat);
        }
        VALUE_MAP = linkedHashMap;
    }

    ImageFormat(int i, int i2) {
        this.value = i;
        this.bytesPerPixel = i2;
    }

    public final int getBytesPerPixel() {
        return this.bytesPerPixel;
    }

    public final int getValue() {
        return this.value;
    }
}
