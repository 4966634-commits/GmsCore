package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"", "value", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Z", "lib-face-kit_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInsertEditWidgetSlot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InsertEditWidgetSlot.kt\ncom/heytap/facekit/api/model/editwidget/InsertEditWidgetSlotKt\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,80:1\n1064#2,2:81\n*S KotlinDebug\n*F\n+ 1 InsertEditWidgetSlot.kt\ncom/heytap/facekit/api/model/editwidget/InsertEditWidgetSlotKt\n*L\n78#1:81,2\n*E\n"})
/* loaded from: classes8.dex */
public final class x7a {
    public static final boolean a(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        String strRemovePrefix = StringsKt.removePrefix(value, (CharSequence) "#");
        if (strRemovePrefix.length() != 6 && strRemovePrefix.length() != 8) {
            return false;
        }
        for (int i = 0; i < strRemovePrefix.length(); i++) {
            char cCharAt = strRemovePrefix.charAt(i);
            if (!Character.isDigit(cCharAt) && (('a' > cCharAt || cCharAt >= 'g') && ('A' > cCharAt || cCharAt >= 'G'))) {
                return false;
            }
        }
        return true;
    }
}
