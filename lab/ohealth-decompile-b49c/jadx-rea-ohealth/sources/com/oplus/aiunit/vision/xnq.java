package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.encoders.EncodingException;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes3.dex */
public final class xnq implements uao {
    public boolean a = false;
    public boolean b = false;
    public hl7 c;
    public final anq d;

    public xnq(anq anqVar) {
        this.d = anqVar;
    }

    private final void d() {
        if (this.a) {
            throw new EncodingException("Cannot encode a second value in the ValueEncoderContext");
        }
        this.a = true;
    }

    @Override // com.oplus.aiunit.vision.uao
    @NonNull
    public final uao a(@Nullable String str) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        d();
        this.d.h(this.c, str, this.b);
        return this;
    }

    @Override // com.oplus.aiunit.vision.uao
    @NonNull
    public final uao b(boolean z) throws IOException {
        d();
        this.d.i(this.c, z ? 1 : 0, this.b);
        return this;
    }

    public final void c(hl7 hl7Var, boolean z) {
        this.a = false;
        this.c = hl7Var;
        this.b = z;
    }
}
