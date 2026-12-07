package com.heytap.health.video.thumbnail;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.video.internal.export.ExportGl;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.VideoMetadata;
import com.oplus.aiunit.vision.kcn;
import com.oplus.aiunit.vision.tho;
import com.oplus.aiunit.vision.xgn;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0000\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001aB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0084\u0001\u0010\u0018\u001a\u00020\u00172\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u0005\u001a\u00020\u00042H\u0010\u0016\u001aD\b\u0001\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0015\u0012\u0013\u0018\u00010\u0013¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000fH\u0086@¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001e\u001a\n \u001c*\u0004\u0018\u00010\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001d¨\u0006 "}, d2 = {"Lcom/heytap/health/video/thumbnail/TimelineThumbnailBatchLoader;", "", "Landroid/content/Context;", "context", "", "precise", "<init>", "(Landroid/content/Context;Z)V", "Landroid/net/Uri;", "uri", "", "timesUs", "", "targetWidth", "targetHeight", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "index", "Landroid/graphics/Bitmap;", "bitmap", "Lkotlin/coroutines/Continuation;", "onFrame", "", "b", "(Landroid/net/Uri;[JIIZLkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", "kotlin.jvm.PlatformType", "Landroid/content/Context;", "appContext", "c", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTimelineThumbnailBatchLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimelineThumbnailBatchLoader.kt\ncom/heytap/health/video/thumbnail/TimelineThumbnailBatchLoader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,97:1\n1#2:98\n*E\n"})
/* loaded from: classes10.dex */
public final class TimelineThumbnailBatchLoader {

    /* renamed from: a, reason: from kotlin metadata */
    public final boolean precise;

    /* renamed from: b, reason: from kotlin metadata */
    public final Context appContext;

