package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.facekit.converter.context.EncodingMode;
import com.heytap.facekit.converter.context.pool.FontPool;
import com.heytap.facekit.packageBin.font.BitmapFontCharacterCollector;
import com.heytap.facekit.packageBin.font.BitmapFontVersion;
import com.heytap.facekit.platform.PlatformFileIO_androidKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.TimeSource;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JO\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0014J;\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0019\u0010\u001aJG\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00180\u00172\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00112\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00112\u0006\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u001f\u0010 J=\u0010%\u001a\u00020\u00182\u0006\u0010!\u001a\u00020\u001b2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u00112\u0006\u0010$\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b%\u0010&J;\u0010,\u001a\b\u0012\u0004\u0012\u00020+0\u00112\u0006\u0010'\u001a\u00020\b2\u0006\u0010(\u001a\u00020\"2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020)0\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b,\u0010-¨\u0006."}, d2 = {"Lcom/oplus/aiunit/vision/nm1;", "", "<init>", "()V", "Lcom/heytap/facekit/converter/context/pool/FontPool;", "fontPool", "Lcom/oplus/aiunit/vision/npl;", "stringPool", "", "fontRootDirectory", "tempDir", "", "includeAod", "Lcom/heytap/facekit/packageBin/font/BitmapFontVersion;", "version", "Lcom/oplus/aiunit/vision/qm1;", "rasterizer", "", "Lcom/oplus/aiunit/vision/rrg;", "c", "(Lcom/heytap/facekit/converter/context/pool/FontPool;Lcom/oplus/aiunit/vision/npl;Ljava/lang/String;Ljava/lang/String;ZLcom/heytap/facekit/packageBin/font/BitmapFontVersion;Lcom/oplus/aiunit/vision/qm1;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/pm1;", "options", "", "", "b", "(Lcom/heytap/facekit/converter/context/pool/FontPool;Lcom/oplus/aiunit/vision/npl;Lcom/oplus/aiunit/vision/pm1;Lcom/oplus/aiunit/vision/qm1;)Ljava/util/Map;", "Lcom/oplus/aiunit/vision/b48;", "fontEntries", "Lcom/oplus/aiunit/vision/ppl;", "stringEntries", "e", "(Ljava/util/List;Ljava/util/List;Lcom/oplus/aiunit/vision/pm1;Lcom/oplus/aiunit/vision/qm1;)Ljava/util/Map;", "fontEntry", "", "characters", "absolutePath", "f", "(Lcom/oplus/aiunit/vision/b48;Ljava/util/List;Ljava/lang/String;Lcom/oplus/aiunit/vision/pm1;Lcom/oplus/aiunit/vision/qm1;)[B", "fontPath", TtmlNode.ATTR_TTS_FONT_SIZE, "Lcom/oplus/aiunit/vision/njb;", "glyphs", "Lcom/oplus/aiunit/vision/ojb;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;ILjava/util/List;Lcom/oplus/aiunit/vision/qm1;)Ljava/util/List;", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBitmapFontBinGenerator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BitmapFontBinGenerator.kt\ncom/heytap/facekit/packageBin/font/BitmapFontBinGenerator\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,285:1\n819#2:286\n847#2,2:287\n1855#2,2:289\n1549#2:291\n1620#2,3:292\n1855#2:295\n1855#2,2:296\n1856#2:298\n*S KotlinDebug\n*F\n+ 1 BitmapFontBinGenerator.kt\ncom/heytap/facekit/packageBin/font/BitmapFontBinGenerator\n*L\n132#1:286\n132#1:287,2\n133#1:289,2\n209#1:291\n209#1:292,3\n262#1:295\n263#1:296,2\n262#1:298\n*E\n"})
/* loaded from: classes8.dex */
public final class nm1 {

    @NotNull
    public static final nm1 a = new nm1();

    public static /* synthetic */ List d(nm1 nm1Var, FontPool fontPool, npl nplVar, String str, String str2, boolean z, BitmapFontVersion bitmapFontVersion, qm1 qm1Var, int i, Object obj) {
        if ((i & 32) != 0) {
            bitmapFontVersion = BitmapFontVersion.V24;
        }
        return nm1Var.c(fontPool, nplVar, str, str2, z, bitmapFontVersion, (i & 64) != 0 ? hc5.a : qm1Var);
    }

