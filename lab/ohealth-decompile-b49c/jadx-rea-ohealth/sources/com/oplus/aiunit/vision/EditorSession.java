package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u001b\b\u0080\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n\u0012\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0018\u001a\u00020\u000e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010 \u001a\u0004\b!\u0010\"R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010#\u001a\u0004\b\u001a\u0010$\"\u0004\b%\u0010&R*\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)\"\u0004\b*\u0010+R#\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000e0\r8\u0006¢\u0006\f\n\u0004\b%\u0010,\u001a\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lcom/oplus/aiunit/vision/ct6;", "", "", "rootPath", "Lcom/oplus/aiunit/vision/nvo;", "manifest", "Lcom/oplus/aiunit/vision/ssl;", "templateSkeleton", "Lcom/oplus/aiunit/vision/kto;", "editColors", "", "Lcom/oplus/aiunit/vision/jpp;", "widgetCustomColors", "Lkotlin/Function1;", "", "fileDeleter", "<init>", "(Ljava/lang/String;Lcom/oplus/aiunit/vision/nvo;Lcom/oplus/aiunit/vision/ssl;Lcom/oplus/aiunit/vision/kto;Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "c", "b", "Lcom/oplus/aiunit/vision/nvo;", "()Lcom/oplus/aiunit/vision/nvo;", "Lcom/oplus/aiunit/vision/ssl;", "d", "()Lcom/oplus/aiunit/vision/ssl;", "Lcom/oplus/aiunit/vision/kto;", "()Lcom/oplus/aiunit/vision/kto;", "f", "(Lcom/oplus/aiunit/vision/kto;)V", "e", "Ljava/util/List;", "()Ljava/util/List;", "g", "(Ljava/util/List;)V", "Lkotlin/jvm/functions/Function1;", "getFileDeleter", "()Lkotlin/jvm/functions/Function1;", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.ct6, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class EditorSession {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String rootPath;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final WatchFaceManifest manifest;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final ssl templateSkeleton;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public WatchFaceEditColors editColors;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public List<WidgetCustomColorSpec> widgetCustomColors;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function1<String, Boolean> fileDeleter;

    /* JADX WARN: Multi-variable type inference failed */
    public EditorSession(@NotNull String rootPath, @NotNull WatchFaceManifest manifest, @NotNull ssl templateSkeleton, @NotNull WatchFaceEditColors editColors, @NotNull List<WidgetCustomColorSpec> widgetCustomColors, @NotNull Function1<? super String, Boolean> fileDeleter) {
        Intrinsics.checkNotNullParameter(rootPath, "rootPath");
        Intrinsics.checkNotNullParameter(manifest, "manifest");
        Intrinsics.checkNotNullParameter(templateSkeleton, "templateSkeleton");
        Intrinsics.checkNotNullParameter(editColors, "editColors");
        Intrinsics.checkNotNullParameter(widgetCustomColors, "widgetCustomColors");
        Intrinsics.checkNotNullParameter(fileDeleter, "fileDeleter");
        this.rootPath = rootPath;
        this.manifest = manifest;
        this.templateSkeleton = templateSkeleton;
        this.editColors = editColors;
        this.widgetCustomColors = widgetCustomColors;
        this.fileDeleter = fileDeleter;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final WatchFaceEditColors getEditColors() {
        return this.editColors;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final WatchFaceManifest getManifest() {
        return this.manifest;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getRootPath() {
        return this.rootPath;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final ssl getTemplateSkeleton() {
        return this.templateSkeleton;
    }

    @NotNull
    public final List<WidgetCustomColorSpec> e() {
        return this.widgetCustomColors;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EditorSession)) {
            return false;
        }
        EditorSession editorSession = (EditorSession) other;
        return Intrinsics.areEqual(this.rootPath, editorSession.rootPath) && Intrinsics.areEqual(this.manifest, editorSession.manifest) && Intrinsics.areEqual(this.templateSkeleton, editorSession.templateSkeleton) && Intrinsics.areEqual(this.editColors, editorSession.editColors) && Intrinsics.areEqual(this.widgetCustomColors, editorSession.widgetCustomColors) && Intrinsics.areEqual(this.fileDeleter, editorSession.fileDeleter);
    }

    public final void f(@NotNull WatchFaceEditColors watchFaceEditColors) {
        Intrinsics.checkNotNullParameter(watchFaceEditColors, "<set-?>");
        this.editColors = watchFaceEditColors;
    }

    public final void g(@NotNull List<WidgetCustomColorSpec> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.widgetCustomColors = list;
    }

    public int hashCode() {
        return (((((((((this.rootPath.hashCode() * 31) + this.manifest.hashCode()) * 31) + this.templateSkeleton.hashCode()) * 31) + this.editColors.hashCode()) * 31) + this.widgetCustomColors.hashCode()) * 31) + this.fileDeleter.hashCode();
    }

    @NotNull
    public String toString() {
        return "EditorSession(rootPath=" + this.rootPath + ", manifest=" + this.manifest + ", templateSkeleton=" + this.templateSkeleton + ", editColors=" + this.editColors + ", widgetCustomColors=" + this.widgetCustomColors + ", fileDeleter=" + this.fileDeleter + ")";
    }
}
