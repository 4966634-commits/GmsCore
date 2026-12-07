package com.oplus.aiunit.vision;

import android.net.Uri;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.health.browser.scheme.SchemePageCode$Operation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/vision/drh;", "", "<init>", "()V", "", "dest", "", "b", "(Ljava/lang/String;)V", "deepLink", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Ljava/lang/String;", "Health-5.1.14_87dd492_261127_overseasOPlusRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class drh {
    public final String a(String deepLink) {
        String path;
        try {
            Uri uri = Uri.parse(deepLink);
            if (uri != null && (path = uri.getPath()) != null) {
                String strSubstring = path.substring(StringsKt.indexOf$default((CharSequence) StringsKt.replace$default(path, " ", "", false, 4, (Object) null), zzfjs.zzaO, 0, false, 6, (Object) null) + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                if (strSubstring != null) {
                    return strSubstring;
                }
            }
        } catch (Exception unused) {
        }
        return "";
    }

    public final void b(@NotNull String dest) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        if (Intrinsics.areEqual(a(dest), SchemePageCode$Operation.SCHEME_CODE_HEIGHTWEIGHT.getCode())) {
            u1.c().a("/settings/me/HeightWeightActivity").navigation();
        }
    }
}
