package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.List;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b0\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u0000 ?2\u00020\u0001:\u0001\u001bBs\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0017\"\u0004\b\u001e\u0010\u001fR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0015\"\u0004\b#\u0010$R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R$\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010&\u001a\u0004\b,\u0010(\"\u0004\b-\u0010*R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R*\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u00104\u001a\u0004\b\u001b\u00105\"\u0004\b+\u00106R$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u00107\u001a\u0004\b \u00108\"\u0004\b.\u00109R\"\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010:\u001a\u0004\b;\u0010<\"\u0004\b%\u0010=R\"\u0010\u0011\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010:\u001a\u0004\b>\u0010<\"\u0004\b?\u0010=R\u001c\u0010C\u001a\n A*\u0004\u0018\u00010@0@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010B¨\u0006D"}, d2 = {"Lcom/oplus/aiunit/vision/d5d;", "", "", "oLivePhotoVersion", "", "oLivePhotoOwner", "", "oliveEnable", "oliveSoundEnable", "oliveEditorFlag", "", "Lcom/oplus/aiunit/vision/h6a;", "images", "Lcom/oplus/aiunit/vision/s8c;", "microVideo", "", "coverTimeInUs", "primaryPhotoTimeInUs", "<init>", "(ILjava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/util/List;Lcom/oplus/aiunit/vision/s8c;JJ)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "getOLivePhotoVersion", "g", "(I)V", "b", "Ljava/lang/String;", "getOLivePhotoOwner", "f", "(Ljava/lang/String;)V", "c", "Ljava/lang/Boolean;", "getOliveEnable", "()Ljava/lang/Boolean;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/Boolean;)V", "d", "getOliveSoundEnable", "j", "e", "Ljava/lang/Integer;", "getOliveEditorFlag", "()Ljava/lang/Integer;", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/Integer;)V", "Ljava/util/List;", "()Ljava/util/List;", "(Ljava/util/List;)V", "Lcom/oplus/aiunit/vision/s8c;", "()Lcom/oplus/aiunit/vision/s8c;", "(Lcom/oplus/aiunit/vision/s8c;)V", "J", "getCoverTimeInUs", "()J", "(J)V", "getPrimaryPhotoTimeInUs", "k", "Ljava/util/logging/Logger;", "kotlin.jvm.PlatformType", "Ljava/util/logging/Logger;", "logger", "olive-decoder"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.d5d, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class OLivePhoto {

    /* renamed from: a, reason: from kotlin metadata */
    public int oLivePhotoVersion;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public String oLivePhotoOwner;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public Boolean oliveEnable;

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public Boolean oliveSoundEnable;

    /* renamed from: e, reason: from kotlin metadata */
    @Nullable
    public Integer oliveEditorFlag;

    /* renamed from: f, reason: from kotlin metadata */
    @Nullable
    public List<Image> images;

    /* renamed from: g, reason: from kotlin metadata */
    @Nullable
    public MicroVideo microVideo;

    /* renamed from: h, reason: from kotlin metadata */
    public long coverTimeInUs;

    /* renamed from: i, reason: from kotlin metadata */
    public long primaryPhotoTimeInUs;

    /* renamed from: j, reason: from kotlin metadata */
    public final Logger logger;

    public OLivePhoto() {
        this(0, null, null, null, null, null, null, 0L, 0L, 511, null);
    }

    @Nullable
    public final List<Image> a() {
        return this.images;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final MicroVideo getMicroVideo() {
        return this.microVideo;
    }

    public final void c(long j) {
        this.coverTimeInUs = j;
    }

    public final void d(@Nullable List<Image> list) {
        this.images = list;
    }

    public final void e(@Nullable MicroVideo microVideo) {
        this.microVideo = microVideo;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OLivePhoto)) {
            return false;
        }
        OLivePhoto oLivePhoto = (OLivePhoto) other;
        return this.oLivePhotoVersion == oLivePhoto.oLivePhotoVersion && Intrinsics.areEqual(this.oLivePhotoOwner, oLivePhoto.oLivePhotoOwner) && Intrinsics.areEqual(this.oliveEnable, oLivePhoto.oliveEnable) && Intrinsics.areEqual(this.oliveSoundEnable, oLivePhoto.oliveSoundEnable) && Intrinsics.areEqual(this.oliveEditorFlag, oLivePhoto.oliveEditorFlag) && Intrinsics.areEqual(this.images, oLivePhoto.images) && Intrinsics.areEqual(this.microVideo, oLivePhoto.microVideo) && this.coverTimeInUs == oLivePhoto.coverTimeInUs && this.primaryPhotoTimeInUs == oLivePhoto.primaryPhotoTimeInUs;
    }

    public final void f(@Nullable String str) {
        this.oLivePhotoOwner = str;
    }

    public final void g(int i) {
        this.oLivePhotoVersion = i;
    }

    public final void h(@Nullable Integer num) {
        this.oliveEditorFlag = num;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.oLivePhotoVersion) * 31;
        String str = this.oLivePhotoOwner;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.oliveEnable;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.oliveSoundEnable;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num = this.oliveEditorFlag;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        List<Image> list = this.images;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        MicroVideo microVideo = this.microVideo;
        return ((((iHashCode6 + (microVideo != null ? microVideo.hashCode() : 0)) * 31) + Long.hashCode(this.coverTimeInUs)) * 31) + Long.hashCode(this.primaryPhotoTimeInUs);
    }

    public final void i(@Nullable Boolean bool) {
        this.oliveEnable = bool;
    }

    public final void j(@Nullable Boolean bool) {
        this.oliveSoundEnable = bool;
    }

    public final void k(long j) {
        this.primaryPhotoTimeInUs = j;
    }

    @NotNull
    public String toString() {
        return "OLivePhoto(\n            version=" + this.oLivePhotoVersion + "\n            olivePhotoEnable=" + this.oliveEnable + "\n            oliveEditorFlag=" + this.oliveEditorFlag + "\n            owner=" + ((Object) this.oLivePhotoOwner) + ",\n            images=" + this.images + ", \n            microVideo=" + this.microVideo + ", \n            coverTimeInUs=" + this.coverTimeInUs + ",\n            primaryImageTimeInUs=" + this.primaryPhotoTimeInUs + "\n            )";
    }

    public OLivePhoto(int i, @Nullable String str, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Integer num, @Nullable List<Image> list, @Nullable MicroVideo microVideo, long j, long j2) {
        this.oLivePhotoVersion = i;
        this.oLivePhotoOwner = str;
        this.oliveEnable = bool;
        this.oliveSoundEnable = bool2;
        this.oliveEditorFlag = num;
        this.images = list;
        this.microVideo = microVideo;
        this.coverTimeInUs = j;
        this.primaryPhotoTimeInUs = j2;
        this.logger = Logger.getLogger("OLivePhoto");
    }

    public /* synthetic */ OLivePhoto(int i, String str, Boolean bool, Boolean bool2, Integer num, List list, MicroVideo microVideo, long j, long j2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 1 : i, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : bool, (i2 & 8) != 0 ? null : bool2, (i2 & 16) != 0 ? null : num, (i2 & 32) != 0 ? null : list, (i2 & 64) != 0 ? null : microVideo, (i2 & 128) != 0 ? 0L : j, (i2 & 256) != 0 ? -1L : j2);
    }
}
