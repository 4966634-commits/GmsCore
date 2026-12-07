package com.heytap.health.watchface.business.creation.category.template.engine.apply;

import android.content.Context;
import android.net.Uri;
import androidx.media3.common.C;
import com.heytap.health.video.api.VideoExporter;
import com.heytap.health.video.model.ExportImageFormat;
import com.oplus.aiunit.vision.ExportEncodingSpec;
import com.oplus.aiunit.vision.ExportFramesResult;
import com.oplus.aiunit.vision.ExportResolution;
import com.oplus.aiunit.vision.ExportTimeRange;
import com.oplus.aiunit.vision.PlayerPresentationShapeSpec;
import com.oplus.aiunit.vision.TextureWindowState;
import com.oplus.aiunit.vision.eb7;
import com.oplus.aiunit.vision.hho;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.ib7;
import com.oplus.aiunit.vision.jho;
import com.oplus.aiunit.vision.sa7;
import java.io.File;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Ljava/io/File;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateStandaloneVideoPackExporter$exportBgFramesFromVideo$2", f = "TemplateStandaloneVideoPackExporter.kt", i = {0, 0, 0, 0}, l = {72}, m = "invokeSuspend", n = {"exportW", "exportH", "fallbackMs", "durationMs"}, s = {"I$0", "I$1", "J$0", "J$1"})
/* loaded from: classes2.dex */
public final class TemplateStandaloneVideoPackExporter$exportBgFramesFromVideo$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super File>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ int $height;
    final /* synthetic */ File $outputVideoRoot;
    final /* synthetic */ File $videoFile;
    final /* synthetic */ int $width;
    int I$0;
    int I$1;
    long J$0;
    long J$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateStandaloneVideoPackExporter$exportBgFramesFromVideo$2(File file, File file2, int i, int i2, Context context, Continuation<? super TemplateStandaloneVideoPackExporter$exportBgFramesFromVideo$2> continuation) {
        super(2, continuation);
        this.$videoFile = file;
        this.$outputVideoRoot = file2;
        this.$width = i;
        this.$height = i2;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateStandaloneVideoPackExporter$exportBgFramesFromVideo$2(this.$videoFile, this.$outputVideoRoot, this.$width, this.$height, this.$context, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objA;
        ExportFramesResult value;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (!this.$videoFile.isFile() || !this.$videoFile.exists() || this.$videoFile.length() <= 0) {
                throw new IllegalStateException("standalone sequence: video missing " + this.$videoFile.getAbsolutePath());
            }
            if (this.$outputVideoRoot.exists()) {
                FilesKt.deleteRecursively(this.$outputVideoRoot);
            }
            if (!this.$outputVideoRoot.mkdirs() && !this.$outputVideoRoot.isDirectory()) {
                throw new IllegalStateException("standalone sequence: cannot create videoDir=" + this.$outputVideoRoot.getAbsolutePath());
            }
            int iCoerceAtLeast = RangesKt.coerceAtLeast(this.$width, 1);
            int iCoerceAtLeast2 = RangesKt.coerceAtLeast(this.$height, 1);
            hho hhoVar = hho.a;
            String absolutePath = this.$videoFile.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            long jCoerceIn = RangesKt.coerceIn(hhoVar.b(absolutePath, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS, 28), 1L, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
            hnp.d("TemplateStandaloneVideoPackExporter", "exportBgFrames start video=" + this.$videoFile.getAbsolutePath() + " size=" + iCoerceAtLeast + "x" + iCoerceAtLeast2 + " durationMs=" + jCoerceIn + " fps=28 out=" + this.$outputVideoRoot.getAbsolutePath());
            VideoExporter videoExporterA = jho.a.a(this.$context);
            eb7.a.b.Sequence sequence = new eb7.a.b.Sequence(Uri.fromFile(this.$videoFile), new TextureWindowState(0.0f, 0.0f, 0.0f, 0.0f, 15, null), new PlayerPresentationShapeSpec(null, 0.0f, 3, null), iCoerceAtLeast, iCoerceAtLeast2, new ExportTimeRange(0L, Boxing.boxLong(jCoerceIn), 28), new ExportResolution(Boxing.boxInt(iCoerceAtLeast), Boxing.boxInt(iCoerceAtLeast2)), null, null, null, false, null, null, false, false, null, false, false, false, null, false, 0.0f, 0.0f, false, true, new sa7.a.Sequence(this.$outputVideoRoot, null, null, "frame_%06d", 6, null), new ExportEncodingSpec(ExportImageFormat.PNG, 524288, null, 4, null), false, false, null, 955907968, null);
            this.I$0 = iCoerceAtLeast;
            this.I$1 = iCoerceAtLeast2;
            this.J$0 = C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS;
            this.J$1 = jCoerceIn;
            this.label = 1;
            objA = VideoExporter.a(videoExporterA, sequence, null, this, 2, null);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objA = obj;
        }
        ib7.DepthSequence depthSequence = (ib7.DepthSequence) objA;
        ib7.DepthSequence depthSequence2 = depthSequence != null ? depthSequence : null;
        if (depthSequence2 == null || (value = depthSequence2.getValue()) == null) {
            throw new IllegalStateException("standalone sequence: unexpected result type " + Reflection.getOrCreateKotlinClass(depthSequence.getClass()).getSimpleName());
        }
        File bgDir = value.getBgDir();
        TemplateStandaloneVideoPackExporter templateStandaloneVideoPackExporter = TemplateStandaloneVideoPackExporter.a;
        int size = templateStandaloneVideoPackExporter.c(bgDir).size();
        if (bgDir.isDirectory() && size > 0) {
            hnp.d("TemplateStandaloneVideoPackExporter", "exportBgFrames done framesDir=" + bgDir.getAbsolutePath() + " frameCount=" + size);
            return bgDir;
        }
        File portraitDir = value.getPortraitDir();
        int size2 = templateStandaloneVideoPackExporter.c(portraitDir).size();
        if (size2 <= 0) {
            throw new IllegalStateException("standalone sequence: empty framesDir=" + bgDir.getAbsolutePath());
        }
        hnp.d("TemplateStandaloneVideoPackExporter", "exportBgFrames using portrait as bg frames=" + portraitDir.getAbsolutePath() + " count=" + size2);
        return portraitDir;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super File> continuation) {
        return ((TemplateStandaloneVideoPackExporter$exportBgFramesFromVideo$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
