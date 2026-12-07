package com.badlogic.gdx.graphics;

import com.badlogic.gdx.graphics.Pixmap;
import com.oplus.aiunit.vision.bo7;
import com.oplus.aiunit.vision.rm7;

/* loaded from: classes9.dex */
public interface TextureData {

    public enum TextureDataType {
        Pixmap,
        Custom
    }

    public static class a {
        public static TextureData a(rm7 rm7Var, Pixmap.Format format, boolean z) {
            if (rm7Var == null) {
                return null;
            }
            return rm7Var.g().endsWith(".cim") ? new bo7(rm7Var, b.a(rm7Var), format, z) : rm7Var.g().endsWith(".etc1") ? new com.badlogic.gdx.graphics.glutils.a(rm7Var, z) : (rm7Var.g().endsWith(".ktx") || rm7Var.g().endsWith(".zktx")) ? new com.badlogic.gdx.graphics.glutils.b(rm7Var, z) : new bo7(rm7Var, new Pixmap(rm7Var), format, z);
        }
    }

    boolean a();

    boolean b();

    void c(int i);

    Pixmap d();

    boolean f();

    boolean g();

    Pixmap.Format getFormat();

    int getHeight();

    TextureDataType getType();

    int getWidth();

    void prepare();
}
