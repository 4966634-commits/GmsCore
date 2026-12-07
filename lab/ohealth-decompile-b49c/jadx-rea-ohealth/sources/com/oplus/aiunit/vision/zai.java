package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.wearable.support.watchface.common.utils.ResourcesUtil;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0011\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/zai;", "", "<init>", "()V", "", "code", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/CharSequence;)Z", "", ResourcesUtil.ResourceType.RAW, "b", "(Ljava/lang/String;)Ljava/lang/String;", "Lkotlin/text/Regex;", "Lkotlin/text/Regex;", "getSHARE_CODE_PATTERN", "()Lkotlin/text/Regex;", "SHARE_CODE_PATTERN", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nShareCodeConstants.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareCodeConstants.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/model/ShareCodeConstants\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,28:1\n434#2:29\n507#2,5:30\n*S KotlinDebug\n*F\n+ 1 ShareCodeConstants.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/model/ShareCodeConstants\n*L\n19#1:29\n19#1:30,5\n*E\n"})
/* loaded from: classes2.dex */
public final class zai {

    @NotNull
    public static final zai a = new zai();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Regex SHARE_CODE_PATTERN = new Regex("^[0-9A-Za-z]{6}$");
    public static final int c = 8;

    @JvmStatic
    public static final boolean a(@Nullable CharSequence code) {
        return (code == null || StringsKt.isBlank(code) || !SHARE_CODE_PATTERN.matches(StringsKt.trim(code))) ? false : true;
    }

    @NotNull
    public final String b(@NotNull String raw) throws IOException {
        Intrinsics.checkNotNullParameter(raw, "raw");
        StringBuilder sb = new StringBuilder();
        int length = raw.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = raw.charAt(i);
            if (('0' <= cCharAt && cCharAt < ':') || (('a' <= cCharAt && cCharAt < '{') || ('A' <= cCharAt && cCharAt < '['))) {
                sb.append(cCharAt);
            }
        }
        return StringsKt.take(sb.toString(), 6);
    }
}
