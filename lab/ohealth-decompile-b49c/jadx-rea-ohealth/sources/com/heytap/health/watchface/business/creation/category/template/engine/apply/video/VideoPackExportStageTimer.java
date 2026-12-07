package com.heytap.health.watchface.business.creation.category.template.engine.apply.video;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.databaseengineservice.db.table.DBAssessmentRecord;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.video.VideoPackExportStageTimer;
import com.oplus.aiunit.vision.hnp;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000 \u00132\u00020\u0001:\u0001\u0018B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ<\u0010\u0013\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000e2\u0006\u0010\u000f\u001a\u00020\u00042\u001c\u0010\u0012\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0010H\u0086H¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u000b2\b\b\u0002\u0010\u0015\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001aR0\u0010\u001f\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\u001bj\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t`\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010!\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010 ¨\u0006\""}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/video/VideoPackExportStageTimer;", "", "", "slotIndex", "", "trace", "<init>", "(ILjava/lang/String;)V", "stage", "", "costMs", "", "d", "(Ljava/lang/String;J)V", ExifInterface.GPS_DIRECTION_TRUE, "name", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "block", "e", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", DBAssessmentRecord.EXTRA, "b", "(Ljava/lang/String;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "Ljava/lang/String;", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "c", "Ljava/util/LinkedHashMap;", "stageMs", "J", "rootT0", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class VideoPackExportStageTimer {
    public static final int f = 8;

    /* renamed from: a, reason: from kotlin metadata */
    public final int slotIndex;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String trace;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final LinkedHashMap<String, Long> stageMs;

    /* renamed from: d, reason: from kotlin metadata */
    public final long rootT0;

    public VideoPackExportStageTimer(int i, @NotNull String trace) {
        Intrinsics.checkNotNullParameter(trace, "trace");
        this.slotIndex = i;
        this.trace = trace;
        this.stageMs = new LinkedHashMap<>();
        this.rootT0 = System.currentTimeMillis();
    }

    public static final CharSequence c(Map.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getKey() + zzfjs.zzaO + it.getValue() + "ms";
    }

    public final void b(@NotNull String extra) {
        String str;
        Intrinsics.checkNotNullParameter(extra, "extra");
        long jCurrentTimeMillis = System.currentTimeMillis() - this.rootT0;
        Set<Map.Entry<String, Long>> setEntrySet = this.stageMs.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        String strJoinToString$default = CollectionsKt.joinToString$default(setEntrySet, " ", null, null, 0, null, new Function1() { // from class: com.oplus.aiunit.vision.xho
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VideoPackExportStageTimer.c((Map.Entry) obj);
            }
        }, 30, null);
        if (StringsKt.isBlank(extra)) {
            str = "";
        } else {
            str = " " + extra;
        }
        hnp.d("VideoPackExportTiming", "videoExportTiming slot=" + this.slotIndex + " trace=" + this.trace + " totalMs=" + jCurrentTimeMillis + " " + strJoinToString$default + str);
    }

    public final void d(@NotNull String stage, long costMs) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        this.stageMs.put(stage, Long.valueOf(costMs));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final <T> Object e(@NotNull String str, @NotNull Function1<? super Continuation<? super T>, ? extends Object> function1, @NotNull Continuation<? super T> continuation) throws Throwable {
        VideoPackExportStageTimer$stageSuspend$1 videoPackExportStageTimer$stageSuspend$1;
        long jCurrentTimeMillis;
        if (continuation instanceof VideoPackExportStageTimer$stageSuspend$1) {
            videoPackExportStageTimer$stageSuspend$1 = (VideoPackExportStageTimer$stageSuspend$1) continuation;
            int i = videoPackExportStageTimer$stageSuspend$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                videoPackExportStageTimer$stageSuspend$1.label = i - Integer.MIN_VALUE;
            } else {
                videoPackExportStageTimer$stageSuspend$1 = new VideoPackExportStageTimer$stageSuspend$1(this, continuation);
            }
        }
        Object objInvoke = videoPackExportStageTimer$stageSuspend$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = videoPackExportStageTimer$stageSuspend$1.label;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j = videoPackExportStageTimer$stageSuspend$1.J$0;
            String str2 = (String) videoPackExportStageTimer$stageSuspend$1.L$0;
            try {
                ResultKt.throwOnFailure(objInvoke);
                jCurrentTimeMillis = j;
                str = str2;
                InlineMarker.finallyStart(1);
                d(str, System.currentTimeMillis() - jCurrentTimeMillis);
                InlineMarker.finallyEnd(1);
                return objInvoke;
            } catch (Throwable th) {
                th = th;
                jCurrentTimeMillis = j;
                str = str2;
                InlineMarker.finallyStart(1);
                d(str, System.currentTimeMillis() - jCurrentTimeMillis);
                InlineMarker.finallyEnd(1);
                throw th;
            }
        }
        ResultKt.throwOnFailure(objInvoke);
        jCurrentTimeMillis = System.currentTimeMillis();
        try {
            videoPackExportStageTimer$stageSuspend$1.L$0 = str;
            videoPackExportStageTimer$stageSuspend$1.L$1 = SpillingKt.nullOutSpilledVariable(function1);
            videoPackExportStageTimer$stageSuspend$1.I$0 = 0;
            videoPackExportStageTimer$stageSuspend$1.J$0 = jCurrentTimeMillis;
            videoPackExportStageTimer$stageSuspend$1.label = 1;
            objInvoke = function1.invoke(videoPackExportStageTimer$stageSuspend$1);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
            InlineMarker.finallyStart(1);
            d(str, System.currentTimeMillis() - jCurrentTimeMillis);
            InlineMarker.finallyEnd(1);
            return objInvoke;
        } catch (Throwable th2) {
            th = th2;
            InlineMarker.finallyStart(1);
            d(str, System.currentTimeMillis() - jCurrentTimeMillis);
            InlineMarker.finallyEnd(1);
            throw th;
        }
    }
}
