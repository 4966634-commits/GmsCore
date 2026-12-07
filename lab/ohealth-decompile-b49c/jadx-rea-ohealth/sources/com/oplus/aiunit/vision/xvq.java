package com.oplus.aiunit.vision;

import java.util.List;

/* loaded from: classes3.dex */
public final class xvq extends oqq {
    @Override // com.oplus.aiunit.vision.oqq
    public final ioq b(String str, krr krrVar, List<ioq> list) {
        if (str == null || str.isEmpty() || !krrVar.g(str)) {
            throw new IllegalArgumentException(String.format("Command not found: %s", str));
        }
        ioq ioqVarC = krrVar.c(str);
        if (ioqVarC instanceof gnq) {
            return ((gnq) ioqVarC).c(krrVar, list);
        }
        throw new IllegalArgumentException(String.format("Function %s is not defined", str));
    }
}
