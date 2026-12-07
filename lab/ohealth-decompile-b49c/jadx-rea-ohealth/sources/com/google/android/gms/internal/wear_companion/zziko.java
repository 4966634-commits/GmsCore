package com.google.android.gms.internal.wear_companion;

import androidx.annotation.WorkerThread;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zziko {
    @WorkerThread
    public final String zza(String license) {
        Intrinsics.checkNotNullParameter(license, "license");
        return "<html>\n  <head>\n    <style type=\"text/css\">\n      body { padding: 0; font-family: sans-serif; }\n      .same-license { background-color: #eeeeee; padding: 10px; }\n      .label { font-weight: bold; }\n      .file-list { margin-left: 1em; color: blue; }\n    </style>\n  </head>\n  <body topmargin=\"0\" leftmargin=\"0\" rightmargin=\"0\" bottommargin=\"0\">\n    <table cellpadding=\"0\" cellspacing=\"0\" border=\"0\">\n      <tr>\n      <td class=\"same-license\">\n        <pre class=\"license-text\">\n" + CollectionsKt.joinToString$default(StringsKt.lines(license), "<br>", null, null, 0, null, zzikn.zza, 30, null) + "\n        </pre><!-- license-text -->\n      </td></tr><!-- same-license -->\n    </table>\n  </body>\n</html>";
    }
}
