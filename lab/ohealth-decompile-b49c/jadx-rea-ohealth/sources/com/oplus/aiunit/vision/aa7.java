package com.oplus.aiunit.vision;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.view.Surface;
import androidx.media3.common.MimeTypes;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalAchievement;
import com.oplus.aiunit.vision.ba7;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JO\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00122\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J]\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\n2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001e\u001a\u00020\u001d*\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/oplus/aiunit/vision/aa7;", "", "<init>", "()V", "", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "fps", "Landroid/media/MediaFormat;", "sourceFormat", "", "outputSdr", "bitrateBps", "allowHevcFallback", "packSourceProfile", "Landroid/media/MediaCodec;", "g", "(IIILandroid/media/MediaFormat;ZIZZ)Landroid/media/MediaCodec;", "", "", "f", "(ZZ)Ljava/util/List;", "mime", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;II)Ljava/util/List;", "Lcom/oplus/aiunit/vision/ba7$b;", "profileLevel", "e", "(Ljava/lang/String;IIILandroid/media/MediaFormat;ZIZLcom/oplus/aiunit/vision/ba7$b;)Landroid/media/MediaFormat;", "", "d", "(Landroid/media/MediaFormat;Lcom/oplus/aiunit/vision/ba7$b;)V", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExportEncoderFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExportEncoderFactory.kt\ncom/heytap/health/video/internal/export/ExportEncoderFactory\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,189:1\n1#2:190\n12637#3,2:191\n*S KotlinDebug\n*F\n+ 1 ExportEncoderFactory.kt\ncom/heytap/health/video/internal/export/ExportEncoderFactory\n*L\n102#1:191,2\n*E\n"})
/* loaded from: classes10.dex */
public final class aa7 {

    @NotNull
    public static final aa7 a = new aa7();

    public static final boolean i(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isEncoder();
    }

    public static final boolean j(String str, MediaCodecInfo mediaCodecInfo) {
        String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
        Intrinsics.checkNotNullExpressionValue(supportedTypes, "getSupportedTypes(...)");
        for (String str2 : supportedTypes) {
            if (StringsKt.equals(str2, str, true)) {
                return true;
            }
        }
        return false;
    }

