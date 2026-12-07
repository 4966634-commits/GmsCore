package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b)\b\u0080\b\u0018\u0000 B2\u00020\u0001:\u0001\u0016B\u0093\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001e\u001a\u00020\f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0002H\u0016¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010$\u001a\u0004\b%\u0010!R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010$\u001a\u0004\b&\u0010!R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010#R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010\u0017R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b-\u0010$\u001a\u0004\b.\u0010!R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b/\u0010$\u001a\u0004\b0\u0010!R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b1\u0010$\u001a\u0004\b2\u0010!R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b7\u0010$\u001a\u0004\b8\u0010!R\u0017\u0010\u000f\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b9\u0010(\u001a\u0004\b:\u0010#R\u0017\u0010\u0010\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b;\u0010(\u001a\u0004\b<\u0010#R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b=\u0010$\u001a\u0004\b>\u0010!R\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b?\u0010$\u001a\u0004\b@\u0010!R\u0017\u0010\u0013\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\bA\u00104\u001a\u0004\b\u0013\u00106¨\u0006C"}, d2 = {"Lcom/oplus/aiunit/vision/vjb;", "", "", "type", "crc32", "", "uniqueId", "", "version", "style", "parseWay", "nameId", "", "fontIdValid", "fontId", "enName", "cnName", "wfType", "powerLevel", "isWristRaiseSwitchPic", "<init>", "(IILjava/lang/String;[BIIIZILjava/lang/String;Ljava/lang/String;IIZ)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()[B", "Lcom/oplus/aiunit/vision/alb;", "writer", "", "b", "(Lcom/oplus/aiunit/vision/alb;)V", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "I", "getType", "getCrc32", "c", "Ljava/lang/String;", "getUniqueId", "d", "[B", "getVersion", "e", "getStyle", "f", "getParseWay", "g", "getNameId", CmcdData.STREAMING_FORMAT_HLS, "Z", "getFontIdValid", "()Z", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "getFontId", "j", "getEnName", "k", "getCnName", CmcdData.STREAM_TYPE_LIVE, "getWfType", CmcdData.OBJECT_TYPE_MANIFEST, "getPowerLevel", "n", "o", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.vjb, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class McuBinSettings {

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final byte[] p = {79, 80, 80, 79, 95, 87, 70, 0};

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int type;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int crc32;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String uniqueId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final byte[] version;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int style;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final int parseWay;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final int nameId;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final boolean fontIdValid;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final int fontId;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final String enName;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final String cnName;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final int wfType;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final int powerLevel;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final boolean isWristRaiseSwitchPic;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0010¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/vjb$a;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/alb;", "writer", "", "value", "", "fieldSize", "", "nullTerminate", "", "b", "(Lcom/oplus/aiunit/vision/alb;Ljava/lang/String;IZ)V", "CRC32_PLACEHOLDER", "I", "IS_CREATION_WF", "NAME_FIELD_SIZE", "SIZE", "UNIQUE_ID_SIZE", "VERSION_SIZE", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMcuBinSettings.kt\nKotlin\n*S Kotlin\n*F\n+ 1 McuBinSettings.kt\ncom/heytap/facekit/packageBin/bin/McuBinSettings$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,282:1\n1#2:283\n*E\n"})
    /* renamed from: com.oplus.aiunit.vision.vjb$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void c(Companion companion, alb albVar, String str, int i, boolean z, int i2, Object obj) {
            if ((i2 & 8) != 0) {
                z = true;
            }
            companion.b(albVar, str, i, z);
        }

        public final void b(alb writer, String value, int fieldSize, boolean nullTerminate) {
            byte[] bArrEncodeToByteArray = StringsKt.encodeToByteArray(value);
            int i = nullTerminate ? fieldSize - 1 : fieldSize;
            if (bArrEncodeToByteArray.length > i) {
                bArrEncodeToByteArray = Arrays.copyOf(bArrEncodeToByteArray, i);
                Intrinsics.checkNotNullExpressionValue(bArrEncodeToByteArray, "copyOf(this, newSize)");
            }
            writer.d(bArrEncodeToByteArray);
            writer.g(fieldSize - bArrEncodeToByteArray.length);
        }

        public Companion() {
        }
    }

    public McuBinSettings() {
        this(0, 0, null, null, 0, 0, 0, false, 0, null, null, 0, 0, false, 16383, null);
    }

    @NotNull
    public final byte[] a() {
        alb albVar = new alb(null, 1, null);
        b(albVar);
        return albVar.b();
    }

    public final void b(@NotNull alb writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        int iA = writer.a();
        writer.d(p);
        writer.f(this.type);
        writer.f(this.crc32);
        Companion companion = INSTANCE;
        companion.b(writer, this.uniqueId, 32, false);
        byte[] bArrCopyOf = Arrays.copyOf(this.version, 4);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(this, newSize)");
        writer.d(bArrCopyOf);
        writer.c(this.style);
        writer.c(this.parseWay);
        writer.c(this.nameId);
        writer.c(((this.fontId & 127) << 1) | (this.fontIdValid ? 1 : 0));
        Companion.c(companion, writer, this.enName, 64, false, 8, null);
        Companion.c(companion, writer, this.cnName, 64, false, 8, null);
        writer.c(this.wfType);
        writer.c(this.powerLevel);
        writer.c(1);
        writer.c(this.isWristRaiseSwitchPic ? 1 : 0);
        writer.g(256 - (writer.a() - iA));
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof McuBinSettings)) {
            return false;
        }
        McuBinSettings mcuBinSettings = (McuBinSettings) other;
        return this.type == mcuBinSettings.type && this.crc32 == mcuBinSettings.crc32 && Intrinsics.areEqual(this.uniqueId, mcuBinSettings.uniqueId) && Arrays.equals(this.version, mcuBinSettings.version) && this.style == mcuBinSettings.style && this.parseWay == mcuBinSettings.parseWay && this.nameId == mcuBinSettings.nameId && this.fontIdValid == mcuBinSettings.fontIdValid && this.fontId == mcuBinSettings.fontId && Intrinsics.areEqual(this.enName, mcuBinSettings.enName) && Intrinsics.areEqual(this.cnName, mcuBinSettings.cnName) && this.wfType == mcuBinSettings.wfType && this.powerLevel == mcuBinSettings.powerLevel && this.isWristRaiseSwitchPic == mcuBinSettings.isWristRaiseSwitchPic;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((this.type * 31) + this.crc32) * 31) + this.uniqueId.hashCode()) * 31) + Arrays.hashCode(this.version)) * 31) + this.style) * 31) + this.parseWay) * 31) + this.nameId) * 31) + Boolean.hashCode(this.fontIdValid)) * 31) + this.fontId) * 31) + this.enName.hashCode()) * 31) + this.cnName.hashCode()) * 31) + this.wfType) * 31) + this.powerLevel) * 31) + Boolean.hashCode(this.isWristRaiseSwitchPic);
    }

    @NotNull
    public String toString() {
        return "McuBinSettings(type=" + this.type + ", crc32=" + this.crc32 + ", uniqueId=" + this.uniqueId + ", version=" + Arrays.toString(this.version) + ", style=" + this.style + ", parseWay=" + this.parseWay + ", nameId=" + this.nameId + ", fontIdValid=" + this.fontIdValid + ", fontId=" + this.fontId + ", enName=" + this.enName + ", cnName=" + this.cnName + ", wfType=" + this.wfType + ", powerLevel=" + this.powerLevel + ", isWristRaiseSwitchPic=" + this.isWristRaiseSwitchPic + ")";
    }

    public McuBinSettings(int i, int i2, @NotNull String uniqueId, @NotNull byte[] version, int i3, int i4, int i5, boolean z, int i6, @NotNull String enName, @NotNull String cnName, int i7, int i8, boolean z2) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(enName, "enName");
        Intrinsics.checkNotNullParameter(cnName, "cnName");
        this.type = i;
        this.crc32 = i2;
        this.uniqueId = uniqueId;
        this.version = version;
        this.style = i3;
        this.parseWay = i4;
        this.nameId = i5;
        this.fontIdValid = z;
        this.fontId = i6;
        this.enName = enName;
        this.cnName = cnName;
        this.wfType = i7;
        this.powerLevel = i8;
        this.isWristRaiseSwitchPic = z2;
    }

    public /* synthetic */ McuBinSettings(int i, int i2, String str, byte[] bArr, int i3, int i4, int i5, boolean z, int i6, String str2, String str3, int i7, int i8, boolean z2, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? 0 : i, (i9 & 2) != 0 ? 305419896 : i2, (i9 & 4) != 0 ? "" : str, (i9 & 8) != 0 ? new byte[]{0, 0, 0, 1} : bArr, (i9 & 16) != 0 ? 0 : i3, (i9 & 32) != 0 ? 0 : i4, (i9 & 64) != 0 ? 0 : i5, (i9 & 128) != 0 ? false : z, (i9 & 256) != 0 ? 0 : i6, (i9 & 512) != 0 ? "" : str2, (i9 & 1024) == 0 ? str3 : "", (i9 & 2048) != 0 ? 0 : i7, (i9 & 4096) == 0 ? i8 : 0, (i9 & 8192) != 0 ? true : z2);
    }
}
