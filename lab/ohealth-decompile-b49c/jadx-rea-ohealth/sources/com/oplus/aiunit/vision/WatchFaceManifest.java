package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.accessory.constant.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.json.JsonObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0010!\n\u0002\b\u0004\b\u0087\b\u0018\u0000 D2\u00020\u0001:\u0001\u001bB\u0085\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00122\b\b\u0002\u0010\u0017\u001a\u00020\t¢\u0006\u0004\b\u0019\u0010\u001aJ\u008e\u0001\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010\"\u001a\u00020\t2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010$\u001a\u0004\b%\u0010\u001eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010$\u001a\u0004\b'\u0010\u001eR \u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b(\u0010$\u0012\u0004\b*\u0010+\u001a\u0004\b)\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b(\u0010 R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b.\u0010-\u001a\u0004\b/\u0010 R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b,\u00102R \u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b'\u0010$\u0012\u0004\b3\u0010+\u001a\u0004\b.\u0010\u001eR \u0010\f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b4\u0010$\u0012\u0004\b6\u0010+\u001a\u0004\b5\u0010\u001eR\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b7\u0010$\u001a\u0004\b8\u0010\u001eR\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b0\u0010;R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b5\u0010<\u001a\u0004\b=\u0010>R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006¢\u0006\f\n\u0004\b=\u0010?\u001a\u0004\b9\u0010@R\u001d\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00180A8\u0006¢\u0006\f\n\u0004\b\u0019\u0010?\u001a\u0004\b7\u0010@R\u001d\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00180A8\u0006¢\u0006\f\n\u0004\b)\u0010?\u001a\u0004\b4\u0010@¨\u0006E"}, d2 = {"Lcom/oplus/aiunit/vision/nvo;", "", "", "watchName", "name", Constants.EXTRA_UUID, "", "colorDepth", "wfType", "", "hasVideo", "imgFill", "previewSmall", "wfVersion", "Lcom/oplus/aiunit/vision/evo;", "lcdSize", "Lkotlinx/serialization/json/JsonObject;", "strings", "", "Lcom/oplus/aiunit/vision/xxo;", "preview", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/oplus/aiunit/vision/evo;Lkotlinx/serialization/json/JsonObject;Ljava/util/List;)V", "isAod", "Lcom/oplus/aiunit/vision/ssl;", CmcdData.OBJECT_TYPE_MANIFEST, "(Z)Ljava/util/List;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/oplus/aiunit/vision/evo;Lkotlinx/serialization/json/JsonObject;Ljava/util/List;)Lcom/oplus/aiunit/vision/nvo;", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "o", "b", "g", "c", "n", "getUuid$annotations", "()V", "d", "I", "e", TtmlNode.TAG_P, "f", "Z", "()Z", "getImgFill$annotations", CmcdData.STREAMING_FORMAT_HLS, "k", "getPreviewSmall$annotations", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "q", "j", "Lcom/oplus/aiunit/vision/evo;", "()Lcom/oplus/aiunit/vision/evo;", "Lkotlinx/serialization/json/JsonObject;", CmcdData.STREAM_TYPE_LIVE, "()Lkotlinx/serialization/json/JsonObject;", "Ljava/util/List;", "()Ljava/util/List;", "", "parsedStyle", "parsedAodStyle", "Companion", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Serializable(with = ovo.class)
@SourceDebugExtension({"SMAP\nWatchFaceManifest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatchFaceManifest.kt\ncom/heytap/facekit/manifest/WatchFaceManifest\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,113:1\n1#2:114\n1855#3,2:115\n*S KotlinDebug\n*F\n+ 1 WatchFaceManifest.kt\ncom/heytap/facekit/manifest/WatchFaceManifest\n*L\n97#1:115,2\n*E\n"})
/* renamed from: com.oplus.aiunit.vision.nvo, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class WatchFaceManifest {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String watchName;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String name;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String uuid;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int colorDepth;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int wfType;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean hasVideo;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String imgFill;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String previewSmall;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final String wfVersion;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final WatchFaceLcdSize lcdSize;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final JsonObject strings;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<WatchFacePreviewItem> preview;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final List<ssl> parsedStyle;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final List<ssl> parsedAodStyle;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/aiunit/vision/nvo$a;", "", "<init>", "()V", "Lkotlinx/serialization/KSerializer;", "Lcom/oplus/aiunit/vision/nvo;", "serializer", "()Lkotlinx/serialization/KSerializer;", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.nvo$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer<WatchFaceManifest> serializer() {
            return ovo.a;
        }

        public Companion() {
        }
    }

    public WatchFaceManifest() {
        this(null, null, null, 0, 0, false, null, null, null, null, null, null, 4095, null);
    }

    public static /* synthetic */ WatchFaceManifest b(WatchFaceManifest watchFaceManifest, String str, String str2, String str3, int i, int i2, boolean z, String str4, String str5, String str6, WatchFaceLcdSize evoVar, JsonObject jsonObject, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = watchFaceManifest.watchName;
        }
        if ((i3 & 2) != 0) {
            str2 = watchFaceManifest.name;
        }
        if ((i3 & 4) != 0) {
            str3 = watchFaceManifest.uuid;
        }
        if ((i3 & 8) != 0) {
            i = watchFaceManifest.colorDepth;
        }
        if ((i3 & 16) != 0) {
            i2 = watchFaceManifest.wfType;
        }
        if ((i3 & 32) != 0) {
            z = watchFaceManifest.hasVideo;
        }
        if ((i3 & 64) != 0) {
            str4 = watchFaceManifest.imgFill;
        }
        if ((i3 & 128) != 0) {
            str5 = watchFaceManifest.previewSmall;
        }
        if ((i3 & 256) != 0) {
            str6 = watchFaceManifest.wfVersion;
        }
        if ((i3 & 512) != 0) {
            evoVar = watchFaceManifest.lcdSize;
        }
        if ((i3 & 1024) != 0) {
            jsonObject = watchFaceManifest.strings;
        }
        if ((i3 & 2048) != 0) {
            list = watchFaceManifest.preview;
        }
        JsonObject jsonObject2 = jsonObject;
        List list2 = list;
        String str7 = str6;
        WatchFaceLcdSize evoVar2 = evoVar;
        String str8 = str4;
        String str9 = str5;
        int i4 = i2;
        boolean z2 = z;
        return watchFaceManifest.a(str, str2, str3, i, i4, z2, str8, str9, str7, evoVar2, jsonObject2, list2);
    }

    @NotNull
    public final WatchFaceManifest a(@NotNull String watchName, @NotNull String name, @NotNull String uuid, int colorDepth, int wfType, boolean hasVideo, @NotNull String imgFill, @NotNull String previewSmall, @NotNull String wfVersion, @NotNull WatchFaceLcdSize lcdSize, @NotNull JsonObject strings, @NotNull List<WatchFacePreviewItem> preview) {
        Intrinsics.checkNotNullParameter(watchName, "watchName");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(imgFill, "imgFill");
        Intrinsics.checkNotNullParameter(previewSmall, "previewSmall");
        Intrinsics.checkNotNullParameter(wfVersion, "wfVersion");
        Intrinsics.checkNotNullParameter(lcdSize, "lcdSize");
        Intrinsics.checkNotNullParameter(strings, "strings");
        Intrinsics.checkNotNullParameter(preview, "preview");
        return new WatchFaceManifest(watchName, name, uuid, colorDepth, wfType, hasVideo, imgFill, previewSmall, wfVersion, lcdSize, strings, preview);
    }

    /* renamed from: c, reason: from getter */
    public final int getColorDepth() {
        return this.colorDepth;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getHasVideo() {
        return this.hasVideo;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getImgFill() {
        return this.imgFill;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WatchFaceManifest)) {
            return false;
        }
        WatchFaceManifest watchFaceManifest = (WatchFaceManifest) other;
        return Intrinsics.areEqual(this.watchName, watchFaceManifest.watchName) && Intrinsics.areEqual(this.name, watchFaceManifest.name) && Intrinsics.areEqual(this.uuid, watchFaceManifest.uuid) && this.colorDepth == watchFaceManifest.colorDepth && this.wfType == watchFaceManifest.wfType && this.hasVideo == watchFaceManifest.hasVideo && Intrinsics.areEqual(this.imgFill, watchFaceManifest.imgFill) && Intrinsics.areEqual(this.previewSmall, watchFaceManifest.previewSmall) && Intrinsics.areEqual(this.wfVersion, watchFaceManifest.wfVersion) && Intrinsics.areEqual(this.lcdSize, watchFaceManifest.lcdSize) && Intrinsics.areEqual(this.strings, watchFaceManifest.strings) && Intrinsics.areEqual(this.preview, watchFaceManifest.preview);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final WatchFaceLcdSize getLcdSize() {
        return this.lcdSize;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final List<ssl> h() {
        return this.parsedAodStyle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int iHashCode = ((((((((this.watchName.hashCode() * 31) + this.name.hashCode()) * 31) + this.uuid.hashCode()) * 31) + Integer.hashCode(this.colorDepth)) * 31) + Integer.hashCode(this.wfType)) * 31;
        boolean z = this.hasVideo;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return ((((((((((((iHashCode + i) * 31) + this.imgFill.hashCode()) * 31) + this.previewSmall.hashCode()) * 31) + this.wfVersion.hashCode()) * 31) + this.lcdSize.hashCode()) * 31) + this.strings.hashCode()) * 31) + this.preview.hashCode();
    }

    @NotNull
    public final List<ssl> i() {
        return this.parsedStyle;
    }

    @NotNull
    public final List<WatchFacePreviewItem> j() {
        return this.preview;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final String getPreviewSmall() {
        return this.previewSmall;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final JsonObject getStrings() {
        return this.strings;
    }

    @NotNull
    public final List<ssl> m(boolean isAod) {
        return isAod ? this.parsedAodStyle : this.parsedStyle;
    }

    @NotNull
    /* renamed from: n, reason: from getter */
    public final String getUuid() {
        return this.uuid;
    }

    @NotNull
    /* renamed from: o, reason: from getter */
    public final String getWatchName() {
        return this.watchName;
    }

    /* renamed from: p, reason: from getter */
    public final int getWfType() {
        return this.wfType;
    }

    @NotNull
    /* renamed from: q, reason: from getter */
    public final String getWfVersion() {
        return this.wfVersion;
    }

    @NotNull
    public String toString() {
        return "WatchFaceManifest(watchName=" + this.watchName + ", name=" + this.name + ", uuid=" + this.uuid + ", colorDepth=" + this.colorDepth + ", wfType=" + this.wfType + ", hasVideo=" + this.hasVideo + ", imgFill=" + this.imgFill + ", previewSmall=" + this.previewSmall + ", wfVersion=" + this.wfVersion + ", lcdSize=" + this.lcdSize + ", strings=" + this.strings + ", preview=" + this.preview + ")";
    }

    public WatchFaceManifest(@NotNull String watchName, @NotNull String name, @NotNull String uuid, int i, int i2, boolean z, @NotNull String imgFill, @NotNull String previewSmall, @NotNull String wfVersion, @NotNull WatchFaceLcdSize lcdSize, @NotNull JsonObject strings, @NotNull List<WatchFacePreviewItem> preview) {
        Intrinsics.checkNotNullParameter(watchName, "watchName");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(imgFill, "imgFill");
        Intrinsics.checkNotNullParameter(previewSmall, "previewSmall");
        Intrinsics.checkNotNullParameter(wfVersion, "wfVersion");
        Intrinsics.checkNotNullParameter(lcdSize, "lcdSize");
        Intrinsics.checkNotNullParameter(strings, "strings");
        Intrinsics.checkNotNullParameter(preview, "preview");
        this.watchName = watchName;
        this.name = name;
        this.uuid = uuid;
        this.colorDepth = i;
        this.wfType = i2;
        this.hasVideo = z;
        this.imgFill = imgFill;
        this.previewSmall = previewSmall;
        this.wfVersion = wfVersion;
        this.lcdSize = lcdSize;
        this.strings = strings;
        this.preview = preview;
        this.parsedStyle = new ArrayList();
        this.parsedAodStyle = new ArrayList();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ WatchFaceManifest(String str, String str2, String str3, int i, int i2, boolean z, String str4, String str5, String str6, WatchFaceLcdSize evoVar, JsonObject jsonObject, List list, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        int i4 = 0;
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? "" : str3, (i3 & 8) != 0 ? 0 : i, (i3 & 16) != 0 ? 0 : i2, (i3 & 32) != 0 ? false : z, (i3 & 64) != 0 ? "" : str4, (i3 & 128) != 0 ? "" : str5, (i3 & 256) == 0 ? str6 : "", (i3 & 512) != 0 ? new WatchFaceLcdSize(i4, i4, 3, (DefaultConstructorMarker) null) : evoVar, (i3 & 1024) != 0 ? new JsonObject(MapsKt.emptyMap()) : jsonObject, (i3 & 2048) != 0 ? CollectionsKt.emptyList() : list);
    }
}
