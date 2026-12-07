package com.google.android.gms.maps.model;

import androidx.annotation.NonNull;
import com.google.android.gms.maps.model.StampStyle;
import com.oplus.aiunit.vision.fm1;
import com.oplus.aiunit.vision.lxs;

/* loaded from: classes3.dex */
public class SpriteStyle extends StampStyle {

    public static final class a extends StampStyle.a<a> {
        public a() {
        }

        @Override // com.google.android.gms.maps.model.StampStyle.a
        @NonNull
        public final /* bridge */ /* synthetic */ StampStyle.a a() {
            return this;
        }

        public /* synthetic */ a(lxs lxsVar) {
        }
    }

    public SpriteStyle(@NonNull fm1 fm1Var) {
        super(fm1Var);
    }

    @NonNull
    public static a newBuilder(@NonNull fm1 fm1Var) {
        return new a(null).b(fm1Var);
    }
}
