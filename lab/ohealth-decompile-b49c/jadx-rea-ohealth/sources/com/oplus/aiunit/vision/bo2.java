package com.oplus.aiunit.vision;

import java.io.IOException;
import okhttp3.Request;

/* loaded from: classes6.dex */
public interface bo2<T> extends Cloneable {
    void cancel();

    bo2<T> clone();

    f1h<T> execute() throws IOException;

    void h(yo2<T> yo2Var);

    boolean isCanceled();

    Request request();
}
