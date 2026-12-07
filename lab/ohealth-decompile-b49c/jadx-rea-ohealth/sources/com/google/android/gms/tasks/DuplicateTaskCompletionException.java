package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.nkm;

/* loaded from: classes3.dex */
public final class DuplicateTaskCompletionException extends IllegalStateException {
    private DuplicateTaskCompletionException(String str, @Nullable Throwable th) {
        super(str, th);
    }

    @NonNull
    public static IllegalStateException of(@NonNull nkm<?> nkmVar) {
        if (!nkmVar.o()) {
            return new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
        }
        Exception excK = nkmVar.k();
        return new DuplicateTaskCompletionException("Complete with: ".concat(excK != null ? "failure" : nkmVar.p() ? "result ".concat(String.valueOf(nkmVar.l())) : nkmVar.n() ? "cancellation" : "unknown issue"), excK);
    }
}
