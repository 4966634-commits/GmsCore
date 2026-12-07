package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\bR\u001c\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\rR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\rR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/v56;", "", "<init>", "()V", "", "deviceType", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Z", "b", "d", "c", "", "Ljava/util/List;", "mAltitudeBlacklist", "mEvaluationWhitelist", "deviceLtWatch4", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class v56 {

    @NotNull
    public static final v56 a = new v56();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> mAltitudeBlacklist = CollectionsKt.mutableListOf(null, "Phone", "mobile", "merge", "", "Band", "BAND2", "BANDHSB");

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<String> mEvaluationWhitelist = CollectionsKt.mutableListOf("Watch", "WATCH2");

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<String> deviceLtWatch4 = CollectionsKt.mutableListOf("Watch", "Band", "WATCH_GT", "WATCH2", "BAND2", "REALME_GT", "WATCH3", "BANDHSB", "WATCH3SE", "WATCH3PRO");
    public static final int e = 8;

    public final boolean a(@Nullable String deviceType) {
        return !mAltitudeBlacklist.contains(deviceType);
    }

    public final boolean b(@Nullable String deviceType) {
        return CollectionsKt.contains(mEvaluationWhitelist, deviceType);
    }

    public final boolean c(@Nullable String deviceType) {
        if (CollectionsKt.contains(deviceLtWatch4, deviceType)) {
            return false;
        }
        String[] PHONE_DEVICE = o56.j;
        Intrinsics.checkNotNullExpressionValue(PHONE_DEVICE, "PHONE_DEVICE");
        return !ArraysKt.contains(PHONE_DEVICE, deviceType);
    }

    public final boolean d(@Nullable String deviceType) {
        if (CollectionsKt.contains(deviceLtWatch4, deviceType)) {
            return false;
        }
        String[] PHONE_DEVICE = o56.j;
        Intrinsics.checkNotNullExpressionValue(PHONE_DEVICE, "PHONE_DEVICE");
        return !ArraysKt.contains(PHONE_DEVICE, deviceType);
    }
}
