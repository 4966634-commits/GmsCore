package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.facekit.converter.context.DeviceProfile;
import com.heytap.facekit.converter.context.EncodingMode;
import com.heytap.facekit.converter.image.ImageFormat;
import com.heytap.facekit.platform.PlatformFileIO_androidKt;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.UInt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 ,2\u00020\u0001:\u0001\u001cB%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u0011\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u0012J\u001e\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\rø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u0014\u0010\u0015J8\u0010\u0019\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u000f\u001a\u00020\u000bø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\"\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u00022\u0006\u0010$\u001a\u00020\u000bH\u0002¢\u0006\u0004\b%\u0010&J\u001f\u0010(\u001a\u00020\t2\u0006\u0010'\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b(\u0010)J\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020+0*2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b,\u0010-J&\u00100\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\u00130.2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002ø\u0001\u0002¢\u0006\u0004\b0\u00101R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u00102R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u00102R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u00103R&\u00106\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0*048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u00105R/\u00108\u001a\u001a\u0012\u0004\u0012\u00020\u0017\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\u00130.048\u0002X\u0082\u0004ø\u0001\u0002¢\u0006\u0006\n\u0004\b7\u00105R#\u00109\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\u00130.8\u0002X\u0082\u0004ø\u0001\u0002¢\u0006\u0006\n\u0004\b\u0014\u00105R\u0014\u0010<\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010;\u0082\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006="}, d2 = {"Lcom/oplus/aiunit/vision/g3a;", "", "Lcom/oplus/aiunit/vision/n0a;", "rasterBridge", "compressedBridge", "Lcom/oplus/aiunit/vision/w74;", "convertedImageFileWriter", "<init>", "(Lcom/oplus/aiunit/vision/n0a;Lcom/oplus/aiunit/vision/n0a;Lcom/oplus/aiunit/vision/w74;)V", "", "name", "", "targetFormat", "Lcom/oplus/aiunit/vision/ix6;", "context", "tintColor", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;ILcom/oplus/aiunit/vision/ix6;I)V", "Lkotlin/UInt;", "f", "(Lcom/oplus/aiunit/vision/ix6;)I", "imgFormat", "Lcom/heytap/facekit/converter/context/EncodingMode;", "mode", "d", "(Ljava/lang/String;ILcom/heytap/facekit/converter/context/EncodingMode;I)I", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/ix6;)[B", "Lcom/oplus/aiunit/vision/n3a;", "size", "Lcom/heytap/facekit/converter/context/DeviceProfile;", "deviceProfile", "c", "(Lcom/oplus/aiunit/vision/n3a;Lcom/heytap/facekit/converter/context/DeviceProfile;)Lcom/oplus/aiunit/vision/n3a;", "targetFormatValue", "k", "(I)Lcom/oplus/aiunit/vision/n0a;", "packageResourceRoot", "b", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "Lcom/oplus/aiunit/vision/l3a;", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/heytap/facekit/converter/context/EncodingMode;)Ljava/util/List;", "", "Lcom/oplus/aiunit/vision/k3a;", "g", "(Lcom/heytap/facekit/converter/context/EncodingMode;)Ljava/util/Map;", "Lcom/oplus/aiunit/vision/n0a;", "Lcom/oplus/aiunit/vision/w74;", "", "Ljava/util/Map;", "imageResourceIndexLists", "e", "imageResourceOffsetMaps", "convertedLengths", "Lcom/oplus/aiunit/vision/o3a;", "Lcom/oplus/aiunit/vision/o3a;", "imageSizeReader", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nImagePool.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImagePool.kt\ncom/heytap/facekit/converter/context/pool/ImagePool\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,306:1\n1864#2,3:307\n*S KotlinDebug\n*F\n+ 1 ImagePool.kt\ncom/heytap/facekit/converter/context/pool/ImagePool\n*L\n155#1:307,3\n*E\n"})
/* loaded from: classes8.dex */
public final class g3a {
    public static final int i = 0;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final n0a rasterBridge;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final n0a compressedBridge;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final w74 convertedImageFileWriter;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Map<EncodingMode, List<ImageResourceRecord>> imageResourceIndexLists;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Map<EncodingMode, Map<ImageResourceKey, UInt>> imageResourceOffsetMaps;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Map<ImageResourceKey, UInt> convertedLengths;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final o3a imageSizeReader;

