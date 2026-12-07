package com.heytap.health.video.internal.export;

import android.media.MediaCodec;
import android.media.MediaExtractor;
import com.oplus.aiunit.vision.tho;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.video.internal.export.ExportFrameDecoder$warmupDiscardFrames$2", f = "ExportFrameDecoder.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {248}, m = "invokeSuspend", n = {"info", "inputEos", "outputEos", "discarded", "idleRounds", "progressed", "outputIndex", "isEos", "needsRender"}, s = {"L$0", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6", "I$7"})
/* loaded from: classes10.dex */
final class ExportFrameDecoder$warmupDiscardFrames$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Integer>, Object> {
    final /* synthetic */ MediaCodec $codec;
    final /* synthetic */ int $discardCount;
    final /* synthetic */ MediaExtractor $extractor;
    final /* synthetic */ String $logTag;
    final /* synthetic */ Function1<Continuation<? super Boolean>, Object> $onConsumeSurface;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    int I$5;
    int I$6;
    int I$7;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ExportFrameDecoder$warmupDiscardFrames$2(int i, MediaCodec mediaCodec, MediaExtractor mediaExtractor, Function1<? super Continuation<? super Boolean>, ? extends Object> function1, String str, Continuation<? super ExportFrameDecoder$warmupDiscardFrames$2> continuation) {
        super(2, continuation);
        this.$discardCount = i;
        this.$codec = mediaCodec;
        this.$extractor = mediaExtractor;
        this.$onConsumeSurface = function1;
        this.$logTag = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ExportFrameDecoder$warmupDiscardFrames$2(this.$discardCount, this.$codec, this.$extractor, this.$onConsumeSurface, this.$logTag, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f4  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0097 -> B:51:0x00e1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00ca -> B:44:0x00cd). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x00d8 -> B:48:0x00dd). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws MediaCodec.CryptoException {
        MediaCodec.BufferInfo bufferInfo;
        int i;
        int i2;
        int i3;
        int i4;
        int iDequeueInputBuffer;
        ByteBuffer inputBuffer;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = this.label;
        if (i5 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$discardCount <= 0) {
                return Boxing.boxInt(0);
            }
            bufferInfo = new MediaCodec.BufferInfo();
            i = 0;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            if (i4 == 0) {
            }
            if (i4 != 0) {
            }
            tho.a(this.$logTag, "warmup discard: discarded=" + i3 + " target=" + this.$discardCount + " outputEos=" + (i4 != 0));
            return Boxing.boxInt(i3);
        }
        if (i5 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        int i6 = this.I$6;
        i2 = this.I$3;
        i3 = this.I$2;
        i4 = this.I$1;
        int i7 = this.I$0;
        bufferInfo = (MediaCodec.BufferInfo) this.L$0;
        ResultKt.throwOnFailure(obj);
        int i8 = i6;
        Object objInvoke = obj;
        if (((Boolean) objInvoke).booleanValue()) {
            i3++;
        }
        if (i8 != 0) {
            i4 = 1;
        }
        int i9 = 1;
        if (i9 != 0) {
            Boxing.boxInt(i2);
            i2++;
        } else {
            i2 = 0;
        }
        i = i7;
        if (i4 == 0 || i3 >= this.$discardCount || i2 >= 64) {
            tho.a(this.$logTag, "warmup discard: discarded=" + i3 + " target=" + this.$discardCount + " outputEos=" + (i4 != 0));
            return Boxing.boxInt(i3);
        }
        if (i != 0 || (iDequeueInputBuffer = this.$codec.dequeueInputBuffer(10000L)) < 0 || (inputBuffer = this.$codec.getInputBuffer(iDequeueInputBuffer)) == null) {
            i7 = i;
            i9 = 0;
        } else {
            int sampleData = this.$extractor.readSampleData(inputBuffer, 0);
            if (sampleData < 0) {
                this.$codec.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 4);
                i = 1;
            } else {
                this.$codec.queueInputBuffer(iDequeueInputBuffer, 0, sampleData, this.$extractor.getSampleTime(), 0);
                Boxing.boxBoolean(this.$extractor.advance());
            }
            i7 = i;
            i9 = 1;
        }
        int iDequeueOutputBuffer = this.$codec.dequeueOutputBuffer(bufferInfo, 10000L);
        if (iDequeueOutputBuffer >= 0) {
            i8 = (bufferInfo.flags & 4) != 0 ? 1 : 0;
            int i10 = bufferInfo.size > 0 ? 1 : 0;
            if (i10 != 0) {
                this.$codec.releaseOutputBuffer(iDequeueOutputBuffer, true);
                Function1<Continuation<? super Boolean>, Object> function1 = this.$onConsumeSurface;
                this.L$0 = bufferInfo;
                this.I$0 = i7;
                this.I$1 = i4;
                this.I$2 = i3;
                this.I$3 = i2;
                this.I$4 = i9;
                this.I$5 = iDequeueOutputBuffer;
                this.I$6 = i8;
                this.I$7 = i10;
                this.label = 1;
                objInvoke = function1.invoke(this);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (((Boolean) objInvoke).booleanValue()) {
                }
                if (i8 != 0) {
                }
                int i92 = 1;
            } else {
                this.$codec.releaseOutputBuffer(iDequeueOutputBuffer, false);
                if (i8 != 0) {
                }
                int i922 = 1;
            }
        }
        if (i922 != 0) {
        }
        i = i7;
        if (i4 == 0) {
        }
        if (i4 != 0) {
        }
        tho.a(this.$logTag, "warmup discard: discarded=" + i3 + " target=" + this.$discardCount + " outputEos=" + (i4 != 0));
        return Boxing.boxInt(i3);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Integer> continuation) {
        return ((ExportFrameDecoder$warmupDiscardFrames$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