    public TimelineThumbnailBatchLoader(@NotNull Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.precise = z;
        this.appContext = context.getApplicationContext();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:11:0x0034, B:27:0x00b5], limit reached: 125 */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0203 A[Catch: all -> 0x006b, TRY_ENTER, TRY_LEAVE, TryCatch #6 {all -> 0x006b, blocks: (B:14:0x0058, B:79:0x0203, B:94:0x0270), top: B:106:0x0032 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:82:0x0234 -> B:115:0x0243). Please report as a decompilation issue!!! */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(@NotNull Uri uri, @NotNull long[] jArr, int i, int i2, boolean z, @NotNull Function3<? super Integer, ? super Bitmap, ? super Continuation<? super Boolean>, ? extends Object> function3, @NotNull Continuation<? super Unit> continuation) throws Throwable {
        TimelineThumbnailBatchLoader$loadFrames$1 timelineThumbnailBatchLoader$loadFrames$1;
        Throwable th;
        MediaMetadataRetriever mediaMetadataRetriever;
        boolean z2;
        Function3<? super Integer, ? super Bitmap, ? super Continuation<? super Boolean>, ? extends Object> function32;
        MediaMetadataRetriever mediaMetadataRetriever2;
        Object obj;
        String str;
        long j;
        Uri uri2;
        String str2;
        long[] jArr2;
        Function3<? super Integer, ? super Bitmap, ? super Continuation<? super Boolean>, ? extends Object> function33;
        boolean z3;
        MediaMetadataRetriever mediaMetadataRetriever3;
        int i3;
        int length;
        Uri uri3;
        long j2;
        Throwable th2;
        long[] jArr3;
        int i4;
        int i5;
        Function3<? super Integer, ? super Bitmap, ? super Continuation<? super Boolean>, ? extends Object> function34;
        int i6;
        MediaMetadataRetriever mediaMetadataRetriever4;
        int i7;
        MediaMetadataRetriever mediaMetadataRetriever5;
        long[] jArr4 = jArr;
        int i8 = i;
        int i9 = i2;
        if (continuation instanceof TimelineThumbnailBatchLoader$loadFrames$1) {
            timelineThumbnailBatchLoader$loadFrames$1 = (TimelineThumbnailBatchLoader$loadFrames$1) continuation;
            int i10 = timelineThumbnailBatchLoader$loadFrames$1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                timelineThumbnailBatchLoader$loadFrames$1.label = i10 - Integer.MIN_VALUE;
            } else {
                timelineThumbnailBatchLoader$loadFrames$1 = new TimelineThumbnailBatchLoader$loadFrames$1(this, continuation);
            }
        }
        TimelineThumbnailBatchLoader$loadFrames$1 timelineThumbnailBatchLoader$loadFrames$12 = timelineThumbnailBatchLoader$loadFrames$1;
        Object objI = timelineThumbnailBatchLoader$loadFrames$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = timelineThumbnailBatchLoader$loadFrames$12.label;
        try {
            try {
            } catch (Throwable th3) {
                th = th3;
                mediaMetadataRetriever = i8;
            }
        } catch (Throwable th4) {
            Result.Companion companion = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th4));
        }
        if (i11 == 0) {
            ResultKt.throwOnFailure(objI);
            if (jArr4.length == 0) {
                return Unit.INSTANCE;
            }
            MediaMetadataRetriever mediaMetadataRetriever6 = new MediaMetadataRetriever();
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                mediaMetadataRetriever6.setDataSource(this.appContext, uri);
                VideoMetadata videoMetadataC = xgn.a.c(mediaMetadataRetriever6);
                Pair<Integer, Integer> pairB = kcn.a.b(i8, i9, videoMetadataC.getDisplayWidth(), videoMetadataC.getDisplayHeight());
                int iIntValue = pairB.component1().intValue();
                int iIntValue2 = pairB.component2().intValue();
                ExportGl exportGl = ExportGl.a;
                mediaMetadataRetriever2 = mediaMetadataRetriever6;
                str2 = "TimelineThumbnailBatch";
                j = jCurrentTimeMillis;
                z2 = z;
                function32 = function3;
                try {
                    try {
                        TimelineThumbnailBatchLoader$loadFrames$miss$1 timelineThumbnailBatchLoader$loadFrames$miss$1 = new TimelineThumbnailBatchLoader$loadFrames$miss$1(this, uri, iIntValue, iIntValue2, videoMetadataC, z2, jArr4, function32, null);
                        try {
                            timelineThumbnailBatchLoader$loadFrames$12.L$0 = SpillingKt.nullOutSpilledVariable(uri);
                            timelineThumbnailBatchLoader$loadFrames$12.L$1 = jArr4;
                            function32 = function3;
                            try {
                                timelineThumbnailBatchLoader$loadFrames$12.L$2 = function32;
                                timelineThumbnailBatchLoader$loadFrames$12.L$3 = mediaMetadataRetriever2;
                                timelineThumbnailBatchLoader$loadFrames$12.L$4 = SpillingKt.nullOutSpilledVariable(videoMetadataC);
                                timelineThumbnailBatchLoader$loadFrames$12.I$0 = i8;
                                timelineThumbnailBatchLoader$loadFrames$12.I$1 = i9;
                                z2 = z;
                                timelineThumbnailBatchLoader$loadFrames$12.Z$0 = z2;
                                timelineThumbnailBatchLoader$loadFrames$12.J$0 = j;
                                timelineThumbnailBatchLoader$loadFrames$12.I$2 = iIntValue;
                                timelineThumbnailBatchLoader$loadFrames$12.I$3 = iIntValue2;
                                timelineThumbnailBatchLoader$loadFrames$12.label = 1;
                                objI = exportGl.i(timelineThumbnailBatchLoader$loadFrames$miss$1, timelineThumbnailBatchLoader$loadFrames$12);
                                obj = coroutine_suspended;
                            } catch (Throwable th5) {
                                th = th5;
                                z2 = z;
                                str = str2;
                                obj = coroutine_suspended;
                                uri2 = uri;
                                i3 = i8;
                                tho.b(str, "timeline thumbs failed: " + th.getMessage());
                                length = jArr4.length;
                                uri3 = uri2;
                                j2 = j;
                                th2 = th;
                                jArr3 = jArr4;
                                i4 = i9;
                                i5 = 0;
                                function34 = function32;
                                i6 = i3;
                                mediaMetadataRetriever4 = mediaMetadataRetriever2;
                                if (i5 < length) {
                                }
                                Result.Companion companion2 = Result.INSTANCE;
                                mediaMetadataRetriever4.release();
                                Result.m4889constructorimpl(Unit.INSTANCE);
                                return Unit.INSTANCE;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            z2 = z;
                            function32 = function3;
                        }
                    } catch (Throwable th7) {
                        th = th7;
                    }
                } catch (CancellationException e) {
                    e = e;
                    throw e;
                }
            } catch (CancellationException e2) {
                e = e2;
                mediaMetadataRetriever2 = mediaMetadataRetriever6;
            } catch (Throwable th8) {
                th = th8;
                z2 = z;
                function32 = function3;
                mediaMetadataRetriever2 = mediaMetadataRetriever6;
                obj = coroutine_suspended;
                str = "TimelineThumbnailBatch";
                j = jCurrentTimeMillis;
            }
            if (objI != obj) {
                jArr2 = jArr4;
                function33 = function32;
                uri2 = uri;
                z3 = z2;
                mediaMetadataRetriever3 = mediaMetadataRetriever2;
                i7 = i8;
                int iIntValue3 = ((Number) objI).intValue();
                int length2 = jArr2.length;
                long jCurrentTimeMillis2 = System.currentTimeMillis() - j;
                StringBuilder sb = new StringBuilder();
                mediaMetadataRetriever5 = mediaMetadataRetriever3;
                sb.append("timeline thumbs codec sequential precise=");
                sb.append(z3);
                sb.append(": ");
                sb.append(length2);
                sb.append(" frames, miss=");
                sb.append(iIntValue3);
                sb.append(Consistents.SPLIT_DOS);
                sb.append(jCurrentTimeMillis2);
                sb.append("ms");
                str = str2;
                tho.a(str, sb.toString());
                Result.Companion companion3 = Result.INSTANCE;
                mediaMetadataRetriever5.release();
                Result.m4889constructorimpl(Unit.INSTANCE);
                return Unit.INSTANCE;
            }
            return obj;
        }
        if (i11 == 1) {
            long j3 = timelineThumbnailBatchLoader$loadFrames$12.J$0;
            z3 = timelineThumbnailBatchLoader$loadFrames$12.Z$0;
            int i12 = timelineThumbnailBatchLoader$loadFrames$12.I$1;
            int i13 = timelineThumbnailBatchLoader$loadFrames$12.I$0;
            mediaMetadataRetriever3 = (MediaMetadataRetriever) timelineThumbnailBatchLoader$loadFrames$12.L$3;
            function33 = (Function3) timelineThumbnailBatchLoader$loadFrames$12.L$2;
            jArr2 = (long[]) timelineThumbnailBatchLoader$loadFrames$12.L$1;
            uri2 = (Uri) timelineThumbnailBatchLoader$loadFrames$12.L$0;
            try {
                ResultKt.throwOnFailure(objI);
                i9 = i12;
                i7 = i13;
                str2 = "TimelineThumbnailBatch";
                obj = coroutine_suspended;
                j = j3;
                try {
                    int iIntValue32 = ((Number) objI).intValue();
                    int length22 = jArr2.length;
                    long jCurrentTimeMillis22 = System.currentTimeMillis() - j;
                    StringBuilder sb2 = new StringBuilder();
                    mediaMetadataRetriever5 = mediaMetadataRetriever3;
                    try {
                        try {
                            sb2.append("timeline thumbs codec sequential precise=");
                            sb2.append(z3);
                            sb2.append(": ");
                            sb2.append(length22);
                            sb2.append(" frames, miss=");
                            sb2.append(iIntValue32);
                            sb2.append(Consistents.SPLIT_DOS);
                            sb2.append(jCurrentTimeMillis22);
                            sb2.append("ms");
                            str = str2;
                            try {
                                tho.a(str, sb2.toString());
                                Result.Companion companion32 = Result.INSTANCE;
                                mediaMetadataRetriever5.release();
                                Result.m4889constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th9) {
                                th = th9;
                                long[] jArr5 = jArr2;
                                function32 = function33;
                                jArr4 = jArr5;
                                mediaMetadataRetriever2 = mediaMetadataRetriever5;
                                z2 = z3;
                                i3 = i7;
                                try {
                                    tho.b(str, "timeline thumbs failed: " + th.getMessage());
                                    length = jArr4.length;
                                    uri3 = uri2;
                                    j2 = j;
                                    th2 = th;
                                    jArr3 = jArr4;
                                    i4 = i9;
                                    i5 = 0;
                                    function34 = function32;
                                    i6 = i3;
                                    mediaMetadataRetriever4 = mediaMetadataRetriever2;
                                    if (i5 < length) {
                                    }
                                    Result.Companion companion22 = Result.INSTANCE;
                                    mediaMetadataRetriever4.release();
                                    Result.m4889constructorimpl(Unit.INSTANCE);
                                    return Unit.INSTANCE;
                                } catch (Throwable th10) {
                                    th = th10;
                                    mediaMetadataRetriever = mediaMetadataRetriever2;
                                    Result.Companion companion4 = Result.INSTANCE;
                                    mediaMetadataRetriever.release();
                                    Result.m4889constructorimpl(Unit.INSTANCE);
                                    throw th;
                                }
                            }
                        } catch (Throwable th11) {
                            th = th11;
                            str = str2;
                            long[] jArr52 = jArr2;
                            function32 = function33;
                            jArr4 = jArr52;
                            mediaMetadataRetriever2 = mediaMetadataRetriever5;
                            z2 = z3;
                            i3 = i7;
                            tho.b(str, "timeline thumbs failed: " + th.getMessage());
                            length = jArr4.length;
                            uri3 = uri2;
                            j2 = j;
                            th2 = th;
                            jArr3 = jArr4;
                            i4 = i9;
                            i5 = 0;
                            function34 = function32;
                            i6 = i3;
                            mediaMetadataRetriever4 = mediaMetadataRetriever2;
                            if (i5 < length) {
                            }
                            Result.Companion companion222 = Result.INSTANCE;
                            mediaMetadataRetriever4.release();
                            Result.m4889constructorimpl(Unit.INSTANCE);
                            return Unit.INSTANCE;
                        }
                    } catch (CancellationException e3) {
                        e = e3;
                        throw e;
                    }
                } catch (CancellationException e4) {
                    e = e4;
                    mediaMetadataRetriever5 = mediaMetadataRetriever3;
                } catch (Throwable th12) {
                    th = th12;
                    mediaMetadataRetriever5 = mediaMetadataRetriever3;
                }
            } catch (CancellationException e5) {
                throw e5;
            } catch (Throwable th13) {
                th = th13;
                function32 = function33;
                jArr4 = jArr2;
                i9 = i12;
                i3 = i13;
                mediaMetadataRetriever2 = mediaMetadataRetriever3;
                z2 = z3;
                obj = coroutine_suspended;
                str = "TimelineThumbnailBatch";
                j = j3;
                tho.b(str, "timeline thumbs failed: " + th.getMessage());
                length = jArr4.length;
                uri3 = uri2;
                j2 = j;
                th2 = th;
                jArr3 = jArr4;
                i4 = i9;
                i5 = 0;
                function34 = function32;
                i6 = i3;
                mediaMetadataRetriever4 = mediaMetadataRetriever2;
                if (i5 < length) {
                }
                Result.Companion companion2222 = Result.INSTANCE;
                mediaMetadataRetriever4.release();
                Result.m4889constructorimpl(Unit.INSTANCE);
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
        if (i11 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        int i14 = timelineThumbnailBatchLoader$loadFrames$12.I$3;
        int i15 = timelineThumbnailBatchLoader$loadFrames$12.I$2;
        long j4 = timelineThumbnailBatchLoader$loadFrames$12.J$0;
        boolean z4 = timelineThumbnailBatchLoader$loadFrames$12.Z$0;
        int i16 = timelineThumbnailBatchLoader$loadFrames$12.I$1;
        int i17 = timelineThumbnailBatchLoader$loadFrames$12.I$0;
        Throwable th14 = (Throwable) timelineThumbnailBatchLoader$loadFrames$12.L$4;
        MediaMetadataRetriever mediaMetadataRetriever7 = (MediaMetadataRetriever) timelineThumbnailBatchLoader$loadFrames$12.L$3;
        Function3<? super Integer, ? super Bitmap, ? super Continuation<? super Boolean>, ? extends Object> function35 = (Function3) timelineThumbnailBatchLoader$loadFrames$12.L$2;
        jArr3 = (long[]) timelineThumbnailBatchLoader$loadFrames$12.L$1;
        Uri uri4 = (Uri) timelineThumbnailBatchLoader$loadFrames$12.L$0;
        ResultKt.throwOnFailure(objI);
        int i18 = i14;
        obj = coroutine_suspended;
        TimelineThumbnailBatchLoader$loadFrames$1 timelineThumbnailBatchLoader$loadFrames$13 = timelineThumbnailBatchLoader$loadFrames$12;
        Function3<? super Integer, ? super Bitmap, ? super Continuation<? super Boolean>, ? extends Object> function36 = function35;
        MediaMetadataRetriever mediaMetadataRetriever8 = mediaMetadataRetriever7;
        Throwable th15 = th14;
        int i19 = i17;
        int i20 = i16;
        boolean z5 = z4;
        long j5 = j4;
        Uri uri5 = uri4;
        try {
            if (((Boolean) objI).booleanValue()) {
                i5 = i15 + 1;
                length = i18;
                uri3 = uri5;
                j2 = j5;
                z2 = z5;
                i4 = i20;
                i6 = i19;
                th2 = th15;
                mediaMetadataRetriever4 = mediaMetadataRetriever8;
                function34 = function36;
                timelineThumbnailBatchLoader$loadFrames$12 = timelineThumbnailBatchLoader$loadFrames$13;
                if (i5 < length) {
                    Integer numBoxInt = Boxing.boxInt(i5);
                    timelineThumbnailBatchLoader$loadFrames$12.L$0 = SpillingKt.nullOutSpilledVariable(uri3);
                    timelineThumbnailBatchLoader$loadFrames$12.L$1 = SpillingKt.nullOutSpilledVariable(jArr3);
                    timelineThumbnailBatchLoader$loadFrames$12.L$2 = function34;
                    timelineThumbnailBatchLoader$loadFrames$12.L$3 = mediaMetadataRetriever4;
                    timelineThumbnailBatchLoader$loadFrames$12.L$4 = SpillingKt.nullOutSpilledVariable(th2);
                    timelineThumbnailBatchLoader$loadFrames$12.I$0 = i6;
                    timelineThumbnailBatchLoader$loadFrames$12.I$1 = i4;
                    timelineThumbnailBatchLoader$loadFrames$12.Z$0 = z2;
                    timelineThumbnailBatchLoader$loadFrames$12.J$0 = j2;
                    timelineThumbnailBatchLoader$loadFrames$12.I$2 = i5;
                    timelineThumbnailBatchLoader$loadFrames$12.I$3 = length;
                    timelineThumbnailBatchLoader$loadFrames$12.label = 2;
                    Object objInvoke = function34.invoke(numBoxInt, null, timelineThumbnailBatchLoader$loadFrames$12);
                    if (objInvoke != obj) {
                        int i21 = length;
                        i15 = i5;
                        objI = objInvoke;
                        timelineThumbnailBatchLoader$loadFrames$13 = timelineThumbnailBatchLoader$loadFrames$12;
                        function36 = function34;
                        mediaMetadataRetriever8 = mediaMetadataRetriever4;
                        th15 = th2;
                        i19 = i6;
                        i20 = i4;
                        z5 = z2;
                        j5 = j2;
                        uri5 = uri3;
                        i18 = i21;
                        if (((Boolean) objI).booleanValue()) {
                            mediaMetadataRetriever4 = mediaMetadataRetriever8;
                        }
                    }
                    return obj;
                }
                Result.Companion companion22222 = Result.INSTANCE;
                mediaMetadataRetriever4.release();
                Result.m4889constructorimpl(Unit.INSTANCE);
                return Unit.INSTANCE;
            }
        } catch (Throwable th16) {
            th = th16;
            mediaMetadataRetriever = mediaMetadataRetriever8;
            try {
                Result.Companion companion42 = Result.INSTANCE;
                mediaMetadataRetriever.release();
                Result.m4889constructorimpl(Unit.INSTANCE);
                throw th;
            } catch (Throwable th17) {
                Result.Companion companion5 = Result.INSTANCE;
                Result.m4889constructorimpl(ResultKt.createFailure(th17));
                throw th;
            }
        }
    }
}
