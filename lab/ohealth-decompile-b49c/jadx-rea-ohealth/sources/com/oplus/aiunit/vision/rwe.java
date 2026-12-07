package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.File;
import java.io.FileFilter;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010%\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u0005J\u001d\u0010\f\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R \u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/rwe;", "", "", "dirPath", "<init>", "(Ljava/lang/String;)V", "", "c", "()V", "wfUnique", "g", "previewUrl", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;Ljava/lang/String;)V", "f", "(Ljava/lang/String;)Ljava/lang/String;", "d", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "", "b", "Ljava/util/Map;", "mCacheMap", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPreviewCacheHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreviewCacheHelper.kt\ncom/heytap/health/watch/watchface/datamanager/wearos4/PreviewCacheHelper\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,54:1\n13472#2,2:55\n*S KotlinDebug\n*F\n+ 1 PreviewCacheHelper.kt\ncom/heytap/health/watch/watchface/datamanager/wearos4/PreviewCacheHelper\n*L\n24#1:55,2\n*E\n"})
/* loaded from: classes2.dex */
public final class rwe {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String dirPath;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Map<String, String> mCacheMap;

    public rwe(@NotNull String dirPath) {
        Intrinsics.checkNotNullParameter(dirPath, "dirPath");
        this.dirPath = dirPath;
        this.mCacheMap = new LinkedHashMap();
    }

    public static final boolean e(String str, File file) {
        String name = file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return StringsKt.startsWith$default(name, str, false, 2, (Object) null);
    }

    public static final boolean h(String str, File file) {
        String name = file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return StringsKt.startsWith$default(name, str, false, 2, (Object) null);
    }

    public final void c() {
        File file = new File(this.dirPath);
        if (file.exists()) {
            return;
        }
        file.mkdirs();
    }

    public final String d(final String wfUnique) {
        File[] fileArrListFiles;
        File file = new File(this.dirPath);
        if (!file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles(new FileFilter() { // from class: com.oplus.aiunit.vision.pwe
            @Override // java.io.FileFilter
            public final boolean accept(File file2) {
                return rwe.e(wfUnique, file2);
            }
        })) == null) {
            return null;
        }
        if (fileArrListFiles.length == 0) {
            return null;
        }
        return ((File) ArraysKt.first(fileArrListFiles)).getAbsolutePath();
    }

    @Nullable
    public final String f(@NotNull String wfUnique) {
        Intrinsics.checkNotNullParameter(wfUnique, "wfUnique");
        String str = this.mCacheMap.get(wfUnique);
        return TextUtils.isEmpty(str) ? d(wfUnique) : str;
    }

    public final void g(@NotNull final String wfUnique) {
        File[] fileArrListFiles;
        Intrinsics.checkNotNullParameter(wfUnique, "wfUnique");
        File file = new File(this.dirPath);
        if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles(new FileFilter() { // from class: com.oplus.aiunit.vision.qwe
            @Override // java.io.FileFilter
            public final boolean accept(File file2) {
                return rwe.h(wfUnique, file2);
            }
        })) != null) {
            for (File file2 : fileArrListFiles) {
                file2.delete();
            }
        }
    }

    public final void i(@NotNull String wfUnique, @NotNull String previewUrl) {
        Intrinsics.checkNotNullParameter(wfUnique, "wfUnique");
        Intrinsics.checkNotNullParameter(previewUrl, "previewUrl");
        this.mCacheMap.put(wfUnique, previewUrl);
    }
}
