package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.MediaPeriodQueue;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/xci;", "", "<init>", "()V", "", "value", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Ljava/lang/Long;", "", "b", "[Ljava/lang/String;", "formats", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class xci {

    @NotNull
    public static final xci a = new xci();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final String[] formats = {"yyyy-MM-dd HH:mm:ss", "yyyy-MM-dd'T'HH:mm:ss", "yyyy/MM/dd HH:mm:ss"};
    public static final int c = 8;

    @Nullable
    public final Long a(@Nullable String value) throws ParseException {
        Date date;
        Long l = null;
        String string = value != null ? StringsKt.trim((CharSequence) value).toString() : null;
        if (string == null) {
            string = "";
        }
        if (string.length() == 0) {
            return null;
        }
        Long longOrNull = StringsKt.toLongOrNull(string);
        if (longOrNull != null) {
            long jLongValue = longOrNull.longValue();
            return jLongValue < MediaPeriodQueue.INITIAL_RENDERER_POSITION_OFFSET_US ? Long.valueOf(jLongValue * 1000) : Long.valueOf(jLongValue);
        }
        for (String str : formats) {
            try {
                date = new SimpleDateFormat(str, Locale.getDefault()).parse(string);
            } catch (Exception unused) {
            }
            if (date != null) {
                return Long.valueOf(date.getTime());
            }
            continue;
        }
        return l;
    }
}
