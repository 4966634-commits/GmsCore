package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.encoders.EncodingException;
import java.io.IOException;

/* loaded from: classes4.dex */
public class d2f implements uao {
    public boolean a = false;
    public boolean b = false;
    public hl7 c;
    public final com.google.firebase.encoders.proto.b d;

    public d2f(com.google.firebase.encoders.proto.b bVar) {
        this.d = bVar;
    }

    @Override // com.oplus.aiunit.vision.uao
    @NonNull
    public uao a(@Nullable String str) throws IOException {
        c();
        this.d.o(this.c, str, this.b);
        return this;
    }

    @Override // com.oplus.aiunit.vision.uao
    @NonNull
    public uao b(boolean z) throws IOException {
        c();
        this.d.l(this.c, z, this.b);
        return this;
    }

    public final void c() {
        if (this.a) {
            throw new EncodingException("Cannot encode a second value in the ValueEncoderContext");
        }
        this.a = true;
    }

    public void d(hl7 hl7Var, boolean z) {
        this.a = false;
        this.c = hl7Var;
        this.b = z;
    }
}
