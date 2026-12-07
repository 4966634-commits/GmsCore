package org.simpleframework.xml.convert;

/* loaded from: classes8.dex */
public class ConvertException extends Exception {
    public ConvertException(String str, Object... objArr) {
        super(String.format(str, objArr));
    }
}
