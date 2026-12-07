package com.google.android.libraries.wear.companion.watchfaces.editor.styles;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;

@PublicApi
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/google/android/libraries/wear/companion/watchfaces/editor/styles/BooleanStyleOption;", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/styles/StyleOption;", "<init>", "()V", "value", "", "getValue", "()Z", "java.com.google.android.libraries.wear.companion.watchfaces.editor.styles_styles"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public abstract class BooleanStyleOption extends StyleOption {
    public BooleanStyleOption() {
        super(null);
    }

    public abstract boolean getValue();
}
