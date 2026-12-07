package vr;

import android.os.Environment;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.File;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"Ljava/io/File;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/io/File;)Ljava/io/File;", "settings_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class i {
    @NotNull
    public static final File a(@NotNull File file) throws IOException {
        Intrinsics.checkNotNullParameter(file, "<this>");
        File file2 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), "bugreports/" + file.getName());
        File parentFile = file2.getParentFile();
        Intrinsics.checkNotNull(parentFile);
        if (!parentFile.exists()) {
            File parentFile2 = file2.getParentFile();
            Intrinsics.checkNotNull(parentFile2);
            parentFile2.mkdirs();
        }
        file2.createNewFile();
        return file2;
    }
}