    @NotNull
    public static final ImageSize j = new ImageSize(0, 0);

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ImageFormat.values().length];
            try {
                iArr[ImageFormat.PNG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ImageFormat.JPG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ImageFormat.RGB565.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ImageFormat.RGBA8888.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ImageFormat.RGBA4444.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public g3a(@NotNull n0a rasterBridge, @NotNull n0a compressedBridge, @NotNull w74 convertedImageFileWriter) {
        Intrinsics.checkNotNullParameter(rasterBridge, "rasterBridge");
        Intrinsics.checkNotNullParameter(compressedBridge, "compressedBridge");
        Intrinsics.checkNotNullParameter(convertedImageFileWriter, "convertedImageFileWriter");
        this.rasterBridge = rasterBridge;
        this.compressedBridge = compressedBridge;
        this.convertedImageFileWriter = convertedImageFileWriter;
        EncodingMode encodingMode = EncodingMode.NORMAL;
        Pair pair = TuplesKt.to(encodingMode, new ArrayList());
        EncodingMode encodingMode2 = EncodingMode.AOD;
        this.imageResourceIndexLists = MapsKt.mapOf(pair, TuplesKt.to(encodingMode2, new ArrayList()));
        this.imageResourceOffsetMaps = MapsKt.mapOf(TuplesKt.to(encodingMode, new LinkedHashMap()), TuplesKt.to(encodingMode2, new LinkedHashMap()));
        this.convertedLengths = new LinkedHashMap();
        this.imageSizeReader = new o3a();
    }

    public static /* synthetic */ int e(g3a g3aVar, String str, int i2, EncodingMode encodingMode, int i3, int i4, Object obj) {
        if ((i4 & 8) != 0) {
            i3 = 0;
        }
        return g3aVar.d(str, i2, encodingMode, i3);
    }

    public static /* synthetic */ void j(g3a g3aVar, String str, int i2, EncodingContext encodingContext, int i3, int i4, Object obj) {
        if ((i4 & 8) != 0) {
            i3 = 0;
        }
        g3aVar.i(str, i2, encodingContext, i3);
    }

    @NotNull
    public final byte[] a(@NotNull EncodingContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        List<ImageResourceRecord> listH = h(context.getEncodingMode());
        if (listH.isEmpty()) {
            return new byte[0];
        }
        alb albVar = new alb(null, 1, null);
        for (ImageResourceRecord imageResourceRecord : listH) {
            if (!StringsKt.isBlank(imageResourceRecord.getKey().getName())) {
                albVar.d(PlatformFileIO_androidKt.h(b(context.getPackageResourceRoot(), h3a.a(imageResourceRecord.getKey()))));
            }
        }
        return albVar.b();
    }

    public final String b(String packageResourceRoot, String name) {
        return StringsKt.trimEnd(packageResourceRoot, '/', AbstractJsonLexerKt.STRING_ESC) + "/pic/" + StringsKt.replace$default(StringsKt.trim((CharSequence) name).toString(), AbstractJsonLexerKt.STRING_ESC, '/', false, 4, (Object) null);
    }

    public final ImageSize c(ImageSize size, DeviceProfile deviceProfile) {
        return new ImageSize(RangesKt.coerceAtMost(size.getWidth(), deviceProfile.getScreenWidth()), RangesKt.coerceAtMost(size.getHeight(), deviceProfile.getScreenHeight()));
    }

    public final int d(@NotNull String name, int imgFormat, @NotNull EncodingMode mode, int tintColor) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(mode, "mode");
        UInt uInt = g(mode).get(new ImageResourceKey(name, imgFormat, 0, tintColor));
        return uInt != null ? uInt.getData() : i;
    }

    public final int f(@NotNull EncodingContext context) {
        int iA;
        Intrinsics.checkNotNullParameter(context, "context");
        EncodingMode encodingMode = context.getEncodingMode();
        List<ImageResourceRecord> listH = h(encodingMode);
        Map<ImageResourceKey, UInt> mapG = g(encodingMode);
        int i2 = i;
        int i3 = 0;
        int iM4984constructorimpl = i2;
        for (Object obj : listH) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ImageResourceRecord imageResourceRecord = (ImageResourceRecord) obj;
            if (!StringsKt.isBlank(imageResourceRecord.getKey().getName())) {
                listH.set(i3, ImageResourceRecord.b(imageResourceRecord, null, null, iM4984constructorimpl, 3, null));
                mapG.put(imageResourceRecord.getKey(), UInt.m4978boximpl(iM4984constructorimpl));
                UInt uInt = this.convertedLengths.get(imageResourceRecord.getKey());
                if (uInt != null) {
                    iA = uInt.getData();
                } else {
                    iA = k(imageResourceRecord.getKey().getImgFormat()).a(imageResourceRecord, context, this.convertedImageFileWriter);
                    this.convertedLengths.put(imageResourceRecord.getKey(), UInt.m4978boximpl(iA));
                }
                iM4984constructorimpl = UInt.m4984constructorimpl(iM4984constructorimpl + UInt.m4984constructorimpl(UInt.m4984constructorimpl(12) + iA));
            }
            i3 = i4;
        }
        return iM4984constructorimpl;
    }

    public final Map<ImageResourceKey, UInt> g(EncodingMode mode) {
        return (Map) MapsKt.getValue(this.imageResourceOffsetMaps, mode);
    }

    public final List<ImageResourceRecord> h(EncodingMode mode) {
        return (List) MapsKt.getValue(this.imageResourceIndexLists, mode);
    }

    public final void i(@NotNull String name, int targetFormat, @NotNull EncodingContext context, int tintColor) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(context, "context");
        if (StringsKt.isBlank(name)) {
            return;
        }
        EncodingMode encodingMode = context.getEncodingMode();
        List<ImageResourceRecord> listH = h(encodingMode);
        Map<ImageResourceKey, UInt> mapG = g(encodingMode);
        ImageResourceKey imageResourceKey = new ImageResourceKey(name, targetFormat, 0, tintColor);
        if (mapG.containsKey(imageResourceKey)) {
            return;
        }
        ImageSize imageSizeA = this.imageSizeReader.a(r0h.a.e(context.getPackageResourceRoot(), name));
        if (imageSizeA == null) {
            imageSizeA = j;
        }
        ImageSize imageSizeC = c(imageSizeA, context.getDeviceProfile());
        int i2 = i;
        listH.add(new ImageResourceRecord(imageResourceKey, imageSizeC, i2, null));
        mapG.put(imageResourceKey, UInt.m4978boximpl(i2));
    }

    public final n0a k(int targetFormatValue) {
        ImageFormat imageFormatA = ImageFormat.INSTANCE.a(targetFormatValue);
        int i2 = imageFormatA == null ? -1 : b.$EnumSwitchMapping$0[imageFormatA.ordinal()];
        if (i2 == -1) {
            throw new IllegalArgumentException("ImagePool: 未知图片格式 value=" + targetFormatValue);
        }
        if (i2 == 1 || i2 == 2) {
            return this.compressedBridge;
        }
        if (i2 == 3 || i2 == 4 || i2 == 5) {
            return this.rasterBridge;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ g3a(n0a n0aVar, n0a n0aVar2, w74 w74Var, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        int i3 = 1;
        this((i2 & 1) != 0 ? new llf(null, i3, 0 == true ? 1 : 0) : n0aVar, (i2 & 2) != 0 ? new pq3(0 == true ? 1 : 0, i3, 0 == true ? 1 : 0) : n0aVar2, (i2 & 4) != 0 ? woe.a : w74Var);
    }
}
