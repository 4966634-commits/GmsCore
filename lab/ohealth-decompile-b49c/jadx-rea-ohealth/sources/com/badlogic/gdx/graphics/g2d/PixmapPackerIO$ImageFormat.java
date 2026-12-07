package com.badlogic.gdx.graphics.g2d;

/* loaded from: classes9.dex */
public enum PixmapPackerIO$ImageFormat {
    CIM(".cim"),
    PNG(".png");

    private final String extension;

    PixmapPackerIO$ImageFormat(String str) {
        this.extension = str;
    }

    public String getExtension() {
        return this.extension;
    }
}
