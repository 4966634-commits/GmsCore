package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.TemplateResLaunchHelper;
import com.platform.account.webview.constant.Constants;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ?\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0019\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0019\u0010\u001aR \u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000f0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/vog;", "", "<init>", "()V", "", "nowMillis", "", "b", "(J)Ljava/lang/String;", Constants.KEY_WEB_URL, "label", "d", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "shareId", "shareCode", "Ljava/io/File;", "redeemRootDir", "configZip", "userZip", "fallbackTemplateId", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(JLjava/lang/String;Ljava/io/File;Ljava/io/File;Ljava/io/File;Ljava/lang/String;)Ljava/io/File;", "e", "(J)Ljava/io/File;", "registeredRootDir", "f", "(Ljava/io/File;Ljava/io/File;)Ljava/io/File;", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/concurrent/ConcurrentHashMap;", "registry", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRedeemPackageComposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RedeemPackageComposer.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/redeem/RedeemPackageComposer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,99:1\n1#2:100\n*E\n"})
/* loaded from: classes2.dex */
public final class vog {

    @NotNull
    public static final vog a = new vog();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final ConcurrentHashMap<Long, File> registry = new ConcurrentHashMap<>();
    public static final int c = 8;

    public static /* synthetic */ String c(vog vogVar, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = System.currentTimeMillis();
        }
        return vogVar.b(j);
    }

    @NotNull
    public final File a(long shareId, @NotNull String shareCode, @NotNull File redeemRootDir, @NotNull File configZip, @NotNull File userZip, @Nullable String fallbackTemplateId) throws IOException {
        String absolutePath;
        Intrinsics.checkNotNullParameter(shareCode, "shareCode");
        Intrinsics.checkNotNullParameter(redeemRootDir, "redeemRootDir");
        Intrinsics.checkNotNullParameter(configZip, "configZip");
        Intrinsics.checkNotNullParameter(userZip, "userZip");
        File fileE = e(shareId);
        if (fileE != null) {
            File fileF = a.f(redeemRootDir, fileE);
            if (fileF != null) {
                fileE = fileF;
            }
        } else {
            fileE = null;
        }
        if (fileE != null && fileE.exists()) {
            dp7.a.i(fileE);
        }
        ConcurrentHashMap<Long, File> concurrentHashMap = registry;
        concurrentHashMap.remove(Long.valueOf(shareId));
        if (!redeemRootDir.exists() && !redeemRootDir.mkdirs() && !redeemRootDir.isDirectory()) {
            throw new IOException("cannot create redeem root: " + redeemRootDir.getAbsolutePath());
        }
        File file = new File(redeemRootDir, c(this, 0L, 1, null));
        if (!file.mkdirs() && !file.isDirectory()) {
            throw new IOException("cannot create target dir: " + file.getAbsolutePath());
        }
        try {
            u1q.h(configZip, file);
            TemplateResLaunchHelper templateResLaunchHelper = TemplateResLaunchHelper.a;
            TemplateResLaunchHelper.LaunchPlan launchPlanF = templateResLaunchHelper.f(file, fallbackTemplateId);
            if (launchPlanF == null || (absolutePath = launchPlanF.getOverrideRootDir()) == null) {
                absolutePath = file.getAbsolutePath();
            }
            File file2 = new File(absolutePath);
            u1q.h(userZip, file2);
            TemplateResLaunchHelper.LaunchPlan launchPlanF2 = templateResLaunchHelper.f(file2, fallbackTemplateId);
            if (launchPlanF2 != null) {
                File file3 = new File(launchPlanF2.getOverrideRootDir());
                concurrentHashMap.put(Long.valueOf(shareId), file3);
                return file3;
            }
            dp7.a.i(file);
            throw new IOException("invalid redeem package for shareId=" + shareId + " shareCode=" + shareCode);
        } catch (IOException e) {
            dp7.a.i(file);
            throw e;
        } catch (Exception e2) {
            dp7.a.i(file);
            throw new IOException("compose redeem package failed", e2);
        }
    }

    @NotNull
    public final String b(long nowMillis) {
        return "com.heytap.wearable.enginewf.creation.template_share" + nowMillis;
    }

    @NotNull
    public final String d(@Nullable String url, @NotNull String label) throws IOException {
        Intrinsics.checkNotNullParameter(label, "label");
        String string = url != null ? StringsKt.trim((CharSequence) url).toString() : null;
        if (string == null) {
            string = "";
        }
        if (string.length() != 0 && (StringsKt.startsWith$default(string, "http://", false, 2, (Object) null) || StringsKt.startsWith$default(string, "https://", false, 2, (Object) null))) {
            return string;
        }
        throw new IOException("missing or invalid " + label);
    }

    @Nullable
    public final File e(long shareId) {
        return registry.get(Long.valueOf(shareId));
    }

    public final File f(File redeemRootDir, File registeredRootDir) {
        Path pathNormalize = redeemRootDir.toPath().toAbsolutePath().normalize();
        Path pathNormalize2 = registeredRootDir.toPath().toAbsolutePath().normalize();
        if (pathNormalize2.startsWith(pathNormalize) && !Intrinsics.areEqual(pathNormalize2, pathNormalize)) {
            while (pathNormalize2.getParent() != null && !Intrinsics.areEqual(pathNormalize2.getParent(), pathNormalize)) {
                pathNormalize2 = pathNormalize2.getParent();
                if (!pathNormalize2.startsWith(pathNormalize)) {
                    return null;
                }
            }
            if (!Intrinsics.areEqual(pathNormalize2.getParent(), pathNormalize)) {
                pathNormalize2 = null;
            }
            if (pathNormalize2 != null) {
                return pathNormalize2.toFile();
            }
        }
        return null;
    }
}
