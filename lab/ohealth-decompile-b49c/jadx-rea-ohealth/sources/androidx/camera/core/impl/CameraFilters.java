package androidx.camera.core.impl;

import androidx.camera.core.CameraFilter;
import androidx.camera.core.impl.CameraFilters;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class CameraFilters {
    public static final CameraFilter ANY = new CameraFilter() { // from class: com.oplus.aiunit.vision.yr2
        @Override // androidx.camera.core.CameraFilter
        public final List filter(List list) {
            return CameraFilters.a(list);
        }
    };
    public static final CameraFilter NONE = new CameraFilter() { // from class: com.oplus.aiunit.vision.zr2
        @Override // androidx.camera.core.CameraFilter
        public final List filter(List list) {
            return Collections.EMPTY_LIST;
        }
    };

    private CameraFilters() {
    }

    public static /* synthetic */ List a(List list) {
        return list;
    }
}
