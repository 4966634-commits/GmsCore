package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.outfits.bean.OutfitVideoConfig;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\nJ\r\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\nJ\u0015\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/ezg;", "", "", "basePkgDir", "<init>", "(Ljava/lang/String;)V", "Ljava/io/File;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/io/File;", "d", "()Ljava/lang/String;", CmcdData.STREAMING_FORMAT_HLS, "f", "e", "name", "c", "(Ljava/lang/String;)Ljava/lang/String;", "suffix", "g", "Ljava/lang/String;", "b", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class ezg {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String basePkgDir;

    public ezg(@NotNull String basePkgDir) {
        Intrinsics.checkNotNullParameter(basePkgDir, "basePkgDir");
        this.basePkgDir = basePkgDir;
    }

    @NotNull
    public final File a() {
        return new File(this.basePkgDir);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getBasePkgDir() {
        return this.basePkgDir;
    }

    @NotNull
    public final String c(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.basePkgDir + "/" + name;
    }

    @NotNull
    public final String d() {
        return c("images");
    }

    @NotNull
    public final String e() {
        return this.basePkgDir + "/infos.json";
    }

    @NotNull
    public final String f() {
        return this.basePkgDir + "/manifest.json";
    }

    @NotNull
    public final String g(@NotNull String suffix) {
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        return this.basePkgDir + suffix;
    }

    @NotNull
    public final String h() {
        return c(OutfitVideoConfig.FOLDER);
    }
}
