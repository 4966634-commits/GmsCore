package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.FileProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/z0k;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;)Ljava/lang/String;", "Ljava/io/File;", "file", "b", "(Ljava/io/File;)Ljava/lang/String;", "Landroid/net/Uri;", "uri", "", "c", "(Landroid/content/Context;Landroid/net/Uri;)V", "targetPackage", "d", "(Landroid/content/Context;Landroid/net/Uri;Ljava/lang/String;)V", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class z0k {

    @NotNull
    public static final z0k a = new z0k();

    @NotNull
    public final String a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getPackageName() + ".SportCastFluidCloudLottieProvider";
    }

    @Nullable
    public final String b(@NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        Context contextA = jf8.a();
        try {
            Intrinsics.checkNotNull(contextA);
            Uri uriForFile = FileProvider.getUriForFile(contextA, a(contextA), file);
            Intrinsics.checkNotNull(uriForFile);
            c(contextA, uriForFile);
            return uriForFile.toString();
        } catch (Throwable th) {
            f2b.g("SportCastFcLottieUri", "buildAnimSrc failed: " + th.getMessage());
            return null;
        }
    }

    public final void c(@NotNull Context context, @NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        d(context, uri, "com.android.systemui");
        d(context, uri, "com.coloros.assistantscreen");
        d(context, uri, "com.android.launcher");
    }

    public final void d(Context context, Uri uri, String targetPackage) {
        try {
            context.grantUriPermission(targetPackage, uri, 193);
        } catch (Throwable th) {
            f2b.v("SportCastFcLottieUri", "grantUriPermission " + targetPackage + " failed: " + th.getMessage());
        }
    }
}
