package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.work.Constraints;
import androidx.work.ListenableWorker;
import androidx.work.NetworkType;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;
import com.heytap.sports.cast.fluidcloudlottie.SportCastFluidCloudLottieDownloadWorker;
import java.io.File;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u0011\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u0018H\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0015H\u0000¢\u0006\u0004\b\u001e\u0010\u0003R\"\u0010#\u001a\u00020\r8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u001f\u001a\u0004\b \u0010\u0012\"\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/oplus/aiunit/vision/x0k;", "", "<init>", "()V", "Ljava/io/File;", CmcdData.STREAMING_FORMAT_HLS, "()Ljava/io/File;", "", "relativePath", "f", "(Ljava/lang/String;)Ljava/io/File;", "", "sportMode", "", "isFatBurnMode", "g", "(IZ)Ljava/io/File;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Z", "Landroid/content/Context;", "context", "", "b", "(Landroid/content/Context;)V", "Ljava/time/LocalDate;", "c", "()Ljava/time/LocalDate;", "date", "d", "(Ljava/time/LocalDate;)V", "e", "Z", "getTaskBuild$sport_cast_release", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Z)V", "taskBuild", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class x0k {

    /* renamed from: b, reason: from kotlin metadata */
    public static volatile boolean taskBuild;

    @NotNull
    public static final x0k a = new x0k();
    public static final int c = 8;

    public final boolean a() {
        return y0k.a.a(h());
    }

    public final void b(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            synchronized (this) {
                LocalDate localDateNow = LocalDate.now();
                LocalDate localDateC = a.c();
                w0k w0kVar = w0k.a;
                Intrinsics.checkNotNull(localDateNow);
                if (!w0kVar.d(localDateNow, localDateC)) {
                    f2b.c("SportCastFcLottieRes", "skip fluid-cloud lottie query, already succeeded on " + localDateC);
                    return;
                }
                if (w0kVar.c(taskBuild)) {
                    OneTimeWorkRequest oneTimeWorkRequestBuild = new OneTimeWorkRequest.Builder((Class<? extends ListenableWorker>) SportCastFluidCloudLottieDownloadWorker.class).setConstraints(new Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).setRequiresStorageNotLow(true).build()).build();
                    WorkManager.Companion companion = WorkManager.INSTANCE;
                    Context applicationContext = context.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    companion.getInstance(applicationContext).enqueue(oneTimeWorkRequestBuild);
                    taskBuild = true;
                    f2b.c("SportCastFcLottieRes", "enqueue fluid-cloud lottie resource download");
                    Unit unit = Unit.INSTANCE;
                }
            }
        } catch (Throwable th) {
            f2b.h("SportCastFcLottieRes", "ensureDownloaded threw: " + th.getMessage(), th);
        }
    }

    @Nullable
    public final LocalDate c() {
        return w0k.a.b(hnh.m("sport_cast_fc_lottie_sp").t("lastQueryLocalDate"));
    }

    public final void d(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        hnh.m("sport_cast_fc_lottie_sp").B("lastQueryLocalDate", date.toString());
        f2b.c("SportCastFcLottieRes", "fluid-cloud lottie query succeeded on " + date);
    }

    public final void e() {
        Context contextA = jf8.a();
        Intent intent = new Intent("com.heytap.sports.cast.ACTION_SPORT_CAST_FC_LOTTIE_READY").setPackage(contextA.getPackageName());
        Intrinsics.checkNotNullExpressionValue(intent, "setPackage(...)");
        contextA.sendBroadcast(intent);
        f2b.c("SportCastFcLottieRes", "broadcast fluid-cloud lottie resource ready");
    }

    @Nullable
    public final File f(@NotNull String relativePath) {
        Intrinsics.checkNotNullParameter(relativePath, "relativePath");
        return y0k.a.b(h(), relativePath);
    }

    @Nullable
    public final File g(int sportMode, boolean isFatBurnMode) {
        String strA = com.heytap.sports.cast.fluidcloudlottie.a.a.a(sportMode, isFatBurnMode);
        File fileF = f(strA);
        if (fileF == null || !fileF.isFile()) {
            return null;
        }
        if (fileF.length() > 0 && fileF.length() <= 1048576) {
            return fileF;
        }
        f2b.v("SportCastFcLottieRes", "skip lottie size=" + fileF.length() + " path=" + strA);
        return null;
    }

    @NotNull
    public final File h() {
        return new File(jf8.a().getFilesDir(), "sport_cast_fc_lottie");
    }

    public final void i(boolean z) {
        taskBuild = z;
    }
}
