package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.common.C;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.editor.MediaEditViewModel;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateSlotMediaType;
import com.heytap.health.watchface.business.creation.category.template.trim.TemplateVideoTrimActivity;
import com.heytap.health.watchface.business.creation.category.template.trim.TemplateVideoTrimResult;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0096@¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010%\u001a\u00020$2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020'2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J!\u0010,\u001a\u0004\u0018\u00010\u00142\u0006\u0010+\u001a\u00020$2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u000bH\u0002¢\u0006\u0004\b.\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010/R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u00100R\u001c\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u00101R \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u00102R\u0018\u00104\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u00103R\u0018\u00106\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u00105¨\u00067"}, d2 = {"Lcom/oplus/aiunit/vision/igo;", "", "Landroid/content/Context;", "appContext", "Lcom/heytap/health/watchface/business/creation/category/template/editor/MediaEditViewModel;", "viewModel", "Lkotlin/Function0;", "Lcom/oplus/aiunit/vision/ogo;", "previewHostProvider", "Lkotlin/Function1;", "Landroid/content/Intent;", "", "launchTrim", "<init>", "(Landroid/content/Context;Lcom/heytap/health/watchface/business/creation/category/template/editor/MediaEditViewModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "", "resultCode", "resultData", "g", "(ILandroid/content/Intent;)V", "Landroid/net/Uri;", "uri", "", "e", "(Landroid/net/Uri;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "()V", "sourceUri", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateSlotMediaType;", "mediaType", "c", "(Landroid/net/Uri;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateSlotMediaType;)V", "Lcom/oplus/aiunit/vision/nsh;", "fileStore", "", "slotKey", "Ljava/io/File;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/nsh;Ljava/lang/String;)Ljava/io/File;", "Lcom/heytap/health/watchface/business/creation/category/template/trim/TemplateVideoTrimResult;", "trimResult", "d", "(Lcom/heytap/health/watchface/business/creation/category/template/trim/TemplateVideoTrimResult;)Lcom/heytap/health/watchface/business/creation/category/template/trim/TemplateVideoTrimResult;", "editDir", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/io/File;Landroid/net/Uri;)Landroid/net/Uri;", "b", "Landroid/content/Context;", "Lcom/heytap/health/watchface/business/creation/category/template/editor/MediaEditViewModel;", "Lkotlin/jvm/functions/Function0;", "Lkotlin/jvm/functions/Function1;", "Ljava/lang/String;", "pendingTrimExportPath", "Ljava/io/File;", "pendingMattingStageDir", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVideoEditMediaPickHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoEditMediaPickHandler.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/video/pick/VideoEditMediaPickHandler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,172:1\n1#2:173\n13472#3,2:174\n*S KotlinDebug\n*F\n+ 1 VideoEditMediaPickHandler.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/video/pick/VideoEditMediaPickHandler\n*L\n146#1:174,2\n*E\n"})
/* loaded from: classes2.dex */
public final class igo {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context appContext;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final MediaEditViewModel viewModel;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function0<ogo> previewHostProvider;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function1<Intent, Unit> launchTrim;

    /* renamed from: e, reason: from kotlin metadata */
    @Nullable
    public String pendingTrimExportPath;

    /* renamed from: f, reason: from kotlin metadata */
    @Nullable
    public File pendingMattingStageDir;

