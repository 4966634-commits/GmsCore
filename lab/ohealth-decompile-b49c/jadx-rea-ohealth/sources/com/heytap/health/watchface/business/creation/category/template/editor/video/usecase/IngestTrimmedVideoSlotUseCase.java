package com.heytap.health.watchface.business.creation.category.template.editor.video.usecase;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateGuideLine;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateSlotMediaType;
import com.oplus.aiunit.vision.TemplateFrameItem;
import com.oplus.aiunit.vision.qnm;
import com.oplus.aiunit.vision.x3a;
import com.oplus.aiunit.vision.yr6;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u001dB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005Jt\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0086@¢\u0006\u0004\b\u0018\u0010\u0019JB\u0010\u001b\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001a\u001a\u00020\u00172\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0086@¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/IngestTrimmedVideoSlotUseCase;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "widgetId", "trimmedVideoUri", "scopedRoot", "Lcom/oplus/aiunit/vision/qnm;", "template", "Lcom/oplus/aiunit/vision/itm;", "selectedFrame", "", "widthPx", "heightPx", "", "supportsVideoDof", "supportsFrameSplit", "coverUri", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateSlotMediaType;", "mediaType", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "c", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/oplus/aiunit/vision/qnm;Lcom/oplus/aiunit/vision/itm;IIZZLjava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateSlotMediaType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "draft", "e", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/String;Ljava/lang/String;Lcom/oplus/aiunit/vision/qnm;Lcom/oplus/aiunit/vision/itm;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/content/Context;", "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoCoverAssetPrepareUseCase;", "b", "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoCoverAssetPrepareUseCase;", "coverPrepare", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class IngestTrimmedVideoSlotUseCase {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int d = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final VideoCoverAssetPrepareUseCase coverPrepare;

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\n\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ]\u0010\u0017\u001a\u0004\u0018\u00010\u00052\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\t2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/IngestTrimmedVideoSlotUseCase$a;", "", "<init>", "()V", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "items", "", "videoUri", "", "b", "(Ljava/util/List;Ljava/lang/String;)Z", "widgetId", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateSlotMediaType;", "mediaType", "Lcom/oplus/aiunit/vision/itm;", TypedValues.AttributesType.S_FRAME, "", "widthPx", "heightPx", "supportsVideoDof", "supportsFrameSplit", "cover", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateSlotMediaType;Lcom/oplus/aiunit/vision/itm;IIZZLjava/lang/String;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "TAG", "Ljava/lang/String;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nIngestTrimmedVideoSlotUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IngestTrimmedVideoSlotUseCase.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/IngestTrimmedVideoSlotUseCase$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,316:1\n1761#2,3:317\n*S KotlinDebug\n*F\n+ 1 IngestTrimmedVideoSlotUseCase.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/IngestTrimmedVideoSlotUseCase$Companion\n*L\n272#1:317,3\n*E\n"})
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.IngestTrimmedVideoSlotUseCase$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final TemplateImageItem a(@NotNull String widgetId, @NotNull String videoUri, @NotNull TemplateSlotMediaType mediaType, @Nullable TemplateFrameItem frame, int widthPx, int heightPx, boolean supportsVideoDof, boolean supportsFrameSplit, @Nullable String cover) {
            Intrinsics.checkNotNullParameter(widgetId, "widgetId");
            Intrinsics.checkNotNullParameter(videoUri, "videoUri");
            Intrinsics.checkNotNullParameter(mediaType, "mediaType");
            if (StringsKt.isBlank(videoUri)) {
                return null;
            }
            String strD = frame != null ? frame.d() : null;
            boolean zE = frame != null ? frame.e() : false;
            Bitmap bitmapC = frame != null ? frame.c() : null;
            String strB = frame != null ? frame.b() : null;
            Bitmap bitmapQ = frame != null ? frame.q() : null;
            String strP = frame != null ? frame.p() : null;
            Bitmap bitmapG = frame != null ? frame.g() : null;
            String strF = frame != null ? frame.f() : null;
            List<TemplateGuideLine> listJ = frame != null ? frame.j() : null;
            if (listJ == null) {
                listJ = CollectionsKt.emptyList();
            }
            return new TemplateImageItem(null, null, null, strB, null, strP, strF, null, null, bitmapC, null, bitmapQ, bitmapG, null, 0, 0, widthPx, heightPx, widgetId, null, null, null, videoUri, cover, false, null, videoUri, true, true, true, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, strD, zE, null, null, 0L, null, mediaType, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, supportsVideoDof, supportsFrameSplit, null, null, null, null, null, listJ, -1019681385, -201395201, 1, null);
        }

        public final boolean b(@NotNull List<TemplateImageItem> items, @NotNull String videoUri) {
            Intrinsics.checkNotNullParameter(items, "items");
            Intrinsics.checkNotNullParameter(videoUri, "videoUri");
            List<TemplateImageItem> list = items;
            if ((list instanceof Collection) && list.isEmpty()) {
                return false;
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((TemplateImageItem) it.next()).getSourceUri(), videoUri)) {
                    return true;
                }
            }
            return false;
        }

        public Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public IngestTrimmedVideoSlotUseCase(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.coverPrepare = new VideoCoverAssetPrepareUseCase(context, null, 2, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.String] */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable qnm qnmVar, @Nullable TemplateFrameItem templateFrameItem, int i, int i2, boolean z, boolean z2, @Nullable String str4, @NotNull TemplateSlotMediaType templateSlotMediaType, @NotNull Continuation<? super TemplateImageItem> continuation) {
        IngestTrimmedVideoSlotUseCase$ingestTrimmed$1 ingestTrimmedVideoSlotUseCase$ingestTrimmed$1;
        String str5;
        boolean z3;
        long j;
        if (continuation instanceof IngestTrimmedVideoSlotUseCase$ingestTrimmed$1) {
            ingestTrimmedVideoSlotUseCase$ingestTrimmed$1 = (IngestTrimmedVideoSlotUseCase$ingestTrimmed$1) continuation;
            int i3 = ingestTrimmedVideoSlotUseCase$ingestTrimmed$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                ingestTrimmedVideoSlotUseCase$ingestTrimmed$1.label = i3 - Integer.MIN_VALUE;
            } else {
                ingestTrimmedVideoSlotUseCase$ingestTrimmed$1 = new IngestTrimmedVideoSlotUseCase$ingestTrimmed$1(this, continuation);
            }
        }
        IngestTrimmedVideoSlotUseCase$ingestTrimmed$1 ingestTrimmedVideoSlotUseCase$ingestTrimmed$12 = ingestTrimmedVideoSlotUseCase$ingestTrimmed$1;
        Object objE = ingestTrimmedVideoSlotUseCase$ingestTrimmed$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String str6 = ingestTrimmedVideoSlotUseCase$ingestTrimmed$12.label;
        try {
            if (str6 == 0) {
                ResultKt.throwOnFailure(objE);
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                String str7 = str;
                str5 = "IngestTrimmedVideo";
                TemplateImageItem templateImageItemA = INSTANCE.a(str7, str2, templateSlotMediaType, templateFrameItem, i, i2, z, z2, str4);
                yr6.a.d(str5, "step buildDraft cost=" + (SystemClock.elapsedRealtime() - jElapsedRealtime2) + "ms widgetId=" + str7 + " ok=" + (templateImageItemA != null));
                if (templateImageItemA == null) {
                    return null;
                }
                x3a.a.b(str7, templateImageItemA);
                ingestTrimmedVideoSlotUseCase$ingestTrimmed$12.L$0 = str7;
                ingestTrimmedVideoSlotUseCase$ingestTrimmed$12.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                ingestTrimmedVideoSlotUseCase$ingestTrimmed$12.L$2 = SpillingKt.nullOutSpilledVariable(str3);
                ingestTrimmedVideoSlotUseCase$ingestTrimmed$12.L$3 = SpillingKt.nullOutSpilledVariable(qnmVar);
                ingestTrimmedVideoSlotUseCase$ingestTrimmed$12.L$4 = SpillingKt.nullOutSpilledVariable(templateFrameItem);
                ingestTrimmedVideoSlotUseCase$ingestTrimmed$12.L$5 = SpillingKt.nullOutSpilledVariable(str4);
                ingestTrimmedVideoSlotUseCase$ingestTrimmed$12.L$6 = SpillingKt.nullOutSpilledVariable(templateSlotMediaType);
                ingestTrimmedVideoSlotUseCase$ingestTrimmed$12.L$7 = SpillingKt.nullOutSpilledVariable(templateImageItemA);
                ingestTrimmedVideoSlotUseCase$ingestTrimmed$12.I$0 = i;
                ingestTrimmedVideoSlotUseCase$ingestTrimmed$12.I$1 = i2;
                ingestTrimmedVideoSlotUseCase$ingestTrimmed$12.Z$0 = z;
                ingestTrimmedVideoSlotUseCase$ingestTrimmed$12.Z$1 = z2;
                ingestTrimmedVideoSlotUseCase$ingestTrimmed$12.J$0 = jElapsedRealtime;
                ingestTrimmedVideoSlotUseCase$ingestTrimmed$12.J$1 = jElapsedRealtime2;
                z3 = true;
                ingestTrimmedVideoSlotUseCase$ingestTrimmed$12.label = 1;
                objE = e(templateImageItemA, str4, str3, qnmVar, templateFrameItem, ingestTrimmedVideoSlotUseCase$ingestTrimmed$12);
                if (objE == coroutine_suspended) {
                    return coroutine_suspended;
                }
                j = jElapsedRealtime;
                str6 = str7;
            } else {
                if (str6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j = ingestTrimmedVideoSlotUseCase$ingestTrimmed$12.J$0;
                String str8 = (String) ingestTrimmedVideoSlotUseCase$ingestTrimmed$12.L$0;
                ResultKt.throwOnFailure(objE);
                str5 = "IngestTrimmedVideo";
                z3 = true;
                str6 = str8;
            }
            TemplateImageItem templateImageItem = (TemplateImageItem) objE;
            yr6 yr6Var = yr6.a;
            long jElapsedRealtime3 = SystemClock.elapsedRealtime() - j;
            if (templateImageItem == null) {
                z3 = false;
            }
            yr6Var.d(str5, "ingestTrimmed total cost=" + jElapsedRealtime3 + "ms widgetId=" + ((String) str6) + " ok=" + z3);
            return templateImageItem;
        } finally {
            x3a.a.c(str6);
        }
    }

    @Nullable
    public final Object e(@NotNull TemplateImageItem templateImageItem, @Nullable String str, @NotNull String str2, @Nullable qnm qnmVar, @Nullable TemplateFrameItem templateFrameItem, @NotNull Continuation<? super TemplateImageItem> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new IngestTrimmedVideoSlotUseCase$invoke$2(templateImageItem, qnmVar, templateFrameItem, str2, str, this, null), continuation);
    }
}
