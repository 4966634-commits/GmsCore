package com.heytap.health.watchface.business.creation.category.template.trim;

import android.content.Context;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.oplus.aiunit.vision.ExportResolution;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.t3e;
import com.oplus.aiunit.vision.xgo;
import java.io.File;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JZ\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fH\u0086@¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J1\u0010\u001c\u001a\u0014\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u001b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/trim/VideoLibTrimExporter;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/oplus/aiunit/vision/xgo;", "editor", "Lcom/heytap/health/watchface/business/creation/category/template/trim/VideoEditTrimConfig;", DBTableConstants.BreathRateTable.CONFIG, "", "exportFilePath", "", "trimInMs", "trimOutMs", "Lkotlin/Function1;", "", "", "onProgress", "Lkotlin/Result;", "Ljava/io/File;", "b", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/xgo;Lcom/heytap/health/watchface/business/creation/category/template/trim/VideoEditTrimConfig;Ljava/lang/String;JJLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/hb7;", "d", "(Landroid/content/Context;Lcom/heytap/health/watchface/business/creation/category/template/trim/VideoEditTrimConfig;)Lcom/oplus/aiunit/vision/hb7;", "uriString", "Lkotlin/Triple;", "c", "(Landroid/content/Context;Ljava/lang/String;)Lkotlin/Triple;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVideoLibTrimExporter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoLibTrimExporter.kt\ncom/heytap/health/watchface/business/creation/category/template/trim/VideoLibTrimExporter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,120:1\n1#2:121\n*E\n"})
/* loaded from: classes2.dex */
public final class VideoLibTrimExporter {

