package com.google.android.gms.maps.model;

import androidx.annotation.NonNull;
import com.google.android.gms.maps.model.StampStyle;
import com.oplus.aiunit.vision.akq;
import com.oplus.aiunit.vision.fm1;
import com.oplus.aiunit.vision.ojq;

/* loaded from: classes3.dex */
public class TextureStyle extends StampStyle {

    public static final class a extends StampStyle.a<a> {
        public a() {
        }

        @Override // com.google.android.gms.maps.model.StampStyle.a
        @NonNull
        public final /* bridge */ /* synthetic */ StampStyle.a a() {
            return this;
        }

        public /* synthetic */ a(ojq ojqVar) {
        }
    }

    public /* synthetic */ TextureStyle(fm1 fm1Var, akq akqVar) {
        super(fm1Var);
    }

    @NonNull
    public static a newBuilder(@NonNull fm1 fm1Var) {
        return new a(null).b(fm1Var);
    }
}
