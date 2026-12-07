package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.media3.extractor.text.ttml.TtmlNode;

/* loaded from: classes4.dex */
public class pcc {
    public static final tg8 b = new tg8("ModelFileHelper", "");

    @NonNull
    @VisibleForTesting
    public static final String c = String.format("com.google.mlkit.%s.models", "translate");

    @NonNull
    @VisibleForTesting
    public static final String d = String.format("com.google.mlkit.%s.models", "custom");

    @VisibleForTesting
    public static final String e = String.format("com.google.mlkit.%s.models", TtmlNode.RUBY_BASE);
    public final hac a;

    public pcc(@NonNull hac hacVar) {
        this.a = hacVar;
    }
}
