package com.heytap.health.watchface.business.creation.category.template.editor.video.usecase;

import android.content.Context;
import android.net.Uri;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.StrokeParams;
import com.heytap.health.watchface.business.creation.category.template.editor.video.datasource.VideoGalleryStrokeDataSource;
import com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.RenderAnimatedStrokeUseCase;
import com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.VideoCoverAssetPrepareUseCase;
import com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.VideoEffectPipeline;
import com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.d;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateLivephotoVideoMatting;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateStrokeParams;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateVideoDepthFusion;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateVideoMattingCache;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateVideoMattingException;
import com.oplus.aiunit.vision.e3n;
import com.oplus.aiunit.vision.jjo;
import com.oplus.aiunit.vision.k3n;
import com.oplus.aiunit.vision.nsh;
import com.oplus.aiunit.vision.s98;
import com.oplus.aiunit.vision.yr6;
import java.io.File;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001)B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJd\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u0014\b\u0002\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u0016H\u0086@¢\u0006\u0004\b\u001a\u0010\u001bJR\u0010\u001d\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u00102\u0014\b\u0002\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u0016H\u0086@¢\u0006\u0004\b\u001d\u0010\u001eJV\u0010!\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00142\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u0016H\u0082@¢\u0006\u0004\b!\u0010\"JX\u0010'\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010$\u001a\u00020#2\b\u0010%\u001a\u0004\u0018\u00010\u00102\b\u0010&\u001a\u0004\u0018\u00010\u00102\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u0016H\u0082@¢\u0006\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoEffectPipeline;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "", "targetDof", "targetStroke", "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/d;", "artifacts", "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoEffectPipeline$a;", "k", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;ZZLcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/d;)Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoEffectPipeline$a;", "Landroid/content/Context;", "context", "", "artifactsDirPath", "Lcom/oplus/aiunit/vision/nsh;", "fileStore", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/StrokeParams;", "strokeParams", "Lkotlin/Function1;", "", "", "onProgress", "f", "(Landroid/content/Context;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;ZZLjava/lang/String;Lcom/oplus/aiunit/vision/nsh;Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/StrokeParams;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveDirPath", "j", "(Landroid/content/Context;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;ZZLjava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoEffectPipeline$a$d;", "step", CmcdData.OBJECT_TYPE_MANIFEST, "(Landroid/content/Context;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoEffectPipeline$a$d;Lcom/oplus/aiunit/vision/nsh;Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/d;Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/StrokeParams;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/s98;", "mode", "portraitMaskPath", "strokeMaskPath", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Landroid/content/Context;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/s98;Ljava/lang/String;Ljava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/d;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVideoEffectPipeline.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoEffectPipeline.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoEffectPipeline\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,379:1\n1#2:380\n*E\n"})
/* loaded from: classes2.dex */
public final class VideoEffectPipeline {

    @NotNull
    public static final VideoEffectPipeline a = new VideoEffectPipeline();

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoEffectPipeline$a;", "", "<init>", "()V", "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "d", "c", "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoEffectPipeline$a$a;", "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoEffectPipeline$a$b;", "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoEffectPipeline$a$c;", "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoEffectPipeline$a$d;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class a {

        @StabilityInferred(parameters = 0)
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0016\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoEffectPipeline$a$a;", "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoEffectPipeline$a;", "", "portraitMaskPath", "strokeMaskPath", "Lcom/oplus/aiunit/vision/s98;", "mode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/oplus/aiunit/vision/s98;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "c", "Lcom/oplus/aiunit/vision/s98;", "()Lcom/oplus/aiunit/vision/s98;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.VideoEffectPipeline$a$a, reason: collision with other inner class name and from toString */
        public static final /* data */ class FuseFromMasks extends a {

            /* renamed from: a, reason: from kotlin metadata and from toString */
            @Nullable
            public final String portraitMaskPath;

            /* renamed from: b, reason: from kotlin metadata and from toString */
            @Nullable
            public final String strokeMaskPath;

            /* renamed from: c, reason: from kotlin metadata and from toString */
            @NotNull
            public final s98 mode;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public FuseFromMasks(@Nullable String str, @Nullable String str2, @NotNull s98 mode) {
                super(null);
                Intrinsics.checkNotNullParameter(mode, "mode");
                this.portraitMaskPath = str;
                this.strokeMaskPath = str2;
                this.mode = mode;
            }

            @NotNull
            /* renamed from: a, reason: from getter */
            public final s98 getMode() {
                return this.mode;
            }

            @Nullable
            /* renamed from: b, reason: from getter */
            public final String getPortraitMaskPath() {
                return this.portraitMaskPath;
            }

            @Nullable
            /* renamed from: c, reason: from getter */
            public final String getStrokeMaskPath() {
                return this.strokeMaskPath;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof FuseFromMasks)) {
                    return false;
                }
                FuseFromMasks fuseFromMasks = (FuseFromMasks) other;
                return Intrinsics.areEqual(this.portraitMaskPath, fuseFromMasks.portraitMaskPath) && Intrinsics.areEqual(this.strokeMaskPath, fuseFromMasks.strokeMaskPath) && Intrinsics.areEqual(this.mode, fuseFromMasks.mode);
            }

            public int hashCode() {
                String str = this.portraitMaskPath;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.strokeMaskPath;
                return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.mode.hashCode();
            }

            @NotNull
            public String toString() {
                return "FuseFromMasks(portraitMaskPath=" + this.portraitMaskPath + ", strokeMaskPath=" + this.strokeMaskPath + ", mode=" + this.mode + ")";
            }
        }

        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoEffectPipeline$a$b;", "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoEffectPipeline$a;", "", "fusedPath", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "getFusedPath", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.VideoEffectPipeline$a$b, reason: from toString */
        public static final /* data */ class PlayFused extends a {

            /* renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final String fusedPath;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PlayFused(@NotNull String fusedPath) {
                super(null);
                Intrinsics.checkNotNullParameter(fusedPath, "fusedPath");
                this.fusedPath = fusedPath;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof PlayFused) && Intrinsics.areEqual(this.fusedPath, ((PlayFused) other).fusedPath);
            }

            public int hashCode() {
                return this.fusedPath.hashCode();
            }

            @NotNull
            public String toString() {
                return "PlayFused(fusedPath=" + this.fusedPath + ")";
            }
        }

        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoEffectPipeline$a$c;", "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoEffectPipeline$a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class c extends a {

            @NotNull
            public static final c a = new c();

            public c() {
                super(null);
            }

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof c);
            }

            public int hashCode() {
                return -1781849403;
            }

            @NotNull
            public String toString() {
                return "PlaySource";
            }
        }

        @StabilityInferred(parameters = 0)
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0018\u001a\u0004\b\u0013\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoEffectPipeline$a$d;", "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoEffectPipeline$a;", "", "needVideoMatting", "needStrokeSdk", "Lcom/oplus/aiunit/vision/s98;", "mode", "<init>", "(ZZLcom/oplus/aiunit/vision/s98;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", "c", "()Z", "b", "Lcom/oplus/aiunit/vision/s98;", "()Lcom/oplus/aiunit/vision/s98;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.VideoEffectPipeline$a$d, reason: from toString */
        public static final /* data */ class ProduceThenFuse extends a {

            /* renamed from: a, reason: from kotlin metadata and from toString */
            public final boolean needVideoMatting;

            /* renamed from: b, reason: from kotlin metadata and from toString */
            public final boolean needStrokeSdk;

            /* renamed from: c, reason: from kotlin metadata and from toString */
            @NotNull
            public final s98 mode;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ProduceThenFuse(boolean z, boolean z2, @NotNull s98 mode) {
                super(null);
                Intrinsics.checkNotNullParameter(mode, "mode");
                this.needVideoMatting = z;
                this.needStrokeSdk = z2;
                this.mode = mode;
            }

            @NotNull
            /* renamed from: a, reason: from getter */
            public final s98 getMode() {
                return this.mode;
            }

            /* renamed from: b, reason: from getter */
            public final boolean getNeedStrokeSdk() {
                return this.needStrokeSdk;
            }

            /* renamed from: c, reason: from getter */
            public final boolean getNeedVideoMatting() {
                return this.needVideoMatting;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ProduceThenFuse)) {
                    return false;
                }
                ProduceThenFuse produceThenFuse = (ProduceThenFuse) other;
                return this.needVideoMatting == produceThenFuse.needVideoMatting && this.needStrokeSdk == produceThenFuse.needStrokeSdk && Intrinsics.areEqual(this.mode, produceThenFuse.mode);
            }

            public int hashCode() {
                return (((Boolean.hashCode(this.needVideoMatting) * 31) + Boolean.hashCode(this.needStrokeSdk)) * 31) + this.mode.hashCode();
            }

            @NotNull
            public String toString() {
                return "ProduceThenFuse(needVideoMatting=" + this.needVideoMatting + ", needStrokeSdk=" + this.needStrokeSdk + ", mode=" + this.mode + ")";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TemplateLivephotoVideoMatting.Stage.values().length];
            try {
                iArr[TemplateLivephotoVideoMatting.Stage.COVER_MATTING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TemplateLivephotoVideoMatting.Stage.PRE_UPLOAD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TemplateLivephotoVideoMatting.Stage.VIDEO_MATTING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final Unit h(int i) {
        return Unit.INSTANCE;
    }

    public static /* synthetic */ a l(VideoEffectPipeline videoEffectPipeline, TemplateImageItem templateImageItem, boolean z, boolean z2, d dVar, int i, Object obj) {
        if ((i & 8) != 0) {
            dVar = null;
        }
        return videoEffectPipeline.k(templateImageItem, z, z2, dVar);
    }

    public static final Unit n(Function1 function1, TemplateLivephotoVideoMatting.Stage stage, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(stage, "stage");
        int i3 = b.$EnumSwitchMapping$0[stage.ordinal()];
        if (i3 == 1) {
            i2 = (i * 40) / 100;
        } else if (i3 == 2) {
            i2 = ((i * 20) / 100) + 40;
        } else {
            if (i3 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            i2 = ((i * 40) / 100) + 60;
        }
        function1.invoke(Integer.valueOf(RangesKt.coerceIn(i2, 0, 100)));
        return Unit.INSTANCE;
    }

    public static final Unit o(Function1 function1, int i) {
        function1.invoke(100);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0373 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(@NotNull Context context, @NotNull TemplateImageItem templateImageItem, boolean z, boolean z2, @NotNull String str, @Nullable nsh nshVar, @NotNull StrokeParams strokeParams, @NotNull Function1<? super Integer, Unit> function1, @NotNull Continuation<? super TemplateImageItem> continuation) throws TemplateVideoMattingException {
        VideoEffectPipeline$ensureReady$1 videoEffectPipeline$ensureReady$1;
        String str2;
        d dVarB;
        TemplateImageItem templateImageItem2;
        boolean z3;
        Function1<? super Integer, Unit> function12;
        Context context2;
        boolean z4;
        TemplateImageItem templateImageItemC;
        StrokeParams strokeParams2;
        nsh nshVar2;
        d dVar;
        boolean z5;
        TemplateImageItem templateImageItemCopy$default;
        a aVarK;
        nsh nshVar3;
        Context context3;
        boolean z6;
        TemplateImageItem templateImageItem3;
        Context context4;
        nsh nshVar4;
        boolean z7;
        TemplateImageItem templateImageItem4;
        if (continuation instanceof VideoEffectPipeline$ensureReady$1) {
            videoEffectPipeline$ensureReady$1 = (VideoEffectPipeline$ensureReady$1) continuation;
            int i = videoEffectPipeline$ensureReady$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                videoEffectPipeline$ensureReady$1.label = i - Integer.MIN_VALUE;
            } else {
                videoEffectPipeline$ensureReady$1 = new VideoEffectPipeline$ensureReady$1(this, continuation);
            }
        }
        Object objM = videoEffectPipeline$ensureReady$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = videoEffectPipeline$ensureReady$1.label;
        int i3 = 2;
        VideoCoverMattingProbeUseCase videoCoverMattingProbeUseCase = null;
        Object[] objArr = 0;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objM);
            str2 = str;
            dVarB = d.INSTANCE.b(str2);
            if (dVarB == null) {
                throw new TemplateVideoMattingException("missing slot dir widgetId=" + templateImageItem.getWidgetId(), null, 2, null);
            }
            if (nshVar != null) {
                VideoCoverAssetPrepareUseCase videoCoverAssetPrepareUseCase = new VideoCoverAssetPrepareUseCase(context, videoCoverMattingProbeUseCase, i3, objArr == true ? 1 : 0);
                videoEffectPipeline$ensureReady$1.L$0 = context;
                videoEffectPipeline$ensureReady$1.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem);
                videoEffectPipeline$ensureReady$1.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                videoEffectPipeline$ensureReady$1.L$3 = nshVar;
                videoEffectPipeline$ensureReady$1.L$4 = strokeParams;
                function12 = function1;
                videoEffectPipeline$ensureReady$1.L$5 = function12;
                videoEffectPipeline$ensureReady$1.L$6 = dVarB;
                z3 = z;
                videoEffectPipeline$ensureReady$1.Z$0 = z3;
                videoEffectPipeline$ensureReady$1.Z$1 = z2;
                videoEffectPipeline$ensureReady$1.label = 1;
                templateImageItem2 = templateImageItem;
                Object objQ = videoCoverAssetPrepareUseCase.q(templateImageItem2, nshVar, videoEffectPipeline$ensureReady$1);
                if (objQ != coroutine_suspended) {
                    context2 = context;
                    z4 = z2;
                    nshVar2 = nshVar;
                    dVar = dVarB;
                    objM = objQ;
                    strokeParams2 = strokeParams;
                }
                return coroutine_suspended;
            }
            templateImageItem2 = templateImageItem;
            z3 = z;
            function12 = function1;
            context2 = context;
            z4 = z2;
            templateImageItemC = templateImageItem2;
            strokeParams2 = strokeParams;
            nshVar2 = nshVar;
            z5 = z3;
            TemplateImageItem templateImageItemCopy$default2 = TemplateImageItem.copy$default(templateImageItemC, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, z5, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -268435457, -1, 3, null);
            templateImageItemCopy$default = TemplateImageItem.copy$default(templateImageItemCopy$default2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, TemplateStrokeParams.copy$default(templateImageItemCopy$default2.getStrokeParams(), z4, 0, 0.0f, 0.0f, 0, 0, 62, null), null, null, null, null, null, -1, -268435457, 3, null);
            aVarK = k(templateImageItemCopy$default, z5, z4, dVarB);
            if (!Intrinsics.areEqual(aVarK, a.c.a) || (aVarK instanceof a.PlayFused)) {
                nshVar3 = nshVar2;
                context3 = context2;
                z6 = z5;
                templateImageItem3 = templateImageItemCopy$default;
                if (z6) {
                }
            }
            if (aVarK instanceof a.FuseFromMasks) {
                a.FuseFromMasks fuseFromMasks = (a.FuseFromMasks) aVarK;
                s98 mode = fuseFromMasks.getMode();
                String portraitMaskPath = fuseFromMasks.getPortraitMaskPath();
                String strokeMaskPath = fuseFromMasks.getStrokeMaskPath();
                videoEffectPipeline$ensureReady$1.L$0 = context2;
                videoEffectPipeline$ensureReady$1.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
                videoEffectPipeline$ensureReady$1.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                videoEffectPipeline$ensureReady$1.L$3 = nshVar2;
                videoEffectPipeline$ensureReady$1.L$4 = SpillingKt.nullOutSpilledVariable(strokeParams2);
                videoEffectPipeline$ensureReady$1.L$5 = SpillingKt.nullOutSpilledVariable(function12);
                videoEffectPipeline$ensureReady$1.L$6 = SpillingKt.nullOutSpilledVariable(dVarB);
                videoEffectPipeline$ensureReady$1.L$7 = SpillingKt.nullOutSpilledVariable(templateImageItemC);
                videoEffectPipeline$ensureReady$1.L$8 = SpillingKt.nullOutSpilledVariable(templateImageItemCopy$default);
                videoEffectPipeline$ensureReady$1.L$9 = SpillingKt.nullOutSpilledVariable(aVarK);
                videoEffectPipeline$ensureReady$1.Z$0 = z5;
                videoEffectPipeline$ensureReady$1.Z$1 = z4;
                videoEffectPipeline$ensureReady$1.label = 2;
                Context context5 = context2;
                objM = i(context5, templateImageItemCopy$default, mode, portraitMaskPath, strokeMaskPath, dVarB, function12, videoEffectPipeline$ensureReady$1);
                context4 = context5;
                if (objM != coroutine_suspended) {
                    nshVar4 = nshVar2;
                    z7 = z5;
                    templateImageItem4 = (TemplateImageItem) objM;
                    z6 = z7;
                    nshVar3 = nshVar4;
                    context3 = context4;
                    templateImageItem3 = templateImageItem4;
                    if (z6) {
                    }
                }
            } else {
                context4 = context2;
                if (!(aVarK instanceof a.ProduceThenFuse)) {
                    throw new NoWhenBranchMatchedException();
                }
                videoEffectPipeline$ensureReady$1.L$0 = context4;
                videoEffectPipeline$ensureReady$1.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
                videoEffectPipeline$ensureReady$1.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                videoEffectPipeline$ensureReady$1.L$3 = nshVar2;
                videoEffectPipeline$ensureReady$1.L$4 = SpillingKt.nullOutSpilledVariable(strokeParams2);
                videoEffectPipeline$ensureReady$1.L$5 = SpillingKt.nullOutSpilledVariable(function12);
                videoEffectPipeline$ensureReady$1.L$6 = SpillingKt.nullOutSpilledVariable(dVarB);
                videoEffectPipeline$ensureReady$1.L$7 = SpillingKt.nullOutSpilledVariable(templateImageItemC);
                videoEffectPipeline$ensureReady$1.L$8 = SpillingKt.nullOutSpilledVariable(templateImageItemCopy$default);
                videoEffectPipeline$ensureReady$1.L$9 = SpillingKt.nullOutSpilledVariable(aVarK);
                videoEffectPipeline$ensureReady$1.Z$0 = z5;
                videoEffectPipeline$ensureReady$1.Z$1 = z4;
                videoEffectPipeline$ensureReady$1.label = 3;
                nsh nshVar5 = nshVar2;
                objM = m(context4, templateImageItemCopy$default, (a.ProduceThenFuse) aVarK, nshVar5, dVarB, strokeParams2, function12, videoEffectPipeline$ensureReady$1);
                nshVar4 = nshVar5;
                if (objM != coroutine_suspended) {
                    z7 = z5;
                    templateImageItem4 = (TemplateImageItem) objM;
                    z6 = z7;
                    nshVar3 = nshVar4;
                    context3 = context4;
                    templateImageItem3 = templateImageItem4;
                    if (z6) {
                    }
                }
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                z7 = videoEffectPipeline$ensureReady$1.Z$0;
                nshVar4 = (nsh) videoEffectPipeline$ensureReady$1.L$3;
                context4 = (Context) videoEffectPipeline$ensureReady$1.L$0;
                ResultKt.throwOnFailure(objM);
                templateImageItem4 = (TemplateImageItem) objM;
                z6 = z7;
                nshVar3 = nshVar4;
                context3 = context4;
                templateImageItem3 = templateImageItem4;
                if (z6) {
                }
            }
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z7 = videoEffectPipeline$ensureReady$1.Z$0;
            nshVar4 = (nsh) videoEffectPipeline$ensureReady$1.L$3;
            context4 = (Context) videoEffectPipeline$ensureReady$1.L$0;
            ResultKt.throwOnFailure(objM);
            templateImageItem4 = (TemplateImageItem) objM;
            z6 = z7;
            nshVar3 = nshVar4;
            context3 = context4;
            templateImageItem3 = templateImageItem4;
            return (z6 || nshVar3 == null) ? templateImageItem3 : new VideoCoverAssetPrepareUseCase(context3, null, i3, 0 == true ? 1 : 0).j(templateImageItem3, nshVar3);
        }
        z4 = videoEffectPipeline$ensureReady$1.Z$1;
        boolean z8 = videoEffectPipeline$ensureReady$1.Z$0;
        d dVar2 = (d) videoEffectPipeline$ensureReady$1.L$6;
        Function1<? super Integer, Unit> function13 = (Function1) videoEffectPipeline$ensureReady$1.L$5;
        strokeParams2 = (StrokeParams) videoEffectPipeline$ensureReady$1.L$4;
        nshVar2 = (nsh) videoEffectPipeline$ensureReady$1.L$3;
        String str3 = (String) videoEffectPipeline$ensureReady$1.L$2;
        TemplateImageItem templateImageItem5 = (TemplateImageItem) videoEffectPipeline$ensureReady$1.L$1;
        context2 = (Context) videoEffectPipeline$ensureReady$1.L$0;
        ResultKt.throwOnFailure(objM);
        z3 = z8;
        dVar = dVar2;
        str2 = str3;
        function12 = function13;
        templateImageItem2 = templateImageItem5;
        templateImageItemC = ((VideoCoverAssetPrepareUseCase.Result) objM).getTemplateItem();
        dVarB = dVar;
        z5 = z3;
        TemplateImageItem templateImageItemCopy$default22 = TemplateImageItem.copy$default(templateImageItemC, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, z5, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -268435457, -1, 3, null);
        templateImageItemCopy$default = TemplateImageItem.copy$default(templateImageItemCopy$default22, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, TemplateStrokeParams.copy$default(templateImageItemCopy$default22.getStrokeParams(), z4, 0, 0.0f, 0.0f, 0, 0, 62, null), null, null, null, null, null, -1, -268435457, 3, null);
        aVarK = k(templateImageItemCopy$default, z5, z4, dVarB);
        if (Intrinsics.areEqual(aVarK, a.c.a)) {
        }
        nshVar3 = nshVar2;
        context3 = context2;
        z6 = z5;
        templateImageItem3 = templateImageItemCopy$default;
        if (z6) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x021e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x021f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(Context context, TemplateImageItem templateImageItem, s98 s98Var, String str, String str2, d dVar, Function1<? super Integer, Unit> function1, Continuation<? super TemplateImageItem> continuation) throws TemplateVideoMattingException {
        VideoEffectPipeline$fuseAndBind$1 videoEffectPipeline$fuseAndBind$1;
        Uri uriFromFile;
        Uri uriFromFile2;
        Context context2;
        s98 s98Var2;
        String str3;
        String str4;
        TemplateImageItem templateImageItem2 = templateImageItem;
        if (continuation instanceof VideoEffectPipeline$fuseAndBind$1) {
            videoEffectPipeline$fuseAndBind$1 = (VideoEffectPipeline$fuseAndBind$1) continuation;
            int i = videoEffectPipeline$fuseAndBind$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                videoEffectPipeline$fuseAndBind$1.label = i - Integer.MIN_VALUE;
            } else {
                videoEffectPipeline$fuseAndBind$1 = new VideoEffectPipeline$fuseAndBind$1(this, continuation);
            }
        }
        VideoEffectPipeline$fuseAndBind$1 videoEffectPipeline$fuseAndBind$12 = videoEffectPipeline$fuseAndBind$1;
        Object objA = videoEffectPipeline$fuseAndBind$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = videoEffectPipeline$fuseAndBind$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            String sourceUri = templateImageItem2.getSourceUri();
            if (sourceUri != null) {
                if (StringsKt.isBlank(sourceUri)) {
                    sourceUri = null;
                }
                if (sourceUri != null) {
                    s98.d dVar2 = s98.d.c;
                    if (!Intrinsics.areEqual(s98Var, dVar2) && !Intrinsics.areEqual(s98Var, s98.e.c) && (str == null || StringsKt.isBlank(str))) {
                        throw new TemplateVideoMattingException("fuse missing portrait mask widgetId=" + templateImageItem2.getWidgetId(), null, 2, null);
                    }
                    s98.c cVar = s98.c.c;
                    if (!Intrinsics.areEqual(s98Var, cVar) && (str2 == null || StringsKt.isBlank(str2))) {
                        throw new TemplateVideoMattingException("fuse missing stroke mask widgetId=" + templateImageItem2.getWidgetId(), null, 2, null);
                    }
                    String widgetId = templateImageItem2.getWidgetId();
                    if (widgetId == null && (widgetId = templateImageItem2.getSourceUri()) == null) {
                        widgetId = "slot";
                    }
                    String str5 = widgetId;
                    String parent = dVar.j().getParent();
                    String strG = e3n.g(templateImageItem2, Intrinsics.areEqual(s98Var, cVar) || Intrinsics.areEqual(s98Var, s98.b.c), Intrinsics.areEqual(s98Var, dVar2) || Intrinsics.areEqual(s98Var, s98.b.c));
                    if (strG != null) {
                        yr6.a.d("VideoEffectPipeline", "fuse playback hit mode=" + s98Var + " slot=" + strG);
                        s98 s98VarN = e3n.n(templateImageItem2);
                        if (s98VarN == null) {
                            s98VarN = s98Var;
                        }
                        return e3n.o(templateImageItem2, strG, s98VarN);
                    }
                    File fileQ = dVar.q(s98Var);
                    if (k3n.a.a(fileQ.getAbsolutePath())) {
                        d.Companion companion = d.INSTANCE;
                        String absolutePath = fileQ.getAbsolutePath();
                        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                        return e3n.o(templateImageItem2, companion.a(absolutePath, parent, str5), s98Var);
                    }
                    int iD = jjo.a.d(context, sourceUri);
                    TemplateVideoDepthFusion templateVideoDepthFusion = TemplateVideoDepthFusion.a;
                    String str6 = sourceUri;
                    Uri uri = Uri.parse(str6);
                    Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                    if (str == null) {
                        uriFromFile = null;
                        if (str2 == null) {
                            uriFromFile2 = null;
                            Uri uri2 = uriFromFile;
                            File fileQ2 = dVar.q(s98Var);
                            VideoEffectPipeline$fuseAndBind$fusedPath$5 videoEffectPipeline$fuseAndBind$fusedPath$5 = new VideoEffectPipeline$fuseAndBind$fusedPath$5(function1, null);
                            videoEffectPipeline$fuseAndBind$12.L$0 = context;
                            videoEffectPipeline$fuseAndBind$12.L$1 = templateImageItem2;
                            videoEffectPipeline$fuseAndBind$12.L$2 = s98Var;
                            videoEffectPipeline$fuseAndBind$12.L$3 = SpillingKt.nullOutSpilledVariable(str);
                            videoEffectPipeline$fuseAndBind$12.L$4 = SpillingKt.nullOutSpilledVariable(str2);
                            videoEffectPipeline$fuseAndBind$12.L$5 = SpillingKt.nullOutSpilledVariable(dVar);
                            videoEffectPipeline$fuseAndBind$12.L$6 = SpillingKt.nullOutSpilledVariable(function1);
                            videoEffectPipeline$fuseAndBind$12.L$7 = SpillingKt.nullOutSpilledVariable(str6);
                            videoEffectPipeline$fuseAndBind$12.L$8 = str5;
                            videoEffectPipeline$fuseAndBind$12.L$9 = parent;
                            videoEffectPipeline$fuseAndBind$12.L$10 = SpillingKt.nullOutSpilledVariable(strG);
                            videoEffectPipeline$fuseAndBind$12.L$11 = SpillingKt.nullOutSpilledVariable(fileQ);
                            videoEffectPipeline$fuseAndBind$12.I$0 = iD;
                            videoEffectPipeline$fuseAndBind$12.label = 1;
                            objA = templateVideoDepthFusion.a(context, uri, uri2, uriFromFile2, s98Var, fileQ2, iD, videoEffectPipeline$fuseAndBind$fusedPath$5, videoEffectPipeline$fuseAndBind$12);
                            if (objA != coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            context2 = context;
                            s98Var2 = s98Var;
                            str3 = parent;
                            str4 = str5;
                        } else {
                            String str7 = !Intrinsics.areEqual(s98Var, cVar) ? str2 : null;
                            if (str7 != null) {
                                uriFromFile2 = Uri.fromFile(new File(str7));
                            }
                            Uri uri22 = uriFromFile;
                            File fileQ22 = dVar.q(s98Var);
                            VideoEffectPipeline$fuseAndBind$fusedPath$5 videoEffectPipeline$fuseAndBind$fusedPath$52 = new VideoEffectPipeline$fuseAndBind$fusedPath$5(function1, null);
                            videoEffectPipeline$fuseAndBind$12.L$0 = context;
                            videoEffectPipeline$fuseAndBind$12.L$1 = templateImageItem2;
                            videoEffectPipeline$fuseAndBind$12.L$2 = s98Var;
                            videoEffectPipeline$fuseAndBind$12.L$3 = SpillingKt.nullOutSpilledVariable(str);
                            videoEffectPipeline$fuseAndBind$12.L$4 = SpillingKt.nullOutSpilledVariable(str2);
                            videoEffectPipeline$fuseAndBind$12.L$5 = SpillingKt.nullOutSpilledVariable(dVar);
                            videoEffectPipeline$fuseAndBind$12.L$6 = SpillingKt.nullOutSpilledVariable(function1);
                            videoEffectPipeline$fuseAndBind$12.L$7 = SpillingKt.nullOutSpilledVariable(str6);
                            videoEffectPipeline$fuseAndBind$12.L$8 = str5;
                            videoEffectPipeline$fuseAndBind$12.L$9 = parent;
                            videoEffectPipeline$fuseAndBind$12.L$10 = SpillingKt.nullOutSpilledVariable(strG);
                            videoEffectPipeline$fuseAndBind$12.L$11 = SpillingKt.nullOutSpilledVariable(fileQ);
                            videoEffectPipeline$fuseAndBind$12.I$0 = iD;
                            videoEffectPipeline$fuseAndBind$12.label = 1;
                            objA = templateVideoDepthFusion.a(context, uri, uri22, uriFromFile2, s98Var, fileQ22, iD, videoEffectPipeline$fuseAndBind$fusedPath$52, videoEffectPipeline$fuseAndBind$12);
                            if (objA != coroutine_suspended) {
                            }
                        }
                    } else {
                        String str8 = !Intrinsics.areEqual(s98Var, dVar2) ? str : null;
                        if (str8 != null) {
                            uriFromFile = Uri.fromFile(new File(str8));
                        }
                        if (str2 == null) {
                        }
                    }
                }
            }
            throw new TemplateVideoMattingException("fuse missing sourceUri widgetId=" + templateImageItem2.getWidgetId(), null, 2, null);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        str3 = (String) videoEffectPipeline$fuseAndBind$12.L$9;
        str4 = (String) videoEffectPipeline$fuseAndBind$12.L$8;
        s98Var2 = (s98) videoEffectPipeline$fuseAndBind$12.L$2;
        TemplateImageItem templateImageItem3 = (TemplateImageItem) videoEffectPipeline$fuseAndBind$12.L$1;
        context2 = (Context) videoEffectPipeline$fuseAndBind$12.L$0;
        ResultKt.throwOnFailure(objA);
        templateImageItem2 = templateImageItem3;
        String str9 = (String) objA;
        String videoContentKey = templateImageItem2.getVideoContentKey();
        if (videoContentKey != null) {
            String str10 = !StringsKt.isBlank(videoContentKey) ? videoContentKey : null;
            if (str10 != null) {
                TemplateVideoMattingCache.INSTANCE.f(context2).l(str10, s98Var2, new File(str9));
            }
        }
        String strA = d.INSTANCE.a(str9, str3, str4);
        yr6.a.d("VideoEffectPipeline", "fuse done mode=" + s98Var2 + " slot=" + strA);
        return e3n.o(templateImageItem2, strA, s98Var2);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(@NotNull Context context, @NotNull TemplateImageItem templateImageItem, boolean z, boolean z2, @Nullable String str, @NotNull Function1<? super Integer, Unit> function1, @NotNull Continuation<? super String> continuation) {
        VideoEffectPipeline$fuseFromMasks$1 videoEffectPipeline$fuseFromMasks$1;
        Object objM4889constructorimpl;
        d dVarB;
        if (continuation instanceof VideoEffectPipeline$fuseFromMasks$1) {
            videoEffectPipeline$fuseFromMasks$1 = (VideoEffectPipeline$fuseFromMasks$1) continuation;
            int i = videoEffectPipeline$fuseFromMasks$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                videoEffectPipeline$fuseFromMasks$1.label = i - Integer.MIN_VALUE;
            } else {
                videoEffectPipeline$fuseFromMasks$1 = new VideoEffectPipeline$fuseFromMasks$1(this, continuation);
            }
        }
        VideoEffectPipeline$fuseFromMasks$1 videoEffectPipeline$fuseFromMasks$12 = videoEffectPipeline$fuseFromMasks$1;
        Object objI = videoEffectPipeline$fuseFromMasks$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = videoEffectPipeline$fuseFromMasks$12.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objI);
                d.Companion companion = d.INSTANCE;
                s98 s98VarD = companion.d(z, z2, templateImageItem.getCutoutEnabled());
                if (s98VarD == null || (dVarB = companion.b(str)) == null) {
                    return null;
                }
                Result.Companion companion2 = Result.INSTANCE;
                String strI = e3n.i(templateImageItem);
                String strK = e3n.k(templateImageItem);
                videoEffectPipeline$fuseFromMasks$12.L$0 = SpillingKt.nullOutSpilledVariable(context);
                videoEffectPipeline$fuseFromMasks$12.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem);
                videoEffectPipeline$fuseFromMasks$12.L$2 = SpillingKt.nullOutSpilledVariable(str);
                videoEffectPipeline$fuseFromMasks$12.L$3 = SpillingKt.nullOutSpilledVariable(function1);
                videoEffectPipeline$fuseFromMasks$12.L$4 = SpillingKt.nullOutSpilledVariable(s98VarD);
                videoEffectPipeline$fuseFromMasks$12.L$5 = SpillingKt.nullOutSpilledVariable(dVarB);
                videoEffectPipeline$fuseFromMasks$12.L$6 = SpillingKt.nullOutSpilledVariable(this);
                videoEffectPipeline$fuseFromMasks$12.Z$0 = z;
                videoEffectPipeline$fuseFromMasks$12.Z$1 = z2;
                videoEffectPipeline$fuseFromMasks$12.I$0 = 0;
                videoEffectPipeline$fuseFromMasks$12.label = 1;
                objI = i(context, templateImageItem, s98VarD, strI, strK, dVarB, function1, videoEffectPipeline$fuseFromMasks$12);
                if (objI == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objI);
            }
            objM4889constructorimpl = Result.m4889constructorimpl(((TemplateImageItem) objI).getVideoFusedUri());
        } catch (Throwable th) {
            Result.Companion companion3 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            return null;
        }
        return objM4889constructorimpl;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final a k(@NotNull TemplateImageItem item, boolean targetDof, boolean targetStroke, @Nullable d artifacts) {
        s98 s98VarD;
        boolean z;
        Intrinsics.checkNotNullParameter(item, "item");
        if ((targetDof || targetStroke) && (s98VarD = d.INSTANCE.d(targetDof, targetStroke, item.getCutoutEnabled())) != null) {
            String strI = e3n.i(item);
            String strK = e3n.k(item);
            boolean z2 = false;
            if (Intrinsics.areEqual(s98VarD, s98.c.c)) {
                z = strI != null;
            } else if (!Intrinsics.areEqual(s98VarD, s98.d.c)) {
                s98.b bVar = s98.b.c;
                if (!Intrinsics.areEqual(s98VarD, bVar) && !Intrinsics.areEqual(s98VarD, s98.e.c)) {
                    throw new NoWhenBranchMatchedException();
                }
                if (strI == null || (Intrinsics.areEqual(s98VarD, bVar) && strK == null)) {
                }
            } else if (strK != null) {
            }
            String strG = e3n.g(item, targetDof, targetStroke);
            if (strG != null && z) {
                return new a.PlayFused(strG);
            }
            if (z) {
                return new a.FuseFromMasks(strI, strK, s98VarD);
            }
            boolean z3 = targetStroke && strK == null;
            boolean z4 = (artifacts != null ? artifacts.g() : null) != null;
            if (strI == null || (z3 && !z4)) {
                z2 = true;
            }
            return new a.ProduceThenFuse(z2, z3, s98VarD);
        }
        return a.c.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x03cc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x03cd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(Context context, TemplateImageItem templateImageItem, a.ProduceThenFuse produceThenFuse, nsh nshVar, d dVar, StrokeParams strokeParams, Function1<? super Integer, Unit> function1, Continuation<? super TemplateImageItem> continuation) throws TemplateVideoMattingException {
        VideoEffectPipeline$produceThenFuse$1 videoEffectPipeline$produceThenFuse$1;
        VideoEffectPipeline videoEffectPipeline;
        String sourceUri;
        a.ProduceThenFuse produceThenFuse2;
        nsh nshVar2;
        d dVar2;
        Context context2;
        String str;
        final Function1<? super Integer, Unit> function12;
        StrokeParams strokeParams2;
        TemplateImageItem templateImageItem2;
        String str2;
        final Function1<? super Integer, Unit> function13;
        Context context3;
        a.ProduceThenFuse produceThenFuse3;
        String str3;
        StrokeParams strokeParams3;
        String str4;
        TemplateImageItem templateImageItem3;
        String str5;
        nsh nshVar3;
        Context context4;
        String str6;
        a.ProduceThenFuse produceThenFuse4;
        TemplateImageItem templateImageItem4;
        d dVar3;
        StrokeParams strokeParams4;
        Function1<? super Integer, Unit> function14;
        TemplateImageItem templateImageItem5;
        TemplateImageItem templateImageItem6;
        Context context5;
        String str7;
        Context context6;
        TemplateImageItem templateImageItem7;
        String str8;
        String str9;
        TemplateImageItem templateImageItem8;
        StrokeParams strokeParams5;
        nsh nshVar4;
        String strE;
        RenderAnimatedStrokeUseCase.Result bVar;
        TemplateImageItem templateImageItem9 = templateImageItem;
        if (continuation instanceof VideoEffectPipeline$produceThenFuse$1) {
            videoEffectPipeline$produceThenFuse$1 = (VideoEffectPipeline$produceThenFuse$1) continuation;
            int i = videoEffectPipeline$produceThenFuse$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                videoEffectPipeline$produceThenFuse$1.label = i - Integer.MIN_VALUE;
                videoEffectPipeline = this;
            } else {
                videoEffectPipeline = this;
                videoEffectPipeline$produceThenFuse$1 = new VideoEffectPipeline$produceThenFuse$1(videoEffectPipeline, continuation);
            }
        }
        VideoEffectPipeline$produceThenFuse$1 videoEffectPipeline$produceThenFuse$12 = videoEffectPipeline$produceThenFuse$1;
        Object obj = videoEffectPipeline$produceThenFuse$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = videoEffectPipeline$produceThenFuse$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            sourceUri = templateImageItem9.getSourceUri();
            if (sourceUri != null) {
                if (StringsKt.isBlank(sourceUri)) {
                    sourceUri = null;
                }
                if (sourceUri != null) {
                    String videoContentKey = templateImageItem9.getVideoContentKey();
                    if (videoContentKey != null) {
                        if (StringsKt.isBlank(videoContentKey)) {
                            videoContentKey = null;
                        }
                        if (videoContentKey != null) {
                            produceThenFuse2 = produceThenFuse;
                            nshVar2 = nshVar;
                            dVar2 = dVar;
                            strokeParams2 = strokeParams;
                            context2 = context;
                            templateImageItem2 = templateImageItem9;
                            str2 = videoContentKey;
                            function12 = function1;
                            if (!produceThenFuse2.getNeedVideoMatting()) {
                                VideoStrokeMattingEnsurer videoStrokeMattingEnsurer = VideoStrokeMattingEnsurer.a;
                                Function2<? super TemplateLivephotoVideoMatting.Stage, ? super Integer, Unit> function2 = new Function2() { // from class: com.oplus.aiunit.vision.dho
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj2, Object obj3) {
                                        return VideoEffectPipeline.n(function12, (TemplateLivephotoVideoMatting.Stage) obj2, ((Integer) obj3).intValue());
                                    }
                                };
                                videoEffectPipeline$produceThenFuse$12.L$0 = context2;
                                videoEffectPipeline$produceThenFuse$12.L$1 = templateImageItem2;
                                videoEffectPipeline$produceThenFuse$12.L$2 = produceThenFuse2;
                                videoEffectPipeline$produceThenFuse$12.L$3 = nshVar2;
                                videoEffectPipeline$produceThenFuse$12.L$4 = dVar2;
                                videoEffectPipeline$produceThenFuse$12.L$5 = strokeParams2;
                                videoEffectPipeline$produceThenFuse$12.L$6 = function12;
                                videoEffectPipeline$produceThenFuse$12.L$7 = templateImageItem9;
                                videoEffectPipeline$produceThenFuse$12.L$8 = SpillingKt.nullOutSpilledVariable(sourceUri);
                                videoEffectPipeline$produceThenFuse$12.L$9 = str2;
                                videoEffectPipeline$produceThenFuse$12.label = 2;
                                String str10 = str2;
                                TemplateImageItem templateImageItem10 = templateImageItem9;
                                String str11 = sourceUri;
                                str5 = str11;
                                if (videoStrokeMattingEnsurer.a(context2, templateImageItem10, str11, str10, dVar2, function2, videoEffectPipeline$produceThenFuse$12) != coroutine_suspended) {
                                    Context context7 = context2;
                                    nshVar3 = nshVar2;
                                    context4 = context7;
                                    str6 = str10;
                                    produceThenFuse4 = produceThenFuse2;
                                    templateImageItem4 = templateImageItem2;
                                    dVar3 = dVar2;
                                    strokeParams4 = strokeParams2;
                                    function14 = function12;
                                    templateImageItem5 = templateImageItem10;
                                    strE = dVar3.E();
                                    if (strE != null) {
                                    }
                                }
                            }
                            TemplateImageItem templateImageItem11 = templateImageItem9;
                            String str12 = sourceUri;
                            String str13 = str2;
                            a.ProduceThenFuse produceThenFuse5 = produceThenFuse2;
                            function13 = function12;
                            context3 = context2;
                            produceThenFuse3 = produceThenFuse5;
                            str3 = str13;
                            strokeParams3 = strokeParams2;
                            str4 = str12;
                            templateImageItem3 = templateImageItem11;
                            VideoGalleryStrokeDataSource videoGalleryStrokeDataSource = null;
                            Object[] objArr = 0;
                            if (!produceThenFuse3.getNeedStrokeSdk()) {
                            }
                        }
                    }
                    TemplateVideoMattingCache templateVideoMattingCacheF = TemplateVideoMattingCache.INSTANCE.f(context);
                    Uri uri = Uri.parse(sourceUri);
                    Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                    videoEffectPipeline$produceThenFuse$12.L$0 = context;
                    videoEffectPipeline$produceThenFuse$12.L$1 = templateImageItem9;
                    produceThenFuse2 = produceThenFuse;
                    videoEffectPipeline$produceThenFuse$12.L$2 = produceThenFuse2;
                    nshVar2 = nshVar;
                    videoEffectPipeline$produceThenFuse$12.L$3 = nshVar2;
                    dVar2 = dVar;
                    videoEffectPipeline$produceThenFuse$12.L$4 = dVar2;
                    videoEffectPipeline$produceThenFuse$12.L$5 = strokeParams;
                    videoEffectPipeline$produceThenFuse$12.L$6 = function1;
                    videoEffectPipeline$produceThenFuse$12.L$7 = templateImageItem9;
                    videoEffectPipeline$produceThenFuse$12.L$8 = sourceUri;
                    videoEffectPipeline$produceThenFuse$12.label = 1;
                    Object objE = templateVideoMattingCacheF.e(uri, videoEffectPipeline$produceThenFuse$12);
                    if (objE != coroutine_suspended) {
                        context2 = context;
                        str = sourceUri;
                        obj = objE;
                        function12 = function1;
                        strokeParams2 = strokeParams;
                        templateImageItem2 = templateImageItem9;
                    }
                }
            }
            throw new TemplateVideoMattingException("missing sourceUri widgetId=" + templateImageItem9.getWidgetId(), null, 2, null);
        }
        if (i2 == 1) {
            str = (String) videoEffectPipeline$produceThenFuse$12.L$8;
            templateImageItem9 = (TemplateImageItem) videoEffectPipeline$produceThenFuse$12.L$7;
            function12 = (Function1) videoEffectPipeline$produceThenFuse$12.L$6;
            strokeParams2 = (StrokeParams) videoEffectPipeline$produceThenFuse$12.L$5;
            d dVar4 = (d) videoEffectPipeline$produceThenFuse$12.L$4;
            nshVar2 = (nsh) videoEffectPipeline$produceThenFuse$12.L$3;
            a.ProduceThenFuse produceThenFuse6 = (a.ProduceThenFuse) videoEffectPipeline$produceThenFuse$12.L$2;
            templateImageItem2 = (TemplateImageItem) videoEffectPipeline$produceThenFuse$12.L$1;
            context2 = (Context) videoEffectPipeline$produceThenFuse$12.L$0;
            ResultKt.throwOnFailure(obj);
            dVar2 = dVar4;
            produceThenFuse2 = produceThenFuse6;
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                str8 = (String) videoEffectPipeline$produceThenFuse$12.L$9;
                str9 = (String) videoEffectPipeline$produceThenFuse$12.L$8;
                templateImageItem7 = (TemplateImageItem) videoEffectPipeline$produceThenFuse$12.L$7;
                function13 = (Function1) videoEffectPipeline$produceThenFuse$12.L$6;
                strokeParams5 = (StrokeParams) videoEffectPipeline$produceThenFuse$12.L$5;
                dVar2 = (d) videoEffectPipeline$produceThenFuse$12.L$4;
                nshVar4 = (nsh) videoEffectPipeline$produceThenFuse$12.L$3;
                produceThenFuse3 = (a.ProduceThenFuse) videoEffectPipeline$produceThenFuse$12.L$2;
                templateImageItem8 = (TemplateImageItem) videoEffectPipeline$produceThenFuse$12.L$1;
                context6 = (Context) videoEffectPipeline$produceThenFuse$12.L$0;
                ResultKt.throwOnFailure(obj);
                bVar = (RenderAnimatedStrokeUseCase.Result) obj;
                if (bVar != null) {
                    throw new TemplateVideoMattingException("stroke sdk failed widgetId=" + templateImageItem8.getWidgetId(), null, 2, null);
                }
                String str14 = str8;
                TemplateImageItem templateImageItemB = c.a.b(templateImageItem7, bVar.getStrokeMaskVideoPath(), bVar.getStrokeCoverImagePath(), bVar.getStrokeBlackSourceVideoPath());
                str4 = str9;
                context5 = context6;
                strokeParams3 = strokeParams5;
                nshVar2 = nshVar4;
                templateImageItem2 = templateImageItem8;
                templateImageItem6 = templateImageItemB;
                str7 = str14;
                s98 mode = produceThenFuse3.getMode();
                String strI = e3n.i(templateImageItem6);
                String strK = e3n.k(templateImageItem6);
                nsh nshVar5 = nshVar2;
                d dVar5 = dVar2;
                Function1<? super Integer, Unit> function15 = new Function1() { // from class: com.oplus.aiunit.vision.eho
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return VideoEffectPipeline.o(function13, ((Integer) obj2).intValue());
                    }
                };
                videoEffectPipeline$produceThenFuse$12.L$0 = SpillingKt.nullOutSpilledVariable(context5);
                videoEffectPipeline$produceThenFuse$12.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
                videoEffectPipeline$produceThenFuse$12.L$2 = SpillingKt.nullOutSpilledVariable(produceThenFuse3);
                videoEffectPipeline$produceThenFuse$12.L$3 = SpillingKt.nullOutSpilledVariable(nshVar5);
                videoEffectPipeline$produceThenFuse$12.L$4 = SpillingKt.nullOutSpilledVariable(dVar5);
                videoEffectPipeline$produceThenFuse$12.L$5 = SpillingKt.nullOutSpilledVariable(strokeParams3);
                videoEffectPipeline$produceThenFuse$12.L$6 = SpillingKt.nullOutSpilledVariable(function13);
                videoEffectPipeline$produceThenFuse$12.L$7 = SpillingKt.nullOutSpilledVariable(templateImageItem6);
                videoEffectPipeline$produceThenFuse$12.L$8 = SpillingKt.nullOutSpilledVariable(str4);
                videoEffectPipeline$produceThenFuse$12.L$9 = SpillingKt.nullOutSpilledVariable(str7);
                videoEffectPipeline$produceThenFuse$12.L$10 = null;
                videoEffectPipeline$produceThenFuse$12.label = 4;
                Object objI = videoEffectPipeline.i(context5, templateImageItem6, mode, strI, strK, dVar5, function15, videoEffectPipeline$produceThenFuse$12);
                return objI != coroutine_suspended ? coroutine_suspended : objI;
            }
            String str15 = (String) videoEffectPipeline$produceThenFuse$12.L$9;
            str5 = (String) videoEffectPipeline$produceThenFuse$12.L$8;
            templateImageItem5 = (TemplateImageItem) videoEffectPipeline$produceThenFuse$12.L$7;
            function14 = (Function1) videoEffectPipeline$produceThenFuse$12.L$6;
            strokeParams4 = (StrokeParams) videoEffectPipeline$produceThenFuse$12.L$5;
            dVar3 = (d) videoEffectPipeline$produceThenFuse$12.L$4;
            nshVar3 = (nsh) videoEffectPipeline$produceThenFuse$12.L$3;
            produceThenFuse4 = (a.ProduceThenFuse) videoEffectPipeline$produceThenFuse$12.L$2;
            templateImageItem4 = (TemplateImageItem) videoEffectPipeline$produceThenFuse$12.L$1;
            context4 = (Context) videoEffectPipeline$produceThenFuse$12.L$0;
            ResultKt.throwOnFailure(obj);
            str6 = str15;
            strE = dVar3.E();
            if (strE != null) {
                throw new TemplateVideoMattingException("matting mask missing key=" + str6, null, 2, null);
            }
            TemplateImageItem templateImageItemCopy$default = TemplateImageItem.copy$default(e3n.p(templateImageItem5, strE), null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, str6, false, false, null, null, null, null, null, null, -1, -33554433, 3, null);
            String str16 = str5;
            templateImageItem3 = templateImageItemCopy$default;
            str3 = str6;
            str4 = str16;
            context3 = context4;
            strokeParams3 = strokeParams4;
            dVar2 = dVar3;
            nshVar2 = nshVar3;
            produceThenFuse3 = produceThenFuse4;
            templateImageItem2 = templateImageItem4;
            function13 = function14;
            VideoGalleryStrokeDataSource videoGalleryStrokeDataSource2 = null;
            Object[] objArr2 = 0;
            if (!produceThenFuse3.getNeedStrokeSdk()) {
                if (nshVar2 == null) {
                    throw new TemplateVideoMattingException("stroke sdk missing fileStore widgetId=" + templateImageItem2.getWidgetId(), null, 2, null);
                }
                RenderAnimatedStrokeUseCase renderAnimatedStrokeUseCase = new RenderAnimatedStrokeUseCase(videoGalleryStrokeDataSource2, 1, objArr2 == true ? 1 : 0);
                StrokeParams strokeParamsCopy$default = StrokeParams.copy$default(strokeParams3, true, false, 0, 0.0f, 0.0f, 0, 0, 126, null);
                videoEffectPipeline$produceThenFuse$12.L$0 = context3;
                videoEffectPipeline$produceThenFuse$12.L$1 = templateImageItem2;
                videoEffectPipeline$produceThenFuse$12.L$2 = produceThenFuse3;
                videoEffectPipeline$produceThenFuse$12.L$3 = SpillingKt.nullOutSpilledVariable(nshVar2);
                videoEffectPipeline$produceThenFuse$12.L$4 = dVar2;
                videoEffectPipeline$produceThenFuse$12.L$5 = SpillingKt.nullOutSpilledVariable(strokeParams3);
                videoEffectPipeline$produceThenFuse$12.L$6 = function13;
                videoEffectPipeline$produceThenFuse$12.L$7 = templateImageItem3;
                videoEffectPipeline$produceThenFuse$12.L$8 = SpillingKt.nullOutSpilledVariable(str4);
                videoEffectPipeline$produceThenFuse$12.L$9 = SpillingKt.nullOutSpilledVariable(str3);
                videoEffectPipeline$produceThenFuse$12.L$10 = SpillingKt.nullOutSpilledVariable(nshVar2);
                videoEffectPipeline$produceThenFuse$12.label = 3;
                String str17 = str3;
                TemplateImageItem templateImageItem12 = templateImageItem3;
                Context context8 = context3;
                Object objE2 = renderAnimatedStrokeUseCase.e(context8, templateImageItem12, strokeParamsCopy$default, nshVar2, str17, dVar2, videoEffectPipeline$produceThenFuse$12);
                context6 = context8;
                templateImageItem7 = templateImageItem12;
                if (objE2 != coroutine_suspended) {
                    String str18 = str4;
                    obj = objE2;
                    str8 = str17;
                    str9 = str18;
                    templateImageItem8 = templateImageItem2;
                    strokeParams5 = strokeParams3;
                    nshVar4 = nshVar2;
                    bVar = (RenderAnimatedStrokeUseCase.Result) obj;
                    if (bVar != null) {
                    }
                }
            }
            templateImageItem6 = templateImageItem3;
            context5 = context3;
            str7 = str3;
            s98 mode2 = produceThenFuse3.getMode();
            String strI2 = e3n.i(templateImageItem6);
            String strK2 = e3n.k(templateImageItem6);
            nsh nshVar52 = nshVar2;
            d dVar52 = dVar2;
            Function1<? super Integer, Unit> function152 = new Function1() { // from class: com.oplus.aiunit.vision.eho
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return VideoEffectPipeline.o(function13, ((Integer) obj2).intValue());
                }
            };
            videoEffectPipeline$produceThenFuse$12.L$0 = SpillingKt.nullOutSpilledVariable(context5);
            videoEffectPipeline$produceThenFuse$12.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
            videoEffectPipeline$produceThenFuse$12.L$2 = SpillingKt.nullOutSpilledVariable(produceThenFuse3);
            videoEffectPipeline$produceThenFuse$12.L$3 = SpillingKt.nullOutSpilledVariable(nshVar52);
            videoEffectPipeline$produceThenFuse$12.L$4 = SpillingKt.nullOutSpilledVariable(dVar52);
            videoEffectPipeline$produceThenFuse$12.L$5 = SpillingKt.nullOutSpilledVariable(strokeParams3);
            videoEffectPipeline$produceThenFuse$12.L$6 = SpillingKt.nullOutSpilledVariable(function13);
            videoEffectPipeline$produceThenFuse$12.L$7 = SpillingKt.nullOutSpilledVariable(templateImageItem6);
            videoEffectPipeline$produceThenFuse$12.L$8 = SpillingKt.nullOutSpilledVariable(str4);
            videoEffectPipeline$produceThenFuse$12.L$9 = SpillingKt.nullOutSpilledVariable(str7);
            videoEffectPipeline$produceThenFuse$12.L$10 = null;
            videoEffectPipeline$produceThenFuse$12.label = 4;
            Object objI2 = videoEffectPipeline.i(context5, templateImageItem6, mode2, strI2, strK2, dVar52, function152, videoEffectPipeline$produceThenFuse$12);
            if (objI2 != coroutine_suspended) {
            }
        }
        String str19 = (String) obj;
        if (str19 == null) {
            throw new TemplateVideoMattingException("missing videoKey widgetId=" + templateImageItem2.getWidgetId(), null, 2, null);
        }
        sourceUri = str;
        str2 = str19;
        if (!produceThenFuse2.getNeedVideoMatting()) {
        }
    }
}
