package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simpleframework.xml.strategy.Name;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0011\"\u0004\b\u001c\u0010\u001dR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 \"\u0004\b!\u0010\"R\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u001f\u001a\u0004\b\u0019\u0010 \"\u0004\b#\u0010\"R\"\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001f\u001a\u0004\b$\u0010 \"\u0004\b%\u0010\"R$\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R$\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010&\u001a\u0004\b+\u0010(\"\u0004\b,\u0010*¨\u0006-"}, d2 = {"Lcom/oplus/aiunit/vision/s8c;", "", "", "mime", "", TypedValues.CycleType.S_WAVE_OFFSET, Name.LENGTH, "realLength", "videoStartUs", "videoEndUs", "<init>", "(Ljava/lang/String;JJJLjava/lang/Long;Ljava/lang/Long;)V", "Ljava/io/InputStream;", "livePhotoInputStream", "c", "(Ljava/io/InputStream;)Ljava/io/InputStream;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "getMime", "e", "(Ljava/lang/String;)V", "b", "J", "()J", "f", "(J)V", "d", "getRealLength", "g", "Ljava/lang/Long;", "getVideoStartUs", "()Ljava/lang/Long;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/Long;)V", "getVideoEndUs", CmcdData.STREAMING_FORMAT_HLS, "olive-decoder"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.s8c, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class MicroVideo {

    /* renamed from: a, reason: from kotlin metadata */
    @Nullable
    public String mime;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public long offset;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public long length;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public long realLength;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    public Long videoStartUs;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @Nullable
    public Long videoEndUs;

    public MicroVideo() {
        this(null, 0L, 0L, 0L, null, null, 63, null);
    }

    /* renamed from: a, reason: from getter */
    public final long getLength() {
        return this.length;
    }

    /* renamed from: b, reason: from getter */
    public final long getOffset() {
        return this.offset;
    }

    @NotNull
    public final InputStream c(@NotNull InputStream livePhotoInputStream) {
        Intrinsics.checkNotNullParameter(livePhotoInputStream, "livePhotoInputStream");
        return new ByteArrayInputStream(kp7.a(livePhotoInputStream, this.offset, (int) this.length));
    }

    public final void d(long j) {
        this.length = j;
    }

    public final void e(@Nullable String str) {
        this.mime = str;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MicroVideo)) {
            return false;
        }
        MicroVideo microVideo = (MicroVideo) other;
        return Intrinsics.areEqual(this.mime, microVideo.mime) && this.offset == microVideo.offset && this.length == microVideo.length && this.realLength == microVideo.realLength && Intrinsics.areEqual(this.videoStartUs, microVideo.videoStartUs) && Intrinsics.areEqual(this.videoEndUs, microVideo.videoEndUs);
    }

    public final void f(long j) {
        this.offset = j;
    }

    public final void g(long j) {
        this.realLength = j;
    }

    public final void h(@Nullable Long l) {
        this.videoEndUs = l;
    }

    public int hashCode() {
        String str = this.mime;
        int iHashCode = (((((((str == null ? 0 : str.hashCode()) * 31) + Long.hashCode(this.offset)) * 31) + Long.hashCode(this.length)) * 31) + Long.hashCode(this.realLength)) * 31;
        Long l = this.videoStartUs;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.videoEndUs;
        return iHashCode2 + (l2 != null ? l2.hashCode() : 0);
    }

    public final void i(@Nullable Long l) {
        this.videoStartUs = l;
    }

    @NotNull
    public String toString() {
        return "MicroVideo(\n            mime=" + ((Object) this.mime) + ", offset=" + this.offset + ", length=" + this.length + ", realLength=" + this.realLength + ", videoStartUs=" + this.videoStartUs + ", videoEndUs=" + this.videoEndUs + "\n            )";
    }

    public MicroVideo(@Nullable String str, long j, long j2, long j3, @Nullable Long l, @Nullable Long l2) {
        this.mime = str;
        this.offset = j;
        this.length = j2;
        this.realLength = j3;
        this.videoStartUs = l;
        this.videoEndUs = l2;
    }

    public /* synthetic */ MicroVideo(String str, long j, long j2, long j3, Long l, Long l2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? 0L : j, (i & 4) != 0 ? 0L : j2, (i & 8) != 0 ? 0L : j3, (i & 16) != 0 ? null : l, (i & 32) != 0 ? null : l2);
    }
}
