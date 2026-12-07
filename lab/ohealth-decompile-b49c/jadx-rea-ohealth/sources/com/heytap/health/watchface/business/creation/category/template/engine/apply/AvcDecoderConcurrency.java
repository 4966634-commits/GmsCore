package com.heytap.health.watchface.business.creation.category.template.engine.apply;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.net.Uri;
import android.view.Surface;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.common.MimeTypes;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.oplus.aiunit.vision.hnp;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0086@¢\u0006\u0004\b\n\u0010\u000bJ1\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\f2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/AvcDecoderConcurrency;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "Landroid/net/Uri;", "uris", "", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/content/Context;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Pair;", "g", "(Landroid/content/Context;Ljava/util/List;)Lkotlin/Pair;", "uri", "j", "(Landroid/content/Context;Landroid/net/Uri;)Lkotlin/Pair;", "size", "e", "(I)I", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(II)I", "d", "()I", DataCollection.COUNT, "", "f", "(III)Z", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAvcDecoderConcurrency.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AvcDecoderConcurrency.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/AvcDecoderConcurrency\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,154:1\n1#2:155\n1310#3:156\n12637#3,2:157\n1311#3:159\n1869#4,2:160\n1869#4,2:162\n1869#4,2:164\n1869#4,2:166\n1869#4,2:168\n1869#4,2:170\n1869#4,2:172\n1869#4,2:174\n1869#4,2:176\n*S KotlinDebug\n*F\n+ 1 AvcDecoderConcurrency.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/AvcDecoderConcurrency\n*L\n97#1:156\n99#1:157,2\n97#1:159\n148#1:160,2\n149#1:162,2\n150#1:164,2\n149#1:166,2\n150#1:168,2\n149#1:170,2\n150#1:172,2\n149#1:174,2\n150#1:176,2\n*E\n"})
/* loaded from: classes2.dex */
public final class AvcDecoderConcurrency {

    @NotNull
    public static final AvcDecoderConcurrency a = new AvcDecoderConcurrency();

    public final int d() {
        MediaCodecInfo mediaCodecInfo;
        int maxSupportedInstances;
        MediaCodecInfo[] codecInfos = new MediaCodecList(0).getCodecInfos();
        Intrinsics.checkNotNull(codecInfos);
        int length = codecInfos.length;
        int i = 0;
        loop0: while (true) {
            if (i >= length) {
                mediaCodecInfo = null;
                break;
            }
            mediaCodecInfo = codecInfos[i];
            if (!mediaCodecInfo.isEncoder()) {
                String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
                Intrinsics.checkNotNullExpressionValue(supportedTypes, "getSupportedTypes(...)");
                for (String str : supportedTypes) {
                    if (StringsKt.equals(str, MimeTypes.VIDEO_H264, true)) {
                        break loop0;
                    }
                }
            }
            i++;
        }
        if (mediaCodecInfo != null && (maxSupportedInstances = mediaCodecInfo.getCapabilitiesForType(MimeTypes.VIDEO_H264).getMaxSupportedInstances()) > 0) {
            return maxSupportedInstances;
        }
        return 4;
    }

    public final int e(int size) {
        if (size > 0) {
            return size % 2 == 0 ? size : size + 1;
        }
        throw new IllegalArgumentException(("avc probe size=" + size).toString());
    }

