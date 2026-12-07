package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simpleframework.xml.strategy.Name;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u001d\u0018\u0000 ?2\u00020\u0001:\u0002\r\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0006J\r\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\"\u0010\u0013\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0017\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u000e\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R\"\u0010\u001d\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b\"\u0004\b\u001b\u0010\u001cR\"\u0010!\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u000e\u001a\u0004\b\u001f\u0010\u0010\"\u0004\b \u0010\u0012R\"\u0010)\u001a\u00020\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010,\u001a\u00020\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010$\u001a\u0004\b#\u0010&\"\u0004\b+\u0010(R\"\u0010/\u001a\u00020\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010$\u001a\u0004\b*\u0010&\"\u0004\b.\u0010(R\"\u00102\u001a\u00020\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010$\u001a\u0004\b0\u0010&\"\u0004\b1\u0010(R$\u00105\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010\u0019\u001a\u0004\b\u001e\u0010\u000b\"\u0004\b4\u0010\u001cR*\u0010=\u001a\n\u0012\u0004\u0012\u000207\u0018\u0001068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b\r\u0010:\"\u0004\b;\u0010<R$\u0010@\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0019\u001a\u0004\b>\u0010\u000b\"\u0004\b?\u0010\u001cR$\u0010E\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010A\u001a\u0004\b\u0018\u0010B\"\u0004\bC\u0010DR$\u0010G\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010A\u001a\u0004\b8\u0010B\"\u0004\bF\u0010DR$\u0010L\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010H\u001a\u0004\b\u0014\u0010I\"\u0004\bJ\u0010KR$\u0010Q\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010M\u001a\u0004\b3\u0010N\"\u0004\bO\u0010PR$\u0010S\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010M\u001a\u0004\b-\u0010N\"\u0004\bR\u0010P¨\u0006T"}, d2 = {"Lcom/oplus/aiunit/vision/sxe;", "", "<init>", "()V", "", CmcdData.OBJECT_TYPE_MANIFEST, "()Z", "n", "o", "", "toString", "()Ljava/lang/String;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "getLivePhotoSpecVersion", "()I", "r", "(I)V", "livePhotoSpecVersion", "b", "getMotionPhoto", "u", "motionPhoto", "c", "Ljava/lang/String;", "getMotionPhotoVersion", "y", "(Ljava/lang/String;)V", "motionPhotoVersion", "d", "k", "C", "oLivePhotoVersion", "", "e", "J", CmcdData.STREAM_TYPE_LIVE, "()J", "D", "(J)V", "oLiveVideoLength", "f", "w", "motionPhotoPresentationTimestampUs", "g", "x", "motionPhotoPrimaryPresentationTimestampUs", CmcdData.STREAMING_FORMAT_HLS, "setMotionPhotoVideoOffset", "motionPhotoVideoOffset", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "v", "motionPhotoOwner", "", "Lcom/oplus/aiunit/vision/sxe$b;", "j", "Ljava/util/List;", "()Ljava/util/List;", TtmlNode.TAG_P, "(Ljava/util/List;)V", "containerItems", "getHdrgmVersion", "q", "hdrgmVersion", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "t", "(Ljava/lang/Boolean;)V", "motionEnable", "B", "motionSoundEnable", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", CmcdData.STREAMING_FORMAT_SS, "(Ljava/lang/Integer;)V", "motionEditorFlag", "Ljava/lang/Long;", "()Ljava/lang/Long;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Ljava/lang/Long;)V", "motionPhotoVideoStart", "z", "motionPhotoVideoEnd", "olive-decoder"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.sxe, reason: from toString */
/* loaded from: classes7.dex */
public final class PrimaryXmpInfo {

    /* renamed from: b, reason: from kotlin metadata */
    public int motionPhoto;

    /* renamed from: e, reason: from kotlin metadata */
    public long oLiveVideoLength;

    /* renamed from: h, reason: from kotlin metadata */
    public long motionPhotoVideoOffset;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public String motionPhotoOwner;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public List<b> containerItems;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public String hdrgmVersion;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public Boolean motionEnable;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public Boolean motionSoundEnable;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public Integer motionEditorFlag;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public Long motionPhotoVideoStart;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public Long motionPhotoVideoEnd;

    /* renamed from: a, reason: from kotlin metadata */
    public int livePhotoSpecVersion = -1;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public String motionPhotoVersion = "";

    /* renamed from: d, reason: from kotlin metadata */
    public int oLivePhotoVersion = 1;

    /* renamed from: f, reason: from kotlin metadata */
    public long motionPhotoPresentationTimestampUs = -1;

    /* renamed from: g, reason: from kotlin metadata */
    public long motionPhotoPrimaryPresentationTimestampUs = -1;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0017\u0010\u000b\"\u0004\b\u0018\u0010\u0016R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u001a\u0010\u001bR\"\u0010\u0007\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b\u001c\u0010\r\"\u0004\b\u001d\u0010\u001b¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/sxe$b;", "", "", "mimeType", "semantic", "", Name.LENGTH, "padding", "<init>", "(Ljava/lang/String;Ljava/lang/String;II)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "e", "(Ljava/lang/String;)V", "c", "g", "I", "d", "(I)V", "getPadding", "f", "olive-decoder"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.sxe$b */
    public static final /* data */ class b {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public String mimeType;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public String semantic;

        /* renamed from: c, reason: from kotlin metadata */
        public int length;

        /* renamed from: d, reason: from kotlin metadata */
        public int padding;

        public b() {
            this(null, null, 0, 0, 15, null);
        }

        /* renamed from: a, reason: from getter */
        public final int getLength() {
            return this.length;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getMimeType() {
            return this.mimeType;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getSemantic() {
            return this.semantic;
        }

        public final void d(int i) {
            this.length = i;
        }

        public final void e(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.mimeType = str;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof b)) {
                return false;
            }
            b bVar = (b) other;
            return Intrinsics.areEqual(this.mimeType, bVar.mimeType) && Intrinsics.areEqual(this.semantic, bVar.semantic) && this.length == bVar.length && this.padding == bVar.padding;
        }

        public final void f(int i) {
            this.padding = i;
        }

        public final void g(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.semantic = str;
        }

        public int hashCode() {
            return (((((this.mimeType.hashCode() * 31) + this.semantic.hashCode()) * 31) + Integer.hashCode(this.length)) * 31) + Integer.hashCode(this.padding);
        }

        @NotNull
        public String toString() {
            return "\n                ContainerItem(\n                    mimeType='" + this.mimeType + "', \n                    semantic='" + this.semantic + "', \n                    length=" + this.length + ", \n                    padding=" + this.padding + "\n                )";
        }

        public b(@NotNull String mimeType, @NotNull String semantic, int i, int i2) {
            Intrinsics.checkNotNullParameter(mimeType, "mimeType");
            Intrinsics.checkNotNullParameter(semantic, "semantic");
            this.mimeType = mimeType;
            this.semantic = semantic;
            this.length = i;
            this.padding = i2;
        }

        public /* synthetic */ b(String str, String str2, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? -1 : i, (i3 & 8) != 0 ? -1 : i2);
        }
    }

    public final void A(@Nullable Long l) {
        this.motionPhotoVideoStart = l;
    }

    public final void B(@Nullable Boolean bool) {
        this.motionSoundEnable = bool;
    }

    public final void C(int i) {
        this.oLivePhotoVersion = i;
    }

    public final void D(long j) {
        this.oLiveVideoLength = j;
    }

    @Nullable
    public final List<b> a() {
        return this.containerItems;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final Integer getMotionEditorFlag() {
        return this.motionEditorFlag;
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final Boolean getMotionEnable() {
        return this.motionEnable;
    }

    @Nullable
    /* renamed from: d, reason: from getter */
    public final String getMotionPhotoOwner() {
        return this.motionPhotoOwner;
    }

    /* renamed from: e, reason: from getter */
    public final long getMotionPhotoPresentationTimestampUs() {
        return this.motionPhotoPresentationTimestampUs;
    }

    /* renamed from: f, reason: from getter */
    public final long getMotionPhotoPrimaryPresentationTimestampUs() {
        return this.motionPhotoPrimaryPresentationTimestampUs;
    }

    @Nullable
    /* renamed from: g, reason: from getter */
    public final Long getMotionPhotoVideoEnd() {
        return this.motionPhotoVideoEnd;
    }

    /* renamed from: h, reason: from getter */
    public final long getMotionPhotoVideoOffset() {
        return this.motionPhotoVideoOffset;
    }

    @Nullable
    /* renamed from: i, reason: from getter */
    public final Long getMotionPhotoVideoStart() {
        return this.motionPhotoVideoStart;
    }

    @Nullable
    /* renamed from: j, reason: from getter */
    public final Boolean getMotionSoundEnable() {
        return this.motionSoundEnable;
    }

    /* renamed from: k, reason: from getter */
    public final int getOLivePhotoVersion() {
        return this.oLivePhotoVersion;
    }

    /* renamed from: l, reason: from getter */
    public final long getOLiveVideoLength() {
        return this.oLiveVideoLength;
    }

    public final boolean m() {
        return this.motionPhoto == 1;
    }

    public final boolean n() {
        return this.livePhotoSpecVersion == 1;
    }

    public final boolean o() {
        return this.livePhotoSpecVersion == 2;
    }

    public final void p(@Nullable List<b> list) {
        this.containerItems = list;
    }

    public final void q(@Nullable String str) {
        this.hdrgmVersion = str;
    }

    public final void r(int i) {
        this.livePhotoSpecVersion = i;
    }

    public final void s(@Nullable Integer num) {
        this.motionEditorFlag = num;
    }

    public final void t(@Nullable Boolean bool) {
        this.motionEnable = bool;
    }

    @NotNull
    public String toString() {
        return "PrimaryXmpInfo(\n            livePhotoSpecVersion=" + this.livePhotoSpecVersion + ",\n            motionPhoto=" + this.motionPhoto + ", \n            motionPhotoVersion=" + this.motionPhotoVersion + ", \n            oLivePhotoVersion=" + this.oLivePhotoVersion + ",\n            motionPhotoPresentationTimestampUs=" + this.motionPhotoPresentationTimestampUs + ", \n            motionPhotoPrimaryPresentationTimestampUs=" + this.motionPhotoPrimaryPresentationTimestampUs + ", \n            motionPhotoVideoOffset=" + this.motionPhotoVideoOffset + "\n            motionPhotoEnable=" + this.motionEnable + "\n            motionPhotoSoundEnable=" + this.motionSoundEnable + "\n            motionPhotoEditorFlag=" + this.motionEditorFlag + "\n            motionPhotoVideoStart=" + this.motionPhotoVideoStart + "\n            motionPhotoVideoEnd=" + this.motionPhotoVideoEnd + "\n            owner=" + ((Object) this.motionPhotoOwner) + "\n            containerItems=" + this.containerItems + "\n            )";
    }

    public final void u(int i) {
        this.motionPhoto = i;
    }

    public final void v(@Nullable String str) {
        this.motionPhotoOwner = str;
    }

    public final void w(long j) {
        this.motionPhotoPresentationTimestampUs = j;
    }

    public final void x(long j) {
        this.motionPhotoPrimaryPresentationTimestampUs = j;
    }

    public final void y(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.motionPhotoVersion = str;
    }

    public final void z(@Nullable Long l) {
        this.motionPhotoVideoEnd = l;
    }
}
