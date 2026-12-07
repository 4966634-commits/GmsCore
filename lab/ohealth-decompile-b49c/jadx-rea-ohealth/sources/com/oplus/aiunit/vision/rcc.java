package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.List;

/* loaded from: classes9.dex */
public interface rcc<Model, Data> {

    public static class a<Data> {
        public final nka a;
        public final List<nka> b;
        public final fy4<Data> c;

        public a(@NonNull nka nkaVar, @NonNull fy4<Data> fy4Var) {
            this(nkaVar, Collections.EMPTY_LIST, fy4Var);
        }

        public a(@NonNull nka nkaVar, @NonNull List<nka> list, @NonNull fy4<Data> fy4Var) {
            this.a = (nka) pse.d(nkaVar);
            this.b = (List) pse.d(list);
            this.c = (fy4) pse.d(fy4Var);
        }
    }

    @Nullable
    a<Data> a(@NonNull Model model, int i, int i2, @NonNull npd npdVar);

    boolean b(@NonNull Model model);
}
