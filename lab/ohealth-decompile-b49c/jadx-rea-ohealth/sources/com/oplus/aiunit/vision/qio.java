package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.constant.Constants;
import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\bJ\u0015\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\bJ\u001d\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u000fJ\u001d\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u000fJ\u001d\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/qio;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/u51;", "baseDataManager", "", "b", "(Lcom/oplus/aiunit/vision/u51;)Ljava/lang/String;", "j", "c", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.STREAMING_FORMAT_HLS, Constants.EXTRA_UUID, "k", "(Lcom/oplus/aiunit/vision/u51;Ljava/lang/String;)Ljava/lang/String;", "f", "e", "fileName", "g", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class qio {

    @NotNull
    public static final qio a = new qio();

    public static final boolean d(File obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        return obj.isFile();
    }

    @NotNull
    public final String b(@NotNull u51 baseDataManager) throws IOException {
        Intrinsics.checkNotNullParameter(baseDataManager, "baseDataManager");
        File file = new File(baseDataManager.n().M(), System.currentTimeMillis() + ".mp4");
        if (!file.exists()) {
            file.createNewFile();
        }
        String path = file.getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        return path;
    }

    @NotNull
    public final String c(@NotNull u51 baseDataManager) {
        File[] fileArrListFiles;
        Intrinsics.checkNotNullParameter(baseDataManager, "baseDataManager");
        File file = new File(baseDataManager.n().M());
        if (!file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles(new FileFilter() { // from class: com.oplus.aiunit.vision.pio
            @Override // java.io.FileFilter
            public final boolean accept(File file2) {
                return qio.d(file2);
            }
        })) == null) {
            return "";
        }
        for (File file2 : fileArrListFiles) {
            String name = file2.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            if (StringsKt.endsWith(name, ".mp4", true) && file2.length() > 0) {
                String path = file2.getPath();
                Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                return path;
            }
        }
        return "";
    }

    @NotNull
    public final String e(@NotNull u51 baseDataManager, @NotNull String uuid) throws IOException {
        Intrinsics.checkNotNullParameter(baseDataManager, "baseDataManager");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        File file = new File(baseDataManager.n().N(uuid), "bg.png");
        if (!file.exists()) {
            file.createNewFile();
        }
        String path = file.getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        return path;
    }

    @NotNull
    public final String f(@NotNull u51 baseDataManager, @NotNull String uuid) throws IOException {
        Intrinsics.checkNotNullParameter(baseDataManager, "baseDataManager");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        File file = new File(baseDataManager.n().N(uuid), "config.json");
        if (!file.exists()) {
            file.createNewFile();
        }
        String path = file.getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        return path;
    }

    @NotNull
    public final String g(@NotNull u51 baseDataManager, @NotNull String fileName) throws IOException {
        Intrinsics.checkNotNullParameter(baseDataManager, "baseDataManager");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        File file = new File(baseDataManager.n().L(), fileName + ".png");
        if (!file.exists()) {
            file.createNewFile();
        }
        String path = file.getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        return path;
    }

    @NotNull
    public final String h(@NotNull u51 baseDataManager) throws IOException {
        Intrinsics.checkNotNullParameter(baseDataManager, "baseDataManager");
        File file = new File(baseDataManager.n().M(), "bg.png");
        if (!file.exists()) {
            file.createNewFile();
        }
        String path = file.getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        return path;
    }

    @NotNull
    public final String i(@NotNull u51 baseDataManager) throws IOException {
        Intrinsics.checkNotNullParameter(baseDataManager, "baseDataManager");
        File file = new File(baseDataManager.n().M(), "config.json");
        if (!file.exists()) {
            file.createNewFile();
        }
        String path = file.getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        return path;
    }

    @NotNull
    public final String j(@NotNull u51 baseDataManager) throws IOException {
        Intrinsics.checkNotNullParameter(baseDataManager, "baseDataManager");
        File file = new File(baseDataManager.n().M(), "video.mp4");
        if (!file.exists()) {
            file.createNewFile();
        }
        String path = file.getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        return path;
    }

    @NotNull
    public final String k(@NotNull u51 baseDataManager, @NotNull String uuid) throws IOException {
        Intrinsics.checkNotNullParameter(baseDataManager, "baseDataManager");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        File file = new File(baseDataManager.n().N(uuid), "video.mp4");
        if (!file.exists()) {
            file.createNewFile();
        }
        String path = file.getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        return path;
    }
}
