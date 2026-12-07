package com.squareup.okhttp.internal.framed;

import com.oplus.aiunit.vision.x22;
import com.oplus.aiunit.vision.y22;
import com.squareup.okhttp.Protocol;

/* loaded from: classes12.dex */
public interface Variant {
    Protocol getProtocol();

    FrameReader newReader(y22 y22Var, boolean z);

    FrameWriter newWriter(x22 x22Var, boolean z);
}
