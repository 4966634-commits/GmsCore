package com.heytap.health.watchface.business.creation.category.template.trim;

import android.content.Context;
import com.heytap.health.video.api.VideoExporter;
import com.oplus.aiunit.vision.ExportResolution;
import com.oplus.aiunit.vision.ExportTimeRange;
import com.oplus.aiunit.vision.fb7;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.kho;
import com.oplus.aiunit.vision.sa7;
import com.oplus.aiunit.vision.xgo;
import java.io.File;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "Ljava/io/File;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.trim.VideoLibTrimExporter$export$2", f = "VideoLibTrimExporter.kt", i = {0, 0}, l = {37}, m = "invokeSuspend", n = {"outFile", "resolution"}, s = {"L$0", "L$1"})
/* loaded from: classes2.dex */
public final class VideoLibTrimExporter$export$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends File>>, Object> {
    final /* synthetic */ VideoEditTrimConfig $config;
    final /* synthetic */ Context $context;
    final /* synthetic */ xgo $editor;
    final /* synthetic */ String $exportFilePath;
    final /* synthetic */ Function1<Integer, Unit> $onProgress;
    final /* synthetic */ long $trimInMs;
    final /* synthetic */ long $trimOutMs;
    Object L$0;
    Object L$1;
    int label;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.trim.VideoLibTrimExporter$export$2$1, reason: invalid class name */
    public static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function2<Integer, Continuation<? super Unit>, Object>, SuspendFunction {
        public AnonymousClass1(Object obj) {
            super(2, obj, Intrinsics.Kotlin.class, "suspendConversion1", "invokeSuspend$suspendConversion1(Lkotlin/jvm/functions/Function1;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        public final Object invoke(int i, Continuation<? super Unit> continuation) {
            return VideoLibTrimExporter$export$2.invokeSuspend$suspendConversion1((Function1) this.receiver, i, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Integer num, Continuation<? super Unit> continuation) {
            return invoke(num.intValue(), continuation);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public VideoLibTrimExporter$export$2(String str, Context context, VideoEditTrimConfig videoEditTrimConfig, xgo xgoVar, long j, long j2, Function1<? super Integer, Unit> function1, Continuation<? super VideoLibTrimExporter$export$2> continuation) {
        super(2, continuation);
        this.$exportFilePath = str;
        this.$context = context;
        this.$config = videoEditTrimConfig;
        this.$editor = xgoVar;
        this.$trimInMs = j;
        this.$trimOutMs = j2;
        this.$onProgress = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object invokeSuspend$suspendConversion1(Function1 function1, int i, Continuation continuation) {
        function1.invoke(Boxing.boxInt(i));
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VideoLibTrimExporter$export$2(this.$exportFilePath, this.$context, this.$config, this.$editor, this.$trimInMs, this.$trimOutMs, this.$onProgress, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00dc A[Catch: all -> 0x001a, TRY_LEAVE, TryCatch #1 {all -> 0x001a, blocks: (B:6:0x0015, B:25:0x00c6, B:27:0x00cc, B:30:0x00d7, B:31:0x00dc), top: B:43:0x0015 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0114  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        File file;
        Object objM4889constructorimpl;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            File file2 = new File(this.$exportFilePath);
            File parentFile = file2.getParentFile();
            if (parentFile != null) {
                Boxing.boxBoolean(parentFile.mkdirs());
            }
            if (file2.exists() && !file2.delete()) {
                hnp.g("VideoLibTrimExporter", "failed to delete existing export file: " + file2.getAbsolutePath());
            }
            ExportResolution exportResolutionD = VideoLibTrimExporter.a.d(this.$context, this.$config);
            try {
                this.$editor.t();
                VideoExporter videoExporterA = kho.a(this.$editor, this.$context);
                xgo xgoVar = this.$editor;
                ExportTimeRange exportTimeRange = new ExportTimeRange(this.$trimInMs, Boxing.boxLong(this.$trimOutMs), this.$config.getExportFps());
                File parentFile2 = file2.getParentFile();
                Intrinsics.checkNotNull(parentFile2);
                String name = file2.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                fb7.Video video = new fb7.Video(xgoVar, exportTimeRange, exportResolutionD, new sa7.b.Video(parentFile2, name), this.$config.getPackSourceProfile());
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$onProgress);
                this.L$0 = file2;
                this.L$1 = SpillingKt.nullOutSpilledVariable(exportResolutionD);
                this.label = 1;
                if (videoExporterA.b(video, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                file = file2;
                if (file.exists()) {
                    file.delete();
                    Result.Companion companion = Result.INSTANCE;
                    objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(new IllegalStateException("export output missing")));
                }
            } catch (Throwable th2) {
                th = th2;
                file = file2;
                hnp.b("VideoLibTrimExporter", "export failed: " + th.getMessage());
                if (file.exists()) {
                    file.delete();
                }
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                return Result.m4888boximpl(objM4889constructorimpl);
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            file = (File) this.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                if (file.exists() || file.length() <= 0) {
                    file.delete();
                    Result.Companion companion3 = Result.INSTANCE;
                    objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(new IllegalStateException("export output missing")));
                } else {
                    objM4889constructorimpl = Result.m4889constructorimpl(file);
                }
            } catch (Throwable th3) {
                th = th3;
                hnp.b("VideoLibTrimExporter", "export failed: " + th.getMessage());
                if (file.exists()) {
                }
                Result.Companion companion22 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                return Result.m4888boximpl(objM4889constructorimpl);
            }
        }
        return Result.m4888boximpl(objM4889constructorimpl);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends File>> continuation) {
        return ((VideoLibTrimExporter$export$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
