package autodispose2.lifecycle;

import autodispose2.OutsideScopeException;

/* loaded from: classes9.dex */
public class LifecycleEndedException extends OutsideScopeException {
    public LifecycleEndedException() {
        this("Lifecycle has ended!");
    }

    public LifecycleEndedException(String str) {
        super(str);
    }
}
