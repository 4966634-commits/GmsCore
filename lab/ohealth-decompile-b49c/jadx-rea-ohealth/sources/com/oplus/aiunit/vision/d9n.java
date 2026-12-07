package com.oplus.aiunit.vision;

import com.badlogic.gdx.graphics.Texture;

/* loaded from: classes9.dex */
public interface d9n {

    public static class a implements d9n {
        public final to0 a;

        public a(to0 to0Var) {
            this.a = to0Var;
        }

        @Override // com.oplus.aiunit.vision.d9n
        public Texture a(String str) {
            return (Texture) this.a.p(str, Texture.class);
        }
    }

    Texture a(String str);
}
