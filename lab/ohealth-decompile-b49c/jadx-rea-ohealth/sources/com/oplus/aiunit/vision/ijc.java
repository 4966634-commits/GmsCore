package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u001a\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\t\u0010\u0007R\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\u0007R\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\u000e\u0010\u0007R\u0017\u0010\u0012\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0011\u0010\u0007R\u0017\u0010\u0013\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u000b\u0010\u0007R\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0006\u001a\u0004\b\u0010\u0010\u0007R\u0017\u0010\u0017\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0006\u001a\u0004\b\u0014\u0010\u0007R\u0017\u0010\u001a\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0006\u001a\u0004\b\u0019\u0010\u0007R\u0017\u0010\u001d\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0006\u001a\u0004\b\u001c\u0010\u0007¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/ijc;", "", "<init>", "()V", "", "b", "[B", "()[B", "IDENTIFIER_MPF_BYTE_ARRAY", "c", "LITTLE_ENDIAN_BYTE_ARRAY", "d", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "BIG_ENDIAN_BYTE_ARRAY", "e", "TAG_MP_FORMAT_VERSION_NUMBER", "f", "g", "TAG_MP_NUM_OF_IMAGES", "TAG_MP_ENTRY", CmcdData.STREAMING_FORMAT_HLS, "TAG_MP_INDIVIDUAL_IMAGE_UNIQUE_ID_LIST", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "TAG_MP_TOTAL_NUMBER_OF_CAPTURED_FRAMES", "j", "getMP_TYPE_CODE_BASELINE_IMAGE", "MP_TYPE_CODE_BASELINE_IMAGE", "k", "getMP_TYPE_CODE_UNDEFINED", "MP_TYPE_CODE_UNDEFINED", "olive-decoder"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class ijc {

    @NotNull
    public static final ijc a = new ijc();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final byte[] IDENTIFIER_MPF_BYTE_ARRAY = {77, 80, 70, 0};

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final byte[] LITTLE_ENDIAN_BYTE_ARRAY = {73, 73, 42, 0};

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final byte[] BIG_ENDIAN_BYTE_ARRAY = {77, 77, 0, 42};

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final byte[] TAG_MP_FORMAT_VERSION_NUMBER = {-80, 0};

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final byte[] TAG_MP_NUM_OF_IMAGES = {-80, 1};

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final byte[] TAG_MP_ENTRY = {-80, 2};

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final byte[] TAG_MP_INDIVIDUAL_IMAGE_UNIQUE_ID_LIST = {-80, 3};

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final byte[] TAG_MP_TOTAL_NUMBER_OF_CAPTURED_FRAMES = {-80, 4};

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final byte[] MP_TYPE_CODE_BASELINE_IMAGE = {3, 0, 0};

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final byte[] MP_TYPE_CODE_UNDEFINED = {0, 0, 0};

    @NotNull
    public final byte[] a() {
        return BIG_ENDIAN_BYTE_ARRAY;
    }

    @NotNull
    public final byte[] b() {
        return IDENTIFIER_MPF_BYTE_ARRAY;
    }

    @NotNull
    public final byte[] c() {
        return LITTLE_ENDIAN_BYTE_ARRAY;
    }

    @NotNull
    public final byte[] d() {
        return TAG_MP_ENTRY;
    }

    @NotNull
    public final byte[] e() {
        return TAG_MP_FORMAT_VERSION_NUMBER;
    }

    @NotNull
    public final byte[] f() {
        return TAG_MP_INDIVIDUAL_IMAGE_UNIQUE_ID_LIST;
    }

    @NotNull
    public final byte[] g() {
        return TAG_MP_NUM_OF_IMAGES;
    }

    @NotNull
    public final byte[] h() {
        return TAG_MP_TOTAL_NUMBER_OF_CAPTURED_FRAMES;
    }
}
