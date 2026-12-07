package com.google.firebase.components;

import com.oplus.aiunit.vision.tl3;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes4.dex */
public class DependencyCycleException extends DependencyException {
    private final List<tl3<?>> componentsInCycle;

    public DependencyCycleException(List<tl3<?>> list) {
        super("Dependency cycle detected: " + Arrays.toString(list.toArray()));
        this.componentsInCycle = list;
    }

    public List<tl3<?>> getComponentsInCycle() {
        return this.componentsInCycle;
    }
}
