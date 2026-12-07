package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import androidx.collection.LruCache;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sporthealth.blib.Consistents;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\u0010B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u00022\b\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0015R \u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000f0\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0017R \u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00120\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/com;", "", "", "rootDir", "", "bitmapCacheSize", "typefaceCacheSize", "<init>", "(Ljava/lang/String;II)V", "relativePath", "Ljava/io/File;", "c", "(Ljava/lang/String;)Ljava/io/File;", "d", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/graphics/Bitmap;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Landroid/graphics/Bitmap;", "Landroid/graphics/Typeface;", "b", "(Ljava/lang/String;)Landroid/graphics/Typeface;", "Ljava/lang/String;", "Landroidx/collection/LruCache;", "Landroidx/collection/LruCache;", "bitmapCache", "typefaceCache", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateAssetLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateAssetLoader.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/source/TemplateAssetLoader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,107:1\n1#2:108\n*E\n"})
/* loaded from: classes2.dex */
public final class com {
    public static final int e = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String rootDir;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final LruCache<String, Bitmap> bitmapCache;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final LruCache<String, Typeface> typefaceCache;

    public com(@NotNull String rootDir, int i, int i2) {
        Intrinsics.checkNotNullParameter(rootDir, "rootDir");
        this.rootDir = rootDir;
        this.bitmapCache = new LruCache<>(i);
        this.typefaceCache = new LruCache<>(i2);
    }

    @Nullable
    public final Bitmap a(@Nullable String relativePath) {
        File fileC = c(relativePath);
        if (fileC == null) {
            return null;
        }
        LruCache<String, Bitmap> lruCache = this.bitmapCache;
        String absolutePath = fileC.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        Bitmap bitmap = lruCache.get(absolutePath);
        if (bitmap != null) {
            return bitmap;
        }
        try {
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(fileC.getAbsolutePath());
            if (bitmapDecodeFile == null) {
                return null;
            }
            LruCache<String, Bitmap> lruCache2 = this.bitmapCache;
            String absolutePath2 = fileC.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
            lruCache2.put(absolutePath2, bitmapDecodeFile);
            return bitmapDecodeFile;
        } catch (Exception e2) {
            hnp.g("TemplateAssetLoader", "loadBitmap failed: " + fileC.getAbsolutePath() + Consistents.SPLIT_DOS + e2.getMessage());
            return null;
        }
    }

    @Nullable
    public final Typeface b(@Nullable String relativePath) {
        File fileC = c(relativePath);
        if (fileC == null) {
            return null;
        }
        LruCache<String, Typeface> lruCache = this.typefaceCache;
        String absolutePath = fileC.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        Typeface typeface = lruCache.get(absolutePath);
        if (typeface != null) {
            return typeface;
        }
        try {
            Typeface typefaceCreateFromFile = Typeface.createFromFile(fileC);
            LruCache<String, Typeface> lruCache2 = this.typefaceCache;
            String absolutePath2 = fileC.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
            Intrinsics.checkNotNull(typefaceCreateFromFile);
            lruCache2.put(absolutePath2, typefaceCreateFromFile);
            return typefaceCreateFromFile;
        } catch (Exception e2) {
            hnp.g("TemplateAssetLoader", "loadTypeface failed: " + fileC.getAbsolutePath() + Consistents.SPLIT_DOS + e2.getMessage());
            return null;
        }
    }

    @Nullable
    public final File c(@Nullable String relativePath) {
        if (relativePath != null && !StringsKt.isBlank(relativePath)) {
            String string = StringsKt.trim((CharSequence) relativePath).toString();
            File file = new File(string);
            if (file.isAbsolute() && file.exists() && file.canRead()) {
                return file;
            }
            File file2 = new File(this.rootDir, StringsKt.trimStart(string, '/'));
            if (file2.exists() && file2.canRead()) {
                return file2;
            }
        }
        return null;
    }

    @Nullable
    public final String d(@Nullable String relativePath) {
        if (relativePath == null || StringsKt.isBlank(relativePath)) {
            return null;
        }
        return new File(this.rootDir, StringsKt.trimStart(relativePath, '/')).getAbsolutePath();
    }

    public /* synthetic */ com(String str, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? 32 : i, (i3 & 4) != 0 ? 16 : i2);
    }
}