    /* JADX WARN: Multi-variable type inference failed */
    public igo(@NotNull Context appContext, @NotNull MediaEditViewModel viewModel, @NotNull Function0<? extends ogo> previewHostProvider, @NotNull Function1<? super Intent, Unit> launchTrim) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(previewHostProvider, "previewHostProvider");
        Intrinsics.checkNotNullParameter(launchTrim, "launchTrim");
        this.appContext = appContext;
        this.viewModel = viewModel;
        this.previewHostProvider = previewHostProvider;
        this.launchTrim = launchTrim;
    }

    public final File a(nsh fileStore, String slotKey) {
        File file = new File(osh.c(fileStore), "coop_trim_stage_" + slotKey);
        FilesKt.deleteRecursively(file);
        file.mkdirs();
        return file;
    }

    public final void b() {
        File file = this.pendingMattingStageDir;
        if (file != null) {
            FilesKt.deleteRecursively(file);
        }
        this.pendingMattingStageDir = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Uri sourceUri, TemplateSlotMediaType mediaType) {
        String widgetId;
        nsh nshVarB1 = this.viewModel.b1();
        TemplateImageItem value = this.viewModel.B0().getValue();
        if (value == null || (widgetId = value.getWidgetId()) == null) {
            widgetId = "idx_no";
        } else {
            if (StringsKt.isBlank(widgetId)) {
                widgetId = null;
            }
            if (widgetId == null) {
            }
        }
        String str = widgetId;
        File fileA = (value == null || !value.isCoop()) ? null : a(nshVarB1, str);
        File file = fileA == null ? new File(osh.c(nshVarB1)) : fileA;
        file.mkdirs();
        File file2 = new File(file, "template_trim_" + str + ".mp4");
        File file3 = new File(file, "template_trim_" + str + "_cover.png");
        this.pendingTrimExportPath = file2.getAbsolutePath();
        this.pendingMattingStageDir = fileA;
        f();
        Function1<Intent, Unit> function1 = this.launchTrim;
        File file4 = fileA;
        TemplateVideoTrimActivity.Companion companion = TemplateVideoTrimActivity.INSTANCE;
        Context context = this.appContext;
        String absolutePath = file2.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        String absolutePath2 = file3.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
        function1.invoke(companion.c(context, sourceUri, absolutePath, str, mediaType, absolutePath2, (11200 & 64) != 0 ? 0 : 0, (11200 & 128) != 0 ? 0 : 0, (11200 & 256) != 0 ? 0 : 0, (11200 & 512) != 0 ? 0 : 0, (11200 & 1024) != 0 ? 5000L : C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS, (11200 & 2048) != 0 ? 1000L : 0L, (11200 & 4096) != 0 ? 24 : 24, (11200 & 8192) != 0, (11200 & 16384) != 0 ? false : true, (32768 & 11200) != 0 ? false : value != null && value.isCoop(), (11200 & 65536) != 0 ? null : file4 != null ? file4.getAbsolutePath() : null));
    }

    public final TemplateVideoTrimResult d(TemplateVideoTrimResult trimResult) {
        File file = this.pendingMattingStageDir;
        if (file != null) {
            this.pendingMattingStageDir = null;
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.d dVarB = com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.d.INSTANCE.b(parentFile.getAbsolutePath());
                if (dVarB != null) {
                    dVarB.u();
                }
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null) {
                    for (File file2 : fileArrListFiles) {
                        if (file2.isFile()) {
                            try {
                                Result.Companion companion = Result.INSTANCE;
                                Intrinsics.checkNotNull(file2);
                                Result.m4889constructorimpl(FilesKt.copyTo$default(file2, new File(parentFile, file2.getName()), true, 0, 4, null));
                            } catch (Throwable th) {
                                Result.Companion companion2 = Result.INSTANCE;
                                Result.m4889constructorimpl(ResultKt.createFailure(th));
                            }
                        }
                    }
                }
                Uri uriH = h(parentFile, trimResult.getVideoUri());
                Uri uriH2 = h(parentFile, trimResult.getCoverUri());
                if (uriH == null || uriH2 == null) {
                    return trimResult;
                }
                FilesKt.deleteRecursively(file);
                return TemplateVideoTrimResult.copy$default(trimResult, null, uriH, uriH2, null, 9, null);
            }
        }
        return trimResult;
    }

    @Nullable
    public Object e(@NotNull Uri uri, @NotNull Continuation<? super Boolean> continuation) {
        TemplateImageItem value = this.viewModel.B0().getValue();
        TemplateSlotMediaType templateSlotMediaType = null;
        if (value == null || !value.isCoop() || !Intrinsics.areEqual(this.viewModel.D0().getValue().getSupportsVideoMatting(), Boxing.boxBoolean(false))) {
            c4n c4nVar = c4n.a;
            if (c4nVar.d(this.appContext, uri)) {
                templateSlotMediaType = TemplateSlotMediaType.LIVEPHOTO;
            } else if (c4nVar.f(this.appContext, uri)) {
                templateSlotMediaType = TemplateSlotMediaType.VIDEO;
            }
        }
        if (templateSlotMediaType != null) {
            c(uri, templateSlotMediaType);
            return Boxing.boxBoolean(true);
        }
        f();
        return Boxing.boxBoolean(false);
    }

    public final void f() {
        ogo ogoVarInvoke = this.previewHostProvider.invoke();
        if (ogoVarInvoke != null) {
            ogoVarInvoke.I();
        }
    }

    public final void g(int resultCode, @Nullable Intent resultData) {
        if (resultCode != -1) {
            this.pendingTrimExportPath = null;
            b();
            return;
        }
        String str = this.pendingTrimExportPath;
        if (str == null || StringsKt.isBlank(str)) {
            b();
            return;
        }
        TemplateVideoTrimResult templateVideoTrimResult = (TemplateVideoTrimResult) CollectionsKt.firstOrNull((List) TemplateVideoTrimActivity.INSTANCE.e(resultData));
        if (templateVideoTrimResult == null) {
            b();
            return;
        }
        this.pendingTrimExportPath = null;
        TemplateVideoTrimResult templateVideoTrimResultD = d(templateVideoTrimResult);
        com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.d dVarB = com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.d.INSTANCE.b(osh.c(this.viewModel.b1()));
        if (dVarB != null) {
            TemplateImageItem value = this.viewModel.B0().getValue();
            boolean z = false;
            if (value != null && value.isCoop()) {
                z = true;
            }
            String path = templateVideoTrimResultD.getCoverUri().getPath();
            dVarB.k(z, path != null ? new File(path) : null);
        }
        ogo ogoVarInvoke = this.previewHostProvider.invoke();
        if (ogoVarInvoke != null) {
            ogoVarInvoke.V();
        }
        this.viewModel.N0(templateVideoTrimResultD);
    }

    public final Uri h(File editDir, Uri uri) {
        String name;
        String path = uri.getPath();
        if (path != null && (name = new File(path).getName()) != null) {
            File file = new File(editDir, name);
            if (!file.isFile() || file.length() <= 0) {
                file = null;
            }
            if (file != null) {
                return Uri.fromFile(file);
            }
        }
        return null;
    }
}
