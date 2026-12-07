package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\r\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0014\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u001a\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0007\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/oplus/aiunit/vision/fzg;", "", "", "resPkgPath", "<init>", "(Ljava/lang/String;)V", "Lcom/oplus/aiunit/vision/ezg;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/ezg;", "c", "()Lcom/oplus/aiunit/vision/ezg;", "setResFileHelper", "(Lcom/oplus/aiunit/vision/ezg;)V", "resFileHelper", "Lcom/oplus/aiunit/vision/r8b;", "b", "Lcom/oplus/aiunit/vision/r8b;", "()Lcom/oplus/aiunit/vision/r8b;", "setManifestConfig", "(Lcom/oplus/aiunit/vision/r8b;)V", "manifestConfig", "Lcom/oplus/aiunit/vision/q6a;", "Lcom/oplus/aiunit/vision/q6a;", "()Lcom/oplus/aiunit/vision/q6a;", "setInfosConfig", "(Lcom/oplus/aiunit/vision/q6a;)V", "infosConfig", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class fzg {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public ezg resFileHelper;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public ManifestConfig manifestConfig;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public InfosConfig infosConfig;

    public fzg(@NotNull String resPkgPath) throws JsonSyntaxException {
        Intrinsics.checkNotNullParameter(resPkgPath, "resPkgPath");
        this.resFileHelper = new ezg(resPkgPath);
        Gson gson = new Gson();
        dp7 dp7Var = dp7.a;
        Object objFromJson = gson.fromJson(dp7Var.m(new File(this.resFileHelper.f())), (Class<Object>) ManifestConfig.class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        this.manifestConfig = (ManifestConfig) objFromJson;
        Object objFromJson2 = gson.fromJson(dp7Var.m(new File(this.resFileHelper.e())), (Class<Object>) InfosConfig.class);
        Intrinsics.checkNotNullExpressionValue(objFromJson2, "fromJson(...)");
        this.infosConfig = (InfosConfig) objFromJson2;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final InfosConfig getInfosConfig() {
        return this.infosConfig;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ManifestConfig getManifestConfig() {
        return this.manifestConfig;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final ezg getResFileHelper() {
        return this.resFileHelper;
    }
}
