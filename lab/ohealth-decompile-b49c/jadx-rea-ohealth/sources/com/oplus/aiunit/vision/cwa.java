package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R*\u0010\u000f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u0015\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0011\u001a\u0004\b\t\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/cwa;", ExifInterface.GPS_DIRECTION_TRUE, "", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "b", "()Ljava/util/List;", "d", "(Ljava/util/List;)V", "list", "", "Z", "()Z", "c", "(Z)V", "expired", "httpdns_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class cwa<T> {

    /* renamed from: a, reason: from kotlin metadata */
    @Nullable
    public List<? extends T> list;

    /* renamed from: b, reason: from kotlin metadata */
    public boolean expired;

    /* renamed from: a, reason: from getter */
    public final boolean getExpired() {
        return this.expired;
    }

    @Nullable
    public final List<T> b() {
        return this.list;
    }

    public final void c(boolean z) {
        this.expired = z;
    }

    public final void d(@Nullable List<? extends T> list) {
        this.list = list;
    }

    @NotNull
    public String toString() {
        int size;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Locale locale = Locale.US;
        List<? extends T> list = this.list;
        if (list != null) {
            Intrinsics.checkNotNull(list);
            size = list.size();
        } else {
            size = 0;
        }
        String str = String.format(locale, "size:%d, expired:%b", Arrays.copyOf(new Object[]{Integer.valueOf(size), Boolean.valueOf(this.expired)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(locale, format, *args)");
        return str;
    }
}
