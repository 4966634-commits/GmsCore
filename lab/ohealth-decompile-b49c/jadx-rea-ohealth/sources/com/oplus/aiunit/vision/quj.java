package com.oplus.aiunit.vision;

import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.TextAppearanceSpan;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/quj;", "", "<init>", "()V", "", "str", "specialStr", "", "textSizeSp", "textStyle", "Landroid/text/SpannableString;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/String;II)Landroid/text/SpannableString;", "health_base_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class quj {

    @NotNull
    public static final quj a = new quj();

    @NotNull
    public final SpannableString a(@NotNull String str, @NotNull String specialStr, int textSizeSp, int textStyle) {
        Intrinsics.checkNotNullParameter(str, "str");
        Intrinsics.checkNotNullParameter(specialStr, "specialStr");
        SpannableString spannableString = new SpannableString(str);
        if (!StringsKt.contains$default((CharSequence) str, (CharSequence) specialStr, false, 2, (Object) null)) {
            return spannableString;
        }
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, specialStr, 0, false, 6, (Object) null) + 1;
        spannableString.setSpan(new AbsoluteSizeSpan(textSizeSp, true), 0, iIndexOf$default, 33);
        spannableString.setSpan(new TextAppearanceSpan(jf8.a(), textStyle), 0, iIndexOf$default, 33);
        return spannableString;
    }
}
