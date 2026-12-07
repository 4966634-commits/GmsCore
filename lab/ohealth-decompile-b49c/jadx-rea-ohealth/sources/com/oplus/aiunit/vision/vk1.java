package com.oplus.aiunit.vision;

import kotlin.Metadata;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u0017\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"", "packageResourceRoot", "b", "(Ljava/lang/String;)Ljava/lang/String;", "lib-face-kit_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class vk1 {
    public static final String b(String str) {
        return StringsKt.trimEnd(str, '/', AbstractJsonLexerKt.STRING_ESC) + "/tempBin";
    }
}