    @NotNull
    public static final VideoLibTrimExporter a = new VideoLibTrimExporter();

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(@NotNull Context context, @NotNull xgo xgoVar, @NotNull VideoEditTrimConfig videoEditTrimConfig, @NotNull String str, long j, long j2, @NotNull Function1<? super Integer, Unit> function1, @NotNull Continuation<? super Result<? extends File>> continuation) {
        VideoLibTrimExporter$export$1 videoLibTrimExporter$export$1;
        if (continuation instanceof VideoLibTrimExporter$export$1) {
            videoLibTrimExporter$export$1 = (VideoLibTrimExporter$export$1) continuation;
            int i = videoLibTrimExporter$export$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                videoLibTrimExporter$export$1.label = i - Integer.MIN_VALUE;
            } else {
                videoLibTrimExporter$export$1 = new VideoLibTrimExporter$export$1(this, continuation);
            }
        }
        Object objWithContext = videoLibTrimExporter$export$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = videoLibTrimExporter$export$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher io2 = Dispatchers.getIO();
            VideoLibTrimExporter$export$2 videoLibTrimExporter$export$2 = new VideoLibTrimExporter$export$2(str, context, videoEditTrimConfig, xgoVar, j, j2, function1, null);
            videoLibTrimExporter$export$1.L$0 = SpillingKt.nullOutSpilledVariable(context);
            videoLibTrimExporter$export$1.L$1 = SpillingKt.nullOutSpilledVariable(xgoVar);
            videoLibTrimExporter$export$1.L$2 = SpillingKt.nullOutSpilledVariable(videoEditTrimConfig);
            videoLibTrimExporter$export$1.L$3 = SpillingKt.nullOutSpilledVariable(str);
            videoLibTrimExporter$export$1.L$4 = SpillingKt.nullOutSpilledVariable(function1);
            videoLibTrimExporter$export$1.J$0 = j;
            videoLibTrimExporter$export$1.J$1 = j2;
            videoLibTrimExporter$export$1.label = 1;
            objWithContext = BuildersKt.withContext(io2, videoLibTrimExporter$export$2, videoLibTrimExporter$export$1);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
        }
        return ((Result) objWithContext).getValue();
    }

    public final Triple<Integer, Integer, Integer> c(Context context, String uriString) {
        Triple<Integer, Integer, Integer> triple;
        Integer intOrNull;
        Integer intOrNull2;
        Integer intOrNull3;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                mediaMetadataRetriever.setDataSource(context, Uri.parse(uriString));
                String strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                int iCoerceAtLeast = 1;
                int iCoerceAtLeast2 = (strExtractMetadata == null || (intOrNull3 = StringsKt.toIntOrNull(strExtractMetadata)) == null) ? 1 : RangesKt.coerceAtLeast(intOrNull3.intValue(), 1);
                String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                if (strExtractMetadata2 != null && (intOrNull2 = StringsKt.toIntOrNull(strExtractMetadata2)) != null) {
                    iCoerceAtLeast = RangesKt.coerceAtLeast(intOrNull2.intValue(), 1);
                }
                String strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
                triple = new Triple<>(Integer.valueOf(iCoerceAtLeast2), Integer.valueOf(iCoerceAtLeast), Integer.valueOf((strExtractMetadata3 == null || (intOrNull = StringsKt.toIntOrNull(strExtractMetadata3)) == null) ? 0 : ((intOrNull.intValue() % LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE) + LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE) % LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE));
                Result.Companion companion = Result.INSTANCE;
                mediaMetadataRetriever.release();
                Result.m4889constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
        } catch (Throwable th2) {
            try {
                hnp.g("VideoLibTrimExporter", "probeVideoSize failed: " + th2.getMessage());
                triple = new Triple<>(720, 1280, 0);
                Result.Companion companion3 = Result.INSTANCE;
                mediaMetadataRetriever.release();
                Result.m4889constructorimpl(Unit.INSTANCE);
            } catch (Throwable th3) {
                try {
                    Result.Companion companion4 = Result.INSTANCE;
                    mediaMetadataRetriever.release();
                    Result.m4889constructorimpl(Unit.INSTANCE);
                } catch (Throwable th4) {
                    Result.Companion companion5 = Result.INSTANCE;
                    Result.m4889constructorimpl(ResultKt.createFailure(th4));
                }
                throw th3;
            }
        }
        return triple;
    }

    public final ExportResolution d(Context context, VideoEditTrimConfig config) {
        if (config.getHasExportResolution()) {
            return new ExportResolution(Integer.valueOf(config.getExportWidthPx()), Integer.valueOf(config.getExportHeightPx()));
        }
        if (config.getHasCrop()) {
            return new ExportResolution(Integer.valueOf(config.getCropWidthPx()), Integer.valueOf(config.getCropHeightPx()));
        }
        if (!config.getScaleTo720p() && !config.getPackSourceProfile()) {
            return new ExportResolution(null, null);
        }
        String string = config.getSourceUri().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Triple<Integer, Integer, Integer> tripleC = c(context, string);
        int iIntValue = tripleC.component1().intValue();
        int iIntValue2 = tripleC.component2().intValue();
        int iIntValue3 = tripleC.component3().intValue();
        Pair pair = (iIntValue3 == 90 || iIntValue3 == 270) ? TuplesKt.to(Integer.valueOf(iIntValue2), Integer.valueOf(iIntValue)) : TuplesKt.to(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
        int iIntValue4 = ((Number) pair.component1()).intValue();
        int iIntValue5 = ((Number) pair.component2()).intValue();
        Pair<Integer, Integer> pairB = t3e.a.b(iIntValue4, iIntValue5);
        int iIntValue6 = pairB.component1().intValue();
        int iIntValue7 = pairB.component2().intValue();
        hnp.d("VideoLibTrimExporter", "packSource720p " + iIntValue + "x" + iIntValue2 + " rotation=" + iIntValue3 + " -> logical:" + iIntValue4 + "x" + iIntValue5 + " -> " + iIntValue6 + "x" + iIntValue7);
        return new ExportResolution(Integer.valueOf(iIntValue6), Integer.valueOf(iIntValue7));
    }
}
