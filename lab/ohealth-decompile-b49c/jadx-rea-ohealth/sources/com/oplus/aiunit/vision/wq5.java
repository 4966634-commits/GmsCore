package com.oplus.aiunit.vision;

import java.util.Objects;

/* loaded from: classes11.dex */
public abstract class wq5<T> extends z5<T> {
    public String b;

    public String e() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.z5
    public int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), this.b);
    }
}
