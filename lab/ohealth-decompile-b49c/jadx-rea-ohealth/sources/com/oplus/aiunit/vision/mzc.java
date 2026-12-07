package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/mzc;", "", "<init>", "()V", "", "chines", "b", "(Ljava/lang/String;)Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNotificationPinYinUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotificationPinYinUtils.kt\ncom/heytap/health/watch/notification/impl/utils/NotificationPinYinUtils\n+ 2 Strings.kt\nkotlin/text/StringsKt__StringsKt\n*L\n1#1,36:1\n106#2:37\n78#2,22:38\n*S KotlinDebug\n*F\n+ 1 NotificationPinYinUtils.kt\ncom/heytap/health/watch/notification/impl/utils/NotificationPinYinUtils\n*L\n32#1:37\n32#1:38,22\n*E\n"})
/* loaded from: classes2.dex */
public final class mzc {

    @NotNull
    public static final mzc a = new mzc();

    public final String a(String chines) {
        String strReplaceAll = Pattern.compile("[`~!@#$%^&*()+=|{}':;',\\[\\].<>/?~！@#￥%……&*（）——+|{}<>《》【】‘；：”“’。，、？]").matcher(new Regex("[\\p{Punct}\\p{Space}]+").replace(chines, "")).replaceAll("");
        Intrinsics.checkNotNullExpressionValue(strReplaceAll, "replaceAll(...)");
        int length = strReplaceAll.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = Intrinsics.compare((int) strReplaceAll.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        return strReplaceAll.subSequence(i, length + 1).toString();
    }

    @NotNull
    public final String b(@Nullable String chines) {
        if (chines == null) {
            return "";
        }
        String strA = a(chines);
        StringBuilder sb = new StringBuilder();
        char[] charArray = strA.toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
        for (char c : charArray) {
            if (c > 128) {
                sb.append(foe.d(c));
            } else {
                sb.append(c);
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
