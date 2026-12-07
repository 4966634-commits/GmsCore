package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002J#\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/vision/lyg;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/oplus/aiunit/vision/hd8;", "Lkotlin/Function0;", "", "expireAction", "b", "(Lkotlin/jvm/functions/Function0;)Lcom/oplus/aiunit/vision/lyg;", "", "key", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/lyg;", "httpdns_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public interface lyg<T> extends hd8<T> {
    @NotNull
    lyg<T> a(@NotNull String key);

    @NotNull
    lyg<T> b(@NotNull Function0<Boolean> expireAction);
}