    public static final String k(int i, int i2, String str, MediaCodecInfo mediaCodecInfo) {
        Object objM4889constructorimpl;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(mediaCodecInfo.getCapabilitiesForType(str));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = null;
        }
        MediaCodecInfo.CodecCapabilities codecCapabilities = (MediaCodecInfo.CodecCapabilities) objM4889constructorimpl;
        if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null || !videoCapabilities.isSizeSupported(i, i2)) {
            return null;
        }
        int[] colorFormats = codecCapabilities.colorFormats;
        Intrinsics.checkNotNullExpressionValue(colorFormats, "colorFormats");
        if (ArraysKt.contains(colorFormats, 2130708361)) {
            return mediaCodecInfo.getName();
        }
        return null;
    }

    public final void d(MediaFormat mediaFormat, ba7.Selection selection) {
        if (selection == null) {
            return;
        }
        mediaFormat.setInteger("profile", selection.getProfile());
        mediaFormat.setInteger(DBPhysicalMentalAchievement.LEVEL, selection.getLevel());
    }

    public final MediaFormat e(String mime, int width, int height, int fps, MediaFormat sourceFormat, boolean outputSdr, int bitrateBps, boolean packSourceProfile, ba7.Selection profileLevel) {
        Object objM4889constructorimpl;
        int iCoerceAtLeast = RangesKt.coerceAtLeast(fps, 1);
        float f = packSourceProfile ? 1.0f / iCoerceAtLeast : 1.0f;
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(mime, width, height);
        Intrinsics.checkNotNullExpressionValue(mediaFormatCreateVideoFormat, "createVideoFormat(...)");
        mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
        mediaFormatCreateVideoFormat.setInteger("bitrate", bitrateBps);
        mediaFormatCreateVideoFormat.setInteger("frame-rate", iCoerceAtLeast);
        try {
            Result.Companion companion = Result.INSTANCE;
            mediaFormatCreateVideoFormat.setInteger("bitrate-mode", 1);
            Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        try {
            mediaFormatCreateVideoFormat.setFloat("i-frame-interval", f);
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m4892exceptionOrNullimpl(objM4889constructorimpl) != null) {
            mediaFormatCreateVideoFormat.setInteger("i-frame-interval", !packSourceProfile ? 1 : 0);
        }
        if (outputSdr) {
            mediaFormatCreateVideoFormat.setInteger("color-standard", 1);
            mediaFormatCreateVideoFormat.setInteger("color-transfer", 3);
            mediaFormatCreateVideoFormat.setInteger("color-range", 2);
        } else {
            if (sourceFormat.containsKey("color-standard")) {
                mediaFormatCreateVideoFormat.setInteger("color-standard", sourceFormat.getInteger("color-standard"));
            }
            if (sourceFormat.containsKey("color-transfer")) {
                mediaFormatCreateVideoFormat.setInteger("color-transfer", sourceFormat.getInteger("color-transfer"));
            }
            if (sourceFormat.containsKey("color-range")) {
                mediaFormatCreateVideoFormat.setInteger("color-range", sourceFormat.getInteger("color-range"));
            }
        }
        a.d(mediaFormatCreateVideoFormat, profileLevel);
        return mediaFormatCreateVideoFormat;
    }

    public final List<String> f(boolean outputSdr, boolean allowHevcFallback) {
        return !outputSdr ? CollectionsKt.listOf(MimeTypes.VIDEO_H265) : allowHevcFallback ? CollectionsKt.listOf((Object[]) new String[]{MimeTypes.VIDEO_H264, MimeTypes.VIDEO_H265}) : CollectionsKt.listOf(MimeTypes.VIDEO_H264);
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x01b0 A[Catch: all -> 0x01b6, TryCatch #6 {all -> 0x01b6, blocks: (B:89:0x01ac, B:91:0x01b0, B:95:0x01b9), top: B:114:0x01ac }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01b8  */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final MediaCodec g(int width, int height, int fps, @NotNull MediaFormat sourceFormat, boolean outputSdr, int bitrateBps, boolean allowHevcFallback, boolean packSourceProfile) throws IOException {
        boolean z;
        List<String> listF;
        String str;
        String str2;
        String str3;
        MediaCodec mediaCodec;
        MediaCodec mediaCodecCreateByCodecName;
        Exception exc;
        String str4;
        Unit unit;
        Object objM4889constructorimpl;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        String str5;
        boolean z2;
        Integer numValueOf;
        Integer numValueOf2;
        StringBuilder sb;
        aa7 aa7Var = this;
        int i = width;
        int i2 = height;
        MediaFormat sourceFormat2 = sourceFormat;
        Intrinsics.checkNotNullParameter(sourceFormat2, "sourceFormat");
        if (packSourceProfile) {
            listF = CollectionsKt.listOf(MimeTypes.VIDEO_H264);
            z = outputSdr;
        } else {
            z = outputSdr;
            listF = aa7Var.f(z, allowHevcFallback);
        }
        List<String> list = listF;
        Iterator<String> it = list.iterator();
        Exception exc2 = null;
        while (it.hasNext()) {
            String next = it.next();
            for (String str6 : aa7Var.h(next, i, i2)) {
                if (str6 != null) {
                    try {
                        mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str6);
                    } catch (Exception e) {
                        e = e;
                        str = " ";
                        str2 = " codec=";
                        str3 = "ExportEncoderFactory";
                        mediaCodec = null;
                        exc = e;
                        str4 = str6;
                        tho.e(str3, "encoder configure failed mime=" + next + str2 + str4 + str + i + "x" + i2 + ": " + exc.getMessage());
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            if (mediaCodec == null) {
                            }
                            Result.m4889constructorimpl(unit);
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.INSTANCE;
                            Result.m4889constructorimpl(ResultKt.createFailure(th));
                        }
                        aa7Var = this;
                        sourceFormat2 = sourceFormat;
                        z = outputSdr;
                        exc2 = exc;
                    }
                } else {
                    try {
                        mediaCodecCreateByCodecName = MediaCodec.createEncoderByType(next);
                    } catch (Exception e2) {
                        str = " ";
                        str2 = " codec=";
                        str3 = "ExportEncoderFactory";
                        str4 = str6;
                        exc = e2;
                        mediaCodec = null;
                        tho.e(str3, "encoder configure failed mime=" + next + str2 + str4 + str + i + "x" + i2 + ": " + exc.getMessage());
                        Result.Companion companion3 = Result.INSTANCE;
                        if (mediaCodec == null) {
                        }
                        Result.m4889constructorimpl(unit);
                        aa7Var = this;
                        sourceFormat2 = sourceFormat;
                        z = outputSdr;
                        exc2 = exc;
                    }
                }
                MediaCodec mediaCodec2 = mediaCodecCreateByCodecName;
                try {
                    Result.Companion companion4 = Result.INSTANCE;
                    objM4889constructorimpl = Result.m4889constructorimpl(mediaCodec2.getCodecInfo().getCapabilitiesForType(next));
                } catch (Throwable th2) {
                    Result.Companion companion5 = Result.INSTANCE;
                    objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th2));
                }
                if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
                    objM4889constructorimpl = null;
                }
                try {
                    MediaCodecInfo.CodecCapabilities codecCapabilities = (MediaCodecInfo.CodecCapabilities) objM4889constructorimpl;
                    ba7 ba7Var = ba7.a;
                    if (codecCapabilities != null) {
                        try {
                            codecProfileLevelArr = codecCapabilities.profileLevels;
                        } catch (Exception e3) {
                            e = e3;
                            mediaCodec = mediaCodec2;
                            str = " ";
                            str2 = " codec=";
                            str3 = "ExportEncoderFactory";
                            exc = e;
                            str4 = str6;
                            tho.e(str3, "encoder configure failed mime=" + next + str2 + str4 + str + i + "x" + i2 + ": " + exc.getMessage());
                            Result.Companion companion32 = Result.INSTANCE;
                            if (mediaCodec == null) {
                            }
                            Result.m4889constructorimpl(unit);
                            aa7Var = this;
                            sourceFormat2 = sourceFormat;
                            z = outputSdr;
                            exc2 = exc;
                        }
                    } else {
                        codecProfileLevelArr = null;
                    }
                    if (packSourceProfile && Intrinsics.areEqual(next, MimeTypes.VIDEO_H264)) {
                        str5 = "ExportEncoderFactory";
                        z2 = true;
                    } else {
                        str5 = "ExportEncoderFactory";
                        z2 = false;
                    }
                    int i3 = i;
                    int i4 = i2;
                    String str7 = next;
                    try {
                        ba7.Selection selectionA = ba7Var.a(str7, codecProfileLevelArr, i3, i4, fps, z, z2);
                        i2 = height;
                        next = str7;
                        i = width;
                        try {
                            MediaFormat mediaFormatE = aa7Var.e(next, i, i2, fps, sourceFormat2, outputSdr, bitrateBps, packSourceProfile, selectionA);
                            mediaCodec = mediaCodec2;
                            try {
                                mediaCodec.configure(mediaFormatE, (Surface) null, (MediaCrypto) null, 1);
                                str4 = str6;
                                String str8 = str4 == null ? "default" : str4;
                                if (selectionA != null) {
                                    try {
                                        numValueOf = Integer.valueOf(selectionA.getProfile());
                                    } catch (Exception e4) {
                                        exc = e4;
                                        str = " ";
                                        str2 = " codec=";
                                        str3 = str5;
                                        tho.e(str3, "encoder configure failed mime=" + next + str2 + str4 + str + i + "x" + i2 + ": " + exc.getMessage());
                                        Result.Companion companion322 = Result.INSTANCE;
                                        if (mediaCodec == null) {
                                        }
                                        Result.m4889constructorimpl(unit);
                                        aa7Var = this;
                                        sourceFormat2 = sourceFormat;
                                        z = outputSdr;
                                        exc2 = exc;
                                    }
                                } else {
                                    numValueOf = null;
                                }
                                numValueOf2 = selectionA != null ? Integer.valueOf(selectionA.getLevel()) : null;
                                try {
                                    sb = new StringBuilder();
                                    sb.append("encoder ready mime=");
                                    sb.append(next);
                                    str2 = " codec=";
                                    try {
                                        sb.append(str2);
                                        sb.append(str8);
                                        str = " ";
                                    } catch (Exception e5) {
                                        e = e5;
                                        str = " ";
                                    }
                                } catch (Exception e6) {
                                    e = e6;
                                    str = " ";
                                    str2 = " codec=";
                                    str3 = str5;
                                    exc = e;
                                    tho.e(str3, "encoder configure failed mime=" + next + str2 + str4 + str + i + "x" + i2 + ": " + exc.getMessage());
                                    Result.Companion companion3222 = Result.INSTANCE;
                                    if (mediaCodec == null) {
                                        mediaCodec.release();
                                        unit = Unit.INSTANCE;
                                    } else {
                                        unit = null;
                                    }
                                    Result.m4889constructorimpl(unit);
                                    aa7Var = this;
                                    sourceFormat2 = sourceFormat;
                                    z = outputSdr;
                                    exc2 = exc;
                                }
                            } catch (Exception e7) {
                                e = e7;
                                str4 = str6;
                            }
                        } catch (Exception e8) {
                            e = e8;
                            mediaCodec = mediaCodec2;
                            str4 = str6;
                            str = " ";
                            str2 = " codec=";
                            str3 = str5;
                            exc = e;
                            tho.e(str3, "encoder configure failed mime=" + next + str2 + str4 + str + i + "x" + i2 + ": " + exc.getMessage());
                            Result.Companion companion32222 = Result.INSTANCE;
                            if (mediaCodec == null) {
                            }
                            Result.m4889constructorimpl(unit);
                            aa7Var = this;
                            sourceFormat2 = sourceFormat;
                            z = outputSdr;
                            exc2 = exc;
                        }
                        try {
                            sb.append(str);
                            sb.append(i);
                            sb.append("x");
                            sb.append(i2);
                            sb.append(" profile=");
                            sb.append(numValueOf);
                            sb.append(" level=");
                            sb.append(numValueOf2);
                            str3 = str5;
                        } catch (Exception e9) {
                            e = e9;
                            str3 = str5;
                            exc = e;
                            tho.e(str3, "encoder configure failed mime=" + next + str2 + str4 + str + i + "x" + i2 + ": " + exc.getMessage());
                            Result.Companion companion322222 = Result.INSTANCE;
                            if (mediaCodec == null) {
                            }
                            Result.m4889constructorimpl(unit);
                            aa7Var = this;
                            sourceFormat2 = sourceFormat;
                            z = outputSdr;
                            exc2 = exc;
                        }
                    } catch (Exception e10) {
                        e = e10;
                        mediaCodec = mediaCodec2;
                        next = str7;
                        i = i3;
                        i2 = i4;
                    }
                } catch (Exception e11) {
                    e = e11;
                    mediaCodec = mediaCodec2;
                    str = " ";
                    str2 = " codec=";
                    str3 = "ExportEncoderFactory";
                    str4 = str6;
                }
                try {
                    tho.d(str3, sb.toString());
                    return mediaCodec;
                } catch (Exception e12) {
                    e = e12;
                    exc = e;
                    tho.e(str3, "encoder configure failed mime=" + next + str2 + str4 + str + i + "x" + i2 + ": " + exc.getMessage());
                    Result.Companion companion3222222 = Result.INSTANCE;
                    if (mediaCodec == null) {
                    }
                    Result.m4889constructorimpl(unit);
                    aa7Var = this;
                    sourceFormat2 = sourceFormat;
                    z = outputSdr;
                    exc2 = exc;
                }
            }
            aa7Var = this;
            sourceFormat2 = sourceFormat;
            z = outputSdr;
        }
        throw new IllegalStateException("无法创建 " + i + "x" + i2 + " 视频编码器（已尝试 " + CollectionsKt.joinToString$default(list, null, null, null, 0, null, null, 63, null) + "）", exc2);
    }

    public final List<String> h(final String mime, final int width, final int height) {
        MediaCodecInfo[] codecInfos = new MediaCodecList(0).getCodecInfos();
        Intrinsics.checkNotNullExpressionValue(codecInfos, "getCodecInfos(...)");
        List<String> list = SequencesKt.toList(SequencesKt.distinct(SequencesKt.mapNotNull(SequencesKt.filter(SequencesKt.filter(ArraysKt.asSequence(codecInfos), new Function1() { // from class: com.oplus.aiunit.vision.x97
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(aa7.i((MediaCodecInfo) obj));
            }
        }), new Function1() { // from class: com.oplus.aiunit.vision.y97
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(aa7.j(mime, (MediaCodecInfo) obj));
            }
        }), new Function1() { // from class: com.oplus.aiunit.vision.z97
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return aa7.k(width, height, mime, (MediaCodecInfo) obj);
            }
        })));
        return list.isEmpty() ? CollectionsKt.listOf((Object) null) : list;
    }
}
