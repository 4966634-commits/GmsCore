package com.google.android.libraries.wear.companion.setup;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0005H\u0017J\u0010\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\u0007\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0003H\u0017J\u0018\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/StepCompletionProvider;", "", "isValid", "", "finish", "", "navigateBack", "abortSetup", "reason", "", "resetWatch", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface StepCompletionProvider {
    @Deprecated(message = "Use the abortSetup that takes a reason. Will be removed June 2025.", replaceWith = @ReplaceWith(expression = "abortSetup(\"REASON\")", imports = {}))
    default void abortSetup() {
        abortSetup("", true);
    }

    void abortSetup(String reason, boolean resetWatch);

    void finish();

    boolean isValid();

    boolean navigateBack();

    default void abortSetup(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        abortSetup(reason, true);
    }

    @Deprecated(message = "Use the abortSetup that takes a reason. Will be removed June 2025.", replaceWith = @ReplaceWith(expression = "abortSetup(\"REASON\", resetWatch)", imports = {}))
    default void abortSetup(boolean resetWatch) {
        abortSetup("", resetWatch);
    }
}