    public final boolean f(int count, int width, int height) {
        ArrayList<MediaCodec> arrayList = new ArrayList(count);
        ArrayList<Surface> arrayList2 = new ArrayList(count);
        ArrayList<SurfaceTexture> arrayList3 = new ArrayList(count);
        for (int i = 0; i < count; i++) {
            try {
                SurfaceTexture surfaceTexture = new SurfaceTexture(false);
                surfaceTexture.setDefaultBufferSize(width, height);
                Surface surface = new Surface(surfaceTexture);
                arrayList3.add(surfaceTexture);
                arrayList2.add(surface);
                MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(MimeTypes.VIDEO_H264, width, height);
                Intrinsics.checkNotNullExpressionValue(mediaFormatCreateVideoFormat, "createVideoFormat(...)");
                MediaCodec mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(MimeTypes.VIDEO_H264);
                Intrinsics.checkNotNullExpressionValue(mediaCodecCreateDecoderByType, "createDecoderByType(...)");
                arrayList.add(mediaCodecCreateDecoderByType);
                try {
                    mediaCodecCreateDecoderByType.configure(mediaFormatCreateVideoFormat, surface, (MediaCrypto) null, 0);
                    mediaCodecCreateDecoderByType.start();
                } catch (MediaCodec.CodecException e) {
                    if (e.getErrorCode() != 1100 && !e.isTransient()) {
                        throw new IllegalStateException("avc probe failed count=" + count + " size=" + width + "x" + height + " code=" + e.getErrorCode(), e);
                    }
                    hnp.d("AvcDecoderConcurrency", "avc probe miss count=" + count + " size=" + width + "x" + height + " code=" + e.getErrorCode() + " transient=" + e.isTransient());
                    for (MediaCodec mediaCodec : arrayList) {
                        Result.Companion companion = Result.INSTANCE;
                        mediaCodec.release();
                        Result.m4889constructorimpl(Unit.INSTANCE);
                    }
                    for (Surface surface2 : arrayList2) {
                        Result.Companion companion2 = Result.INSTANCE;
                        surface2.release();
                        Result.m4889constructorimpl(Unit.INSTANCE);
                    }
                    for (SurfaceTexture surfaceTexture2 : arrayList3) {
                        Result.Companion companion3 = Result.INSTANCE;
                        surfaceTexture2.release();
                        Result.m4889constructorimpl(Unit.INSTANCE);
                    }
                    return false;
                }
            } catch (Throwable th) {
                for (MediaCodec mediaCodec2 : arrayList) {
                    try {
                        Result.Companion companion4 = Result.INSTANCE;
                        mediaCodec2.release();
                        Result.m4889constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        Result.Companion companion5 = Result.INSTANCE;
                        Result.m4889constructorimpl(ResultKt.createFailure(th2));
                    }
                }
                for (Surface surface3 : arrayList2) {
                    try {
                        Result.Companion companion6 = Result.INSTANCE;
                        surface3.release();
                        Result.m4889constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th3) {
                        Result.Companion companion7 = Result.INSTANCE;
                        Result.m4889constructorimpl(ResultKt.createFailure(th3));
                    }
                }
                for (SurfaceTexture surfaceTexture3 : arrayList3) {
                    try {
                        Result.Companion companion8 = Result.INSTANCE;
                        surfaceTexture3.release();
                        Result.m4889constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th4) {
                        Result.Companion companion9 = Result.INSTANCE;
                        Result.m4889constructorimpl(ResultKt.createFailure(th4));
                    }
                }
                throw th;
            }
        }
        for (MediaCodec mediaCodec3 : arrayList) {
            try {
                Result.Companion companion10 = Result.INSTANCE;
                mediaCodec3.release();
                Result.m4889constructorimpl(Unit.INSTANCE);
            } catch (Throwable th5) {
                Result.Companion companion11 = Result.INSTANCE;
                Result.m4889constructorimpl(ResultKt.createFailure(th5));
            }
        }
        for (Surface surface4 : arrayList2) {
            try {
                Result.Companion companion12 = Result.INSTANCE;
                surface4.release();
                Result.m4889constructorimpl(Unit.INSTANCE);
            } catch (Throwable th6) {
                Result.Companion companion13 = Result.INSTANCE;
                Result.m4889constructorimpl(ResultKt.createFailure(th6));
            }
        }
        for (SurfaceTexture surfaceTexture4 : arrayList3) {
            try {
                Result.Companion companion14 = Result.INSTANCE;
                surfaceTexture4.release();
                Result.m4889constructorimpl(Unit.INSTANCE);
            } catch (Throwable th7) {
                Result.Companion companion15 = Result.INSTANCE;
                Result.m4889constructorimpl(ResultKt.createFailure(th7));
            }
        }
        return true;
    }

    public final Pair<Integer, Integer> g(Context context, List<? extends Uri> uris) {
        if (uris.isEmpty()) {
            throw new IllegalArgumentException("avc probe has no playback uri");
        }
        Iterator it = CollectionsKt.distinct(uris).iterator();
        int i = 0;
        long j = 0;
        int i2 = 0;
        while (it.hasNext()) {
            Pair<Integer, Integer> pairJ = j(context, (Uri) it.next());
            int iIntValue = pairJ.component1().intValue();
            int iIntValue2 = pairJ.component2().intValue();
            long j2 = iIntValue * iIntValue2;
            if (j2 > j) {
                i2 = iIntValue2;
                i = iIntValue;
                j = j2;
            }
        }
        return TuplesKt.to(Integer.valueOf(i), Integer.valueOf(i2));
    }

    @Nullable
    public final Object h(@NotNull Context context, @NotNull List<? extends Uri> list, @NotNull Continuation<? super Integer> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AvcDecoderConcurrency$measure$2(context, list, null), continuation);
    }

    public final int i(int width, int height) {
        for (int iCoerceIn = RangesKt.coerceIn(d(), 1, 4); iCoerceIn > 0; iCoerceIn--) {
            if (f(iCoerceIn, width, height)) {
                return iCoerceIn;
            }
        }
        return 0;
    }

    public final Pair<Integer, Integer> j(Context context, Uri uri) {
        MediaExtractor mediaExtractor = new MediaExtractor();
        try {
            mediaExtractor.setDataSource(context.getApplicationContext(), uri, (Map<String, String>) null);
            int trackCount = mediaExtractor.getTrackCount();
            for (int i = 0; i < trackCount; i++) {
                MediaFormat trackFormat = mediaExtractor.getTrackFormat(i);
                Intrinsics.checkNotNullExpressionValue(trackFormat, "getTrackFormat(...)");
                String string = trackFormat.getString("mime");
                if (string == null) {
                    string = "";
                }
                if (StringsKt.startsWith$default(string, "video/", false, 2, (Object) null)) {
                    if (!trackFormat.containsKey("width") || !trackFormat.containsKey(DBTableConstants.DBFamilyMemberInfoTable.HEIGHT)) {
                        throw new IllegalStateException(("coded size missing uri=" + uri).toString());
                    }
                    int integer = trackFormat.getInteger("width");
                    int integer2 = trackFormat.getInteger(DBTableConstants.DBFamilyMemberInfoTable.HEIGHT);
                    if (integer > 0 && integer2 > 0) {
                        Pair<Integer, Integer> pair = TuplesKt.to(Integer.valueOf(integer), Integer.valueOf(integer2));
                        mediaExtractor.release();
                        return pair;
                    }
                    throw new IllegalStateException(("coded size missing uri=" + uri).toString());
                }
            }
            throw new IllegalStateException(("no video track uri=" + uri).toString());
        } catch (Throwable th) {
            mediaExtractor.release();
            throw th;
        }
    }
}
