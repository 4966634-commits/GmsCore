package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.facekit.converter.type.AttributeTable;
import com.heytap.facekit.converter.type.WatchFaceAttributeType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\"\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R \u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0016\u0010\u001c\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/c0h;", "", "Lcom/oplus/aiunit/vision/gc4;", "creatorKey", "Lcom/heytap/facekit/converter/type/AttributeTable;", "table", "Lcom/heytap/facekit/converter/type/WatchFaceAttributeType;", "mcuType", "<init>", "(Ljava/lang/String;Lcom/heytap/facekit/converter/type/AttributeTable;Lcom/heytap/facekit/converter/type/WatchFaceAttributeType;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "Lcom/heytap/facekit/converter/type/AttributeTable;", "getTable", "()Lcom/heytap/facekit/converter/type/AttributeTable;", "c", "Lcom/heytap/facekit/converter/type/WatchFaceAttributeType;", "()Lcom/heytap/facekit/converter/type/WatchFaceAttributeType;", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.c0h, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class ResolvedAttribute {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String creatorKey;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AttributeTable table;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final WatchFaceAttributeType mcuType;

    public /* synthetic */ ResolvedAttribute(String str, AttributeTable attributeTable, WatchFaceAttributeType watchFaceAttributeType, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, attributeTable, watchFaceAttributeType);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getCreatorKey() {
        return this.creatorKey;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final WatchFaceAttributeType getMcuType() {
        return this.mcuType;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResolvedAttribute)) {
            return false;
        }
        ResolvedAttribute resolvedAttribute = (ResolvedAttribute) other;
        return gc4.b(this.creatorKey, resolvedAttribute.creatorKey) && this.table == resolvedAttribute.table && this.mcuType == resolvedAttribute.mcuType;
    }

    public int hashCode() {
        return (((gc4.c(this.creatorKey) * 31) + this.table.hashCode()) * 31) + this.mcuType.hashCode();
    }

    @NotNull
    public String toString() {
        return "ResolvedAttribute(creatorKey=" + gc4.d(this.creatorKey) + ", table=" + this.table + ", mcuType=" + this.mcuType + ")";
    }

    public ResolvedAttribute(String str, AttributeTable attributeTable, WatchFaceAttributeType watchFaceAttributeType) {
        this.creatorKey = str;
        this.table = attributeTable;
        this.mcuType = watchFaceAttributeType;
    }
}
