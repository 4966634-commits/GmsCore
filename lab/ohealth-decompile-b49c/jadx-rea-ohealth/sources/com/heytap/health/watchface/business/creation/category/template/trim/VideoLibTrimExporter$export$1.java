package com.heytap.health.watchface.business.creation.category.template.trim;

import com.heytap.databaseengineservice.db.table.DBTableConstants;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.trim.VideoLibTrimExporter", f = "VideoLibTrimExporter.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {28}, m = "export-eH_QyT8", n = {"context", "editor", DBTableConstants.BreathRateTable.CONFIG, "exportFilePath", "onProgress", "trimInMs", "trimOutMs"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "J$1"})
/* loaded from: classes2.dex */
public final class VideoLibTrimExporter$export$1 extends ContinuationImpl {
    long J$0;
    long J$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ VideoLibTrimExporter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoLibTrimExporter$export$1(VideoLibTrimExporter videoLibTrimExporter, Continuation<? super VideoLibTrimExporter$export$1> continuation) {
        super(continuation);
        this.this$0 = videoLibTrimExporter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objB = this.this$0.b(null, null, null, null, 0L, 0L, null, this);
        return objB == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objB : Result.m4888boximpl(objB);
    }
}
