package com.heytap.health.video.internal.export;

import android.net.Uri;
import com.oplus.aiunit.vision.DualMaskPackExportResult;
import com.oplus.aiunit.vision.bm6;
import com.oplus.aiunit.vision.s98;
import java.io.File;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/oplus/aiunit/vision/yl6;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/oplus/aiunit/vision/yl6;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.video.internal.export.DualMaskPackExportEngine$exportFusion$3", f = "DualMaskPackExportEngine.kt", i = {}, l = {77, 93, 111, 127}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nDualMaskPackExportEngine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DualMaskPackExportEngine.kt\ncom/heytap/health/video/internal/export/DualMaskPackExportEngine$exportFusion$3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,725:1\n1#2:726\n*E\n"})
/* loaded from: classes10.dex */
public final class DualMaskPackExportEngine$exportFusion$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DualMaskPackExportResult>, Object> {
    final /* synthetic */ Uri $dualChannelMaskUri;
    final /* synthetic */ Uri $mattingMaskUri;
    final /* synthetic */ s98 $mode;
    final /* synthetic */ Function2<Integer, Continuation<? super Unit>, Object> $onProgress;
    final /* synthetic */ Uri $outlineMaskUri;
    final /* synthetic */ File $outputFile;
    final /* synthetic */ bm6 $previewGlHost;
    final /* synthetic */ Uri $sourceUri;
    final /* synthetic */ int $targetFps;
    int label;
    final /* synthetic */ DualMaskPackExportEngine this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DualMaskPackExportEngine$exportFusion$3(s98 s98Var, Uri uri, DualMaskPackExportEngine dualMaskPackExportEngine, Uri uri2, File file, int i, Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, bm6 bm6Var, Uri uri3, Uri uri4, Continuation<? super DualMaskPackExportEngine$exportFusion$3> continuation) {
        super(2, continuation);
        this.$mode = s98Var;
        this.$mattingMaskUri = uri;
        this.this$0 = dualMaskPackExportEngine;
        this.$sourceUri = uri2;
        this.$outputFile = file;
        this.$targetFps = i;
        this.$onProgress = function2;
        this.$outlineMaskUri = uri3;
        this.$dualChannelMaskUri = uri4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DualMaskPackExportEngine$exportFusion$3(this.$mode, this.$mattingMaskUri, this.this$0, this.$sourceUri, this.$outputFile, this.$targetFps, this.$onProgress, null, this.$outlineMaskUri, this.$dualChannelMaskUri, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x005b, code lost:
    
        if (r0 == r13) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x008f, code lost:
    
        if (r0 == r13) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00c7, code lost:
    
        if (r0 == r13) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00fc, code lost:
    
        if (r0 == r13) goto L55;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objE;
        Uri uri;
        Object objE2;
        Object objE3;
        Object objE4;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                objE4 = obj;
                return (DualMaskPackExportResult) objE4;
            }
            if (i == 2) {
                ResultKt.throwOnFailure(obj);
                objE3 = obj;
                return (DualMaskPackExportResult) objE3;
            }
            if (i == 3) {
                ResultKt.throwOnFailure(obj);
                objE2 = obj;
                return (DualMaskPackExportResult) objE2;
            }
            if (i != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objE = obj;
            return (DualMaskPackExportResult) objE;
        }
        ResultKt.throwOnFailure(obj);
        s98 s98Var = this.$mode;
        if (Intrinsics.areEqual(s98Var, s98.c.c)) {
            Uri uri2 = this.$mattingMaskUri;
            if (uri2 == null) {
                throw new IllegalArgumentException("DEPTH_ONLY 需要 mattingMaskUri");
            }
            DualMaskPackExportEngine dualMaskPackExportEngine = this.this$0;
            Uri uri3 = this.$sourceUri;
            File file = this.$outputFile;
            int i2 = this.$targetFps;
            Function2<Integer, Continuation<? super Unit>, Object> function2 = this.$onProgress;
            this.label = 1;
            objE4 = dualMaskPackExportEngine.e(uri3, file, i2, function2, uri2, null, null, true, false, false, null, this);
        } else if (Intrinsics.areEqual(s98Var, s98.d.c)) {
            Uri uri4 = this.$outlineMaskUri;
            if (uri4 == null) {
                throw new IllegalArgumentException("OUTLINE_ONLY 需要 outlineMaskUri");
            }
            DualMaskPackExportEngine dualMaskPackExportEngine2 = this.this$0;
            Uri uri5 = this.$sourceUri;
            File file2 = this.$outputFile;
            int i3 = this.$targetFps;
            Function2<Integer, Continuation<? super Unit>, Object> function22 = this.$onProgress;
            this.label = 2;
            objE3 = dualMaskPackExportEngine2.e(uri5, file2, i3, function22, null, uri4, null, false, true, false, null, this);
        } else if (Intrinsics.areEqual(s98Var, s98.b.c)) {
            Uri uri6 = this.$mattingMaskUri;
            if (uri6 == null || (uri = this.$outlineMaskUri) == null) {
                throw new IllegalArgumentException("DEPTH_AND_OUTLINE 需要 mattingMaskUri 与 outlineMaskUri");
            }
            DualMaskPackExportEngine dualMaskPackExportEngine3 = this.this$0;
            Uri uri7 = this.$sourceUri;
            File file3 = this.$outputFile;
            int i4 = this.$targetFps;
            Function2<Integer, Continuation<? super Unit>, Object> function23 = this.$onProgress;
            this.label = 3;
            objE2 = dualMaskPackExportEngine3.e(uri7, file3, i4, function23, uri6, uri, null, true, true, false, null, this);
        } else {
            if (!Intrinsics.areEqual(s98Var, s98.e.c)) {
                throw new NoWhenBranchMatchedException();
            }
            Uri uri8 = this.$dualChannelMaskUri;
            if (uri8 == null) {
                throw new IllegalArgumentException("PACK_RG_MASK 需要 dualChannelMaskUri");
            }
            DualMaskPackExportEngine dualMaskPackExportEngine4 = this.this$0;
            Uri uri9 = this.$sourceUri;
            File file4 = this.$outputFile;
            int i5 = this.$targetFps;
            Function2<Integer, Continuation<? super Unit>, Object> function24 = this.$onProgress;
            this.label = 4;
            objE = dualMaskPackExportEngine4.e(uri9, file4, i5, function24, null, null, uri8, false, false, true, null, this);
        }
        return coroutine_suspended;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super DualMaskPackExportResult> continuation) {
        return ((DualMaskPackExportEngine$exportFusion$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
