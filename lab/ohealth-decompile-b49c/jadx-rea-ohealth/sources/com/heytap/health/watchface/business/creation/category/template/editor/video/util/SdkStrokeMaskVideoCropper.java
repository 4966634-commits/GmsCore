package com.heytap.health.watchface.business.creation.category.template.editor.video.util;

import android.content.Context;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.heytap.health.video.api.VideoExporter;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.ExportCropSpec;
import com.oplus.aiunit.vision.ExportResolution;
import com.oplus.aiunit.vision.ExportTimeRange;
import com.oplus.aiunit.vision.gb7;
import com.oplus.aiunit.vision.jho;
import com.oplus.aiunit.vision.sa7;
import com.oplus.aiunit.vision.yr6;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J@\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010JP\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u00172\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/video/util/SdkStrokeMaskVideoCropper;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "maskUri", "Ljava/io/File;", "outputFile", "", "sourceWidth", "sourceHeight", "fps", "", "b", "(Landroid/content/Context;Ljava/lang/String;Ljava/io/File;IIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/net/Uri;", "sdkWidth", "sdkHeight", "c", "(Landroid/content/Context;Landroid/net/Uri;Ljava/io/File;IIIIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uri", "Lkotlin/Pair;", "d", "(Landroid/content/Context;Landroid/net/Uri;)Lkotlin/Pair;", "dest", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Landroid/net/Uri;Ljava/io/File;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSdkStrokeMaskVideoCropper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SdkStrokeMaskVideoCropper.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/video/util/SdkStrokeMaskVideoCropper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,140:1\n1#2:141\n*E\n"})
/* loaded from: classes2.dex */
public final class SdkStrokeMaskVideoCropper {

    @NotNull
    public static final SdkStrokeMaskVideoCropper a = new SdkStrokeMaskVideoCropper();

