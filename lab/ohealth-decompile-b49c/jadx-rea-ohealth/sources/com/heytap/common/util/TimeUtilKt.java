package com.heytap.common.util;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.zdn;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\r\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005\"\u001b\u0010\n\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0001\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/lang/String;", "", "b", "()J", "Ljava/text/SimpleDateFormat;", "Lkotlin/Lazy;", "getTimeFormat", "()Ljava/text/SimpleDateFormat;", "timeFormat", "common_release"}, k = 2, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class TimeUtilKt {

    @NotNull
    public static final Lazy a = LazyKt.lazy(new Function0<SimpleDateFormat>() { // from class: com.heytap.common.util.TimeUtilKt$timeFormat$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final SimpleDateFormat invoke() {
            return new SimpleDateFormat("dd HH:mm:ss", Locale.US);
        }
    });

    @NotNull
    public static final String a() {
        String str = new SimpleDateFormat("yy-MM-dd HH:mm:ss-SSS").format(new Date());
        Intrinsics.checkNotNullExpressionValue(str, "format.format(date)");
        return str;
    }

    public static final long b() {
        return zdn.b.a();
    }
}
