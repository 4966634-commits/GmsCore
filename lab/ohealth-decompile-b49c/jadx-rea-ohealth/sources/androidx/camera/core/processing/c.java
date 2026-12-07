package androidx.camera.core.processing;

import androidx.camera.core.processing.SurfaceEdge;

/* loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {
    public final /* synthetic */ SurfaceEdge.SettableSurface i;

    @Override // java.lang.Runnable
    public final void run() {
        this.i.close();
    }
}