    public final List<McuBinBitmapFontKerningAdvance> a(String fontPath, int fontSize, List<McuBinBitmapFontGlyph> glyphs, qm1 rasterizer) {
        if (glyphs.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        BitmapFontRenderContext bitmapFontRenderContext = new BitmapFontRenderContext(fontPath, fontSize, 8);
        ArrayList arrayList = new ArrayList();
        List<McuBinBitmapFontGlyph> list = glyphs;
        for (McuBinBitmapFontGlyph mcuBinBitmapFontGlyph : list) {
            for (McuBinBitmapFontGlyph mcuBinBitmapFontGlyph2 : list) {
                int iA = rasterizer.a(new BitmapFontKerningRequest(bitmapFontRenderContext, mcuBinBitmapFontGlyph.getCodePoint(), mcuBinBitmapFontGlyph2.getCodePoint()));
                if (iA != mcuBinBitmapFontGlyph.getMetrics().getHorAdvance()) {
                    arrayList.add(new McuBinBitmapFontKerningAdvance(mcuBinBitmapFontGlyph.getCodePoint(), mcuBinBitmapFontGlyph2.getCodePoint(), iA));
                }
            }
        }
        return arrayList;
    }

    @NotNull
    public final Map<String, byte[]> b(@NotNull FontPool fontPool, @NotNull npl stringPool, @NotNull BitmapFontGenerationOptions options, @NotNull qm1 rasterizer) {
        Intrinsics.checkNotNullParameter(fontPool, "fontPool");
        Intrinsics.checkNotNullParameter(stringPool, "stringPool");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(rasterizer, "rasterizer");
        return e(fontPool.l(options.getEncodingMode()), stringPool.d(options.getEncodingMode()), options, rasterizer);
    }

    @NotNull
    public final List<RelativeBinFile> c(@NotNull FontPool fontPool, @NotNull npl stringPool, @NotNull String fontRootDirectory, @NotNull String tempDir, boolean includeAod, @NotNull BitmapFontVersion version, @NotNull qm1 rasterizer) {
        Intrinsics.checkNotNullParameter(fontPool, "fontPool");
        Intrinsics.checkNotNullParameter(stringPool, "stringPool");
        String fontRootDirectory2 = fontRootDirectory;
        Intrinsics.checkNotNullParameter(fontRootDirectory2, "fontRootDirectory");
        Intrinsics.checkNotNullParameter(tempDir, "tempDir");
        BitmapFontVersion version2 = version;
        Intrinsics.checkNotNullParameter(version2, "version");
        Intrinsics.checkNotNullParameter(rasterizer, "rasterizer");
        try {
            ArrayList arrayList = new ArrayList();
            for (EncodingMode encodingMode : includeAod ? CollectionsKt.listOf((Object[]) new EncodingMode[]{EncodingMode.NORMAL, EncodingMode.AOD}) : CollectionsKt.listOf(EncodingMode.NORMAL)) {
                Map<String, byte[]> mapB = b(fontPool, stringPool, new BitmapFontGenerationOptions(fontRootDirectory2, encodingMode, version2, 0, 0, false, 56, null), rasterizer);
                String str = encodingMode == EncodingMode.AOD ? "bin/aod" : "bin";
                for (Map.Entry<String, byte[]> entry : mapB.entrySet()) {
                    String key = entry.getKey();
                    byte[] value = entry.getValue();
                    String str2 = str + "/" + key + ".bin";
                    String str3 = StringsKt.trimEnd(tempDir, '/', AbstractJsonLexerKt.STRING_ESC) + "/" + str2;
                    PlatformFileIO_androidKt.e(str3);
                    PlatformFileIO_androidKt.j(str3, value);
                    arrayList.add(new RelativeBinFile(str2, str3));
                }
                fontRootDirectory2 = fontRootDirectory;
                version2 = version;
            }
            rasterizer.d();
            return arrayList;
        } catch (Throwable th) {
            rasterizer.d();
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x015a A[PHI: r1 r9 r10 r13 r14 r15 r16
  0x015a: PHI (r1v6 java.lang.String) = (r1v4 java.lang.String), (r1v11 java.lang.String), (r1v11 java.lang.String) binds: [B:48:0x0161, B:41:0x014f, B:43:0x0153] A[DONT_GENERATE, DONT_INLINE]
  0x015a: PHI (r9v4 int) = (r9v3 int), (r9v8 int), (r9v8 int) binds: [B:48:0x0161, B:41:0x014f, B:43:0x0153] A[DONT_GENERATE, DONT_INLINE]
  0x015a: PHI (r10v2 int) = (r10v1 int), (r10v6 int), (r10v6 int) binds: [B:48:0x0161, B:41:0x014f, B:43:0x0153] A[DONT_GENERATE, DONT_INLINE]
  0x015a: PHI (r13v5 java.lang.Throwable) = (r13v4 java.lang.Throwable), (r13v9 java.lang.Throwable), (r13v9 java.lang.Throwable) binds: [B:48:0x0161, B:41:0x014f, B:43:0x0153] A[DONT_GENERATE, DONT_INLINE]
  0x015a: PHI (r14v2 int) = (r14v1 int), (r14v4 int), (r14v4 int) binds: [B:48:0x0161, B:41:0x014f, B:43:0x0153] A[DONT_GENERATE, DONT_INLINE]
  0x015a: PHI (r15v3 int) = (r15v2 int), (r15v1 int), (r15v5 int) binds: [B:48:0x0161, B:41:0x014f, B:43:0x0153] A[DONT_GENERATE, DONT_INLINE]
  0x015a: PHI (r16v4 long) = (r16v3 long), (r16v8 long), (r16v8 long) binds: [B:48:0x0161, B:41:0x014f, B:43:0x0153] A[DONT_GENERATE, DONT_INLINE]] */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Map<String, byte[]> e(@NotNull List<FontPoolExportEntry> fontEntries, @NotNull List<StringPoolExportEntry> stringEntries, @NotNull BitmapFontGenerationOptions options, @NotNull qm1 rasterizer) {
        int i;
        long j;
        int i2;
        String str;
        Throwable th;
        FontPoolExportEntry fontPoolExportEntry;
        Object objM4889constructorimpl;
        List<StringPoolExportEntry> stringEntries2 = stringEntries;
        Intrinsics.checkNotNullParameter(fontEntries, "fontEntries");
        Intrinsics.checkNotNullParameter(stringEntries2, "stringEntries");
        BitmapFontGenerationOptions options2 = options;
        Intrinsics.checkNotNullParameter(options2, "options");
        qm1 rasterizer2 = rasterizer;
        Intrinsics.checkNotNullParameter(rasterizer2, "rasterizer");
        if (options2.getBitsPerPixel() != 8) {
            throw new IllegalArgumentException("Only 8bpp bitmap font generation is supported now.");
        }
        long jM6325markNowz9LOYto = TimeSource.Monotonic.INSTANCE.m6325markNowz9LOYto();
        ud7 ud7Var = new ud7("BitmapFontBinGenerator", "generateFromEntries", "mode=" + options2.getEncodingMode() + " version=" + options2.getVersion());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList<FontPoolExportEntry> arrayList = new ArrayList();
        for (Object obj : fontEntries) {
            if (!((FontPoolExportEntry) obj).getIsImageFont()) {
                arrayList.add(obj);
            }
        }
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        String id = null;
        Throwable illegalArgumentException = null;
        for (FontPoolExportEntry fontPoolExportEntry2 : arrayList) {
            List<Integer> listA = BitmapFontCharacterCollector.a.a(stringEntries2, fontPoolExportEntry2.getId());
            if (!listA.isEmpty() || options2.getIncludeEmptyFonts()) {
                String fontRelativePath = fontPoolExportEntry2.getFontRelativePath();
                if (fontRelativePath == null || StringsKt.isBlank(fontRelativePath)) {
                    i = i4;
                    j = jM6325markNowz9LOYto;
                    i2 = i3;
                    str = id;
                    th = illegalArgumentException;
                    i6++;
                    if (th == null) {
                        illegalArgumentException = new IllegalArgumentException("Bitmap font entry has no file path: " + fontPoolExportEntry2.getId());
                        id = fontPoolExportEntry2.getId();
                    } else {
                        id = str;
                        illegalArgumentException = th;
                    }
                    i3 = i2;
                    i4 = i;
                } else {
                    String strC = r0h.a.c(options2.getFontRootDirectory(), fontRelativePath);
                    if (PlatformFileIO_androidKt.f(strC)) {
                        int i7 = i3;
                        nm1 nm1Var = a;
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            str = id;
                            th = illegalArgumentException;
                            long j2 = jM6325markNowz9LOYto;
                            i = i4;
                            fontPoolExportEntry = fontPoolExportEntry2;
                            i2 = i7;
                            j = j2;
                            try {
                                objM4889constructorimpl = Result.m4889constructorimpl(nm1Var.f(fontPoolExportEntry, listA, strC, options2, rasterizer2));
                            } catch (Throwable th2) {
                                th = th2;
                                Result.Companion companion2 = Result.INSTANCE;
                                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                                if (Result.m4896isSuccessimpl(objM4889constructorimpl)) {
                                }
                                illegalArgumentException = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                                if (illegalArgumentException == null) {
                                }
                                stringEntries2 = stringEntries;
                                options2 = options;
                                rasterizer2 = rasterizer;
                                jM6325markNowz9LOYto = j;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            str = id;
                            th = illegalArgumentException;
                            long j3 = jM6325markNowz9LOYto;
                            i = i4;
                            fontPoolExportEntry = fontPoolExportEntry2;
                            i2 = i7;
                            j = j3;
                        }
                        if (Result.m4896isSuccessimpl(objM4889constructorimpl)) {
                            i5++;
                            linkedHashMap.put(fontPoolExportEntry.getId(), (byte[]) objM4889constructorimpl);
                        }
                        illegalArgumentException = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                        if (illegalArgumentException == null) {
                            i6++;
                            if (th == null) {
                                id = fontPoolExportEntry.getId();
                            }
                            i3 = i2;
                            i4 = i;
                        }
                    } else {
                        i4++;
                        ud7.d(ud7Var, "skip missing font file fontId=" + fontPoolExportEntry2.getId() + " path=" + strC, null, 2, null);
                        i3 = i3;
                    }
                }
                stringEntries2 = stringEntries;
                options2 = options;
                rasterizer2 = rasterizer;
                jM6325markNowz9LOYto = j;
            } else {
                i3++;
            }
            j = jM6325markNowz9LOYto;
            stringEntries2 = stringEntries;
            options2 = options;
            rasterizer2 = rasterizer;
            jM6325markNowz9LOYto = j;
        }
        String str2 = id;
        Throwable th4 = illegalArgumentException;
        long j4 = jM6325markNowz9LOYto;
        ud7Var.a("done success=" + i5 + " failed=" + i6 + " skippedEmpty=" + i3 + " skippedMissingFile=" + i4 + " cost=" + Duration.m6224getInWholeMillisecondsimpl(TimeSource.Monotonic.ValueTimeMark.m6330elapsedNowUwyO8pc(j4)) + "ms");
        if (i6 > 0) {
            ud7Var.c("first failure of " + i6 + ": fontId=" + ((Object) str2), th4);
        }
        return linkedHashMap;
    }

    public final byte[] f(FontPoolExportEntry fontEntry, List<Integer> characters, String absolutePath, BitmapFontGenerationOptions options, qm1 rasterizer) {
        BitmapFontRenderContext bitmapFontRenderContext = new BitmapFontRenderContext(absolutePath, fontEntry.getSize(), options.getBitsPerPixel());
        RasterizedFontMetrics rasterizedFontMetricsB = rasterizer.b(bitmapFontRenderContext);
        List<Integer> list = characters;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            RasterizedGlyph rasterizedGlyphC = rasterizer.c(new BitmapGlyphRasterizeRequest(bitmapFontRenderContext, ((Number) it.next()).intValue()));
            arrayList.add(new McuBinBitmapFontGlyph(rasterizedGlyphC.getCodePoint(), new McuBinBitmapGlyphMetrics(rasterizedGlyphC.getHorAdvance(), rasterizedGlyphC.getVerAdvance(), rasterizedGlyphC.getBoxHeight(), rasterizedGlyphC.getBoxWidth(), rasterizedGlyphC.getXOffset(), rasterizedGlyphC.getYOffset()), rasterizedGlyphC.getBitmapBytes()));
        }
        return new McuBinBitmapFont(options.getVersion(), rasterizedFontMetricsB.getLineHeight(), rasterizedFontMetricsB.getBaseLine(), options.getBitsPerPixel(), arrayList, options.getVersion() == BitmapFontVersion.V24 ? a(absolutePath, fontEntry.getSize(), arrayList, rasterizer) : CollectionsKt.emptyList(), 0, 0, options.getAlignBytes(), 192, null).a();
    }
}