    public final void a(Context context, Uri uri, File dest) throws FileNotFoundException {
        InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
        if (inputStreamOpenInputStream == null) {
            throw new IllegalStateException(("cannot open gallery mask uri=" + uri).toString());
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(dest);
            try {
                ByteStreamsKt.copyTo$default(inputStreamOpenInputStream, fileOutputStream, 0, 2, null);
                CloseableKt.closeFinally(fileOutputStream, null);
                CloseableKt.closeFinally(inputStreamOpenInputStream, null);
            } finally {
            }
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(@NotNull Context context, @NotNull String str, @NotNull File file, int i, int i2, int i3, @NotNull Continuation<? super Unit> continuation) throws FileNotFoundException {
        SdkStrokeMaskVideoCropper$cropToSourceSize$1 sdkStrokeMaskVideoCropper$cropToSourceSize$1;
        File file2;
        if (continuation instanceof SdkStrokeMaskVideoCropper$cropToSourceSize$1) {
            sdkStrokeMaskVideoCropper$cropToSourceSize$1 = (SdkStrokeMaskVideoCropper$cropToSourceSize$1) continuation;
            int i4 = sdkStrokeMaskVideoCropper$cropToSourceSize$1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                sdkStrokeMaskVideoCropper$cropToSourceSize$1.label = i4 - Integer.MIN_VALUE;
            } else {
                sdkStrokeMaskVideoCropper$cropToSourceSize$1 = new SdkStrokeMaskVideoCropper$cropToSourceSize$1(this, continuation);
            }
        }
        SdkStrokeMaskVideoCropper$cropToSourceSize$1 sdkStrokeMaskVideoCropper$cropToSourceSize$12 = sdkStrokeMaskVideoCropper$cropToSourceSize$1;
        Object obj = sdkStrokeMaskVideoCropper$cropToSourceSize$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = sdkStrokeMaskVideoCropper$cropToSourceSize$12.label;
        if (i5 == 0) {
            ResultKt.throwOnFailure(obj);
            if (i <= 0 || i2 <= 0) {
                throw new IllegalArgumentException(("invalid source size " + i + "x" + i2).toString());
            }
            Uri uri = Uri.parse(str);
            Intrinsics.checkNotNull(uri);
            Pair<Integer, Integer> pairD = d(context, uri);
            int iIntValue = pairD.component1().intValue();
            int iIntValue2 = pairD.component2().intValue();
            int i6 = iIntValue - i;
            int i7 = iIntValue2 - i2;
            yr6.a.d("SdkStrokeMaskCropper", "cropToSourceSize sdk=" + iIntValue + "x" + iIntValue2 + " source=" + i + "x" + i2 + " diff=(" + i6 + Consistents.CONTACT_DOS + i7 + ")");
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                Boxing.boxBoolean(parentFile.mkdirs());
            }
            if (i6 < 0 || i7 < 0) {
                throw new IllegalStateException(("sdk mask smaller than source sdk=" + iIntValue + "x" + iIntValue2 + " source=" + i + "x" + i2).toString());
            }
            if (i6 == 0 && i7 == 0) {
                a(context, uri, file);
                file2 = file;
            } else {
                sdkStrokeMaskVideoCropper$cropToSourceSize$12.L$0 = SpillingKt.nullOutSpilledVariable(context);
                sdkStrokeMaskVideoCropper$cropToSourceSize$12.L$1 = SpillingKt.nullOutSpilledVariable(str);
                sdkStrokeMaskVideoCropper$cropToSourceSize$12.L$2 = file;
                sdkStrokeMaskVideoCropper$cropToSourceSize$12.L$3 = SpillingKt.nullOutSpilledVariable(uri);
                sdkStrokeMaskVideoCropper$cropToSourceSize$12.I$0 = i;
                sdkStrokeMaskVideoCropper$cropToSourceSize$12.I$1 = i2;
                sdkStrokeMaskVideoCropper$cropToSourceSize$12.I$2 = i3;
                sdkStrokeMaskVideoCropper$cropToSourceSize$12.I$3 = iIntValue;
                sdkStrokeMaskVideoCropper$cropToSourceSize$12.I$4 = iIntValue2;
                sdkStrokeMaskVideoCropper$cropToSourceSize$12.I$5 = i6;
                sdkStrokeMaskVideoCropper$cropToSourceSize$12.I$6 = i7;
                sdkStrokeMaskVideoCropper$cropToSourceSize$12.label = 1;
                if (c(context, uri, file, i, i2, iIntValue, iIntValue2, i3, sdkStrokeMaskVideoCropper$cropToSourceSize$12) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                file2 = file;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            file2 = (File) sdkStrokeMaskVideoCropper$cropToSourceSize$12.L$2;
            ResultKt.throwOnFailure(obj);
        }
        if (file2.isFile() && file2.length() > 0) {
            return Unit.INSTANCE;
        }
        throw new IllegalStateException(("stroke mask output empty dest=" + file2.getAbsolutePath()).toString());
    }

    public final Object c(Context context, Uri uri, File file, int i, int i2, int i3, int i4, int i5, Continuation<? super Unit> continuation) {
        File parentFile = file.getParentFile();
        if (parentFile == null) {
            throw new IllegalStateException("stroke mask output has no parent dir");
        }
        if (file.exists() && !file.delete()) {
            yr6.a.f("SdkStrokeMaskCropper", "failed to delete existing export file: " + file.getAbsolutePath());
        }
        ExportCropSpec exportCropSpec = new ExportCropSpec(i / i3, i2 / i4, 0.0f, 0.0f);
        VideoExporter videoExporterA = jho.a.a(context);
        ExportTimeRange exportTimeRange = new ExportTimeRange(0L, null, RangesKt.coerceAtLeast(i5, 1));
        ExportResolution exportResolution = new ExportResolution(Boxing.boxInt(i), Boxing.boxInt(i2));
        String name = file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        Object objA = VideoExporter.a(videoExporterA, new gb7.Video(uri, exportCropSpec, null, exportTimeRange, exportResolution, new sa7.b.Video(parentFile, name), 0, 0, FitnessProto$FitnessCmdId.CMD_MCU_BUTTON_TO_PAUSE_OR_RESUME_VALUE, null), null, continuation, 2, null);
        return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Unit.INSTANCE;
    }

    public final Pair<Integer, Integer> d(Context context, Uri uri) {
        Integer intOrNull;
        Integer intOrNull2;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            mediaMetadataRetriever.setDataSource(context.getApplicationContext(), uri);
            String strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
            if (strExtractMetadata == null || (intOrNull = StringsKt.toIntOrNull(strExtractMetadata)) == null) {
                throw new IllegalStateException(("cannot read sdk mask width uri=" + uri).toString());
            }
            int iCoerceAtLeast = RangesKt.coerceAtLeast(intOrNull.intValue(), 1);
            String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
            if (strExtractMetadata2 != null && (intOrNull2 = StringsKt.toIntOrNull(strExtractMetadata2)) != null) {
                Pair<Integer, Integer> pair = TuplesKt.to(Integer.valueOf(iCoerceAtLeast), Integer.valueOf(RangesKt.coerceAtLeast(intOrNull2.intValue(), 1)));
                try {
                    return pair;
                } catch (Throwable th) {
                    return pair;
                }
            }
            throw new IllegalStateException(("cannot read sdk mask height uri=" + uri).toString());
        } finally {
            try {
                Result.Companion companion = Result.INSTANCE;
                mediaMetadataRetriever.release();
                Result.m4889constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m4889constructorimpl(ResultKt.createFailure(th2));
            }
        }
    }
}
