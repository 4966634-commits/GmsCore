package com.google.android.gms.internal.wear_companion;

import android.graphics.drawable.Drawable;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.StyleOption;
import java.util.List;

/* loaded from: classes3.dex */
public class zzifb {
    public static /* synthetic */ String zza(StyleOption styleOption, List list, Drawable drawable, String str, String str2, StringBuilder sb, String str3, String str4) {
        sb.append(str4);
        sb.append(str3);
        sb.append(", displayName=");
        sb.append(str2);
        sb.append(", description=");
        sb.append(str);
        sb.append(", icon=");
        sb.append(drawable);
        sb.append(", options=");
        sb.append(list);
        sb.append(", currentOption=");
        sb.append(styleOption);
        sb.append(")");
        return sb.toString();
    }
}
