package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.datacollection.DBDataCollection;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0005\b\f\u0013\u0019\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R(\u0010\u000e\u001a\b\u0018\u00010\u0007R\u00020\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR(\u0010\u0015\u001a\b\u0018\u00010\u000fR\u00020\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R(\u0010\u001b\u001a\b\u0018\u00010\u0016R\u00020\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0017\u001a\u0004\b\b\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/hjc;", "", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "Lcom/oplus/aiunit/vision/hjc$c;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/hjc$c;", "getMpfHeader", "()Lcom/oplus/aiunit/vision/hjc$c;", "b", "(Lcom/oplus/aiunit/vision/hjc$c;)V", "mpfHeader", "Lcom/oplus/aiunit/vision/hjc$d;", "Lcom/oplus/aiunit/vision/hjc$d;", "getMpfIndexIFD", "()Lcom/oplus/aiunit/vision/hjc$d;", "c", "(Lcom/oplus/aiunit/vision/hjc$d;)V", "mpfIndexIFD", "Lcom/oplus/aiunit/vision/hjc$e;", "Lcom/oplus/aiunit/vision/hjc$e;", "()Lcom/oplus/aiunit/vision/hjc$e;", "d", "(Lcom/oplus/aiunit/vision/hjc$e;)V", "mpfValue", "e", "olive-decoder"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class hjc {
    public static final Logger e = Logger.getLogger("MpfInfo");

    /* renamed from: a, reason: from kotlin metadata */
    @Nullable
    public MPFHeader mpfHeader;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public d mpfIndexIFD;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public MPFValue mpfValue;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\n\n\u0002\b\t\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R$\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u0015\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0018\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\b\u0010\u0012\"\u0004\b\u0017\u0010\u0014R\"\u0010\u001f\u001a\u00020\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u0016\u0010\u001eR\"\u0010!\u001a\u00020\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u001b\u001a\u0004\b \u0010\u001d\"\u0004\b\u001a\u0010\u001e¨\u0006\""}, d2 = {"Lcom/oplus/aiunit/vision/hjc$b;", "", "<init>", "(Lcom/oplus/aiunit/vision/hjc;)V", "", "toString", "()Ljava/lang/String;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "[B", "getTypeCode", "()[B", "g", "([B)V", "typeCode", "", "b", "I", "()I", "f", "(I)V", "imageSize", "c", "e", "imageDataOffset", "", "d", "S", "getEntryNo1", "()S", "(S)V", "entryNo1", "getEntryNo2", "entryNo2", "olive-decoder"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public final class b {

        /* renamed from: a, reason: from kotlin metadata */
        @Nullable
        public byte[] typeCode;

        /* renamed from: b, reason: from kotlin metadata */
        public int imageSize;

        /* renamed from: c, reason: from kotlin metadata */
        public int imageDataOffset;

        /* renamed from: d, reason: from kotlin metadata */
        public short entryNo1;

        /* renamed from: e, reason: from kotlin metadata */
        public short entryNo2;
        public final /* synthetic */ hjc f;

        public b(hjc this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this.f = this$0;
        }

        /* renamed from: a, reason: from getter */
        public final int getImageDataOffset() {
            return this.imageDataOffset;
        }

        /* renamed from: b, reason: from getter */
        public final int getImageSize() {
            return this.imageSize;
        }

        public final void c(short s) {
            this.entryNo1 = s;
        }

        public final void d(short s) {
            this.entryNo2 = s;
        }

        public final void e(int i) {
            this.imageDataOffset = i;
        }

        public final void f(int i) {
            this.imageSize = i;
        }

        public final void g(@Nullable byte[] bArr) {
            this.typeCode = bArr;
        }

        @NotNull
        public String toString() {
            String string;
            StringBuilder sb = new StringBuilder();
            sb.append("\n                    MPEntry(\n                    typeCode=");
            byte[] bArr = this.typeCode;
            if (bArr == null) {
                string = null;
            } else {
                string = Arrays.toString(bArr);
                Intrinsics.checkNotNullExpressionValue(string, "toString(this)");
            }
            sb.append((Object) string);
            sb.append(", \n                    imageSize=");
            sb.append(this.imageSize);
            sb.append(", \n                    imageDataOffset=");
            sb.append(this.imageDataOffset);
            sb.append(",\n                    entryNo1=");
            sb.append((int) this.entryNo1);
            sb.append(", \n                    entryNo2=");
            sb.append((int) this.entryNo2);
            sb.append("\n                    )");
            return sb.toString();
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/hjc$c;", "", "Ljava/nio/ByteOrder;", "mpEndian", "", "offsetOfFirstIFD", "<init>", "(Lcom/oplus/aiunit/vision/hjc;Ljava/nio/ByteOrder;I)V", "", "toString", "()Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/nio/ByteOrder;", "getMpEndian", "()Ljava/nio/ByteOrder;", "setMpEndian", "(Ljava/nio/ByteOrder;)V", "b", "I", "olive-decoder"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.hjc$c, reason: from toString */
    public final class MPFHeader {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public ByteOrder mpEndian;

        /* renamed from: b, reason: from kotlin metadata */
        public int offsetOfFirstIFD;
        public final /* synthetic */ hjc c;

        public MPFHeader(@NotNull hjc this$0, ByteOrder mpEndian, int i) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(mpEndian, "mpEndian");
            this.c = this$0;
            this.mpEndian = mpEndian;
            this.offsetOfFirstIFD = i;
        }

        @NotNull
        public String toString() {
            return "MPFHeader(\n                mpEndian=" + this.mpEndian + ", \n                offsetOfFirstIFD=" + this.offsetOfFirstIFD + "\n                )";
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0012\n\u0002\b\f\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\r\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\b\u0010\fR$\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\u0012R\"\u0010\u001b\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u001d\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u000e\u0010\u001aR$\u0010$\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b\u0015\u0010#R$\u0010'\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010 \u001a\u0004\b&\u0010\"\"\u0004\b%\u0010#R\"\u0010)\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0016\u001a\u0004\b(\u0010\u0018\"\u0004\b\u001f\u0010\u001a¨\u0006*"}, d2 = {"Lcom/oplus/aiunit/vision/hjc$d;", "", "<init>", "(Lcom/oplus/aiunit/vision/hjc;)V", "", "toString", "()Ljava/lang/String;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "S", "getCount", "()S", "(S)V", DBDataCollection.COUNT, "b", "Ljava/lang/String;", "getVersion", "g", "(Ljava/lang/String;)V", "version", "", "c", "I", "getNumberOfImages", "()I", "d", "(I)V", "numberOfImages", "getEntryOffset", "entryOffset", "", "e", "[B", "getIndividualImageUniqueIdList", "()[B", "([B)V", "individualImageUniqueIdList", "f", "getTotalNumberOfCapturedFrames", "totalNumberOfCapturedFrames", "getOffsetOfNextIFD", "offsetOfNextIFD", "olive-decoder"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public final class d {

        /* renamed from: a, reason: from kotlin metadata */
        public short count;

        /* renamed from: b, reason: from kotlin metadata */
        @Nullable
        public String version;

        /* renamed from: c, reason: from kotlin metadata */
        public int numberOfImages;

        /* renamed from: d, reason: from kotlin metadata */
        public int entryOffset;

        /* renamed from: e, reason: from kotlin metadata */
        @Nullable
        public byte[] individualImageUniqueIdList;

        /* renamed from: f, reason: from kotlin metadata */
        @Nullable
        public byte[] totalNumberOfCapturedFrames;

        /* renamed from: g, reason: from kotlin metadata */
        public int offsetOfNextIFD;
        public final /* synthetic */ hjc h;

        public d(hjc this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this.h = this$0;
            this.numberOfImages = -1;
        }

        public final void a(short s) {
            this.count = s;
        }

        public final void b(int i) {
            this.entryOffset = i;
        }

        public final void c(@Nullable byte[] bArr) {
            this.individualImageUniqueIdList = bArr;
        }

        public final void d(int i) {
            this.numberOfImages = i;
        }

        public final void e(int i) {
            this.offsetOfNextIFD = i;
        }

        public final void f(@Nullable byte[] bArr) {
            this.totalNumberOfCapturedFrames = bArr;
        }

        public final void g(@Nullable String str) {
            this.version = str;
        }

        @NotNull
        public String toString() {
            String string;
            StringBuilder sb = new StringBuilder();
            sb.append("MPFIndexIFD(\n                count=");
            sb.append((int) this.count);
            sb.append(", \n                version=");
            sb.append((Object) this.version);
            sb.append(", \n                numberOfImages=");
            sb.append(this.numberOfImages);
            sb.append(", \n                entryOffset=");
            sb.append(this.entryOffset);
            sb.append(",\n                individualImageUniqueIdList=");
            byte[] bArr = this.individualImageUniqueIdList;
            String string2 = null;
            if (bArr == null) {
                string = null;
            } else {
                string = Arrays.toString(bArr);
                Intrinsics.checkNotNullExpressionValue(string, "toString(this)");
            }
            sb.append((Object) string);
            sb.append(", \n                totalNumberOfCapturedFrames=");
            byte[] bArr2 = this.totalNumberOfCapturedFrames;
            if (bArr2 != null) {
                string2 = Arrays.toString(bArr2);
                Intrinsics.checkNotNullExpressionValue(string2, "toString(this)");
            }
            sb.append((Object) string2);
            sb.append(", \n                offsetOfNextIFD=");
            sb.append(this.offsetOfNextIFD);
            sb.append("\n                )");
            return sb.toString();
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R.\u0010\u000f\u001a\u000e\u0012\b\u0012\u00060\bR\u00020\t\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/oplus/aiunit/vision/hjc$e;", "", "<init>", "(Lcom/oplus/aiunit/vision/hjc;)V", "", "toString", "()Ljava/lang/String;", "", "Lcom/oplus/aiunit/vision/hjc$b;", "Lcom/oplus/aiunit/vision/hjc;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "()Ljava/util/List;", "b", "(Ljava/util/List;)V", "mpEntries", "olive-decoder"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.hjc$e, reason: from toString */
    public final class MPFValue {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @Nullable
        public List<b> mpEntries;
        public final /* synthetic */ hjc b;

        public MPFValue(hjc this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this.b = this$0;
        }

        @Nullable
        public final List<b> a() {
            return this.mpEntries;
        }

        public final void b(@Nullable List<b> list) {
            this.mpEntries = list;
        }

        @NotNull
        public String toString() {
            return "MPFValue(mpEntries=" + this.mpEntries + ')';
        }
    }

    @Nullable
    /* renamed from: a, reason: from getter */
    public final MPFValue getMpfValue() {
        return this.mpfValue;
    }

    public final void b(@Nullable MPFHeader mPFHeader) {
        this.mpfHeader = mPFHeader;
    }

    public final void c(@Nullable d dVar) {
        this.mpfIndexIFD = dVar;
    }

    public final void d(@Nullable MPFValue mPFValue) {
        this.mpfValue = mPFValue;
    }

    @NotNull
    public String toString() {
        return StringsKt.trimIndent("\n            MPFData(\n            " + this.mpfHeader + ", \n            " + this.mpfIndexIFD + ", \n            " + this.mpfValue + "\n            )");
    }
}
