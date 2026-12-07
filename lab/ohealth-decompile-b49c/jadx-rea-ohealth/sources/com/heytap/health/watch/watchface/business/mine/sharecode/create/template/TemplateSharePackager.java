package com.heytap.health.watch.watchface.business.mine.sharecode.create.template;

import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.watchface.network.bean.share.ShareUploadFile;
import com.heytap.health.watch.watchface.proto.Proto;
import com.oplus.aiunit.vision.ApplyExportResult;
import com.oplus.aiunit.vision.TemplatePreviewFrame;
import com.oplus.aiunit.vision.TemplateSharePackageResult;
import com.oplus.aiunit.vision.TemplateUiState;
import com.oplus.aiunit.vision.g1n;
import com.oplus.aiunit.vision.h0n;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.qnm;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jm\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\n2\b\b\u0002\u0010\u000f\u001a\u00020\n2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/heytap/health/watch/watchface/business/mine/sharecode/create/template/TemplateSharePackager;", "", "<init>", "()V", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "Lcom/oplus/aiunit/vision/qnm;", "template", "Lcom/oplus/aiunit/vision/x2n;", "state", "", "packageName", "templateShareDirPath", "templateRootDirPath", "templateTempDirPath", "configFileName", "", "Lcom/oplus/aiunit/vision/azm;", "previewFrames", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "Lcom/oplus/aiunit/vision/v0n;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroidx/appcompat/app/AppCompatActivity;Lcom/oplus/aiunit/vision/qnm;Lcom/oplus/aiunit/vision/x2n;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;)Lcom/oplus/aiunit/vision/v0n;", "Ljava/io/File;", "packageDir", "b", "(Ljava/io/File;)Ljava/lang/String;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateSharePackager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateSharePackager.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/create/template/TemplateSharePackager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,104:1\n1#2:105\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateSharePackager {

    @NotNull
    public static final TemplateSharePackager a = new TemplateSharePackager();

    @NotNull
    public final TemplateSharePackageResult a(@NotNull AppCompatActivity activity, @NotNull qnm template, @NotNull TemplateUiState state, @NotNull String packageName, @NotNull String templateShareDirPath, @NotNull String templateRootDirPath, @NotNull String templateTempDirPath, @NotNull String configFileName, @Nullable List<TemplatePreviewFrame> previewFrames, @Nullable Proto.DeviceInfo deviceInfo) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(templateShareDirPath, "templateShareDirPath");
        Intrinsics.checkNotNullParameter(templateRootDirPath, "templateRootDirPath");
        Intrinsics.checkNotNullParameter(templateTempDirPath, "templateTempDirPath");
        Intrinsics.checkNotNullParameter(configFileName, "configFileName");
        if (StringsKt.isBlank(packageName)) {
            throw new IllegalArgumentException("packageName blank");
        }
        File file = new File(templateShareDirPath);
        file.mkdirs();
        h0n h0nVar = h0n.a;
        h0nVar.b(file, packageName);
        ApplyExportResult applyExportResult = (ApplyExportResult) BuildersKt__BuildersKt.runBlocking$default(null, new TemplateSharePackager$packageShare$exportResult$1(activity, template, state, packageName, templateShareDirPath, templateRootDirPath, templateTempDirPath, configFileName, previewFrames, deviceInfo, null), 1, null);
        if (applyExportResult == null || StringsKt.isBlank(applyExportResult.getOutResPath())) {
            throw new IllegalStateException("share export empty");
        }
        File fileE = h0nVar.e(file, packageName);
        if (!fileE.isDirectory()) {
            throw new IllegalStateException("share package dir missing: " + fileE.getAbsolutePath());
        }
        File fileG = h0nVar.g(file, packageName);
        try {
            g1n.a.d(fileE, fileG);
            if (!fileG.exists() || fileG.length() <= 0) {
                throw new IllegalStateException("share zip missing or empty");
            }
            h0nVar.a(fileE, true);
            List listListOf = CollectionsKt.listOf(new ShareUploadFile(fileG, "fullPackage.zip", "archive", "application/zip", null, 16, null));
            hnp.d("TemplateSharePackager", "packageShare pkg=" + packageName + " zip=" + fileG.getAbsolutePath() + " keepDir=true");
            return new TemplateSharePackageResult(listListOf);
        } catch (Exception e) {
            throw new IllegalStateException("share zip failed: " + e.getMessage(), e);
        }
    }

    @Nullable
    public final String b(@NotNull File packageDir) {
        Intrinsics.checkNotNullParameter(packageDir, "packageDir");
        File file = new File(packageDir, "images/custom/preview.png");
        String absolutePath = file.getAbsolutePath();
        if (file.isFile()) {
            return absolutePath;
        }
        return null;
    }
}
