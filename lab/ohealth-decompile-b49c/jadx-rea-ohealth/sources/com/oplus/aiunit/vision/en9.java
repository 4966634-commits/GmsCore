package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.rcc;
import java.io.InputStream;

/* loaded from: classes9.dex */
public class en9 implements rcc<gf8, InputStream> {
    public static final epd<Integer> b = epd.f("com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout", 2500);

    @Nullable
    public final mcc<gf8, gf8> a;

    public static class a implements scc<gf8, InputStream> {
        public final mcc<gf8, gf8> a = new mcc<>(500);

        @Override // com.oplus.aiunit.vision.scc
        @NonNull
        public rcc<gf8, InputStream> d(okc okcVar) {
            return new en9(this.a);
        }
    }

    public en9(@Nullable mcc<gf8, gf8> mccVar) {
        this.a = mccVar;
    }

    @Override // com.oplus.aiunit.vision.rcc
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public rcc.a<InputStream> a(@NonNull gf8 gf8Var, int i, int i2, @NonNull npd npdVar) {
        mcc<gf8, gf8> mccVar = this.a;
        if (mccVar != null) {
            gf8 gf8VarA = mccVar.a(gf8Var, 0, 0);
            if (gf8VarA == null) {
                this.a.b(gf8Var, 0, 0, gf8Var);
            } else {
                gf8Var = gf8VarA;
            }
        }
        return new rcc.a<>(gf8Var, new wn9(gf8Var, ((Integer) npdVar.c(b)).intValue()));
    }

    @Override // com.oplus.aiunit.vision.rcc
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(@NonNull gf8 gf8Var) {
        return true;
    }
}
