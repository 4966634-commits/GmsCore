package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.IOException;

/* loaded from: classes4.dex */
public interface ecd {
    @NonNull
    ecd c(@NonNull hl7 hl7Var, long j) throws IOException;

    @NonNull
    ecd d(@NonNull hl7 hl7Var, int i) throws IOException;

    @NonNull
    ecd e(@NonNull hl7 hl7Var, boolean z) throws IOException;

    @NonNull
    ecd f(@NonNull hl7 hl7Var, double d) throws IOException;

    @NonNull
    ecd g(@NonNull hl7 hl7Var, @Nullable Object obj) throws IOException;
}
