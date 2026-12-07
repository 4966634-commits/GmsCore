package com.heytap.health.video.internal.export;

import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.net.Uri;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.oplus.aiunit.vision.BlackVideoExportResult;
import com.oplus.aiunit.vision.mb7;
import com.oplus.aiunit.vision.tho;
import java.io.File;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/oplus/aiunit/vision/on1;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/oplus/aiunit/vision/on1;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.video.internal.export.BlackVideoExportEngine$export$3", f = "BlackVideoExportEngine.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {67}, m = "invokeSuspend", n = {"extractor", "format", "samplePtsUs", "t0", "trackIndex", "storedWidth", "storedHeight", "rotationDegrees", "swapAxes", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "frameRate", "durationUs"}, s = {"L$0", "L$1", "L$2", "J$0", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6", "I$7", "J$1"})
@SourceDebugExtension({"SMAP\nBlackVideoExportEngine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BlackVideoExportEngine.kt\ncom/heytap/health/video/internal/export/BlackVideoExportEngine$export$3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,257:1\n1#2:258\n*E\n"})
/* loaded from: classes10.dex */
public final class BlackVideoExportEngine$export$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super BlackVideoExportResult>, Object> {
    final /* synthetic */ Function2<Integer, Continuation<? super Unit>, Object> $onProgress;
    final /* synthetic */ File $outputFile;
    final /* synthetic */ Uri $sourceUri;
    final /* synthetic */ Integer $targetFrameRate;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    int I$5;
    int I$6;
    int I$7;
    long J$0;
    long J$1;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ BlackVideoExportEngine this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BlackVideoExportEngine$export$3(File file, BlackVideoExportEngine blackVideoExportEngine, Uri uri, Integer num, Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super BlackVideoExportEngine$export$3> continuation) {
        super(2, continuation);
        this.$outputFile = file;
        this.this$0 = blackVideoExportEngine;
        this.$sourceUri = uri;
        this.$targetFrameRate = num;
        this.$onProgress = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BlackVideoExportEngine$export$3(this.$outputFile, this.this$0, this.$sourceUri, this.$targetFrameRate, this.$onProgress, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        long jCurrentTimeMillis;
        MediaExtractor mediaExtractor;
        String str;
        int i;
        int i2;
        int i3;
        long[] jArr;
        long j;
        int i4;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = this.label;
        if (i5 != 0) {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = this.J$1;
            i3 = this.I$7;
            i = this.I$6;
            i2 = this.I$5;
            i4 = this.I$3;
            jCurrentTimeMillis = this.J$0;
            jArr = (long[]) this.L$2;
            mediaExtractor = (MediaExtractor) this.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                str = "x";
                if (this.$outputFile.isFile() || this.$outputFile.length() <= 0) {
                    throw new IllegalStateException(("全黑视频无效 path=" + this.$outputFile.getAbsolutePath()).toString());
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                tho.d(this.this$0.tag, "export ok " + i2 + str + i + " rotation=" + i4 + " fps=" + i3 + " frames=" + jArr.length + " durUs=" + j + " path=" + this.$outputFile.getAbsolutePath() + " cost=" + jCurrentTimeMillis2 + "ms");
                BlackVideoExportResult blackVideoExportResult = new BlackVideoExportResult(this.$outputFile, i2, i, i3, jArr.length, j, jCurrentTimeMillis2);
                mediaExtractor.release();
                return blackVideoExportResult;
            } catch (Throwable th) {
                th = th;
                mediaExtractor.release();
                throw th;
            }
        }
        ResultKt.throwOnFailure(obj);
        jCurrentTimeMillis = System.currentTimeMillis();
        File parentFile = this.$outputFile.getParentFile();
        if (parentFile != null) {
            Boxing.boxBoolean(parentFile.mkdirs());
        }
        if (this.$outputFile.exists()) {
            this.$outputFile.delete();
        }
        MediaExtractor mediaExtractor2 = new MediaExtractor();
        try {
            mediaExtractor2.setDataSource(this.this$0.context, this.$sourceUri, (Map<String, String>) null);
            mb7 mb7Var = mb7.a;
            int iB = mb7Var.B(mediaExtractor2);
            boolean z = iB >= 0;
            Uri uri = this.$sourceUri;
            if (!z) {
                throw new IllegalArgumentException(("未找到视频轨道 uri=" + uri).toString());
            }
            MediaFormat trackFormat = mediaExtractor2.getTrackFormat(iB);
            Intrinsics.checkNotNullExpressionValue(trackFormat, "getTrackFormat(...)");
            int integer = trackFormat.getInteger("width");
            int integer2 = trackFormat.getInteger(DBTableConstants.DBFamilyMemberInfoTable.HEIGHT);
            boolean z2 = integer > 0 && integer2 > 0;
            Uri uri2 = this.$sourceUri;
            if (!z2) {
                throw new IllegalArgumentException(("无效视频尺寸 " + integer + "x" + integer2 + " uri=" + uri2).toString());
            }
            int iZ = mb7Var.z(trackFormat);
            int i6 = (iZ == 90 || iZ == 270) ? 1 : 0;
            int i7 = i6 != 0 ? integer2 : integer;
            int i8 = i6 != 0 ? integer : integer2;
            int i9 = i7;
            long[] jArrT = mb7.t(mb7Var, mediaExtractor2, iB, 0L, 0L, 12, null);
            boolean z3 = jArrT.length != 0;
            Uri uri3 = this.$sourceUri;
            if (!z3) {
                throw new IllegalArgumentException(("源视频无 sample uri=" + uri3).toString());
            }
            Integer num = this.$targetFrameRate;
            int iCoerceAtLeast = num != null ? RangesKt.coerceAtLeast(num.intValue(), 1) : this.this$0.j(trackFormat, jArrT);
            str = "x";
            long jG = this.this$0.g(jArrT, iCoerceAtLeast);
            BlackVideoExportEngine blackVideoExportEngine = this.this$0;
            File file = this.$outputFile;
            Function2<Integer, Continuation<? super Unit>, Object> function2 = this.$onProgress;
            this.L$0 = mediaExtractor2;
            this.L$1 = SpillingKt.nullOutSpilledVariable(trackFormat);
            this.L$2 = jArrT;
            this.J$0 = jCurrentTimeMillis;
            this.I$0 = iB;
            this.I$1 = integer;
            this.I$2 = integer2;
            this.I$3 = iZ;
            this.I$4 = i6;
            this.I$5 = i9;
            this.I$6 = i8;
            this.I$7 = iCoerceAtLeast;
            this.J$1 = jG;
            this.label = 1;
            i = i8;
            int i10 = iCoerceAtLeast;
            if (blackVideoExportEngine.f(file, i9, i, i10, jArrT, function2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            i2 = i9;
            i3 = i10;
            jArr = jArrT;
            j = jG;
            i4 = iZ;
            mediaExtractor = mediaExtractor2;
            if (this.$outputFile.isFile()) {
            }
            throw new IllegalStateException(("全黑视频无效 path=" + this.$outputFile.getAbsolutePath()).toString());
        } catch (Throwable th2) {
            th = th2;
            mediaExtractor = mediaExtractor2;
            mediaExtractor.release();
            throw th;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super BlackVideoExportResult> continuation) {
        return ((BlackVideoExportEngine$export$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
