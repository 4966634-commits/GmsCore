package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.facekit.packageBin.font.BitmapFontVersion;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0019\b\u0080\b\u0018\u0000 :2\u00020\u0001:\u0001\u0013Bc\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010#\u001a\u00020\"2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u0004H\u0002¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010(\u001a\u0004\b)\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b*\u0010(\u001a\u0004\b+\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b,\u0010(\u001a\u0004\b-\u0010\u0019R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b8\u0006¢\u0006\f\n\u0004\b2\u0010/\u001a\u0004\b3\u00101R\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b4\u0010(\u001a\u0004\b5\u0010\u0019R\u0017\u0010\u000e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b6\u0010(\u001a\u0004\b7\u0010\u0019R\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b8\u0010(\u001a\u0004\b9\u0010\u0019¨\u0006;"}, d2 = {"Lcom/oplus/aiunit/vision/mjb;", "", "Lcom/heytap/facekit/packageBin/font/BitmapFontVersion;", "version", "", "lineHeight", "baseLine", "bitsPerPixel", "", "Lcom/oplus/aiunit/vision/njb;", "glyphs", "Lcom/oplus/aiunit/vision/ojb;", "kerningPairs", "allSection", "imageFontFlag", "alignBytes", "<init>", "(Lcom/heytap/facekit/packageBin/font/BitmapFontVersion;IIILjava/util/List;Ljava/util/List;III)V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()[B", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "Lcom/oplus/aiunit/vision/alb;", "writer", "totalSize", "kerningOffset", "", "b", "(Lcom/oplus/aiunit/vision/alb;II)V", "Lcom/heytap/facekit/packageBin/font/BitmapFontVersion;", "getVersion", "()Lcom/heytap/facekit/packageBin/font/BitmapFontVersion;", "I", "getLineHeight", "c", "getBaseLine", "d", "getBitsPerPixel", "e", "Ljava/util/List;", "getGlyphs", "()Ljava/util/List;", "f", "getKerningPairs", "g", "getAllSection", CmcdData.STREAMING_FORMAT_HLS, "getImageFontFlag", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "getAlignBytes", "j", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMcuBinBitmapFont.kt\nKotlin\n*S Kotlin\n*F\n+ 1 McuBinBitmapFont.kt\ncom/heytap/facekit/packageBin/bin/McuBinBitmapFont\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,302:1\n1#2:303\n1549#3:304\n1620#3,3:305\n1559#3:308\n1590#3,4:309\n1855#3,2:313\n1855#3,2:315\n1855#3,2:317\n*S KotlinDebug\n*F\n+ 1 McuBinBitmapFont.kt\ncom/heytap/facekit/packageBin/bin/McuBinBitmapFont\n*L\n45#1:304\n45#1:305,3\n53#1:308\n53#1:309,4\n83#1:313,2\n84#1:315,2\n86#1:317,2\n*E\n"})
/* renamed from: com.oplus.aiunit.vision.mjb, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class McuBinBitmapFont {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final BitmapFontVersion version;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int lineHeight;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int baseLine;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int bitsPerPixel;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<McuBinBitmapFontGlyph> glyphs;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<McuBinBitmapFontKerningAdvance> kerningPairs;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final int allSection;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final int imageFontFlag;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final int alignBytes;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\nR\u0014\u0010\r\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\nR\u0014\u0010\u000e\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\nR\u0014\u0010\u000f\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\nR\u0014\u0010\u0010\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\n¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/mjb$a;", "", "<init>", "()V", "Lcom/heytap/facekit/packageBin/font/BitmapFontVersion;", "version", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/facekit/packageBin/font/BitmapFontVersion;)I", "ALL_SECTION_FLAG", "I", "ALL_SECTION_MIN_NUM", "GLYPH_METRICS_SIZE", "HEADER_SIZE_V23", "HEADER_SIZE_V24", "KERNING_ENTRY_SIZE", "OFFSET_ENTRY_SIZE", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMcuBinBitmapFont.kt\nKotlin\n*S Kotlin\n*F\n+ 1 McuBinBitmapFont.kt\ncom/heytap/facekit/packageBin/bin/McuBinBitmapFont$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,302:1\n1549#2:303\n1620#2,3:304\n1#3:307\n*S KotlinDebug\n*F\n+ 1 McuBinBitmapFont.kt\ncom/heytap/facekit/packageBin/bin/McuBinBitmapFont$Companion\n*L\n174#1:303\n174#1:304,3\n*E\n"})
    /* renamed from: com.oplus.aiunit.vision.mjb$a, reason: from kotlin metadata */
    public static final class Companion {

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        /* renamed from: com.oplus.aiunit.vision.mjb$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C0543a {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[BitmapFontVersion.values().length];
                try {
                    iArr[BitmapFontVersion.V23.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[BitmapFontVersion.V24.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a(@NotNull BitmapFontVersion version) {
            Intrinsics.checkNotNullParameter(version, "version");
            int i = C0543a.$EnumSwitchMapping$0[version.ordinal()];
            if (i == 1) {
                return 20;
            }
            if (i == 2) {
                return 36;
            }
            throw new NoWhenBranchMatchedException();
        }

        public Companion() {
        }
    }

    public McuBinBitmapFont(@NotNull BitmapFontVersion version, int i, int i2, int i3, @NotNull List<McuBinBitmapFontGlyph> glyphs, @NotNull List<McuBinBitmapFontKerningAdvance> kerningPairs, int i4, int i5, int i6) {
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(glyphs, "glyphs");
        Intrinsics.checkNotNullParameter(kerningPairs, "kerningPairs");
        this.version = version;
        this.lineHeight = i;
        this.baseLine = i2;
        this.bitsPerPixel = i3;
        this.glyphs = glyphs;
        this.kerningPairs = kerningPairs;
        this.allSection = i4;
        this.imageFontFlag = i5;
        this.alignBytes = i6;
    }

    @NotNull
    public final byte[] a() {
        if (this.bitsPerPixel != 8) {
            throw new IllegalArgumentException("Only 8bpp bitmap fonts are supported now.");
        }
        int iA = INSTANCE.a(this.version) + (this.glyphs.size() * 8);
        List<McuBinBitmapFontGlyph> list = this.glyphs;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (McuBinBitmapFontGlyph mcuBinBitmapFontGlyph : list) {
            alb albVar = new alb(null, 1, null);
            mcuBinBitmapFontGlyph.getMetrics().b(albVar);
            albVar.d(mcuBinBitmapFontGlyph.getBitmapBytes());
            arrayList.add(albVar.b());
        }
        List<McuBinBitmapFontGlyph> list2 = this.glyphs;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        int i = 0;
        for (Object obj : list2) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            byte[] bArr = (byte[]) arrayList.get(i);
            McuBinBitmapFontOffset mcuBinBitmapFontOffset = new McuBinBitmapFontOffset(((McuBinBitmapFontGlyph) obj).getCodePoint(), bArr.length, iA);
            iA += bArr.length;
            arrayList2.add(mcuBinBitmapFontOffset);
            i = i2;
        }
        BitmapFontVersion bitmapFontVersion = this.version;
        BitmapFontVersion bitmapFontVersion2 = BitmapFontVersion.V24;
        int i3 = (bitmapFontVersion != bitmapFontVersion2 || this.kerningPairs.isEmpty()) ? 0 : iA;
        int size = this.version == bitmapFontVersion2 ? this.kerningPairs.size() * 8 : 0;
        alb albVar2 = new alb(null, 1, null);
        b(albVar2, iA + size, i3);
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            ((McuBinBitmapFontOffset) it.next()).a(albVar2);
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            albVar2.d((byte[]) it2.next());
        }
        if (this.version == BitmapFontVersion.V24) {
            Iterator<T> it3 = this.kerningPairs.iterator();
            while (it3.hasNext()) {
                ((McuBinBitmapFontKerningAdvance) it3.next()).a(albVar2);
            }
        }
        return albVar2.b();
    }

    public final void b(alb writer, int totalSize, int kerningOffset) {
        writer.c(85);
        writer.c(70);
        writer.c(76);
        writer.c(this.version.getCode());
        writer.f(totalSize);
        writer.c(this.allSection);
        writer.g(3);
        writer.h(this.lineHeight);
        writer.h(this.baseLine);
        writer.h(this.glyphs.size());
        writer.c(this.bitsPerPixel);
        if (this.version == BitmapFontVersion.V23) {
            writer.c(0);
            return;
        }
        writer.c(this.imageFontFlag);
        writer.f(this.kerningPairs.size());
        writer.f(kerningOffset);
        writer.c(this.alignBytes);
        writer.g(7);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof McuBinBitmapFont)) {
            return false;
        }
        McuBinBitmapFont mcuBinBitmapFont = (McuBinBitmapFont) other;
        return this.version == mcuBinBitmapFont.version && this.lineHeight == mcuBinBitmapFont.lineHeight && this.baseLine == mcuBinBitmapFont.baseLine && this.bitsPerPixel == mcuBinBitmapFont.bitsPerPixel && Intrinsics.areEqual(this.glyphs, mcuBinBitmapFont.glyphs) && Intrinsics.areEqual(this.kerningPairs, mcuBinBitmapFont.kerningPairs) && this.allSection == mcuBinBitmapFont.allSection && this.imageFontFlag == mcuBinBitmapFont.imageFontFlag && this.alignBytes == mcuBinBitmapFont.alignBytes;
    }

    public int hashCode() {
        return (((((((((((((((this.version.hashCode() * 31) + Integer.hashCode(this.lineHeight)) * 31) + Integer.hashCode(this.baseLine)) * 31) + Integer.hashCode(this.bitsPerPixel)) * 31) + this.glyphs.hashCode()) * 31) + this.kerningPairs.hashCode()) * 31) + Integer.hashCode(this.allSection)) * 31) + Integer.hashCode(this.imageFontFlag)) * 31) + Integer.hashCode(this.alignBytes);
    }

    @NotNull
    public String toString() {
        return "McuBinBitmapFont(version=" + this.version + ", lineHeight=" + this.lineHeight + ", baseLine=" + this.baseLine + ", bitsPerPixel=" + this.bitsPerPixel + ", glyphs=" + this.glyphs + ", kerningPairs=" + this.kerningPairs + ", allSection=" + this.allSection + ", imageFontFlag=" + this.imageFontFlag + ", alignBytes=" + this.alignBytes + ")";
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ McuBinBitmapFont(com.heytap.facekit.packageBin.font.BitmapFontVersion r13, int r14, int r15, int r16, java.util.List r17, java.util.List r18, int r19, int r20, int r21, int r22, kotlin.jvm.internal.DefaultConstructorMarker r23) {
        /*
            r12 = this;
            r0 = r22
            r1 = r0 & 32
            if (r1 == 0) goto Lc
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
            r8 = r1
            goto Le
        Lc:
            r8 = r18
        Le:
            r1 = r0 & 64
            r2 = 0
            if (r1 == 0) goto L21
            int r1 = r17.size()
            r3 = 2000(0x7d0, float:2.803E-42)
            if (r1 < r3) goto L1e
            r1 = 254(0xfe, float:3.56E-43)
            goto L1f
        L1e:
            r1 = r2
        L1f:
            r9 = r1
            goto L23
        L21:
            r9 = r19
        L23:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L29
            r10 = r2
            goto L2b
        L29:
            r10 = r20
        L2b:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L39
            r11 = r2
            r3 = r13
            r4 = r14
            r5 = r15
            r6 = r16
            r7 = r17
            r2 = r12
            goto L43
        L39:
            r11 = r21
            r2 = r12
            r3 = r13
            r4 = r14
            r5 = r15
            r6 = r16
            r7 = r17
        L43:
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.McuBinBitmapFont.<init>(com.heytap.facekit.packageBin.font.BitmapFontVersion, int, int, int, java.util.List, java.util.List, int, int, int, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
