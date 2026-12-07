package com.heytap.health.video.internal.export;

import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.net.Uri;
import android.opengl.EGLSurface;
import com.heytap.health.device.protocol.findwatch.FindWatchProto$FindWatchServiceId;
import com.oplus.aiunit.vision.DualMaskPackExportResult;
import com.oplus.aiunit.vision.ExportSession;
import com.oplus.aiunit.vision.bm6;
import com.oplus.aiunit.vision.iyl;
import com.oplus.aiunit.vision.mb7;
import com.oplus.aiunit.vision.tho;
import com.oplus.aiunit.vision.y6a;
import com.oplus.aiunit.vision.zl6;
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
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/oplus/aiunit/vision/yl6;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/oplus/aiunit/vision/yl6;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.video.internal.export.DualMaskPackExportEngine$runExport$2", f = "DualMaskPackExportEngine.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {FindWatchProto$FindWatchServiceId.SERVICE_ID_FIND_WATCH_VALUE, 274}, m = "invokeSuspend", n = {"$this$withSession", "sourceExtractor", "mattingExtractor", "outlineExtractor", "rgMaskExtractor", "pipeline", "encoder", "encoderSurface", "sourceFormat", "mattingFormat", "outlineFormat", "rgMaskFormat", "session", "t0", "sourceTrack", "mattingTrack", "outlineTrack", "rgMaskTrack", "sourceRotation", "mattingRotation", "outlineRotation", "rgMaskRotation", "singleOutW", "singleOutH", "outWidth", "outHeight", "frameCount", "frameIndex", "exportPtsUs", "progress", "$this$withSession", "sourceExtractor", "mattingExtractor", "outlineExtractor", "rgMaskExtractor", "pipeline", "encoder", "encoderSurface", "sourceFormat", "mattingFormat", "outlineFormat", "rgMaskFormat", "session", "t0", "sourceTrack", "mattingTrack", "outlineTrack", "rgMaskTrack", "sourceRotation", "mattingRotation", "outlineRotation", "rgMaskRotation", "singleOutW", "singleOutH", "outWidth", "outHeight", "frameCount"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "J$0", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6", "I$7", "I$8", "I$9", "I$10", "I$11", "I$12", "I$13", "J$1", "I$15", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "J$0", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6", "I$7", "I$8", "I$9", "I$10", "I$11", "I$12"})
@SourceDebugExtension({"SMAP\nDualMaskPackExportEngine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DualMaskPackExportEngine.kt\ncom/heytap/health/video/internal/export/DualMaskPackExportEngine$runExport$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,725:1\n1#2:726\n*E\n"})
/* loaded from: classes10.dex */
public final class DualMaskPackExportEngine$runExport$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DualMaskPackExportResult>, Object> {
    final /* synthetic */ boolean $copyRgMode;
    final /* synthetic */ Uri $dualChannelMaskUri;
    final /* synthetic */ boolean $mattingEnabled;
    final /* synthetic */ Uri $mattingMaskUri;
    final /* synthetic */ Function2<Integer, Continuation<? super Unit>, Object> $onProgress;
    final /* synthetic */ boolean $outlineEnabled;
    final /* synthetic */ Uri $outlineMaskUri;
    final /* synthetic */ File $outputFile;
    final /* synthetic */ bm6 $previewGlHost;
    final /* synthetic */ Uri $sourceUri;
    final /* synthetic */ int $targetFps;
    int I$0;
    int I$1;
    int I$10;
    int I$11;
    int I$12;
    int I$13;
    int I$14;
    int I$15;
    int I$2;
    int I$3;
    int I$4;
    int I$5;
    int I$6;
    int I$7;
    int I$8;
    int I$9;
    long J$0;
    long J$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$12;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    final /* synthetic */ DualMaskPackExportEngine this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DualMaskPackExportEngine$runExport$2(boolean z, Uri uri, boolean z2, Uri uri2, boolean z3, Uri uri3, int i, DualMaskPackExportEngine dualMaskPackExportEngine, bm6 bm6Var, Uri uri4, File file, Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super DualMaskPackExportEngine$runExport$2> continuation) {
        super(2, continuation);
        this.$mattingEnabled = z;
        this.$mattingMaskUri = uri;
        this.$outlineEnabled = z2;
        this.$outlineMaskUri = uri2;
        this.$copyRgMode = z3;
        this.$dualChannelMaskUri = uri3;
        this.$targetFps = i;
        this.this$0 = dualMaskPackExportEngine;
        this.$sourceUri = uri4;
        this.$outputFile = file;
        this.$onProgress = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DualMaskPackExportEngine$runExport$2 dualMaskPackExportEngine$runExport$2 = new DualMaskPackExportEngine$runExport$2(this.$mattingEnabled, this.$mattingMaskUri, this.$outlineEnabled, this.$outlineMaskUri, this.$copyRgMode, this.$dualChannelMaskUri, this.$targetFps, this.this$0, null, this.$sourceUri, this.$outputFile, this.$onProgress, continuation);
        dualMaskPackExportEngine$runExport$2.L$0 = obj;
        return dualMaskPackExportEngine$runExport$2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:314:0x018b, B:39:0x01a7], limit reached: 356 */
    /* JADX WARN: Removed duplicated region for block: B:110:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0563  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x066c A[Catch: all -> 0x0676, TryCatch #9 {all -> 0x0676, blocks: (B:158:0x0664, B:160:0x066c, B:164:0x0679), top: B:331:0x0664 }] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0678  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x068c A[Catch: all -> 0x0692, TryCatch #23 {all -> 0x0692, blocks: (B:167:0x0686, B:169:0x068c, B:173:0x0695), top: B:359:0x0686 }] */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0694  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x06a8 A[Catch: all -> 0x06ae, TryCatch #5 {all -> 0x06ae, blocks: (B:176:0x06a2, B:178:0x06a8, B:182:0x06b1), top: B:324:0x06a2 }] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x06b0  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x06c4 A[Catch: all -> 0x06ca, TryCatch #19 {all -> 0x06ca, blocks: (B:185:0x06be, B:187:0x06c4, B:191:0x06cd), top: B:351:0x06be }] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x06cc  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x06e0 A[Catch: all -> 0x06e6, TryCatch #2 {all -> 0x06e6, blocks: (B:194:0x06da, B:196:0x06e0, B:200:0x06e9), top: B:318:0x06da }] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x06e8  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x06fc A[Catch: all -> 0x0702, TryCatch #15 {all -> 0x0702, blocks: (B:203:0x06f6, B:205:0x06fc, B:209:0x0705), top: B:343:0x06f6 }] */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0704  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0718 A[Catch: all -> 0x071e, TryCatch #31 {all -> 0x071e, blocks: (B:212:0x0712, B:214:0x0718, B:218:0x0721), top: B:373:0x0712 }] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0720  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0795 A[Catch: all -> 0x0759, TryCatch #29 {all -> 0x0759, blocks: (B:107:0x034d, B:244:0x0782, B:245:0x0789, B:248:0x0795, B:249:0x07a4), top: B:370:0x01d6 }] */
    /* JADX WARN: Removed duplicated region for block: B:252:0x07ad A[Catch: all -> 0x07b7, TryCatch #10 {all -> 0x07b7, blocks: (B:250:0x07a5, B:252:0x07ad, B:256:0x07ba), top: B:333:0x07a5 }] */
    /* JADX WARN: Removed duplicated region for block: B:255:0x07b9  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x07cd A[Catch: all -> 0x07d3, TryCatch #25 {all -> 0x07d3, blocks: (B:259:0x07c7, B:261:0x07cd, B:265:0x07d6), top: B:363:0x07c7 }] */
    /* JADX WARN: Removed duplicated region for block: B:264:0x07d5  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x07e9 A[Catch: all -> 0x07ef, TryCatch #7 {all -> 0x07ef, blocks: (B:268:0x07e3, B:270:0x07e9, B:274:0x07f2), top: B:327:0x07e3 }] */
    /* JADX WARN: Removed duplicated region for block: B:273:0x07f1  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0805 A[Catch: all -> 0x080b, TryCatch #20 {all -> 0x080b, blocks: (B:277:0x07ff, B:279:0x0805, B:283:0x080e), top: B:353:0x07ff }] */
    /* JADX WARN: Removed duplicated region for block: B:282:0x080d  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0821 A[Catch: all -> 0x0827, TryCatch #3 {all -> 0x0827, blocks: (B:286:0x081b, B:288:0x0821, B:292:0x082a), top: B:320:0x081b }] */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0829  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x083d A[Catch: all -> 0x0843, TryCatch #16 {all -> 0x0843, blocks: (B:295:0x0837, B:297:0x083d, B:301:0x0846), top: B:345:0x0837 }] */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0845  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0859 A[Catch: all -> 0x085f, TryCatch #32 {all -> 0x085f, blocks: (B:304:0x0853, B:306:0x0859, B:310:0x0862), top: B:375:0x0853 }] */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0861  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01b8 A[Catch: all -> 0x0055, TRY_ENTER, TRY_LEAVE, TryCatch #27 {all -> 0x0055, blocks: (B:7:0x004e, B:157:0x0615, B:21:0x0155, B:23:0x0159, B:26:0x0170, B:28:0x0174, B:35:0x019d, B:42:0x01b8, B:47:0x01c4, B:52:0x01d0, B:61:0x01e1, B:62:0x01e8, B:67:0x01f0, B:68:0x01f7, B:73:0x01ff, B:74:0x0206, B:77:0x0218, B:80:0x0227, B:83:0x023a), top: B:367:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01c4 A[Catch: all -> 0x0055, TRY_ENTER, TRY_LEAVE, TryCatch #27 {all -> 0x0055, blocks: (B:7:0x004e, B:157:0x0615, B:21:0x0155, B:23:0x0159, B:26:0x0170, B:28:0x0174, B:35:0x019d, B:42:0x01b8, B:47:0x01c4, B:52:0x01d0, B:61:0x01e1, B:62:0x01e8, B:67:0x01f0, B:68:0x01f7, B:73:0x01ff, B:74:0x0206, B:77:0x0218, B:80:0x0227, B:83:0x023a), top: B:367:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01d0 A[Catch: all -> 0x0055, TRY_ENTER, TRY_LEAVE, TryCatch #27 {all -> 0x0055, blocks: (B:7:0x004e, B:157:0x0615, B:21:0x0155, B:23:0x0159, B:26:0x0170, B:28:0x0174, B:35:0x019d, B:42:0x01b8, B:47:0x01c4, B:52:0x01d0, B:61:0x01e1, B:62:0x01e8, B:67:0x01f0, B:68:0x01f7, B:73:0x01ff, B:74:0x0206, B:77:0x0218, B:80:0x0227, B:83:0x023a), top: B:367:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01d8  */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v28 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4, types: [int] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r13v1, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r13v2, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r13v23 */
    /* JADX WARN: Type inference failed for: r13v24 */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v32, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r13v38 */
    /* JADX WARN: Type inference failed for: r13v39 */
    /* JADX WARN: Type inference failed for: r13v40 */
    /* JADX WARN: Type inference failed for: r13v41 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r1v116 */
    /* JADX WARN: Type inference failed for: r1v30, types: [T, android.opengl.EGLSurface] */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v37, types: [T, android.media.MediaExtractor] */
    /* JADX WARN: Type inference failed for: r1v39, types: [T, android.media.MediaExtractor] */
    /* JADX WARN: Type inference failed for: r1v40, types: [com.oplus.aiunit.vision.kb7, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v9, types: [T, android.media.MediaExtractor] */
    /* JADX WARN: Type inference failed for: r21v4, types: [T, com.oplus.aiunit.vision.iyl] */
    /* JADX WARN: Type inference failed for: r38v5, types: [T, com.oplus.aiunit.vision.zl6] */
    /* JADX WARN: Type inference failed for: r4v23, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r5v1, types: [T, android.media.MediaExtractor] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:114:0x0407 -> B:132:0x0533). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:130:0x04f7 -> B:131:0x050f). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Ref.ObjectRef objectRef;
        Object obj2;
        Ref.ObjectRef objectRef2;
        Ref.ObjectRef objectRef3;
        Ref.ObjectRef objectRef4;
        Ref.ObjectRef objectRef5;
        Ref.ObjectRef objectRef6;
        Throwable th;
        ?? r13;
        MediaExtractor mediaExtractor;
        Unit unit;
        MediaExtractor mediaExtractor2;
        Unit unit2;
        MediaExtractor mediaExtractor3;
        Unit unit3;
        MediaExtractor mediaExtractor4;
        Unit unit4;
        zl6 zl6Var;
        Unit unit5;
        iyl iylVar;
        Unit unit6;
        zl6 zl6Var2;
        Unit unit7;
        int i;
        int iB;
        Ref.ObjectRef objectRef7;
        Object obj3;
        Object obj4;
        MediaFormat trackFormat;
        int i2;
        MediaFormat trackFormat2;
        int i3;
        MediaFormat trackFormat3;
        int iZ;
        MediaFormat mediaFormat;
        MediaFormat mediaFormat2;
        MediaFormat mediaFormat3;
        MediaFormat mediaFormat4;
        int i4;
        int totalFrames;
        Ref.ObjectRef objectRef8;
        Ref.ObjectRef objectRef9;
        long j;
        int i5;
        int i6;
        int i7;
        int i8;
        ?? r1;
        int i9;
        Object obj5;
        Ref.ObjectRef objectRef10;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        ?? r10;
        String str;
        int i16;
        Ref.ObjectRef objectRef11;
        Ref.ObjectRef objectRef12;
        Ref.ObjectRef objectRef13;
        ?? r132;
        int i17;
        Ref.ObjectRef objectRef14;
        Ref.ObjectRef objectRef15;
        Ref.ObjectRef objectRef16;
        int i18;
        int i19;
        long j2;
        Ref.ObjectRef objectRef17;
        Ref.ObjectRef objectRef18;
        Ref.ObjectRef objectRef19;
        Ref.ObjectRef objectRef20;
        long j3;
        Object obj6;
        MediaExtractor mediaExtractor5;
        Unit unit8;
        MediaExtractor mediaExtractor6;
        Unit unit9;
        MediaExtractor mediaExtractor7;
        Unit unit10;
        MediaExtractor mediaExtractor8;
        Unit unit11;
        zl6 zl6Var3;
        Unit unit12;
        iyl iylVar2;
        Unit unit13;
        zl6 zl6Var4;
        Unit unit14;
        Object obj7 = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i20 = this.label;
        try {
            if (i20 == 0) {
                i = 2;
                ResultKt.throwOnFailure(obj);
                long jCurrentTimeMillis = System.currentTimeMillis();
                objectRef = new Ref.ObjectRef();
                ?? objectRef21 = new Ref.ObjectRef();
                objectRef2 = new Ref.ObjectRef();
                objectRef3 = new Ref.ObjectRef();
                objectRef4 = new Ref.ObjectRef();
                objectRef5 = new Ref.ObjectRef();
                objectRef6 = new Ref.ObjectRef();
                try {
                    ?? mediaExtractor9 = new MediaExtractor();
                    mediaExtractor9.setDataSource(this.this$0.context, this.$sourceUri, null);
                    objectRef.element = mediaExtractor9;
                    if (this.$mattingEnabled && this.$mattingMaskUri != null) {
                        ?? mediaExtractor10 = new MediaExtractor();
                        mediaExtractor10.setDataSource(this.this$0.context, this.$mattingMaskUri, null);
                        objectRef21.element = mediaExtractor10;
                    }
                    if (this.$outlineEnabled && this.$outlineMaskUri != null) {
                        ?? mediaExtractor11 = new MediaExtractor();
                        mediaExtractor11.setDataSource(this.this$0.context, this.$outlineMaskUri, null);
                        objectRef2.element = mediaExtractor11;
                    }
                    try {
                        if (this.$copyRgMode) {
                            try {
                                if (this.$dualChannelMaskUri != null) {
                                    ?? mediaExtractor12 = new MediaExtractor();
                                    mediaExtractor12.setDataSource(this.this$0.context, this.$dualChannelMaskUri, null);
                                    objectRef3.element = mediaExtractor12;
                                }
                                mb7 mb7Var = mb7.a;
                                iB = mb7Var.B((MediaExtractor) objectRef.element);
                                MediaExtractor mediaExtractor13 = (MediaExtractor) objectRef21.element;
                                int iB2 = mediaExtractor13 == null ? mb7Var.B(mediaExtractor13) : -1;
                                MediaExtractor mediaExtractor14 = (MediaExtractor) objectRef2.element;
                                int iB3 = mediaExtractor14 == null ? mb7Var.B(mediaExtractor14) : -1;
                                MediaExtractor mediaExtractor15 = (MediaExtractor) objectRef3.element;
                                int iB4 = mediaExtractor15 == null ? mb7Var.B(mediaExtractor15) : -1;
                                if (iB >= 0) {
                                    throw new IllegalArgumentException("原片未找到视频轨");
                                }
                                if (this.$mattingEnabled && iB2 < 0) {
                                    throw new IllegalArgumentException("人像 mask 未找到视频轨");
                                }
                                if (this.$outlineEnabled && iB3 < 0) {
                                    throw new IllegalArgumentException("描边 mask 未找到视频轨");
                                }
                                if (this.$copyRgMode && iB4 < 0) {
                                    throw new IllegalArgumentException("dualChannelMask 未找到视频轨");
                                }
                                MediaFormat trackFormat4 = ((MediaExtractor) objectRef.element).getTrackFormat(iB);
                                obj4 = coroutine_suspended;
                                Intrinsics.checkNotNullExpressionValue(trackFormat4, "getTrackFormat(...)");
                                if (iB2 >= 0) {
                                    Object obj8 = objectRef21.element;
                                    Intrinsics.checkNotNull(obj8);
                                    trackFormat = ((MediaExtractor) obj8).getTrackFormat(iB2);
                                } else {
                                    trackFormat = null;
                                }
                                if (iB3 >= 0) {
                                    i2 = iB2;
                                    Object obj9 = objectRef2.element;
                                    Intrinsics.checkNotNull(obj9);
                                    trackFormat2 = ((MediaExtractor) obj9).getTrackFormat(iB3);
                                } else {
                                    i2 = iB2;
                                    trackFormat2 = null;
                                }
                                if (iB4 >= 0) {
                                    i3 = iB3;
                                    Object obj10 = objectRef3.element;
                                    Intrinsics.checkNotNull(obj10);
                                    trackFormat3 = ((MediaExtractor) obj10).getTrackFormat(iB4);
                                } else {
                                    i3 = iB3;
                                    trackFormat3 = null;
                                }
                                try {
                                    ((MediaExtractor) objectRef.element).selectTrack(iB);
                                    ExportSession exportSessionC = mb7.c(mb7Var, (MediaExtractor) objectRef.element, iB, RangesKt.coerceAtLeast(this.$targetFps, 1), 0L, null, null, null, ExportMode.NORMAL, 0, true, false, 1280, null);
                                    if (exportSessionC.getTotalFrames() <= 0) {
                                        throw new IllegalArgumentException("导出帧数为 0");
                                    }
                                    int iZ2 = mb7Var.z(trackFormat4);
                                    if (trackFormat != null) {
                                        try {
                                            iZ = mb7Var.z(trackFormat);
                                        } catch (Throwable th2) {
                                            th = th2;
                                            th = th;
                                            objectRef3 = objectRef3;
                                            r13 = objectRef21;
                                            Result.Companion companion = Result.INSTANCE;
                                            zl6Var2 = (zl6) objectRef4.element;
                                            if (zl6Var2 == null) {
                                            }
                                            Result.m4889constructorimpl(unit7);
                                            iylVar = (iyl) objectRef5.element;
                                            if (iylVar == null) {
                                            }
                                            Result.m4889constructorimpl(unit6);
                                            zl6Var = (zl6) objectRef4.element;
                                            if (zl6Var == null) {
                                            }
                                            Result.m4889constructorimpl(unit5);
                                            mediaExtractor4 = (MediaExtractor) objectRef.element;
                                            if (mediaExtractor4 == null) {
                                            }
                                            Result.m4889constructorimpl(unit4);
                                            mediaExtractor3 = (MediaExtractor) r13.element;
                                            if (mediaExtractor3 == null) {
                                            }
                                            Result.m4889constructorimpl(unit3);
                                            mediaExtractor2 = (MediaExtractor) objectRef2.element;
                                            if (mediaExtractor2 == null) {
                                            }
                                            Result.m4889constructorimpl(unit2);
                                            mediaExtractor = (MediaExtractor) objectRef3.element;
                                            if (mediaExtractor == null) {
                                            }
                                            Result.m4889constructorimpl(unit);
                                            throw th;
                                        }
                                    } else {
                                        iZ = 0;
                                    }
                                    int iZ3 = trackFormat2 != null ? mb7Var.z(trackFormat2) : 0;
                                    int iZ4 = trackFormat3 != null ? mb7Var.z(trackFormat3) : 0;
                                    int outWidth = exportSessionC.getOutWidth();
                                    int outHeight = exportSessionC.getOutHeight();
                                    mediaFormat = trackFormat4;
                                    int i21 = outWidth * 2;
                                    String str2 = this.this$0.tag;
                                    mediaFormat2 = trackFormat;
                                    int totalFrames2 = exportSessionC.getTotalFrames();
                                    mediaFormat3 = trackFormat2;
                                    StringBuilder sb = new StringBuilder();
                                    mediaFormat4 = trackFormat3;
                                    sb.append("export dual-mask-pack ");
                                    sb.append(i21);
                                    sb.append("x");
                                    sb.append(outHeight);
                                    sb.append(" frames=");
                                    sb.append(totalFrames2);
                                    tho.d(str2, sb.toString());
                                    ?? zl6Var5 = new zl6(this.this$0.context, i21, outHeight, outWidth, outHeight, iZ2, iZ, iZ3, iZ4, this.$mattingEnabled, this.$outlineEnabled, this.$copyRgMode, null);
                                    objectRef4.element = zl6Var5;
                                    zl6Var5.j(this.$sourceUri, this.$mattingMaskUri, this.$outlineMaskUri, this.$dualChannelMaskUri);
                                    String str3 = this.this$0.tag;
                                    long jI = ((zl6) objectRef4.element).i();
                                    try {
                                        long jK = ((zl6) objectRef4.element).k();
                                        try {
                                            long jO = ((zl6) objectRef4.element).o();
                                            StringBuilder sb2 = new StringBuilder();
                                            sb2.append("mask timeline mattingLastUs=");
                                            sb2.append(jI);
                                            sb2.append(" outlineLastUs=");
                                            sb2.append(jK);
                                            sb2.append(" rgLastUs=");
                                            sb2.append(jO);
                                            tho.d(str3, sb2.toString());
                                            ?? iylVar3 = new iyl(this.$outputFile, i21, outHeight, RangesKt.coerceAtLeast(this.$targetFps, 1), mediaFormat, true, null, true, false, y6a.PRIORITY_HIGH_20, null);
                                            objectRef5.element = iylVar3;
                                            objectRef6.element = ((zl6) objectRef4.element).b(iylVar3.getInputSurface());
                                            i4 = i2;
                                            totalFrames = exportSessionC.getTotalFrames();
                                            objectRef8 = objectRef5;
                                            objectRef9 = objectRef4;
                                            j = jCurrentTimeMillis;
                                            i5 = iB;
                                            i6 = i21;
                                            i7 = outHeight;
                                            i8 = i7;
                                            r1 = exportSessionC;
                                            i9 = i3;
                                            obj5 = objectRef21;
                                            objectRef10 = objectRef2;
                                            i10 = outWidth;
                                            i11 = iZ2;
                                            i12 = iZ;
                                            i13 = iZ3;
                                            i14 = iZ4;
                                            i15 = 0;
                                            r10 = 0;
                                            str = "x";
                                            i16 = iB4;
                                            objectRef11 = objectRef3;
                                            objectRef12 = objectRef6;
                                            objectRef13 = objectRef;
                                            if (r10 >= totalFrames) {
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            objectRef7 = objectRef2;
                                            th = th;
                                            objectRef3 = objectRef3;
                                            objectRef = objectRef;
                                            obj3 = objectRef21;
                                            objectRef2 = objectRef7;
                                            r13 = obj3;
                                            Result.Companion companion2 = Result.INSTANCE;
                                            zl6Var2 = (zl6) objectRef4.element;
                                            if (zl6Var2 == null) {
                                            }
                                            Result.m4889constructorimpl(unit7);
                                            iylVar = (iyl) objectRef5.element;
                                            if (iylVar == null) {
                                            }
                                            Result.m4889constructorimpl(unit6);
                                            zl6Var = (zl6) objectRef4.element;
                                            if (zl6Var == null) {
                                            }
                                            Result.m4889constructorimpl(unit5);
                                            mediaExtractor4 = (MediaExtractor) objectRef.element;
                                            if (mediaExtractor4 == null) {
                                            }
                                            Result.m4889constructorimpl(unit4);
                                            mediaExtractor3 = (MediaExtractor) r13.element;
                                            if (mediaExtractor3 == null) {
                                            }
                                            Result.m4889constructorimpl(unit3);
                                            mediaExtractor2 = (MediaExtractor) objectRef2.element;
                                            if (mediaExtractor2 == null) {
                                            }
                                            Result.m4889constructorimpl(unit2);
                                            mediaExtractor = (MediaExtractor) objectRef3.element;
                                            if (mediaExtractor == null) {
                                            }
                                            Result.m4889constructorimpl(unit);
                                            throw th;
                                        }
                                    } catch (Throwable th4) {
                                        objectRef7 = objectRef2;
                                        th = th4;
                                        objectRef3 = objectRef3;
                                        obj3 = objectRef21;
                                        objectRef2 = objectRef7;
                                        r13 = obj3;
                                        Result.Companion companion22 = Result.INSTANCE;
                                        zl6Var2 = (zl6) objectRef4.element;
                                        if (zl6Var2 == null) {
                                        }
                                        Result.m4889constructorimpl(unit7);
                                        iylVar = (iyl) objectRef5.element;
                                        if (iylVar == null) {
                                        }
                                        Result.m4889constructorimpl(unit6);
                                        zl6Var = (zl6) objectRef4.element;
                                        if (zl6Var == null) {
                                        }
                                        Result.m4889constructorimpl(unit5);
                                        mediaExtractor4 = (MediaExtractor) objectRef.element;
                                        if (mediaExtractor4 == null) {
                                        }
                                        Result.m4889constructorimpl(unit4);
                                        mediaExtractor3 = (MediaExtractor) r13.element;
                                        if (mediaExtractor3 == null) {
                                        }
                                        Result.m4889constructorimpl(unit3);
                                        mediaExtractor2 = (MediaExtractor) objectRef2.element;
                                        if (mediaExtractor2 == null) {
                                        }
                                        Result.m4889constructorimpl(unit2);
                                        mediaExtractor = (MediaExtractor) objectRef3.element;
                                        if (mediaExtractor == null) {
                                        }
                                        Result.m4889constructorimpl(unit);
                                        throw th;
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                obj2 = objectRef21;
                            }
                        }
                        if (iB >= 0) {
                        }
                    } catch (Throwable th7) {
                        th = th7;
                    }
                    mb7 mb7Var2 = mb7.a;
                    iB = mb7Var2.B((MediaExtractor) objectRef.element);
                    MediaExtractor mediaExtractor132 = (MediaExtractor) objectRef21.element;
                    if (mediaExtractor132 == null) {
                    }
                    MediaExtractor mediaExtractor142 = (MediaExtractor) objectRef2.element;
                    if (mediaExtractor142 == null) {
                    }
                    MediaExtractor mediaExtractor152 = (MediaExtractor) objectRef3.element;
                    if (mediaExtractor152 == null) {
                    }
                } catch (Throwable th8) {
                    th = th8;
                    obj2 = objectRef21;
                }
            } else {
                if (i20 != 1) {
                    if (i20 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i18 = this.I$12;
                    i19 = this.I$11;
                    i17 = this.I$10;
                    j2 = this.J$0;
                    objectRef18 = (Ref.ObjectRef) this.L$7;
                    objectRef15 = (Ref.ObjectRef) this.L$6;
                    objectRef19 = (Ref.ObjectRef) this.L$5;
                    objectRef14 = (Ref.ObjectRef) this.L$4;
                    objectRef16 = (Ref.ObjectRef) this.L$3;
                    Ref.ObjectRef objectRef22 = (Ref.ObjectRef) this.L$2;
                    objectRef17 = (Ref.ObjectRef) this.L$1;
                    ResultKt.throwOnFailure(obj);
                    str = "x";
                    r132 = objectRef22;
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - j2;
                    tho.d(this.this$0.tag, "export cost=" + jCurrentTimeMillis2 + "ms frames=" + i18 + " " + i17 + str + i19);
                    DualMaskPackExportResult dualMaskPackExportResult = new DualMaskPackExportResult(this.$outputFile, i18, i17, i19, jCurrentTimeMillis2, false, 32, null);
                    try {
                        Result.Companion companion3 = Result.INSTANCE;
                        zl6Var4 = (zl6) objectRef19.element;
                        if (zl6Var4 == null) {
                            zl6Var4.m((EGLSurface) objectRef18.element);
                            unit14 = Unit.INSTANCE;
                        } else {
                            unit14 = null;
                        }
                        Result.m4889constructorimpl(unit14);
                    } catch (Throwable th9) {
                        Result.Companion companion4 = Result.INSTANCE;
                        Result.m4889constructorimpl(ResultKt.createFailure(th9));
                    }
                    try {
                        iylVar2 = (iyl) objectRef15.element;
                        if (iylVar2 == null) {
                            iylVar2.d();
                            unit13 = Unit.INSTANCE;
                        } else {
                            unit13 = null;
                        }
                        Result.m4889constructorimpl(unit13);
                    } catch (Throwable th10) {
                        Result.Companion companion5 = Result.INSTANCE;
                        Result.m4889constructorimpl(ResultKt.createFailure(th10));
                    }
                    try {
                        zl6Var3 = (zl6) objectRef19.element;
                        if (zl6Var3 == null) {
                            zl6Var3.l();
                            unit12 = Unit.INSTANCE;
                        } else {
                            unit12 = null;
                        }
                        Result.m4889constructorimpl(unit12);
                    } catch (Throwable th11) {
                        Result.Companion companion6 = Result.INSTANCE;
                        Result.m4889constructorimpl(ResultKt.createFailure(th11));
                    }
                    try {
                        mediaExtractor8 = (MediaExtractor) objectRef17.element;
                        if (mediaExtractor8 == null) {
                            mediaExtractor8.release();
                            unit11 = Unit.INSTANCE;
                        } else {
                            unit11 = null;
                        }
                        Result.m4889constructorimpl(unit11);
                    } catch (Throwable th12) {
                        Result.Companion companion7 = Result.INSTANCE;
                        Result.m4889constructorimpl(ResultKt.createFailure(th12));
                    }
                    try {
                        mediaExtractor7 = (MediaExtractor) r132.element;
                        if (mediaExtractor7 == null) {
                            mediaExtractor7.release();
                            unit10 = Unit.INSTANCE;
                        } else {
                            unit10 = null;
                        }
                        Result.m4889constructorimpl(unit10);
                    } catch (Throwable th13) {
                        Result.Companion companion8 = Result.INSTANCE;
                        Result.m4889constructorimpl(ResultKt.createFailure(th13));
                    }
                    try {
                        mediaExtractor6 = (MediaExtractor) objectRef16.element;
                        if (mediaExtractor6 == null) {
                            mediaExtractor6.release();
                            unit9 = Unit.INSTANCE;
                        } else {
                            unit9 = null;
                        }
                        Result.m4889constructorimpl(unit9);
                    } catch (Throwable th14) {
                        Result.Companion companion9 = Result.INSTANCE;
                        Result.m4889constructorimpl(ResultKt.createFailure(th14));
                    }
                    try {
                        mediaExtractor5 = (MediaExtractor) objectRef14.element;
                        if (mediaExtractor5 == null) {
                            mediaExtractor5.release();
                            unit8 = Unit.INSTANCE;
                        } else {
                            unit8 = null;
                        }
                        Result.m4889constructorimpl(unit8);
                    } catch (Throwable th15) {
                        Result.Companion companion10 = Result.INSTANCE;
                        Result.m4889constructorimpl(ResultKt.createFailure(th15));
                    }
                    return dualMaskPackExportResult;
                }
                int i22 = this.I$14;
                int i23 = this.I$13;
                int i24 = this.I$12;
                int i25 = this.I$11;
                int i26 = this.I$10;
                int i27 = this.I$9;
                int i28 = this.I$8;
                int i29 = this.I$7;
                i = 2;
                int i30 = this.I$6;
                int i31 = this.I$5;
                int i32 = this.I$4;
                int i33 = this.I$3;
                int i34 = this.I$2;
                int i35 = this.I$1;
                int i36 = this.I$0;
                long j4 = this.J$0;
                ExportSession exportSession = (ExportSession) this.L$12;
                MediaFormat mediaFormat5 = (MediaFormat) this.L$11;
                MediaFormat mediaFormat6 = (MediaFormat) this.L$10;
                MediaFormat mediaFormat7 = (MediaFormat) this.L$9;
                MediaFormat mediaFormat8 = (MediaFormat) this.L$8;
                Ref.ObjectRef objectRef23 = (Ref.ObjectRef) this.L$7;
                Ref.ObjectRef objectRef24 = (Ref.ObjectRef) this.L$6;
                Ref.ObjectRef objectRef25 = (Ref.ObjectRef) this.L$5;
                Ref.ObjectRef objectRef26 = (Ref.ObjectRef) this.L$4;
                Ref.ObjectRef objectRef27 = (Ref.ObjectRef) this.L$3;
                Object obj11 = (Ref.ObjectRef) this.L$2;
                Ref.ObjectRef objectRef28 = (Ref.ObjectRef) this.L$1;
                try {
                    ResultKt.throwOnFailure(obj);
                    mediaFormat4 = mediaFormat5;
                    int i37 = i27;
                    int i38 = i29;
                    ExportSession exportSession2 = exportSession;
                    mediaFormat3 = mediaFormat6;
                    mediaFormat = mediaFormat8;
                    Ref.ObjectRef objectRef29 = objectRef23;
                    int i39 = i25;
                    int i40 = i26;
                    Object obj12 = coroutine_suspended;
                    int i41 = i22;
                    int i42 = i24;
                    int i43 = 1;
                    int i44 = i23;
                    Ref.ObjectRef objectRef30 = objectRef26;
                    Object obj13 = obj11;
                    mediaFormat2 = mediaFormat7;
                    objectRef13 = objectRef28;
                    long j5 = j4;
                    i11 = i32;
                    i13 = i30;
                    str = "x";
                    int i45 = i31;
                    i16 = i33;
                    i10 = i28;
                    i14 = i38;
                    i9 = i34;
                    i4 = i35;
                    objectRef9 = objectRef25;
                    i8 = i37;
                    totalFrames = i41;
                    i6 = i40;
                    i7 = i39;
                    i5 = i36;
                    objectRef12 = objectRef29;
                    i12 = i45;
                    objectRef11 = objectRef30;
                    objectRef10 = objectRef27;
                    obj5 = obj13;
                    long j6 = j5;
                    ExportSession exportSession3 = exportSession2;
                    int i46 = i44;
                    i15 = i42;
                    obj4 = obj12;
                    objectRef8 = objectRef24;
                    j = j6;
                    r1 = exportSession3;
                    r10 = i46 + i43;
                    if (r10 >= totalFrames) {
                        Ref.ObjectRef objectRef31 = objectRef11;
                        try {
                            long jA = r1.a(r10);
                            int i47 = totalFrames;
                            if (((zl6) objectRef9.element).c(jA)) {
                                try {
                                    try {
                                        try {
                                            try {
                                                int i48 = i5;
                                                j3 = j;
                                                ((iyl) objectRef8.element).b(r1.s(r10));
                                                ((zl6) objectRef9.element).n((EGLSurface) objectRef12.element, jA);
                                                ((iyl) objectRef8.element).a(false);
                                                int i49 = i15 + 1;
                                                int iCoerceIn = RangesKt.coerceIn(((r10 + 1) * 100) / r1.getTotalFrames(), 0, 100);
                                                Function2<Integer, Continuation<? super Unit>, Object> function2 = this.$onProgress;
                                                Integer numBoxInt = Boxing.boxInt(iCoerceIn);
                                                this.L$0 = obj7;
                                                this.L$1 = objectRef13;
                                                this.L$2 = obj5;
                                                this.L$3 = objectRef10;
                                                this.L$4 = objectRef30;
                                                this.L$5 = objectRef9;
                                                this.L$6 = objectRef8;
                                                this.L$7 = objectRef12;
                                                this.L$8 = SpillingKt.nullOutSpilledVariable(mediaFormat);
                                                this.L$9 = SpillingKt.nullOutSpilledVariable(mediaFormat2);
                                                this.L$10 = SpillingKt.nullOutSpilledVariable(mediaFormat3);
                                                this.L$11 = SpillingKt.nullOutSpilledVariable(mediaFormat4);
                                                this.L$12 = r1;
                                                this.J$0 = j5;
                                                this.I$0 = i48;
                                                int i50 = i4;
                                                this.I$1 = i50;
                                                int i51 = i9;
                                                this.I$2 = i51;
                                                int i52 = i16;
                                                this.I$3 = i52;
                                                int i53 = i11;
                                                this.I$4 = i53;
                                                i11 = i53;
                                                int i54 = i12;
                                                this.I$5 = i54;
                                                int i55 = i13;
                                                this.I$6 = i55;
                                                i13 = i55;
                                                int i56 = i14;
                                                this.I$7 = i56;
                                                int i57 = i10;
                                                this.I$8 = i57;
                                                int i58 = i8;
                                                this.I$9 = i58;
                                                i37 = i58;
                                                int i59 = i6;
                                                this.I$10 = i59;
                                                i39 = i7;
                                                this.I$11 = i39;
                                                this.I$12 = i49;
                                                this.I$13 = r10;
                                                i41 = i47;
                                                this.I$14 = i41;
                                                this.J$1 = jA;
                                                this.I$15 = iCoerceIn;
                                                i43 = 1;
                                                this.label = 1;
                                                Object objInvoke = function2.invoke(numBoxInt, this);
                                                obj12 = obj4;
                                                if (objInvoke != obj12) {
                                                    objectRef24 = objectRef8;
                                                    i40 = i59;
                                                    i45 = i54;
                                                    i34 = i51;
                                                    i35 = i50;
                                                    i36 = i48;
                                                    i38 = i56;
                                                    objectRef27 = objectRef20;
                                                    i28 = i57;
                                                    i42 = i49;
                                                    objectRef25 = objectRef9;
                                                    i33 = i52;
                                                    i44 = r10;
                                                    i16 = i33;
                                                    i10 = i28;
                                                    i14 = i38;
                                                    i9 = i34;
                                                    i4 = i35;
                                                    objectRef9 = objectRef25;
                                                    i8 = i37;
                                                    totalFrames = i41;
                                                    i6 = i40;
                                                    i7 = i39;
                                                    i5 = i36;
                                                    objectRef12 = objectRef29;
                                                    i12 = i45;
                                                    objectRef11 = objectRef30;
                                                    objectRef10 = objectRef27;
                                                    obj5 = obj13;
                                                    long j62 = j5;
                                                    ExportSession exportSession32 = exportSession2;
                                                    int i462 = i44;
                                                    i15 = i42;
                                                    obj4 = obj12;
                                                    objectRef8 = objectRef24;
                                                    j = j62;
                                                    r1 = exportSession32;
                                                    r10 = i462 + i43;
                                                    if (r10 >= totalFrames) {
                                                    }
                                                }
                                                return obj12;
                                            } catch (Throwable th16) {
                                                th = th16;
                                                Ref.ObjectRef objectRef32 = objectRef8;
                                                objectRef3 = objectRef30;
                                                objectRef5 = objectRef32;
                                                th = th;
                                                objectRef = objectRef13;
                                                objectRef4 = objectRef9;
                                                objectRef6 = objectRef29;
                                                r13 = obj13;
                                                objectRef2 = objectRef20;
                                                Result.Companion companion222 = Result.INSTANCE;
                                                zl6Var2 = (zl6) objectRef4.element;
                                                if (zl6Var2 == null) {
                                                }
                                                Result.m4889constructorimpl(unit7);
                                                iylVar = (iyl) objectRef5.element;
                                                if (iylVar == null) {
                                                }
                                                Result.m4889constructorimpl(unit6);
                                                zl6Var = (zl6) objectRef4.element;
                                                if (zl6Var == null) {
                                                }
                                                Result.m4889constructorimpl(unit5);
                                                mediaExtractor4 = (MediaExtractor) objectRef.element;
                                                if (mediaExtractor4 == null) {
                                                }
                                                Result.m4889constructorimpl(unit4);
                                                mediaExtractor3 = (MediaExtractor) r13.element;
                                                if (mediaExtractor3 == null) {
                                                }
                                                Result.m4889constructorimpl(unit3);
                                                mediaExtractor2 = (MediaExtractor) objectRef2.element;
                                                if (mediaExtractor2 == null) {
                                                }
                                                Result.m4889constructorimpl(unit2);
                                                mediaExtractor = (MediaExtractor) objectRef3.element;
                                                if (mediaExtractor == null) {
                                                }
                                                Result.m4889constructorimpl(unit);
                                                throw th;
                                            }
                                            obj13 = obj6;
                                        } catch (Throwable th17) {
                                            th = th17;
                                            obj13 = obj6;
                                        }
                                        exportSession2 = r1;
                                        obj6 = obj5;
                                        j5 = j3;
                                    } catch (Throwable th18) {
                                        th = th18;
                                        obj13 = obj5;
                                    }
                                    objectRef29 = objectRef12;
                                } catch (Throwable th19) {
                                    th = th19;
                                    obj13 = obj5;
                                    objectRef29 = objectRef12;
                                    Ref.ObjectRef objectRef322 = objectRef8;
                                    objectRef3 = objectRef30;
                                    objectRef5 = objectRef322;
                                    th = th;
                                    objectRef = objectRef13;
                                    objectRef4 = objectRef9;
                                    objectRef6 = objectRef29;
                                    r13 = obj13;
                                    objectRef2 = objectRef20;
                                    Result.Companion companion2222 = Result.INSTANCE;
                                    zl6Var2 = (zl6) objectRef4.element;
                                    if (zl6Var2 == null) {
                                    }
                                    Result.m4889constructorimpl(unit7);
                                    iylVar = (iyl) objectRef5.element;
                                    if (iylVar == null) {
                                    }
                                    Result.m4889constructorimpl(unit6);
                                    zl6Var = (zl6) objectRef4.element;
                                    if (zl6Var == null) {
                                    }
                                    Result.m4889constructorimpl(unit5);
                                    mediaExtractor4 = (MediaExtractor) objectRef.element;
                                    if (mediaExtractor4 == null) {
                                    }
                                    Result.m4889constructorimpl(unit4);
                                    mediaExtractor3 = (MediaExtractor) r13.element;
                                    if (mediaExtractor3 == null) {
                                    }
                                    Result.m4889constructorimpl(unit3);
                                    mediaExtractor2 = (MediaExtractor) objectRef2.element;
                                    if (mediaExtractor2 == null) {
                                    }
                                    Result.m4889constructorimpl(unit2);
                                    mediaExtractor = (MediaExtractor) objectRef3.element;
                                    if (mediaExtractor == null) {
                                    }
                                    Result.m4889constructorimpl(unit);
                                    throw th;
                                }
                                objectRef20 = objectRef10;
                                objectRef30 = objectRef31;
                            } else {
                                try {
                                    String str4 = this.this$0.tag;
                                    int i60 = i5;
                                    ?? sb3 = new StringBuilder();
                                    j62 = j;
                                    sb3.append("frame not ready index=");
                                    sb3.append(r10);
                                    sb3.append(" ptsUs=");
                                    sb3.append(jA);
                                    tho.e(str4, sb3.toString());
                                    objectRef11 = objectRef31;
                                    totalFrames = i47;
                                    i5 = i60;
                                    obj12 = obj4;
                                    i43 = 1;
                                    objectRef24 = objectRef8;
                                    i42 = i15;
                                    exportSession32 = r1;
                                    i462 = r10;
                                    i15 = i42;
                                    obj4 = obj12;
                                    objectRef8 = objectRef24;
                                    j = j62;
                                    r1 = exportSession32;
                                    r10 = i462 + i43;
                                    if (r10 >= totalFrames) {
                                        Object obj14 = r1;
                                        Object obj15 = obj5;
                                        int i61 = i5;
                                        Ref.ObjectRef objectRef33 = objectRef10;
                                        long j7 = j;
                                        Ref.ObjectRef objectRef34 = objectRef12;
                                        int i62 = i7;
                                        obj12 = obj4;
                                        int i63 = i8;
                                        int i64 = i10;
                                        int i65 = i14;
                                        Ref.ObjectRef objectRef35 = objectRef11;
                                        try {
                                            ((iyl) objectRef8.element).a(true);
                                            ((zl6) objectRef9.element).e();
                                            try {
                                                if (i15 <= 0) {
                                                    throw new IllegalArgumentException("未成功编码任何帧，请检查解码/GL 同步");
                                                }
                                                Function2<Integer, Continuation<? super Unit>, Object> function22 = this.$onProgress;
                                                Integer numBoxInt2 = Boxing.boxInt(100);
                                                this.L$0 = obj7;
                                                this.L$1 = objectRef13;
                                                obj7 = obj15;
                                                try {
                                                    this.L$2 = obj7;
                                                    objectRef11 = objectRef33;
                                                    try {
                                                        this.L$3 = objectRef11;
                                                        this.L$4 = objectRef35;
                                                        this.L$5 = objectRef9;
                                                        this.L$6 = objectRef8;
                                                        this.L$7 = objectRef34;
                                                        this.L$8 = SpillingKt.nullOutSpilledVariable(mediaFormat);
                                                        this.L$9 = SpillingKt.nullOutSpilledVariable(mediaFormat2);
                                                        this.L$10 = SpillingKt.nullOutSpilledVariable(mediaFormat3);
                                                        this.L$11 = SpillingKt.nullOutSpilledVariable(mediaFormat4);
                                                        this.L$12 = SpillingKt.nullOutSpilledVariable(obj14);
                                                        this.J$0 = j7;
                                                        this.I$0 = i61;
                                                        this.I$1 = i4;
                                                        this.I$2 = i9;
                                                        this.I$3 = i16;
                                                        this.I$4 = i11;
                                                        this.I$5 = i12;
                                                        this.I$6 = i13;
                                                        this.I$7 = i65;
                                                        this.I$8 = i64;
                                                        this.I$9 = i63;
                                                        int i66 = i6;
                                                        this.I$10 = i66;
                                                        this.I$11 = i62;
                                                        int i67 = i15;
                                                        this.I$12 = i67;
                                                        this.label = i;
                                                        if (function22.invoke(numBoxInt2, this) != obj12) {
                                                            r132 = obj7;
                                                            i17 = i66;
                                                            Ref.ObjectRef objectRef36 = objectRef8;
                                                            objectRef14 = objectRef35;
                                                            objectRef15 = objectRef36;
                                                            objectRef16 = objectRef11;
                                                            i18 = i67;
                                                            i19 = i62;
                                                            j2 = j7;
                                                            objectRef17 = objectRef13;
                                                            objectRef18 = objectRef34;
                                                            objectRef19 = objectRef9;
                                                            long jCurrentTimeMillis22 = System.currentTimeMillis() - j2;
                                                            tho.d(this.this$0.tag, "export cost=" + jCurrentTimeMillis22 + "ms frames=" + i18 + " " + i17 + str + i19);
                                                            DualMaskPackExportResult dualMaskPackExportResult2 = new DualMaskPackExportResult(this.$outputFile, i18, i17, i19, jCurrentTimeMillis22, false, 32, null);
                                                            Result.Companion companion32 = Result.INSTANCE;
                                                            zl6Var4 = (zl6) objectRef19.element;
                                                            if (zl6Var4 == null) {
                                                            }
                                                            Result.m4889constructorimpl(unit14);
                                                            iylVar2 = (iyl) objectRef15.element;
                                                            if (iylVar2 == null) {
                                                            }
                                                            Result.m4889constructorimpl(unit13);
                                                            zl6Var3 = (zl6) objectRef19.element;
                                                            if (zl6Var3 == null) {
                                                            }
                                                            Result.m4889constructorimpl(unit12);
                                                            mediaExtractor8 = (MediaExtractor) objectRef17.element;
                                                            if (mediaExtractor8 == null) {
                                                            }
                                                            Result.m4889constructorimpl(unit11);
                                                            mediaExtractor7 = (MediaExtractor) r132.element;
                                                            if (mediaExtractor7 == null) {
                                                            }
                                                            Result.m4889constructorimpl(unit10);
                                                            mediaExtractor6 = (MediaExtractor) objectRef16.element;
                                                            if (mediaExtractor6 == null) {
                                                            }
                                                            Result.m4889constructorimpl(unit9);
                                                            mediaExtractor5 = (MediaExtractor) objectRef14.element;
                                                            if (mediaExtractor5 == null) {
                                                            }
                                                            Result.m4889constructorimpl(unit8);
                                                            return dualMaskPackExportResult2;
                                                        }
                                                        return obj12;
                                                    } catch (Throwable th20) {
                                                        th = th20;
                                                        r10 = objectRef34;
                                                        Ref.ObjectRef objectRef37 = objectRef8;
                                                        objectRef3 = objectRef35;
                                                        objectRef5 = objectRef37;
                                                        th = th;
                                                        r13 = obj7;
                                                        objectRef2 = objectRef11;
                                                        objectRef = objectRef13;
                                                        objectRef6 = r10;
                                                        objectRef4 = objectRef9;
                                                        Result.Companion companion22222 = Result.INSTANCE;
                                                        zl6Var2 = (zl6) objectRef4.element;
                                                        if (zl6Var2 == null) {
                                                        }
                                                        Result.m4889constructorimpl(unit7);
                                                        iylVar = (iyl) objectRef5.element;
                                                        if (iylVar == null) {
                                                        }
                                                        Result.m4889constructorimpl(unit6);
                                                        zl6Var = (zl6) objectRef4.element;
                                                        if (zl6Var == null) {
                                                        }
                                                        Result.m4889constructorimpl(unit5);
                                                        mediaExtractor4 = (MediaExtractor) objectRef.element;
                                                        if (mediaExtractor4 == null) {
                                                        }
                                                        Result.m4889constructorimpl(unit4);
                                                        mediaExtractor3 = (MediaExtractor) r13.element;
                                                        if (mediaExtractor3 == null) {
                                                        }
                                                        Result.m4889constructorimpl(unit3);
                                                        mediaExtractor2 = (MediaExtractor) objectRef2.element;
                                                        if (mediaExtractor2 == null) {
                                                        }
                                                        Result.m4889constructorimpl(unit2);
                                                        mediaExtractor = (MediaExtractor) objectRef3.element;
                                                        if (mediaExtractor == null) {
                                                        }
                                                        Result.m4889constructorimpl(unit);
                                                        throw th;
                                                    }
                                                } catch (Throwable th21) {
                                                    th = th21;
                                                    r10 = objectRef34;
                                                    objectRef11 = objectRef33;
                                                    Ref.ObjectRef objectRef372 = objectRef8;
                                                    objectRef3 = objectRef35;
                                                    objectRef5 = objectRef372;
                                                    th = th;
                                                    r13 = obj7;
                                                    objectRef2 = objectRef11;
                                                    objectRef = objectRef13;
                                                    objectRef6 = r10;
                                                    objectRef4 = objectRef9;
                                                    Result.Companion companion222222 = Result.INSTANCE;
                                                    zl6Var2 = (zl6) objectRef4.element;
                                                    if (zl6Var2 == null) {
                                                    }
                                                    Result.m4889constructorimpl(unit7);
                                                    iylVar = (iyl) objectRef5.element;
                                                    if (iylVar == null) {
                                                    }
                                                    Result.m4889constructorimpl(unit6);
                                                    zl6Var = (zl6) objectRef4.element;
                                                    if (zl6Var == null) {
                                                    }
                                                    Result.m4889constructorimpl(unit5);
                                                    mediaExtractor4 = (MediaExtractor) objectRef.element;
                                                    if (mediaExtractor4 == null) {
                                                    }
                                                    Result.m4889constructorimpl(unit4);
                                                    mediaExtractor3 = (MediaExtractor) r13.element;
                                                    if (mediaExtractor3 == null) {
                                                    }
                                                    Result.m4889constructorimpl(unit3);
                                                    mediaExtractor2 = (MediaExtractor) objectRef2.element;
                                                    if (mediaExtractor2 == null) {
                                                    }
                                                    Result.m4889constructorimpl(unit2);
                                                    mediaExtractor = (MediaExtractor) objectRef3.element;
                                                    if (mediaExtractor == null) {
                                                    }
                                                    Result.m4889constructorimpl(unit);
                                                    throw th;
                                                }
                                            } catch (Throwable th22) {
                                                th = th22;
                                            }
                                        } catch (Throwable th23) {
                                            th = th23;
                                            r10 = objectRef34;
                                            obj7 = obj15;
                                        }
                                    }
                                } catch (Throwable th24) {
                                    th = th24;
                                    r13 = obj5;
                                    objectRef = objectRef13;
                                    objectRef4 = objectRef9;
                                    objectRef2 = objectRef10;
                                    objectRef5 = objectRef8;
                                    objectRef6 = objectRef12;
                                    objectRef3 = objectRef31;
                                }
                            }
                        } catch (Throwable th25) {
                            th = th25;
                            obj13 = obj5;
                            objectRef20 = objectRef10;
                            objectRef30 = objectRef31;
                        }
                    }
                } catch (Throwable th26) {
                    th = th26;
                    objectRef = objectRef28;
                    objectRef6 = objectRef23;
                    objectRef5 = objectRef24;
                    objectRef4 = objectRef25;
                    objectRef3 = objectRef26;
                    objectRef2 = objectRef27;
                    obj2 = obj11;
                }
            }
        } catch (Throwable th27) {
            th = th27;
        }
        th = th;
        r13 = obj2;
        try {
            Result.Companion companion2222222 = Result.INSTANCE;
            zl6Var2 = (zl6) objectRef4.element;
            if (zl6Var2 == null) {
                zl6Var2.m((EGLSurface) objectRef6.element);
                unit7 = Unit.INSTANCE;
            } else {
                unit7 = null;
            }
            Result.m4889constructorimpl(unit7);
        } catch (Throwable th28) {
            Result.Companion companion11 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th28));
        }
        try {
            iylVar = (iyl) objectRef5.element;
            if (iylVar == null) {
                iylVar.d();
                unit6 = Unit.INSTANCE;
            } else {
                unit6 = null;
            }
            Result.m4889constructorimpl(unit6);
        } catch (Throwable th29) {
            Result.Companion companion12 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th29));
        }
        try {
            zl6Var = (zl6) objectRef4.element;
            if (zl6Var == null) {
                zl6Var.l();
                unit5 = Unit.INSTANCE;
            } else {
                unit5 = null;
            }
            Result.m4889constructorimpl(unit5);
        } catch (Throwable th30) {
            Result.Companion companion13 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th30));
        }
        try {
            mediaExtractor4 = (MediaExtractor) objectRef.element;
            if (mediaExtractor4 == null) {
                mediaExtractor4.release();
                unit4 = Unit.INSTANCE;
            } else {
                unit4 = null;
            }
            Result.m4889constructorimpl(unit4);
        } catch (Throwable th31) {
            Result.Companion companion14 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th31));
        }
        try {
            mediaExtractor3 = (MediaExtractor) r13.element;
            if (mediaExtractor3 == null) {
                mediaExtractor3.release();
                unit3 = Unit.INSTANCE;
            } else {
                unit3 = null;
            }
            Result.m4889constructorimpl(unit3);
        } catch (Throwable th32) {
            Result.Companion companion15 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th32));
        }
        try {
            mediaExtractor2 = (MediaExtractor) objectRef2.element;
            if (mediaExtractor2 == null) {
                mediaExtractor2.release();
                unit2 = Unit.INSTANCE;
            } else {
                unit2 = null;
            }
            Result.m4889constructorimpl(unit2);
        } catch (Throwable th33) {
            Result.Companion companion16 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th33));
        }
        try {
            mediaExtractor = (MediaExtractor) objectRef3.element;
            if (mediaExtractor == null) {
                mediaExtractor.release();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m4889constructorimpl(unit);
            throw th;
        } catch (Throwable th34) {
            Result.Companion companion17 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th34));
            throw th;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super DualMaskPackExportResult> continuation) {
        return ((DualMaskPackExportEngine$runExport$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
